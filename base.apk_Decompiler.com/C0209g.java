package N;

import androidx.lifecycle.C0606n;
import androidx.lifecycle.C0607o;
import androidx.lifecycle.C0610s;
import androidx.lifecycle.C0612u;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: N.g  reason: case insensitive filesystem */
public final /* synthetic */ class C0209g implements C0610s {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C0212j f3310r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0607o f3311s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0213k f3312t;

    public /* synthetic */ C0209g(C0212j jVar, C0607o oVar, C0213k kVar) {
        this.f3310r = jVar;
        this.f3311s = oVar;
        this.f3312t = kVar;
    }

    public final void onStateChanged(C0612u uVar, C0606n nVar) {
        C0606n nVar2;
        C0212j jVar = this.f3310r;
        jVar.getClass();
        C0606n.Companion.getClass();
        C0607o oVar = this.f3311s;
        int ordinal = oVar.ordinal();
        C0606n nVar3 = null;
        if (ordinal == 2) {
            nVar2 = C0606n.ON_CREATE;
        } else if (ordinal == 3) {
            nVar2 = C0606n.ON_START;
        } else if (ordinal != 4) {
            nVar2 = null;
        } else {
            nVar2 = C0606n.ON_RESUME;
        }
        C0213k kVar = this.f3312t;
        Runnable runnable = jVar.f3318a;
        CopyOnWriteArrayList copyOnWriteArrayList = jVar.f3319b;
        if (nVar == nVar2) {
            copyOnWriteArrayList.add(kVar);
            runnable.run();
            return;
        }
        C0606n nVar4 = C0606n.ON_DESTROY;
        if (nVar == nVar4) {
            jVar.b(kVar);
            return;
        }
        int ordinal2 = oVar.ordinal();
        if (ordinal2 == 2) {
            nVar3 = nVar4;
        } else if (ordinal2 == 3) {
            nVar3 = C0606n.ON_STOP;
        } else if (ordinal2 == 4) {
            nVar3 = C0606n.ON_PAUSE;
        }
        if (nVar == nVar3) {
            copyOnWriteArrayList.remove(kVar);
            runnable.run();
        }
    }
}
