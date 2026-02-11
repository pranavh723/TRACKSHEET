package g4;

import java.util.concurrent.Executor;
import l3.C2389a;
import l3.C2390b;
import l3.C2391c;
import l3.C2392d;
import n5.h;
import o3.d;
import o3.p;
import o3.r;
import x5.C2931v;

/* renamed from: g4.a  reason: case insensitive filesystem */
public final class C2313a implements d {

    /* renamed from: s  reason: collision with root package name */
    public static final C2313a f19631s = new C2313a(0);

    /* renamed from: t  reason: collision with root package name */
    public static final C2313a f19632t = new C2313a(1);

    /* renamed from: u  reason: collision with root package name */
    public static final C2313a f19633u = new C2313a(2);

    /* renamed from: v  reason: collision with root package name */
    public static final C2313a f19634v = new C2313a(3);

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f19635r;

    public /* synthetic */ C2313a(int i6) {
        this.f19635r = i6;
    }

    public final Object g(r rVar) {
        switch (this.f19635r) {
            case 0:
                Object f6 = rVar.f(new p(C2389a.class, Executor.class));
                h.d("c.get(Qualified.qualifie…a, Executor::class.java))", f6);
                return C2931v.j((Executor) f6);
            case 1:
                Object f7 = rVar.f(new p(C2391c.class, Executor.class));
                h.d("c.get(Qualified.qualifie…a, Executor::class.java))", f7);
                return C2931v.j((Executor) f7);
            case 2:
                Object f8 = rVar.f(new p(C2390b.class, Executor.class));
                h.d("c.get(Qualified.qualifie…a, Executor::class.java))", f8);
                return C2931v.j((Executor) f8);
            default:
                Object f9 = rVar.f(new p(C2392d.class, Executor.class));
                h.d("c.get(Qualified.qualifie…a, Executor::class.java))", f9);
                return C2931v.j((Executor) f9);
        }
    }
}
