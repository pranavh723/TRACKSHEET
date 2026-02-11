package O4;

import B2.C0044k0;
import B2.V;
import J2.j;
import M4.A;
import M4.C;
import M4.C0179b;
import M4.C0181d;
import M4.C0188k;
import M4.C0189l;
import M4.C0195s;
import M4.C0200x;
import M4.D;
import M4.L;
import M4.k0;
import M4.p0;
import P4.f;
import P4.g;
import P4.m;
import com.google.android.gms.internal.ads.C0986cd;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import o2.C2502a;
import w4.C2801C;

/* renamed from: O4.r0  reason: case insensitive filesystem */
public final class C0304r0 implements C {

    /* renamed from: a  reason: collision with root package name */
    public final D f4219a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4220b;

    /* renamed from: c  reason: collision with root package name */
    public final d2 f4221c;

    /* renamed from: d  reason: collision with root package name */
    public final f2 f4222d;

    /* renamed from: e  reason: collision with root package name */
    public final C0286l f4223e;

    /* renamed from: f  reason: collision with root package name */
    public final ScheduledExecutorService f4224f;

    /* renamed from: g  reason: collision with root package name */
    public final A f4225g;

    /* renamed from: h  reason: collision with root package name */
    public final C0986cd f4226h;

    /* renamed from: i  reason: collision with root package name */
    public final C0181d f4227i;
    public final ArrayList j;

    /* renamed from: k  reason: collision with root package name */
    public final p0 f4228k;

    /* renamed from: l  reason: collision with root package name */
    public final C0296o0 f4229l;

    /* renamed from: m  reason: collision with root package name */
    public volatile List f4230m;

    /* renamed from: n  reason: collision with root package name */
    public U f4231n;

    /* renamed from: o  reason: collision with root package name */
    public final j f4232o;

    /* renamed from: p  reason: collision with root package name */
    public A.j f4233p;

    /* renamed from: q  reason: collision with root package name */
    public A.j f4234q;

    /* renamed from: r  reason: collision with root package name */
    public Y0 f4235r;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f4236s = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    public final C0278i0 f4237t = new C0278i0(this, 0);

    /* renamed from: u  reason: collision with root package name */
    public C0293n0 f4238u;

    /* renamed from: v  reason: collision with root package name */
    public volatile C0293n0 f4239v;

    /* renamed from: w  reason: collision with root package name */
    public volatile C0189l f4240w = C0189l.a(C0188k.f3167u);

    /* renamed from: x  reason: collision with root package name */
    public k0 f4241x;

    /* JADX WARNING: type inference failed for: r2v9, types: [java.lang.Object, O4.o0] */
    public C0304r0(List list, String str, d2 d2Var, C0286l lVar, ScheduledExecutorService scheduledExecutorService, d2 d2Var2, p0 p0Var, f2 f2Var, A a6, C0986cd cdVar, C0295o oVar, D d6, C0181d dVar, ArrayList arrayList) {
        D d7 = d6;
        C0181d dVar2 = dVar;
        C2801C.i("addressGroups", list);
        C2801C.f("addressGroups is empty", !list.isEmpty());
        for (Object i6 : list) {
            C2801C.i("addressGroups contains null entry", i6);
        }
        List unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f4230m = unmodifiableList;
        ? obj = new Object();
        obj.f4199a = unmodifiableList;
        this.f4229l = obj;
        this.f4220b = str;
        this.f4221c = d2Var;
        this.f4223e = lVar;
        this.f4224f = scheduledExecutorService;
        d2Var2.getClass();
        this.f4232o = new j();
        this.f4228k = p0Var;
        this.f4222d = f2Var;
        this.f4225g = a6;
        this.f4226h = cdVar;
        C2801C.i("channelTracer", oVar);
        C2801C.i("logId", d7);
        this.f4219a = d7;
        C2801C.i("channelLogger", dVar2);
        this.f4227i = dVar2;
        this.j = arrayList;
    }

    public static void g(C0304r0 r0Var, C0188k kVar) {
        r0Var.f4228k.d();
        r0Var.i(C0189l.a(kVar));
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [java.lang.Object, O4.x] */
    /* JADX WARNING: type inference failed for: r2v7, types: [O4.q0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v11, types: [O4.X0, java.lang.Object, com.google.android.gms.internal.measurement.L1] */
    public static void h(C0304r0 r0Var) {
        boolean z3;
        SocketAddress socketAddress;
        C0200x xVar;
        C0304r0 r0Var2 = r0Var;
        p0 p0Var = r0Var2.f4228k;
        p0Var.d();
        if (r0Var2.f4233p == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2801C.n("Should have no reconnectTask scheduled", z3);
        C0296o0 o0Var = r0Var2.f4229l;
        if (o0Var.f4200b == 0 && o0Var.f4201c == 0) {
            j jVar = r0Var2.f4232o;
            jVar.f2510b = false;
            jVar.b();
        }
        SocketAddress socketAddress2 = (SocketAddress) ((C0195s) o0Var.f4199a.get(o0Var.f4200b)).f3226a.get(o0Var.f4201c);
        if (socketAddress2 instanceof C0200x) {
            xVar = (C0200x) socketAddress2;
            socketAddress = xVar.f3231s;
        } else {
            socketAddress = socketAddress2;
            xVar = null;
        }
        C0179b bVar = ((C0195s) o0Var.f4199a.get(o0Var.f4200b)).f3227b;
        String str = (String) bVar.f3105a.get(C0195s.f3225d);
        ? obj = new Object();
        obj.f4290a = "unknown-authority";
        obj.f4291b = C0179b.f3104b;
        if (str == null) {
            str = r0Var2.f4220b;
        }
        C2801C.i("authority", str);
        obj.f4290a = str;
        obj.f4291b = bVar;
        obj.f4292c = xVar;
        ? obj2 = new Object();
        obj2.f4215d = r0Var2.f4219a;
        C0286l lVar = r0Var2.f4223e;
        g gVar = lVar.f4172r;
        if (!gVar.E) {
            C0265e eVar = gVar.f4816A;
            long j5 = eVar.f4101b.get();
            p0 p0Var2 = p0Var;
            C0302q0 q0Var = obj2;
            long j6 = j5;
            m mVar = new m(gVar, (InetSocketAddress) socketAddress, obj.f4290a, obj.f4291b, obj.f4292c, new f(0, (Object) new V((Object) eVar, j5, 4)));
            if (gVar.f4828z) {
                mVar.f4873G = true;
                mVar.f4874H = j6;
                mVar.I = gVar.f4817B;
            }
            C0293n0 n0Var = new C0293n0(new C0283k(lVar, mVar, obj.f4290a), r0Var2.f4226h);
            C0302q0 q0Var2 = q0Var;
            q0Var2.f4215d = n0Var.c();
            C c2 = (C) r0Var2.f4225g.f3052c.put(Long.valueOf(n0Var.c().f3057c), n0Var);
            r0Var2.f4238u = n0Var;
            r0Var2.f4236s.add(n0Var);
            ? obj3 = new Object();
            obj3.f18174t = r0Var2;
            obj3.f18172r = false;
            obj3.f18173s = n0Var;
            Runnable a6 = n0Var.a(obj3);
            if (a6 != null) {
                p0Var2.b(a6);
            }
            r0Var2.f4227i.n(2, "Started transport {0}", q0Var2.f4215d);
            return;
        }
        throw new IllegalStateException("The transport factory is closed.");
    }

    public static String j(k0 k0Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(k0Var.f3182a);
        String str = k0Var.f3183b;
        if (str != null) {
            sb.append("(");
            sb.append(str);
            sb.append(")");
        }
        Throwable th = k0Var.f3184c;
        if (th != null) {
            sb.append("[");
            sb.append(th);
            sb.append("]");
        }
        return sb.toString();
    }

    public final D c() {
        return this.f4219a;
    }

    public final void i(C0189l lVar) {
        boolean z3;
        this.f4228k.d();
        if (this.f4240w.f3185a != lVar.f3185a) {
            if (this.f4240w.f3185a != C0188k.f3168v) {
                z3 = true;
            } else {
                z3 = false;
            }
            C2801C.n("Cannot transition out of SHUTDOWN to " + lVar, z3);
            this.f4240w = lVar;
            ((L) this.f4222d.f4126s).a(lVar);
        }
    }

    public final String toString() {
        C0044k0 s6 = C2502a.s(this);
        s6.a("logId", this.f4219a.f3057c);
        s6.c("addressGroups", this.f4230m);
        return s6.toString();
    }
}
