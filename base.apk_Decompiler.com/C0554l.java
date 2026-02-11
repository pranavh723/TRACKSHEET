package androidx.fragment.app;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import n5.h;

/* renamed from: androidx.fragment.app.l  reason: case insensitive filesystem */
public final /* synthetic */ class C0554l implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f7966r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f7967s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f7968t;

    public /* synthetic */ C0554l(z0 z0Var, View view, Rect rect) {
        this.f7967s = view;
        this.f7968t = rect;
    }

    public final void run() {
        switch (this.f7966r) {
            case 0:
                E0 e02 = (E0) this.f7967s;
                h.e("$operation", e02);
                C0555m mVar = (C0555m) this.f7968t;
                h.e("this$0", mVar);
                if (h0.J(2)) {
                    Log.v("FragmentManager", "Transition for operation " + e02 + " has completed");
                }
                e02.c(mVar);
                return;
            default:
                z0.g((View) this.f7967s, (Rect) this.f7968t);
                return;
        }
    }

    public /* synthetic */ C0554l(E0 e02, C0555m mVar) {
        this.f7967s = e02;
        this.f7968t = mVar;
    }
}
