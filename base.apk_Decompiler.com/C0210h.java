package N;

import J.b;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0606n;
import androidx.lifecycle.C0610s;
import androidx.lifecycle.C0612u;
import e.l;
import e.w;

/* renamed from: N.h  reason: case insensitive filesystem */
public final /* synthetic */ class C0210h implements C0610s {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f3313r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f3314s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f3315t;

    public /* synthetic */ C0210h(int i6, Object obj, Object obj2) {
        this.f3313r = i6;
        this.f3314s = obj;
        this.f3315t = obj2;
    }

    public final void onStateChanged(C0612u uVar, C0606n nVar) {
        switch (this.f3313r) {
            case 0:
                C0606n nVar2 = C0606n.ON_DESTROY;
                C0212j jVar = (C0212j) this.f3314s;
                if (nVar == nVar2) {
                    jVar.b((C0213k) this.f3315t);
                    return;
                } else {
                    jVar.getClass();
                    return;
                }
            default:
                if (nVar == C0606n.ON_CREATE) {
                    OnBackInvokedDispatcher a6 = b.a((l) this.f3315t);
                    w wVar = (w) this.f3314s;
                    wVar.f19278e = a6;
                    wVar.d(wVar.f19280g);
                    return;
                }
                return;
        }
    }
}
