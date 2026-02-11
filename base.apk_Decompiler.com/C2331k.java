package h2;

import E2.a;
import G2.j;
import L1.k;
import M4.b0;
import O4.C0262d;
import P5.d;
import V4.i;
import W1.l;
import X2.C0444b;
import Y0.V;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.C1440mt;
import f2.C2267b;
import f2.e;
import g2.C2302c;
import g2.C2305f;
import g2.C2306g;
import g2.C2307h;
import i2.C2341e;
import i2.C2347k;
import i2.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import k2.C2380c;
import s.f;

/* renamed from: h2.k  reason: case insensitive filesystem */
public final class C2331k implements C2306g, C2307h {

    /* renamed from: A  reason: collision with root package name */
    public final ArrayList f19715A = new ArrayList();

    /* renamed from: B  reason: collision with root package name */
    public C2267b f19716B = null;

    /* renamed from: C  reason: collision with root package name */
    public int f19717C = 0;

    /* renamed from: D  reason: collision with root package name */
    public final /* synthetic */ C2324d f19718D;

    /* renamed from: r  reason: collision with root package name */
    public final LinkedList f19719r = new LinkedList();

    /* renamed from: s  reason: collision with root package name */
    public final C2302c f19720s;

    /* renamed from: t  reason: collision with root package name */
    public final C2321a f19721t;

    /* renamed from: u  reason: collision with root package name */
    public final C0444b f19722u;

    /* renamed from: v  reason: collision with root package name */
    public final HashSet f19723v = new HashSet();

    /* renamed from: w  reason: collision with root package name */
    public final HashMap f19724w = new HashMap();

    /* renamed from: x  reason: collision with root package name */
    public final int f19725x;

    /* renamed from: y  reason: collision with root package name */
    public final r f19726y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f19727z;

    public C2331k(C2324d dVar, C2305f fVar) {
        this.f19718D = dVar;
        Looper looper = dVar.f19704D.getLooper();
        V a6 = fVar.a();
        k kVar = new k((f) a6.f6797s, (String) a6.f6798t, (String) a6.f6799u);
        d dVar2 = (d) fVar.f19614t.f6147s;
        y.h(dVar2);
        C2302c d6 = dVar2.d(fVar.f19612r, looper, kVar, fVar.f19615u, this, this);
        String str = fVar.f19613s;
        if (str != null && (d6 instanceof C2341e)) {
            ((C2341e) d6).f19847J = str;
        }
        if (str == null || !(d6 instanceof C2327g)) {
            this.f19720s = d6;
            this.f19721t = fVar.f19616v;
            this.f19722u = new C0444b();
            this.f19725x = fVar.f19617w;
            if (d6.m()) {
                Context context = dVar.f19709v;
                C1440mt mtVar = dVar.f19704D;
                V a7 = fVar.a();
                this.f19726y = new r(context, mtVar, new k((f) a7.f6797s, (String) a7.f6798t, (String) a7.f6799u));
                return;
            }
            this.f19726y = null;
            return;
        }
        A.d.o(d6);
        throw null;
    }

    public final void N(C2267b bVar) {
        l(bVar, (RuntimeException) null);
    }

    public final void O(int i6) {
        Looper myLooper = Looper.myLooper();
        C2324d dVar = this.f19718D;
        if (myLooper == dVar.f19704D.getLooper()) {
            f(i6);
        } else {
            dVar.f19704D.post(new C0262d((Object) this, i6, 8));
        }
    }

    public final void R() {
        Looper myLooper = Looper.myLooper();
        C2324d dVar = this.f19718D;
        if (myLooper == dVar.f19704D.getLooper()) {
            e();
        } else {
            dVar.f19704D.post(new P4.f(5, (Object) this));
        }
    }

    public final void a(C2267b bVar) {
        HashSet hashSet = this.f19723v;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else if (it.next() == null) {
            if (y.l(bVar, C2267b.f19401v)) {
                this.f19720s.i();
            }
            throw null;
        } else {
            throw new ClassCastException();
        }
    }

    public final void b(Status status) {
        y.c(this.f19718D.f19704D);
        c(status, (RuntimeException) null, false);
    }

    public final void c(Status status, RuntimeException runtimeException, boolean z3) {
        boolean z6;
        y.c(this.f19718D.f19704D);
        boolean z7 = true;
        if (status != null) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (runtimeException != null) {
            z7 = false;
        }
        if (z6 != z7) {
            Iterator it = this.f19719r.iterator();
            while (it.hasNext()) {
                n nVar = (n) it.next();
                if (!z3 || nVar.f19730a == 2) {
                    if (status != null) {
                        nVar.c(status);
                    } else {
                        nVar.d(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        throw new IllegalArgumentException("Status XOR exception should be null");
    }

    public final void d() {
        LinkedList linkedList = this.f19719r;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            n nVar = (n) arrayList.get(i6);
            if (this.f19720s.a()) {
                if (h(nVar)) {
                    linkedList.remove(nVar);
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public final void e() {
        C2324d dVar = this.f19718D;
        y.c(dVar.f19704D);
        this.f19716B = null;
        a(C2267b.f19401v);
        if (this.f19727z) {
            C1440mt mtVar = dVar.f19704D;
            C2321a aVar = this.f19721t;
            mtVar.removeMessages(11, aVar);
            dVar.f19704D.removeMessages(9, aVar);
            this.f19727z = false;
        }
        Iterator it = this.f19724w.values().iterator();
        if (!it.hasNext()) {
            d();
            g();
            return;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    public final void f(int i6) {
        C2324d dVar = this.f19718D;
        y.c(dVar.f19704D);
        this.f19716B = null;
        this.f19727z = true;
        String k5 = this.f19720s.k();
        C0444b bVar = this.f19722u;
        bVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i6 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i6 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (k5 != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(k5);
        }
        bVar.c(true, new Status(20, sb.toString(), (PendingIntent) null, (C2267b) null));
        C1440mt mtVar = dVar.f19704D;
        C2321a aVar = this.f19721t;
        mtVar.sendMessageDelayed(Message.obtain(mtVar, 9, aVar), 5000);
        C1440mt mtVar2 = dVar.f19704D;
        mtVar2.sendMessageDelayed(Message.obtain(mtVar2, 11, aVar), 120000);
        ((SparseIntArray) dVar.f19711x.f6147s).clear();
        Iterator it = this.f19724w.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public final void g() {
        C2324d dVar = this.f19718D;
        C1440mt mtVar = dVar.f19704D;
        C2321a aVar = this.f19721t;
        mtVar.removeMessages(12, aVar);
        C1440mt mtVar2 = dVar.f19704D;
        mtVar2.sendMessageDelayed(mtVar2.obtainMessage(12, aVar), dVar.f19705r);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0087  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h(h2.n r14) {
        /*
            r13 = this;
            java.lang.String r0 = "DeadObjectException thrown while running ApiCallRunner."
            r1 = 1
            if (r14 != 0) goto L_0x001c
            g2.c r2 = r13.f19720s
            boolean r3 = r2.m()
            X2.b r4 = r13.f19722u
            r14.f(r4, r3)
            r14.e(r13)     // Catch:{ DeadObjectException -> 0x0014 }
            return r1
        L_0x0014:
            r13.O(r1)
            r2.c(r0)
            goto L_0x0086
        L_0x001c:
            f2.d[] r2 = r14.b(r13)
            r3 = 0
            r4 = 0
            if (r2 == 0) goto L_0x006e
            int r5 = r2.length
            if (r5 != 0) goto L_0x0028
            goto L_0x006e
        L_0x0028:
            g2.c r5 = r13.f19720s
            f2.d[] r5 = r5.h()
            if (r5 != 0) goto L_0x0032
            f2.d[] r5 = new f2.d[r4]
        L_0x0032:
            s.e r6 = new s.e
            int r7 = r5.length
            r6.<init>((int) r7)
            r7 = r4
        L_0x0039:
            int r8 = r5.length
            if (r7 >= r8) goto L_0x004e
            r8 = r5[r7]
            java.lang.String r9 = r8.f19409r
            long r10 = r8.b()
            java.lang.Long r8 = java.lang.Long.valueOf(r10)
            r6.put(r9, r8)
            int r7 = r7 + 1
            goto L_0x0039
        L_0x004e:
            int r5 = r2.length
            r7 = r4
        L_0x0050:
            if (r7 >= r5) goto L_0x006e
            r8 = r2[r7]
            java.lang.String r9 = r8.f19409r
            java.lang.Object r9 = r6.get(r9)
            java.lang.Long r9 = (java.lang.Long) r9
            if (r9 == 0) goto L_0x006f
            long r9 = r9.longValue()
            long r11 = r8.b()
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L_0x006b
            goto L_0x006f
        L_0x006b:
            int r7 = r7 + 1
            goto L_0x0050
        L_0x006e:
            r8 = r3
        L_0x006f:
            if (r8 != 0) goto L_0x0087
            g2.c r2 = r13.f19720s
            boolean r3 = r2.m()
            X2.b r4 = r13.f19722u
            r14.f(r4, r3)
            r14.e(r13)     // Catch:{ DeadObjectException -> 0x0080 }
            return r1
        L_0x0080:
            r13.O(r1)
            r2.c(r0)
        L_0x0086:
            return r1
        L_0x0087:
            g2.c r0 = r13.f19720s
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            java.lang.String r2 = r8.f19409r
            long r5 = r8.b()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r0)
            java.lang.String r0 = " could not execute call because it requires feature ("
            r7.append(r0)
            r7.append(r2)
            java.lang.String r0 = ", "
            r7.append(r0)
            r7.append(r5)
            java.lang.String r0 = ")."
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            java.lang.String r2 = "GoogleApiManager"
            android.util.Log.w(r2, r0)
            h2.d r0 = r13.f19718D
            boolean r0 = r0.E
            if (r0 == 0) goto L_0x012b
            boolean r0 = r14.a(r13)
            if (r0 == 0) goto L_0x012b
            h2.a r14 = r13.f19721t
            h2.l r0 = new h2.l
            r0.<init>(r14, r8)
            java.util.ArrayList r14 = r13.f19715A
            int r14 = r14.indexOf(r0)
            r1 = 5000(0x1388, double:2.4703E-320)
            r5 = 15
            if (r14 < 0) goto L_0x00f7
            java.util.ArrayList r0 = r13.f19715A
            java.lang.Object r14 = r0.get(r14)
            h2.l r14 = (h2.C2332l) r14
            h2.d r0 = r13.f19718D
            com.google.android.gms.internal.ads.mt r0 = r0.f19704D
            r0.removeMessages(r5, r14)
            h2.d r0 = r13.f19718D
            com.google.android.gms.internal.ads.mt r0 = r0.f19704D
            android.os.Message r14 = android.os.Message.obtain(r0, r5, r14)
            r0.sendMessageDelayed(r14, r1)
            goto L_0x012a
        L_0x00f7:
            java.util.ArrayList r14 = r13.f19715A
            r14.add(r0)
            h2.d r14 = r13.f19718D
            com.google.android.gms.internal.ads.mt r14 = r14.f19704D
            android.os.Message r5 = android.os.Message.obtain(r14, r5, r0)
            r14.sendMessageDelayed(r5, r1)
            h2.d r14 = r13.f19718D
            com.google.android.gms.internal.ads.mt r14 = r14.f19704D
            r1 = 16
            android.os.Message r0 = android.os.Message.obtain(r14, r1, r0)
            r1 = 120000(0x1d4c0, double:5.9288E-319)
            r14.sendMessageDelayed(r0, r1)
            f2.b r14 = new f2.b
            r0 = 2
            r14.<init>(r0, r3)
            boolean r0 = r13.i(r14)
            if (r0 != 0) goto L_0x012a
            h2.d r0 = r13.f19718D
            int r1 = r13.f19725x
            r0.b(r14, r1)
        L_0x012a:
            return r4
        L_0x012b:
            g2.k r0 = new g2.k
            r0.<init>(r8)
            r14.d(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.C2331k.h(h2.n):boolean");
    }

    public final boolean i(C2267b bVar) {
        synchronized (C2324d.f19700H) {
            this.f19718D.getClass();
        }
        return false;
    }

    public final void j() {
        C2324d dVar = this.f19718D;
        y.c(dVar.f19704D);
        C2302c cVar = this.f19720s;
        if (!cVar.a() && !cVar.g()) {
            try {
                i iVar = dVar.f19711x;
                Context context = dVar.f19709v;
                iVar.getClass();
                y.h(context);
                int f6 = cVar.f();
                SparseIntArray sparseIntArray = (SparseIntArray) iVar.f6147s;
                int i6 = sparseIntArray.get(f6, -1);
                if (i6 == -1) {
                    i6 = 0;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= sparseIntArray.size()) {
                            i6 = -1;
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i7);
                        if (keyAt > f6 && sparseIntArray.get(keyAt) == 0) {
                            break;
                        }
                        i7++;
                    }
                    if (i6 == -1) {
                        i6 = ((e) iVar.f6148t).c(context, f6);
                    }
                    sparseIntArray.put(f6, i6);
                }
                if (i6 != 0) {
                    C2267b bVar = new C2267b(i6, (PendingIntent) null);
                    Log.w("GoogleApiManager", "The service for " + cVar.getClass().getName() + " is not available: " + bVar.toString());
                    l(bVar, (RuntimeException) null);
                    return;
                }
                b0 b0Var = new b0(dVar, cVar, this.f19721t);
                if (cVar.m()) {
                    r rVar = this.f19726y;
                    y.h(rVar);
                    a aVar = rVar.f19749x;
                    if (aVar != null) {
                        aVar.l();
                    }
                    Integer valueOf = Integer.valueOf(System.identityHashCode(rVar));
                    k kVar = rVar.f19748w;
                    kVar.f2696x = valueOf;
                    C1440mt mtVar = rVar.f19745t;
                    rVar.f19749x = (a) rVar.f19746u.d(rVar.f19744s, mtVar.getLooper(), kVar, (D2.a) kVar.f2695w, rVar, rVar);
                    rVar.f19750y = b0Var;
                    Set set = rVar.f19747v;
                    if (set == null || set.isEmpty()) {
                        mtVar.post(new P4.f(7, (Object) rVar));
                    } else {
                        a aVar2 = rVar.f19749x;
                        aVar2.getClass();
                        aVar2.e(new C2347k(aVar2));
                    }
                }
                try {
                    cVar.e(b0Var);
                } catch (SecurityException e4) {
                    l(new C2267b(10), e4);
                }
            } catch (IllegalStateException e6) {
                l(new C2267b(10), e6);
            }
        }
    }

    public final void k(n nVar) {
        y.c(this.f19718D.f19704D);
        boolean a6 = this.f19720s.a();
        LinkedList linkedList = this.f19719r;
        if (!a6) {
            linkedList.add(nVar);
            C2267b bVar = this.f19716B;
            if (bVar == null || bVar.f19403s == 0 || bVar.f19404t == null) {
                j();
            } else {
                l(bVar, (RuntimeException) null);
            }
        } else if (h(nVar)) {
            g();
        } else {
            linkedList.add(nVar);
        }
    }

    public final void l(C2267b bVar, RuntimeException runtimeException) {
        a aVar;
        y.c(this.f19718D.f19704D);
        r rVar = this.f19726y;
        if (!(rVar == null || (aVar = rVar.f19749x) == null)) {
            aVar.l();
        }
        y.c(this.f19718D.f19704D);
        this.f19716B = null;
        ((SparseIntArray) this.f19718D.f19711x.f6147s).clear();
        a(bVar);
        if ((this.f19720s instanceof C2380c) && bVar.f19403s != 24) {
            C2324d dVar = this.f19718D;
            dVar.f19706s = true;
            C1440mt mtVar = dVar.f19704D;
            mtVar.sendMessageDelayed(mtVar.obtainMessage(19), 300000);
        }
        if (bVar.f19403s == 4) {
            b(C2324d.f19699G);
        } else if (this.f19719r.isEmpty()) {
            this.f19716B = bVar;
        } else if (runtimeException != null) {
            y.c(this.f19718D.f19704D);
            c((Status) null, runtimeException, false);
        } else if (this.f19718D.E) {
            c(C2324d.c(this.f19721t, bVar), (RuntimeException) null, true);
            if (!this.f19719r.isEmpty() && !i(bVar) && !this.f19718D.b(bVar, this.f19725x)) {
                if (bVar.f19403s == 18) {
                    this.f19727z = true;
                }
                if (this.f19727z) {
                    C2324d dVar2 = this.f19718D;
                    C2321a aVar2 = this.f19721t;
                    C1440mt mtVar2 = dVar2.f19704D;
                    mtVar2.sendMessageDelayed(Message.obtain(mtVar2, 9, aVar2), 5000);
                    return;
                }
                b(C2324d.c(this.f19721t, bVar));
            }
        } else {
            b(C2324d.c(this.f19721t, bVar));
        }
    }

    public final void m(C2267b bVar) {
        y.c(this.f19718D.f19704D);
        C2302c cVar = this.f19720s;
        String name = cVar.getClass().getName();
        String valueOf = String.valueOf(bVar);
        cVar.c("onSignInFailed for " + name + " with " + valueOf);
        l(bVar, (RuntimeException) null);
    }

    public final void n() {
        y.c(this.f19718D.f19704D);
        Status status = C2324d.f19698F;
        b(status);
        this.f19722u.c(false, status);
        for (C2326f fVar : (C2326f[]) this.f19724w.keySet().toArray(new C2326f[0])) {
            k(new t(new j()));
        }
        a(new C2267b(4));
        C2302c cVar = this.f19720s;
        if (cVar.a()) {
            cVar.d(new l(8, (Object) this));
        }
    }
}
