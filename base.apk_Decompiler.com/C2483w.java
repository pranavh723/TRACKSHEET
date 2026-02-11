package n;

import android.widget.TextView;

/* renamed from: n.w  reason: case insensitive filesystem */
public abstract class C2483w {
    public static int a(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    public static void b(TextView textView, int i6, int i7, int i8, int i9) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
    }

    public static void c(TextView textView, int[] iArr, int i6) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
    }

    public static boolean d(TextView textView, String str) {
        return textView.setFontVariationSettings(str);
    }
}
