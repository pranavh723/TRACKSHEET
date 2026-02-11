package N;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: N.z  reason: case insensitive filesystem */
public abstract class C0227z {
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        int i6 = J.f3266a;
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    public static WindowInsets b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    public static void c(View view) {
        view.requestApplyInsets();
    }
}
