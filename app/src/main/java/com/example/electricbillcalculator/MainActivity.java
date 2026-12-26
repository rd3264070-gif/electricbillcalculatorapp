package com.example.electricbillcalculator;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Locale;

public class MainActivity extends Activity {
    static {
        System.loadLibrary("electricbill");
    }

    private native double[] calculateBill(double power, double number,
                                          double hoursPerDay, double days,
                                          double ratePerUnit);

    private EditText applianceInput, powerInput, hoursInput,
            numberInput, daysInput, rateInput;
    private TextView resultView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showWelcomeScreen();

        new Handler(Looper.getMainLooper()).postDelayed(
                this::showCalculatorScreen, 2000);
    }

    private void showWelcomeScreen() {
        ImageView poster = new ImageView(this);
        poster.setImageResource(R.drawable.splash_poster);
        poster.setScaleType(ImageView.ScaleType.CENTER_CROP);
        poster.setBackgroundColor(Color.rgb(16, 36, 58));
        setContentView(poster);
    }

    private void showCalculatorScreen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(22, 24, 22, 28);
        page.setBackgroundColor(Color.rgb(245, 247, 250));

        TextView heading = new TextView(this);
        heading.setText("Electric Bill Calculator");
        heading.setTextSize(25);
        heading.setTextColor(Color.rgb(20, 45, 70));
        heading.setTypeface(null, Typeface.BOLD);
        heading.setPadding(0, 0, 0, 8);
        page.addView(heading);

        TextView subtitle = new TextView(this);
        subtitle.setText("Enter appliance details to estimate electricity units and cost.");
        subtitle.setTextSize(14);
        subtitle.setTextColor(Color.DKGRAY);
        subtitle.setPadding(0, 0, 0, 18);
        page.addView(subtitle);

        applianceInput = addField(page, "Appliance name", "e.g. Fan");
        powerInput = addField(page, "Power (watts)", "e.g. 75");
        hoursInput = addField(page, "Daily usage (hours)", "e.g. 8");
        numberInput = addField(page, "Number of appliances", "e.g. 2");
        daysInput = addField(page, "Number of days", "e.g. 30");
        rateInput = addField(page, "Rate per unit (₹)", "Enter your local rate");

        Button calculate = new Button(this);
        calculate.setText("CALCULATE BILL");
        calculate.setTextSize(16);
        calculate.setOnClickListener(v -> calculateAndShow());
        page.addView(calculate, matchWrap());

        resultView = new TextView(this);
        resultView.setTextSize(17);
        resultView.setTextColor(Color.rgb(20, 45, 70));
        resultView.setPadding(4, 20, 4, 4);
        page.addView(resultView);

        scroll.addView(page);
        setContentView(scroll);
    }

    private EditText addField(LinearLayout parent, String label, String hint) {
        TextView caption = new TextView(this);
        caption.setText(label);
        caption.setTextSize(14);
        caption.setTextColor(Color.rgb(45, 55, 65));
        caption.setTypeface(null, Typeface.BOLD);
        caption.setPadding(0, 8, 0, 4);
        parent.addView(caption);

        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setTextSize(16);
        input.setHint(hint);
        input.setPadding(12, 8, 12, 8);
        parent.addView(input, matchWrap());
        return input;
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
    }

    private void calculateAndShow() {
        try {
            String appliance = applianceInput.getText().toString().trim();
            if (appliance.isEmpty()) {
                applianceInput.setError("Enter appliance name");
                return;
            }

            double power = readNumber(powerInput, "power");
            double hours = readNumber(hoursInput, "daily usage");
            double count = readNumber(numberInput, "number of appliances");
            double days = readNumber(daysInput, "number of days");
            double rate = readNumber(rateInput, "rate per unit");

            if (power <= 0 || hours < 0 || count <= 0 || days <= 0 || rate < 0) {
                Toast.makeText(this, "Please enter valid positive values.", Toast.LENGTH_LONG).show();
                return;
            }

            double[] answer = calculateBill(power, count, hours, days, rate);
            resultView.setText(String.format(Locale.US,
                    "--------- ELECTRICITY BILL ---------\n" +
                    "Appliance: %s\n" +
                    "Total Units: %.3f kWh\n" +
                    "Estimated Bill: ₹%.2f\n\n" +
                    "Note: This estimate uses the rate you entered. Actual bills may include fixed charges, taxes or subsidies.",
                    appliance, answer[0], answer[1]));
        } catch (NumberFormatException ex) {
            Toast.makeText(this, "Please fill all number fields correctly.", Toast.LENGTH_LONG).show();
        }
    }

    private double readNumber(EditText field, String label) {
        String value = field.getText().toString().trim();
        if (value.isEmpty()) {
            field.setError("Enter " + label);
            throw new NumberFormatException();
        }
        return Double.parseDouble(value);
    }
}
