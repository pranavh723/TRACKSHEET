package n;

import android.os.Handler;
import android.widget.AbsListView;

/* renamed from: n.c0  reason: case insensitive filesystem */
public final class C2446c0 implements AbsListView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C2448d0 f20690a;

    public C2446c0(C2448d0 d0Var) {
        this.f20690a = d0Var;
    }

    public final void onScrollStateChanged(AbsListView absListView, int i6) {
        if (i6 == 1) {
            C2448d0 d0Var = this.f20690a;
            if (d0Var.f20703M.getInputMethodMode() != 2 && d0Var.f20703M.getContentView() != null) {
                Handler handler = d0Var.I;
                C2444b0 b0Var = d0Var.E;
                handler.removeCallbacks(b0Var);
                b0Var.run();
            }
        }
    }

    public final void onScroll(AbsListView absListView, int i6, int i7, int i8) {
    }
}
