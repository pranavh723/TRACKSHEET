package f3;

import java.util.concurrent.Executor;
import l3.C2389a;
import l3.C2390b;
import l3.C2391c;
import l3.C2392d;
import n.C2477s;
import n5.h;
import o3.d;
import o3.p;
import o3.r;
import x5.C2931v;

/* renamed from: f3.i  reason: case insensitive filesystem */
public final class C2276i implements d {

    /* renamed from: s  reason: collision with root package name */
    public static final C2276i f19472s = new C2276i(0);

    /* renamed from: t  reason: collision with root package name */
    public static final C2276i f19473t = new C2276i(1);

    /* renamed from: u  reason: collision with root package name */
    public static final C2276i f19474u = new C2276i(2);

    /* renamed from: v  reason: collision with root package name */
    public static final C2276i f19475v = new C2276i(3);

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f19476r;

    public /* synthetic */ C2276i(int i6) {
        this.f19476r = i6;
    }

    public static final void a(long j, int i6) {
        if (i6 < 0 || i6 >= 1000000000) {
            throw new IllegalArgumentException(C2477s.c(i6, "Timestamp nanoseconds out of range: ").toString());
        } else if (-62135596800L > j || j >= 253402300800L) {
            throw new IllegalArgumentException(A.d.i("Timestamp seconds out of range: ", j).toString());
        }
    }

    public Object g(r rVar) {
        switch (this.f19476r) {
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
