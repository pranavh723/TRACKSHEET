package i2;

import f2.C2267b;
import g2.C2306g;
import g2.C2307h;

/* renamed from: i2.k  reason: case insensitive filesystem */
public final class C2347k implements C2340d, C2338b, C2339c {

    /* renamed from: s  reason: collision with root package name */
    public static C2347k f19892s;

    /* renamed from: t  reason: collision with root package name */
    public static final C2348l f19893t = new C2348l(0, 0, 0, false, false);

    /* renamed from: r  reason: collision with root package name */
    public Object f19894r;

    public /* synthetic */ C2347k(Object obj) {
        this.f19894r = obj;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [i2.k, java.lang.Object] */
    public static synchronized C2347k b() {
        C2347k kVar;
        synchronized (C2347k.class) {
            try {
                if (f19892s == null) {
                    f19892s = new Object();
                }
                kVar = f19892s;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return kVar;
    }

    public void N(C2267b bVar) {
        ((C2307h) this.f19894r).N(bVar);
    }

    public void O(int i6) {
        ((C2306g) this.f19894r).O(i6);
    }

    public void R() {
        ((C2306g) this.f19894r).R();
    }

    public void a(C2267b bVar) {
        boolean z3;
        if (bVar.f19403s == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2341e eVar = (C2341e) this.f19894r;
        if (z3) {
            eVar.j((C2345i) null, eVar.s());
            return;
        }
        C2339c cVar = eVar.f19845G;
        if (cVar != null) {
            cVar.N(bVar);
        }
    }
}
