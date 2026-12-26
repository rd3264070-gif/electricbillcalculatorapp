# Electric Bill Calculator Android App

This is a small Android project for GitHub Actions APK building.

## App behaviour
1. Shows a welcome screen for 2 seconds.
2. Opens the electricity calculator screen.
3. Accepts appliance name, wattage, daily usage, appliance count, days and rate per unit.
4. Calls the C++ calculation function and displays total units and estimated bill.

## Important note about the original console program
The original desktop `.cpp` program uses `cin` and `cout`, which are console input/output. Android apps do not run that console interface directly. This project keeps the electricity formula and calculation in C++, while the Android screen collects the inputs and displays the result.

## Build APK using GitHub
1. Create a new GitHub repository named `ElectricBillCalculator`.
2. Extract this ZIP file.
3. Upload the **contents** of the extracted folder to the repository root (so `app`, `.github`, `build.gradle`, and `settings.gradle` are at the top level).
4. Open the repository's **Actions** tab.
5. Select **Build Electric Bill Calculator APK** and click **Run workflow**. A push to `main` also starts a build.
6. When the workflow finishes, open the run and download the artifact named `ElectricBillCalculator-debug-apk`.
7. Extract the artifact ZIP to get `app-debug.apk`.

## Package
`com.example.electricbillcalculator`
