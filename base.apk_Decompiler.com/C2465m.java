package n;

import L1.k;
import S3.B;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* renamed from: n.m  reason: case insensitive filesystem */
public final class C2465m {

    /* renamed from: b  reason: collision with root package name */
    public static final PorterDuff.Mode f20760b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c  reason: collision with root package name */
    public static C2465m f20761c;

    /* renamed from: a  reason: collision with root package name */
    public C2464l0 f20762a;

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, n.m] */
    public static synchronized void b() {
        synchronized (C2465m.class) {
            if (f20761c == null) {
                ? obj = new Object();
                f20761c = obj;
                obj.f20762a = C2464l0.b();
                C2464l0 l0Var = f20761c.f20762a;
                k kVar = new k(6);
                synchronized (l0Var) {
                    l0Var.f20759e = kVar;
                }
            }
        }
    }

    public static void c(Drawable drawable, B b6, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        PorterDuff.Mode mode2 = C2464l0.f20752f;
        int[] state = drawable.getState();
        int[] iArr2 = C2428M.f20610a;
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z3 = b6.f5492b;
            if (z3 || b6.f5491a) {
                PorterDuffColorFilter porterDuffColorFilter = null;
                if (z3) {
                    colorStateList = (ColorStateList) b6.f5493c;
                } else {
                    colorStateList = null;
                }
                if (b6.f5491a) {
                    mode = (PorterDuff.Mode) b6.f5494d;
                } else {
                    mode = C2464l0.f20752f;
                }
                if (!(colorStateList == null || mode == null)) {
                    porterDuffColorFilter = C2464l0.e(colorStateList.getColorForState(iArr, 0), mode);
                }
                drawable.setColorFilter(porterDuffColorFilter);
                return;
            }
            drawable.clearColorFilter();
            return;
        }
        Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
    }

    public final synchronized Drawable a(Context context, int i6) {
        return this.f20762a.c(context, i6);
    }
}
