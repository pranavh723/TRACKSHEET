package O4;

import B2.H0;
import M4.C0184g;
import M4.C0185h;
import M4.C0186i;
import M4.C0194q;
import M4.Z;
import M4.k0;
import M4.m0;
import M4.r;
import P4.j;
import w4.C2801C;

/* renamed from: O4.a  reason: case insensitive filesystem */
public abstract class C0253a {

    /* renamed from: a  reason: collision with root package name */
    public C0255a1 f4008a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4009b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final f2 f4010c;

    /* renamed from: d  reason: collision with root package name */
    public final C0255a1 f4011d;

    /* renamed from: e  reason: collision with root package name */
    public int f4012e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4013f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f4014g;

    /* renamed from: h  reason: collision with root package name */
    public final b2 f4015h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f4016i;
    public C0315v j;

    /* renamed from: k  reason: collision with root package name */
    public r f4017k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f4018l;

    /* renamed from: m  reason: collision with root package name */
    public H0 f4019m;

    /* renamed from: n  reason: collision with root package name */
    public volatile boolean f4020n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f4021o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f4022p;

    public C0253a(int i6, b2 b2Var, f2 f2Var) {
        C2801C.i("transportTracer", f2Var);
        this.f4010c = f2Var;
        C0255a1 a1Var = new C0255a1(this, i6, b2Var, f2Var);
        this.f4011d = a1Var;
        this.f4008a = a1Var;
        this.f4017k = r.f3219d;
        this.f4018l = false;
        this.f4015h = b2Var;
    }

    public abstract void a(int i6);

    public final void b(k0 k0Var, C0312u uVar, Z z3) {
        if (!this.f4016i) {
            this.f4016i = true;
            b2 b2Var = this.f4015h;
            if (b2Var.f4059b.compareAndSet(false, true)) {
                for (C0184g m6 : b2Var.f4058a) {
                    m6.m(k0Var);
                }
            }
            if (this.f4010c != null) {
                k0Var.e();
            }
            this.j.f(k0Var, uVar, z3);
        }
    }

    public abstract void c(boolean z3);

    public final void d(Z z3) {
        C0186i iVar;
        C2801C.n("Received headers on closed stream", !this.f4021o);
        for (C0184g b6 : this.f4015h.f4058a) {
            b6.b();
        }
        String str = (String) z3.c(C0260c0.f4065f);
        C0185h hVar = C0185h.f3139s;
        String str2 = (String) z3.c(C0260c0.f4063d);
        if (str2 != null) {
            C0194q qVar = (C0194q) this.f4017k.f3220a.get(str2);
            if (qVar != null) {
                iVar = qVar.f3214a;
            } else {
                iVar = null;
            }
            if (iVar == null) {
                ((j) this).m(new m0(k0.f3178m.g("Can't find decompressor for ".concat(str2))));
                return;
            } else if (iVar != hVar) {
                C0255a1 a1Var = this.f4008a;
                a1Var.getClass();
                C2801C.n("Already set full stream decompressor", true);
                a1Var.f4034v = iVar;
            }
        }
        this.j.G(z3);
    }

    public final boolean e() {
        boolean z3;
        synchronized (this.f4009b) {
            try {
                if (!this.f4013f || this.f4012e >= 32768 || this.f4014g) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x005e, code lost:
        r0 = th;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(M4.k0 r8, O4.C0312u r9, boolean r10, M4.Z r11) {
        /*
            r7 = this;
            java.lang.String r0 = "status"
            w4.C2801C.i(r0, r8)
            boolean r0 = r7.f4021o
            if (r0 == 0) goto L_0x000c
            if (r10 != 0) goto L_0x000c
            return
        L_0x000c:
            r0 = 1
            r7.f4021o = r0
            boolean r1 = r8.e()
            r7.f4022p = r1
            java.lang.Object r1 = r7.f4009b
            monitor-enter(r1)
            r7.f4014g = r0     // Catch:{ all -> 0x0059 }
            monitor-exit(r1)     // Catch:{ all -> 0x0059 }
            boolean r0 = r7.f4018l
            if (r0 == 0) goto L_0x0026
            r10 = 0
            r7.f4019m = r10
            r7.b(r8, r9, r11)
            return
        L_0x0026:
            B2.H0 r0 = new B2.H0
            r5 = 11
            r6 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8 = r1
            r8.f4019m = r0
            if (r10 == 0) goto L_0x003d
            O4.a1 r9 = r8.f4008a
            r9.close()
            return
        L_0x003d:
            O4.a1 r9 = r8.f4008a
            boolean r10 = r9.b()
            if (r10 == 0) goto L_0x0046
            goto L_0x0058
        L_0x0046:
            r10 = 1
            O4.z r11 = r9.f4025C
            int r11 = r11.f4313t
            if (r11 != 0) goto L_0x004f
            r11 = r10
            goto L_0x0050
        L_0x004f:
            r11 = 0
        L_0x0050:
            if (r11 == 0) goto L_0x0056
            r9.close()
            goto L_0x0058
        L_0x0056:
            r9.f4029H = r10
        L_0x0058:
            return
        L_0x0059:
            r0 = move-exception
            r8 = r7
        L_0x005b:
            r9 = r0
            monitor-exit(r1)     // Catch:{ all -> 0x005e }
            throw r9
        L_0x005e:
            r0 = move-exception
            goto L_0x005b
        */
        throw new UnsupportedOperationException("Method not decompiled: O4.C0253a.f(M4.k0, O4.u, boolean, M4.Z):void");
    }

    public final void g(k0 k0Var, boolean z3, Z z6) {
        f(k0Var, C0312u.f4270r, z3, z6);
    }
}
