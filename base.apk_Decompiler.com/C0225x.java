package N;

import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: N.x  reason: case insensitive filesystem */
public final class C0225x implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

    /* renamed from: r  reason: collision with root package name */
    public final WeakHashMap f3341r = new WeakHashMap();

    public final void onGlobalLayout() {
        boolean z3;
        int i6;
        if (Build.VERSION.SDK_INT < 28) {
            for (Map.Entry entry : this.f3341r.entrySet()) {
                View view = (View) entry.getKey();
                boolean booleanValue = ((Boolean) entry.getValue()).booleanValue();
                if (!view.isShown() || view.getWindowVisibility() != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (booleanValue != z3) {
                    if (z3) {
                        i6 = 16;
                    } else {
                        i6 = 32;
                    }
                    H.c(view, i6);
                    entry.setValue(Boolean.valueOf(z3));
                }
            }
        }
    }

    public final void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public final void onViewDetachedFromWindow(View view) {
    }
}
