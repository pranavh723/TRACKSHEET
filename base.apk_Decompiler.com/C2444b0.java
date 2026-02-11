package n;

import N.H;
import java.lang.reflect.Field;

/* renamed from: n.b0  reason: case insensitive filesystem */
public final class C2444b0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20688r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2448d0 f20689s;

    public /* synthetic */ C2444b0(C2448d0 d0Var, int i6) {
        this.f20688r = i6;
        this.f20689s = d0Var;
    }

    public final void run() {
        C2448d0 d0Var = this.f20689s;
        switch (this.f20688r) {
            case 0:
                C2458i0 i0Var = d0Var.f20706t;
                if (i0Var != null) {
                    i0Var.setListSelectionHidden(true);
                    i0Var.requestLayout();
                    return;
                }
                return;
            default:
                C2458i0 i0Var2 = d0Var.f20706t;
                if (i0Var2 != null) {
                    Field field = H.f3262a;
                    if (i0Var2.isAttachedToWindow() && d0Var.f20706t.getCount() > d0Var.f20706t.getChildCount() && d0Var.f20706t.getChildCount() <= Integer.MAX_VALUE) {
                        d0Var.f20703M.setInputMethodMode(2);
                        d0Var.show();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
