package B2;

import A.j;
import A1.e;
import Q3.A;
import Q3.z;
import S3.D;
import S3.P;
import S3.X;
import T3.h;
import Z0.C0487i;
import android.content.SharedPreferences;
import android.os.Handler;
import com.google.android.gms.internal.measurement.E1;
import java.util.LinkedHashMap;
import java.util.Objects;
import x3.u0;

/* renamed from: B2.j0  reason: case insensitive filesystem */
public final class C0041j0 implements D {

    /* renamed from: r  reason: collision with root package name */
    public long f1170r;

    /* renamed from: s  reason: collision with root package name */
    public Object f1171s;

    /* renamed from: t  reason: collision with root package name */
    public Object f1172t;

    /* renamed from: u  reason: collision with root package name */
    public Object f1173u;

    /* renamed from: v  reason: collision with root package name */
    public Object f1174v;

    public /* synthetic */ C0041j0(Z1 z12) {
        Objects.requireNonNull(z12);
        this.f1174v = z12;
    }

    public long B() {
        boolean z3;
        if (this.f1170r != -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.l("Attempting to get a sequence number outside of a transaction", z3, new Object[0]);
        return this.f1170r;
    }

    public void C(X x6) {
        ((P) this.f1171s).f5540f.g(x6.b(B()));
    }

    public void D(h hVar) {
        c(hVar);
    }

    public void H(h hVar) {
        c(hVar);
    }

    public void a(C0487i iVar) {
        Runnable runnable;
        n5.h.e("token", iVar);
        synchronized (this.f1173u) {
            runnable = (Runnable) ((LinkedHashMap) this.f1174v).remove(iVar);
        }
        if (runnable != null) {
            ((Handler) ((A) this.f1171s).f5106s).removeCallbacks(runnable);
        }
    }

    public void b(C0487i iVar) {
        n5.h.e("token", iVar);
        e eVar = new e(21, this, iVar);
        synchronized (this.f1173u) {
            Runnable runnable = (Runnable) ((LinkedHashMap) this.f1174v).put(iVar, eVar);
        }
        ((Handler) ((A) this.f1171s).f5106s).postDelayed(eVar, this.f1170r);
    }

    public void c(h hVar) {
        ((P) this.f1171s).C("INSERT OR REPLACE INTO target_documents (target_id, path, sequence_number) VALUES (0, ?, ?)", E1.t(hVar.f5905r), Long.valueOf(B()));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x007e, code lost:
        if (r2 < ((long) java.lang.Math.max(0, ((java.lang.Integer) B2.H.j.a((java.lang.Object) null)).intValue()))) goto L_0x009a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0097, code lost:
        if (r2 >= ((long) java.lang.Math.max(0, ((java.lang.Integer) B2.H.j.a((java.lang.Object) null)).intValue()))) goto L_0x00cc;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d(long r11, com.google.android.gms.internal.measurement.C2050g1 r13) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f1173u
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 != 0) goto L_0x000d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.f1173u = r0
        L_0x000d:
            java.lang.Object r0 = r10.f1172t
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 != 0) goto L_0x001a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.f1172t = r0
        L_0x001a:
            java.lang.Object r0 = r10.f1173u
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x0045
            java.lang.Object r0 = r10.f1173u
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0
            long r2 = r0.u()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r4
            r6 = 60
            long r2 = r2 / r6
            long r2 = r2 / r6
            long r8 = r13.u()
            long r8 = r8 / r4
            long r8 = r8 / r6
            long r8 = r8 / r6
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 != 0) goto L_0x00cc
        L_0x0045:
            long r2 = r10.f1170r
            int r0 = r13.k()
            long r4 = (long) r0
            long r2 = r2 + r4
            java.lang.Object r0 = r10.f1174v
            B2.Z1 r0 = (B2.Z1) r0
            B2.h r4 = r0.d0()
            B2.G r5 = B2.H.f708e1
            r6 = 0
            boolean r4 = r4.B(r6, r5)
            if (r4 == 0) goto L_0x0081
            java.lang.Object r4 = r10.f1173u
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x009a
            r0.d0()
            B2.G r4 = B2.H.j
            java.lang.Object r4 = r4.a(r6)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r4 = java.lang.Math.max(r1, r4)
            long r4 = (long) r4
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 >= 0) goto L_0x00cc
            goto L_0x009a
        L_0x0081:
            r0.d0()
            B2.G r4 = B2.H.j
            java.lang.Object r4 = r4.a(r6)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r4 = java.lang.Math.max(r1, r4)
            long r4 = (long) r4
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L_0x009a
            goto L_0x00cc
        L_0x009a:
            r10.f1170r = r2
            java.lang.Object r2 = r10.f1173u
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r13)
            java.lang.Object r13 = r10.f1172t
            java.util.ArrayList r13 = (java.util.ArrayList) r13
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            r13.add(r11)
            java.lang.Object r11 = r10.f1173u
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            int r11 = r11.size()
            r0.d0()
            B2.G r12 = B2.H.f723k
            java.lang.Object r12 = r12.a(r6)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r13 = 1
            int r12 = java.lang.Math.max(r13, r12)
            if (r11 < r12) goto L_0x00cd
        L_0x00cc:
            return r1
        L_0x00cd:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0041j0.d(long, com.google.android.gms.internal.measurement.g1):boolean");
    }

    public void e() {
        C0047l0 l0Var = (C0047l0) this.f1174v;
        l0Var.r();
        ((C0088z0) l0Var.f768s).f1392B.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor edit = l0Var.v().edit();
        edit.remove((String) this.f1172t);
        edit.remove((String) this.f1173u);
        edit.putLong((String) this.f1171s, currentTimeMillis);
        edit.apply();
    }

    public void h(h hVar) {
        c(hVar);
    }

    public void l(j jVar) {
        this.f1174v = jVar;
    }

    public void o() {
        boolean z3;
        if (this.f1170r != -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.l("Committing a transaction without having started one", z3, new Object[0]);
        this.f1170r = -1;
    }

    public void r(h hVar) {
        c(hVar);
    }

    public void u() {
        boolean z3;
        if (this.f1170r == -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.l("Starting a transaction without committing the previous one", z3, new Object[0]);
        z zVar = (z) this.f1172t;
        long j = zVar.f5280a + 1;
        zVar.f5280a = j;
        this.f1170r = j;
    }
}
