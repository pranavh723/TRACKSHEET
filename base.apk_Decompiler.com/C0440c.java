package W3;

import A1.l;
import B2.V;
import G2.i;
import G2.r;
import H2.a;
import M4.C0182e;
import M4.b0;
import M4.j0;
import M4.k0;
import P4.f;
import X3.m;
import com.google.protobuf.C2179a;
import com.google.protobuf.D;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import s2.e;
import x3.u0;

/* renamed from: W3.c  reason: case insensitive filesystem */
public abstract class C0440c {

    /* renamed from: m  reason: collision with root package name */
    public static final long f6433m;

    /* renamed from: n  reason: collision with root package name */
    public static final long f6434n;

    /* renamed from: o  reason: collision with root package name */
    public static final long f6435o;

    /* renamed from: p  reason: collision with root package name */
    public static final long f6436p;

    /* renamed from: q  reason: collision with root package name */
    public static final long f6437q;

    /* renamed from: a  reason: collision with root package name */
    public e f6438a;

    /* renamed from: b  reason: collision with root package name */
    public e f6439b;

    /* renamed from: c  reason: collision with root package name */
    public final o f6440c;

    /* renamed from: d  reason: collision with root package name */
    public final b0 f6441d;

    /* renamed from: e  reason: collision with root package name */
    public final f f6442e;

    /* renamed from: f  reason: collision with root package name */
    public final X3.f f6443f;

    /* renamed from: g  reason: collision with root package name */
    public final X3.e f6444g;

    /* renamed from: h  reason: collision with root package name */
    public u f6445h = u.f6515r;

    /* renamed from: i  reason: collision with root package name */
    public long f6446i = 0;
    public m j;

    /* renamed from: k  reason: collision with root package name */
    public final m f6447k;

    /* renamed from: l  reason: collision with root package name */
    public final v f6448l;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f6433m = timeUnit.toMillis(1);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        f6434n = timeUnit2.toMillis(1);
        f6435o = timeUnit2.toMillis(1);
        f6436p = timeUnit.toMillis(10);
        f6437q = timeUnit.toMillis(10);
    }

    public C0440c(o oVar, b0 b0Var, X3.f fVar, X3.e eVar, X3.e eVar2, v vVar) {
        this.f6440c = oVar;
        this.f6441d = b0Var;
        this.f6443f = fVar;
        this.f6444g = eVar2;
        this.f6448l = vVar;
        this.f6442e = new f(3, (Object) this);
        X3.f fVar2 = fVar;
        X3.e eVar3 = eVar;
        this.f6447k = new m(fVar2, eVar3, f6433m, f6434n);
    }

    public final void a(u uVar, k0 k0Var) {
        boolean z3;
        u0.l("Only started streams should be closed.", d(), new Object[0]);
        u uVar2 = u.f6519v;
        if (uVar == uVar2 || k0Var.e()) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.l("Can't provide an error when not in an error state.", z3, new Object[0]);
        this.f6443f.d();
        HashSet hashSet = i.f6460d;
        j0 j0Var = k0Var.f3182a;
        Throwable th = k0Var.f3184c;
        if (th instanceof SSLHandshakeException) {
            th.getMessage().contains("no ciphers available");
        }
        e eVar = this.f6439b;
        if (eVar != null) {
            eVar.N();
            this.f6439b = null;
        }
        e eVar2 = this.f6438a;
        if (eVar2 != null) {
            eVar2.N();
            this.f6438a = null;
        }
        m mVar = this.f6447k;
        e eVar3 = mVar.f6742h;
        if (eVar3 != null) {
            eVar3.N();
            mVar.f6742h = null;
        }
        this.f6446i++;
        j0 j0Var2 = j0.OK;
        j0 j0Var3 = k0Var.f3182a;
        if (j0Var3 == j0Var2) {
            mVar.f6740f = 0;
        } else if (j0Var3 == j0.RESOURCE_EXHAUSTED) {
            P5.m.t(1, getClass().getSimpleName(), "(%x) Using maximum backoff delay to prevent overloading the backend.", Integer.valueOf(System.identityHashCode(this)));
            mVar.f6740f = mVar.f6739e;
        } else if (j0Var3 == j0.UNAUTHENTICATED && this.f6445h != u.f6518u) {
            o oVar = this.f6440c;
            synchronized (oVar.f6487b) {
            }
            synchronized (oVar.f6488c) {
            }
        } else if (j0Var3 == j0.UNAVAILABLE) {
            Throwable th2 = k0Var.f3184c;
            if ((th2 instanceof UnknownHostException) || (th2 instanceof ConnectException)) {
                mVar.f6739e = f6437q;
            }
        }
        if (uVar != uVar2) {
            P5.m.t(1, getClass().getSimpleName(), "(%x) Performing stream teardown", Integer.valueOf(System.identityHashCode(this)));
            h();
        }
        if (this.j != null) {
            if (k0Var.e()) {
                P5.m.t(1, getClass().getSimpleName(), "(%x) Closing stream client-side", Integer.valueOf(System.identityHashCode(this)));
                this.j.b();
            }
            this.j = null;
        }
        this.f6445h = uVar;
        this.f6448l.b(k0Var);
    }

    public final void b() {
        u0.l("Can only inhibit backoff after in a stopped state", !d(), new Object[0]);
        this.f6443f.d();
        this.f6445h = u.f6515r;
        this.f6447k.f6740f = 0;
    }

    public final boolean c() {
        this.f6443f.d();
        u uVar = this.f6445h;
        if (uVar == u.f6517t || uVar == u.f6518u) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        this.f6443f.d();
        u uVar = this.f6445h;
        if (uVar == u.f6516s || uVar == u.f6520w || c()) {
            return true;
        }
        return false;
    }

    public abstract void e(C2179a aVar);

    public abstract void f(C2179a aVar);

    public void g() {
        boolean z3;
        boolean z6;
        this.f6443f.d();
        boolean z7 = true;
        if (this.j == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.l("Last call still set", z3, new Object[0]);
        if (this.f6439b == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        u0.l("Idle timer still set", z6, new Object[0]);
        u uVar = this.f6445h;
        u uVar2 = u.f6519v;
        if (uVar == uVar2) {
            if (uVar != uVar2) {
                z7 = false;
            }
            u0.l("Should only perform backoff in an error state", z7, new Object[0]);
            this.f6445h = u.f6520w;
            this.f6447k.a(new C0438a(this, 0));
            return;
        }
        if (uVar != u.f6515r) {
            z7 = false;
        }
        u0.l("Already started", z7, new Object[0]);
        a aVar = new a(this, new V((Object) this, this.f6446i, 5));
        C0182e[] eVarArr = {null};
        o oVar = this.f6440c;
        A3.e eVar = oVar.f6489d;
        i g6 = ((r) eVar.f289r).g(((X3.f) eVar.f290s).f6715a, new l(13, eVar, this.f6441d));
        g6.c(oVar.f6486a.f6715a, new B1.f(oVar, eVarArr, aVar, 7));
        this.j = new m(oVar, eVarArr, g6);
        this.f6445h = u.f6516s;
    }

    public final void i(D d6) {
        this.f6443f.d();
        P5.m.t(1, getClass().getSimpleName(), "(%x) Stream sending: %s", Integer.valueOf(System.identityHashCode(this)), d6);
        e eVar = this.f6439b;
        if (eVar != null) {
            eVar.N();
            this.f6439b = null;
        }
        this.j.d(d6);
    }

    public void h() {
    }
}
