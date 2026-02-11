package androidx.lifecycle;

import C0.e;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import n5.h;

/* renamed from: androidx.lifecycle.g  reason: case insensitive filesystem */
public final class C0599g implements C0610s {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f8246r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final Object f8247s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f8248t;

    public C0599g(DefaultLifecycleObserver defaultLifecycleObserver, C0610s sVar) {
        h.e("defaultLifecycleObserver", defaultLifecycleObserver);
        this.f8247s = defaultLifecycleObserver;
        this.f8248t = sVar;
    }

    public final void onStateChanged(C0612u uVar, C0606n nVar) {
        switch (this.f8246r) {
            case 0:
                int i6 = C0598f.f8245a[nVar.ordinal()];
                DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) this.f8247s;
                switch (i6) {
                    case 1:
                        defaultLifecycleObserver.onCreate(uVar);
                        break;
                    case 2:
                        defaultLifecycleObserver.onStart(uVar);
                        break;
                    case 3:
                        defaultLifecycleObserver.onResume(uVar);
                        break;
                    case 4:
                        defaultLifecycleObserver.onPause(uVar);
                        break;
                    case 5:
                        defaultLifecycleObserver.onStop(uVar);
                        break;
                    case 6:
                        defaultLifecycleObserver.onDestroy(uVar);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                C0610s sVar = (C0610s) this.f8248t;
                if (sVar != null) {
                    sVar.onStateChanged(uVar, nVar);
                    return;
                }
                return;
            case 1:
                if (nVar == C0606n.ON_START) {
                    ((C0608p) this.f8247s).b(this);
                    ((e) this.f8248t).d();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((C0594b) this.f8248t).f8234a;
                C0611t tVar = (C0611t) this.f8247s;
                C0594b.a((List) hashMap.get(nVar), uVar, nVar, tVar);
                C0594b.a((List) hashMap.get(C0606n.ON_ANY), uVar, nVar, tVar);
                return;
        }
    }

    public C0599g(C0611t tVar) {
        this.f8247s = tVar;
        C0596d dVar = C0596d.f8239c;
        Class<?> cls = tVar.getClass();
        C0594b bVar = (C0594b) dVar.f8240a.get(cls);
        this.f8248t = bVar == null ? dVar.a(cls, (Method[]) null) : bVar;
    }

    public C0599g(e eVar, C0608p pVar) {
        this.f8247s = pVar;
        this.f8248t = eVar;
    }
}
