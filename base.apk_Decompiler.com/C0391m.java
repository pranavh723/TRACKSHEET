package S3;

import A.j;
import C3.c;
import P3.a;
import P5.m;
import Q3.C0364b;
import Q3.J;
import T3.h;
import T3.k;
import T3.n;
import W3.w;
import android.util.SparseArray;
import com.google.android.gms.internal.ads.C0986cd;
import com.google.android.gms.internal.measurement.G1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import v.C2717e;
import x3.u0;

/* renamed from: S3.m  reason: case insensitive filesystem */
public final class C0391m implements a {

    /* renamed from: n  reason: collision with root package name */
    public static final long f5599n = TimeUnit.MINUTES.toSeconds(5);

    /* renamed from: a  reason: collision with root package name */
    public final G1 f5600a;

    /* renamed from: b  reason: collision with root package name */
    public C0384f f5601b;

    /* renamed from: c  reason: collision with root package name */
    public y f5602c;

    /* renamed from: d  reason: collision with root package name */
    public C0380b f5603d;

    /* renamed from: e  reason: collision with root package name */
    public final E f5604e;

    /* renamed from: f  reason: collision with root package name */
    public C0986cd f5605f;

    /* renamed from: g  reason: collision with root package name */
    public final B f5606g;

    /* renamed from: h  reason: collision with root package name */
    public final j f5607h;

    /* renamed from: i  reason: collision with root package name */
    public final W f5608i;
    public final C0379a j;

    /* renamed from: k  reason: collision with root package name */
    public final SparseArray f5609k = new SparseArray();

    /* renamed from: l  reason: collision with root package name */
    public final HashMap f5610l = new HashMap();

    /* renamed from: m  reason: collision with root package name */
    public final c f5611m;

    public C0391m(G1 g12, B b6, O3.c cVar) {
        u0.l("LocalStore was passed an unstarted persistence implementation", g12.p(), new Object[0]);
        this.f5600a = g12;
        this.f5606g = b6;
        W o6 = g12.o();
        this.f5608i = o6;
        this.j = g12.g();
        c cVar2 = new c(0, o6.j());
        cVar2.f1671s += 2;
        this.f5611m = cVar2;
        this.f5604e = g12.n();
        j jVar = new j(24);
        this.f5607h = jVar;
        g12.m().l(jVar);
        c(cVar);
    }

    public static boolean e(X x6, X x7, w wVar) {
        if (x6.f5568g.isEmpty()) {
            return true;
        }
        long j5 = x7.f5566e.f5920r.f19486r - x6.f5566e.f5920r.f19486r;
        long j6 = f5599n;
        if (j5 >= j6) {
            return true;
        }
        if (x7.f5567f.f5920r.f19486r - x6.f5567f.f5920r.f19486r >= j6) {
            return true;
        }
        if (wVar == null) {
            return false;
        }
        if (wVar.f6526e.f1992r.size() + wVar.f6525d.f1992r.size() + wVar.f6524c.f1992r.size() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [S3.q, java.lang.Object] */
    public final X a(J j5) {
        int i6;
        X i7 = this.f5608i.i(j5);
        if (i7 != null) {
            i6 = i7.f5563b;
        } else {
            ? obj = new Object();
            this.f5600a.w("Allocate target", new C0364b(this, obj, j5, 4));
            i6 = obj.f5619a;
            i7 = (X) obj.f5620b;
        }
        SparseArray sparseArray = this.f5609k;
        if (sparseArray.get(i6) == null) {
            sparseArray.put(i6, i7);
            this.f5610l.put(j5, Integer.valueOf(i6));
        }
        return i7;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00c5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final A.j b(Q3.D r14, boolean r15) {
        /*
            r13 = this;
            Q3.J r0 = r14.i()
            java.util.HashMap r1 = r13.f5610l
            java.lang.Object r1 = r1.get(r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            S3.W r2 = r13.f5608i
            if (r1 == 0) goto L_0x001d
            android.util.SparseArray r0 = r13.f5609k
            int r1 = r1.intValue()
            java.lang.Object r0 = r0.get(r1)
            S3.X r0 = (S3.X) r0
            goto L_0x0021
        L_0x001d:
            S3.X r0 = r2.i(r0)
        L_0x0021:
            T3.n r1 = T3.n.f5919s
            F3.d r3 = T3.h.f5904t
            if (r0 == 0) goto L_0x0030
            int r3 = r0.f5563b
            F3.d r3 = r2.b(r3)
            T3.n r0 = r0.f5567f
            goto L_0x0031
        L_0x0030:
            r0 = r1
        L_0x0031:
            if (r15 == 0) goto L_0x0034
            goto L_0x0035
        L_0x0034:
            r0 = r1
        L_0x0035:
            S3.B r15 = r13.f5606g
            boolean r2 = r15.f5491a
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r4]
            java.lang.String r6 = "initialize() not called"
            x3.u0.l(r6, r2, r5)
            F3.c r2 = r15.d(r14)
            if (r2 == 0) goto L_0x0049
            goto L_0x0146
        L_0x0049:
            boolean r2 = r14.h()
            r5 = 1
            java.lang.String r6 = "QueryEngine"
            r7 = 0
            if (r2 == 0) goto L_0x0055
        L_0x0053:
            r2 = r7
            goto L_0x00c1
        L_0x0055:
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x005c
            goto L_0x0053
        L_0x005c:
            java.lang.Object r1 = r15.f5493c
            com.google.android.gms.internal.ads.cd r1 = (com.google.android.gms.internal.ads.C0986cd) r1
            F3.c r1 = r1.e(r3)
            F3.d r1 = S3.B.b(r14, r1)
            F3.c r2 = r3.f1992r
            int r2 = r2.size()
            boolean r2 = S3.B.c(r14, r2, r1, r0)
            if (r2 == 0) goto L_0x0075
            goto L_0x0053
        L_0x0075:
            boolean r2 = P5.m.y()
            if (r2 == 0) goto L_0x008c
            java.lang.String r2 = r0.toString()
            java.lang.String r7 = r14.toString()
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r7}
            java.lang.String r7 = "Re-using previous result from %s to execute query: %s"
            P5.m.t(r5, r6, r7, r2)
        L_0x008c:
            T3.b r2 = T3.b.f5890u
            f3.n r0 = r0.f5920r
            int r2 = r0.f19487s
            int r2 = r2 + r5
            T3.n r7 = new T3.n
            double r8 = (double) r2
            r10 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            long r9 = r0.f19486r
            if (r8 != 0) goto L_0x00aa
            f3.n r0 = new f3.n
            r11 = 1
            long r9 = r9 + r11
            r0.<init>(r9, r4)
            goto L_0x00af
        L_0x00aa:
            f3.n r0 = new f3.n
            r0.<init>(r9, r2)
        L_0x00af:
            r7.<init>(r0)
            T3.h r0 = T3.h.b()
            T3.b r2 = new T3.b
            r8 = -1
            r2.<init>(r7, r0, r8)
            F3.c r0 = r15.a(r1, r14, r2)
            r2 = r0
        L_0x00c1:
            if (r2 == 0) goto L_0x00c5
            goto L_0x0146
        L_0x00c5:
            C3.c r0 = new C3.c
            r1 = 3
            r0.<init>((int) r1)
            r0.f1671s = r4
            boolean r1 = P5.m.y()
            if (r1 == 0) goto L_0x00e0
            java.lang.String r1 = r14.toString()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "Using full collection scan to execute query: %s"
            P5.m.t(r5, r6, r2, r1)
        L_0x00e0:
            java.lang.Object r1 = r15.f5493c
            com.google.android.gms.internal.ads.cd r1 = (com.google.android.gms.internal.ads.C0986cd) r1
            T3.b r2 = T3.b.f5890u
            F3.c r2 = r1.g(r14, r2, r0)
            if (r2 == 0) goto L_0x0146
            boolean r1 = r15.f5492b
            if (r1 == 0) goto L_0x0146
            int r1 = r2.size()
            int r4 = r0.f1671s
            r7 = 100
            if (r4 >= r7) goto L_0x010c
            java.lang.String r14 = r14.toString()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r14 = new java.lang.Object[]{r14, r15}
            java.lang.String r15 = "SDK will not create cache indexes for query: %s, since it only creates cache indexes for collection contains more than or equal to %s documents."
            P5.m.t(r5, r6, r15, r14)
            goto L_0x0146
        L_0x010c:
            java.lang.String r4 = r14.toString()
            int r7 = r0.f1671s
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r7, r8}
            java.lang.String r7 = "Query: %s, scans %s local documents and returns %s documents as results."
            P5.m.t(r5, r6, r7, r4)
            int r0 = r0.f1671s
            double r7 = (double) r0
            r9 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r0 = (double) r1
            double r9 = r9 * r0
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 <= 0) goto L_0x0146
            java.lang.Object r15 = r15.f5494d
            S3.f r15 = (S3.C0384f) r15
            Q3.J r0 = r14.i()
            r15.h(r0)
            java.lang.String r14 = r14.toString()
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            java.lang.String r15 = "The SDK decides to create cache indexes for query: %s, as using cache indexes may help improve performance."
            P5.m.t(r5, r6, r15, r14)
        L_0x0146:
            A.j r14 = new A.j
            r15 = 23
            r14.<init>(r15, r2, r3)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: S3.C0391m.b(Q3.D, boolean):A.j");
    }

    public final void c(O3.c cVar) {
        G1 g12 = this.f5600a;
        C0384f j5 = g12.j(cVar);
        this.f5601b = j5;
        this.f5602c = g12.k(cVar, j5);
        C0380b h6 = g12.h(cVar);
        this.f5603d = h6;
        y yVar = this.f5602c;
        C0384f fVar = this.f5601b;
        E e4 = this.f5604e;
        this.f5605f = new C0986cd(e4, yVar, h6, fVar, 8);
        e4.w(fVar);
        C0986cd cdVar = this.f5605f;
        C0384f fVar2 = this.f5601b;
        B b6 = this.f5606g;
        b6.f5493c = cdVar;
        b6.f5494d = fVar2;
        b6.f5491a = true;
    }

    public final j d(Map map) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Set keySet = map.keySet();
        E e4 = this.f5604e;
        HashMap F6 = e4.F(keySet);
        for (Map.Entry entry : map.entrySet()) {
            h hVar = (h) entry.getKey();
            k kVar = (k) entry.getValue();
            k kVar2 = (k) F6.get(hVar);
            if (kVar.d() != kVar2.d()) {
                hashSet.add(hVar);
            }
            if (kVar.e() && kVar.f5912c.equals(n.f5919s)) {
                arrayList.add(kVar.f5910a);
                hashMap.put(hVar, kVar);
            } else if (C2717e.b(kVar2.f5911b, 1) || kVar.f5912c.compareTo(kVar2.f5912c) > 0 || (kVar.f5912c.compareTo(kVar2.f5912c) == 0 && (kVar2.c() || C2717e.b(kVar2.f5915f, 2)))) {
                u0.l("Cannot add a document when the remote version is zero", !n.f5919s.equals(kVar.f5913d), new Object[0]);
                e4.q(kVar, kVar.f5913d);
                hashMap.put(hVar, kVar);
            } else {
                m.t(1, "LocalStore", "Ignoring outdated watch update for %s.Current version: %s  Watch version: %s", hVar, kVar2.f5912c, kVar.f5912c);
            }
        }
        e4.c(arrayList);
        return new j(21, hashMap, hashSet);
    }
}
