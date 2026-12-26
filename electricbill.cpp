#include <jni.h>

// The electricity calculation remains in C++.
// Android screen fields provide the values instead of console cin/cout.
extern "C"
JNIEXPORT jdoubleArray JNICALL
Java_com_example_electricbillcalculator_MainActivity_calculateBill(
        JNIEnv* env, jobject,
        jdouble power,
        jdouble number,
        jdouble hoursPerDay,
        jdouble days,
        jdouble ratePerUnit) {

    const double totalUnits =
            (power * number * hoursPerDay * days) / 1000.0;
    const double totalBill = totalUnits * ratePerUnit;

    jdouble values[2] = { totalUnits, totalBill };
    jdoubleArray result = env->NewDoubleArray(2);
    env->SetDoubleArrayRegion(result, 0, 2, values);
    return result;
}
