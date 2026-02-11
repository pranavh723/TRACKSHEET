package n;

import W1.l;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import m.i;
import m.j;

/* renamed from: n.j0  reason: case insensitive filesystem */
public final class C2460j0 extends C2448d0 implements C2450e0 {

    /* renamed from: Q  reason: collision with root package name */
    public static final Method f20746Q;

    /* renamed from: P  reason: collision with root package name */
    public l f20747P;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f20746Q = PopupWindow.class.getDeclaredMethod("setTouchModal", new Class[]{Boolean.TYPE});
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public final void d(i iVar, j jVar) {
        l lVar = this.f20747P;
        if (lVar != null) {
            lVar.d(iVar, jVar);
        }
    }

    public final void e(i iVar, j jVar) {
        l lVar = this.f20747P;
        if (lVar != null) {
            lVar.e(iVar, jVar);
        }
    }
}
