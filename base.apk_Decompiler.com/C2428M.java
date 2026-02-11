package n;

import H.b;
import H.c;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;

/* renamed from: n.M  reason: case insensitive filesystem */
public abstract class C2428M {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f20610a = {16842912};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f20611b = new int[0];

    /* renamed from: c  reason: collision with root package name */
    public static final Rect f20612c = new Rect();

    public static void a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29 && i6 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            int[] state = drawable.getState();
            if (state == null || state.length == 0) {
                drawable.setState(f20610a);
            } else {
                drawable.setState(f20611b);
            }
            drawable.setState(state);
        }
    }

    public static Rect b(Drawable drawable) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            Insets a6 = C2427L.a(drawable);
            return new Rect(a6.left, a6.top, a6.right, a6.bottom);
        }
        if (drawable instanceof b) {
            ((c) ((b) drawable)).getClass();
            drawable = null;
        }
        if (i6 >= 29) {
            boolean z3 = C2426K.f20602a;
        } else if (C2426K.f20602a) {
            try {
                Object invoke = C2426K.f20603b.invoke(drawable, new Object[0]);
                if (invoke != null) {
                    return new Rect(C2426K.f20604c.getInt(invoke), C2426K.f20605d.getInt(invoke), C2426K.f20606e.getInt(invoke), C2426K.f20607f.getInt(invoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f20612c;
    }

    public static PorterDuff.Mode c(int i6, PorterDuff.Mode mode) {
        if (i6 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i6 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i6 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i6) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
