package x0;

import D0.a;
import Z4.i;
import com.google.android.gms.internal.measurement.C2051g2;
import e5.C2254g;
import java.util.concurrent.atomic.AtomicBoolean;
import m5.p;
import n5.h;
import v0.C2719A;
import v0.C2720B;

public final class u implements C2720B, v {

    /* renamed from: a  reason: collision with root package name */
    public final i f22585a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f22586b;

    /* renamed from: c  reason: collision with root package name */
    public final i f22587c = new i();

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f22588d = new AtomicBoolean(false);

    public u(i iVar, boolean z3) {
        h.e("delegate", iVar);
        this.f22585a = iVar;
        this.f22586b = z3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0087, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        com.google.android.gms.internal.measurement.M1.d(r1, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008b, code lost:
        throw r8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.lang.String r7, m5.l r8, e5.C2250c r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof x0.t
            if (r0 == 0) goto L_0x0013
            r0 = r9
            x0.t r0 = (x0.t) r0
            int r1 = r0.f22584x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22584x = r1
            goto L_0x0018
        L_0x0013:
            x0.t r0 = new x0.t
            r0.<init>(r6, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f22582v
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f22584x
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r4) goto L_0x0032
            x0.i r7 = r0.f22581u
            m5.l r8 = r0.f22580t
            java.lang.String r1 = r0.f22579s
            x0.u r0 = r0.f22578r
            w4.C2801C.A(r9)
            r9 = r7
            r7 = r1
            goto L_0x006f
        L_0x0032:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003a:
            w4.C2801C.A(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r6.f22588d
            boolean r9 = r9.get()
            r2 = 21
            if (r9 != 0) goto L_0x0097
            c5.h r9 = r0.getContext()
            p1.c r5 = x0.a.f22501s
            c5.f r9 = r9.B(r5)
            x0.a r9 = (x0.a) r9
            if (r9 == 0) goto L_0x0091
            x0.u r9 = r9.f22502r
            if (r9 != r6) goto L_0x0091
            r0.f22578r = r6
            r0.f22579s = r7
            r0.f22580t = r8
            x0.i r9 = r6.f22585a
            r0.f22581u = r9
            r0.f22584x = r4
            F5.a r2 = r9.f22532s
            java.lang.Object r0 = r2.b(r0)
            if (r0 != r1) goto L_0x006e
            return r1
        L_0x006e:
            r0 = r6
        L_0x006f:
            x0.n r1 = new x0.n     // Catch:{ all -> 0x008c }
            x0.i r2 = r0.f22585a     // Catch:{ all -> 0x008c }
            D0.c r7 = r2.V(r7)     // Catch:{ all -> 0x008c }
            r1.<init>(r0, r7)     // Catch:{ all -> 0x008c }
            java.lang.Object r7 = r8.d(r1)     // Catch:{ all -> 0x0085 }
            r1.close()     // Catch:{ all -> 0x008c }
            r9.a(r3)
            return r7
        L_0x0085:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x0087 }
        L_0x0087:
            r8 = move-exception
            com.google.android.gms.internal.measurement.M1.d(r1, r7)     // Catch:{ all -> 0x008c }
            throw r8     // Catch:{ all -> 0x008c }
        L_0x008c:
            r7 = move-exception
            r9.a(r3)
            throw r7
        L_0x0091:
            java.lang.String r7 = "Attempted to use connection on a different coroutine"
            com.google.android.gms.internal.measurement.C2051g2.u(r2, r7)
            throw r3
        L_0x0097:
            java.lang.String r7 = "Connection is recycled"
            com.google.android.gms.internal.measurement.C2051g2.u(r2, r7)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.u.a(java.lang.String, m5.l, e5.c):java.lang.Object");
    }

    public final a b() {
        return this.f22585a;
    }

    public final Object c(C2719A a6, p pVar, C2254g gVar) {
        if (!this.f22588d.get()) {
            a aVar = (a) gVar.getContext().B(a.f22501s);
            if (aVar != null && aVar.f22502r == this) {
                return g(a6, pVar, gVar);
            }
            C2051g2.u(21, "Attempted to use connection on a different coroutine");
            throw null;
        }
        C2051g2.u(21, "Connection is recycled");
        throw null;
    }

    public final Object d(C2254g gVar) {
        if (!this.f22588d.get()) {
            a aVar = (a) gVar.getContext().B(a.f22501s);
            if (aVar != null && aVar.f22502r == this) {
                return Boolean.valueOf(!this.f22587c.isEmpty());
            }
            C2051g2.u(21, "Attempted to use connection on a different coroutine");
            throw null;
        }
        C2051g2.u(21, "Connection is recycled");
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005d A[SYNTHETIC, Splitter:B:21:0x005d] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0082 A[Catch:{ all -> 0x006e }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(v0.C2719A r8, e5.C2250c r9) {
        /*
            r7 = this;
            java.lang.String r0 = "SAVEPOINT '"
            boolean r1 = r9 instanceof x0.q
            if (r1 == 0) goto L_0x0015
            r1 = r9
            x0.q r1 = (x0.q) r1
            int r2 = r1.f22565w
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0015
            int r2 = r2 - r3
            r1.f22565w = r2
            goto L_0x001a
        L_0x0015:
            x0.q r1 = new x0.q
            r1.<init>(r7, r9)
        L_0x001a:
            java.lang.Object r9 = r1.f22563u
            d5.a r2 = d5.a.f19221r
            int r3 = r1.f22565w
            r4 = 1
            if (r3 == 0) goto L_0x0039
            if (r3 != r4) goto L_0x0031
            x0.i r8 = r1.f22562t
            v0.A r2 = r1.f22561s
            x0.u r1 = r1.f22560r
            w4.C2801C.A(r9)
            r9 = r8
            r8 = r2
            goto L_0x0050
        L_0x0031:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0039:
            w4.C2801C.A(r9)
            r1.f22560r = r7
            r1.f22561s = r8
            x0.i r9 = r7.f22585a
            r1.f22562t = r9
            r1.f22565w = r4
            F5.a r3 = r9.f22532s
            java.lang.Object r1 = r3.b(r1)
            if (r1 != r2) goto L_0x004f
            return r2
        L_0x004f:
            r1 = r7
        L_0x0050:
            r2 = 0
            Z4.i r3 = r1.f22587c     // Catch:{ all -> 0x006e }
            int r5 = r3.f7144t     // Catch:{ all -> 0x006e }
            boolean r6 = r3.isEmpty()     // Catch:{ all -> 0x006e }
            x0.i r1 = r1.f22585a
            if (r6 == 0) goto L_0x0082
            int r8 = r8.ordinal()     // Catch:{ all -> 0x006e }
            if (r8 == 0) goto L_0x007c
            if (r8 == r4) goto L_0x0076
            r0 = 2
            if (r8 != r0) goto L_0x0070
            java.lang.String r8 = "BEGIN EXCLUSIVE TRANSACTION"
            com.google.android.gms.internal.measurement.C2051g2.j(r1, r8)     // Catch:{ all -> 0x006e }
            goto L_0x0096
        L_0x006e:
            r8 = move-exception
            goto L_0x00a4
        L_0x0070:
            H0.c r8 = new H0.c     // Catch:{ all -> 0x006e }
            r8.<init>()     // Catch:{ all -> 0x006e }
            throw r8     // Catch:{ all -> 0x006e }
        L_0x0076:
            java.lang.String r8 = "BEGIN IMMEDIATE TRANSACTION"
            com.google.android.gms.internal.measurement.C2051g2.j(r1, r8)     // Catch:{ all -> 0x006e }
            goto L_0x0096
        L_0x007c:
            java.lang.String r8 = "BEGIN DEFERRED TRANSACTION"
            com.google.android.gms.internal.measurement.C2051g2.j(r1, r8)     // Catch:{ all -> 0x006e }
            goto L_0x0096
        L_0x0082:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x006e }
            r8.<init>(r0)     // Catch:{ all -> 0x006e }
            r8.append(r5)     // Catch:{ all -> 0x006e }
            r0 = 39
            r8.append(r0)     // Catch:{ all -> 0x006e }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x006e }
            com.google.android.gms.internal.measurement.C2051g2.j(r1, r8)     // Catch:{ all -> 0x006e }
        L_0x0096:
            x0.p r8 = new x0.p     // Catch:{ all -> 0x006e }
            r8.<init>(r5)     // Catch:{ all -> 0x006e }
            r3.addLast(r8)     // Catch:{ all -> 0x006e }
            Y4.l r8 = Y4.l.f6971a     // Catch:{ all -> 0x006e }
            r9.a(r2)
            return r8
        L_0x00a4:
            r9.a(r2)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.u.e(v0.A, e5.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005a A[Catch:{ all -> 0x0075 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b2 A[SYNTHETIC, Splitter:B:37:0x00b2] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(boolean r8, e5.C2250c r9) {
        /*
            r7 = this;
            java.lang.String r0 = "ROLLBACK TRANSACTION TO SAVEPOINT '"
            java.lang.String r1 = "RELEASE SAVEPOINT '"
            boolean r2 = r9 instanceof x0.r
            if (r2 == 0) goto L_0x0017
            r2 = r9
            x0.r r2 = (x0.r) r2
            int r3 = r2.f22571w
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f22571w = r3
            goto L_0x001c
        L_0x0017:
            x0.r r2 = new x0.r
            r2.<init>(r7, r9)
        L_0x001c:
            java.lang.Object r9 = r2.f22569u
            d5.a r3 = d5.a.f19221r
            int r4 = r2.f22571w
            r5 = 1
            if (r4 == 0) goto L_0x0039
            if (r4 != r5) goto L_0x0031
            boolean r8 = r2.f22568t
            x0.i r3 = r2.f22567s
            x0.u r2 = r2.f22566r
            w4.C2801C.A(r9)
            goto L_0x0051
        L_0x0031:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0039:
            w4.C2801C.A(r9)
            r2.f22566r = r7
            x0.i r9 = r7.f22585a
            r2.f22567s = r9
            r2.f22568t = r8
            r2.f22571w = r5
            F5.a r4 = r9.f22532s
            java.lang.Object r2 = r4.b(r2)
            if (r2 != r3) goto L_0x004f
            return r3
        L_0x004f:
            r2 = r7
            r3 = r9
        L_0x0051:
            r9 = 0
            Z4.i r4 = r2.f22587c     // Catch:{ all -> 0x0075 }
            boolean r5 = r4.isEmpty()     // Catch:{ all -> 0x0075 }
            if (r5 != 0) goto L_0x00b2
            java.lang.Object r5 = Z4.q.V(r4)     // Catch:{ all -> 0x0075 }
            x0.p r5 = (x0.p) r5     // Catch:{ all -> 0x0075 }
            r6 = 39
            x0.i r2 = r2.f22585a
            if (r8 == 0) goto L_0x008c
            r5.getClass()     // Catch:{ all -> 0x0075 }
            boolean r8 = r4.isEmpty()     // Catch:{ all -> 0x0075 }
            if (r8 == 0) goto L_0x0077
            java.lang.String r8 = "END TRANSACTION"
            com.google.android.gms.internal.measurement.C2051g2.j(r2, r8)     // Catch:{ all -> 0x0075 }
            goto L_0x00ac
        L_0x0075:
            r8 = move-exception
            goto L_0x00ba
        L_0x0077:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0075 }
            r8.<init>(r1)     // Catch:{ all -> 0x0075 }
            int r0 = r5.f22559a     // Catch:{ all -> 0x0075 }
            r8.append(r0)     // Catch:{ all -> 0x0075 }
            r8.append(r6)     // Catch:{ all -> 0x0075 }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x0075 }
            com.google.android.gms.internal.measurement.C2051g2.j(r2, r8)     // Catch:{ all -> 0x0075 }
            goto L_0x00ac
        L_0x008c:
            boolean r8 = r4.isEmpty()     // Catch:{ all -> 0x0075 }
            if (r8 == 0) goto L_0x0098
            java.lang.String r8 = "ROLLBACK TRANSACTION"
            com.google.android.gms.internal.measurement.C2051g2.j(r2, r8)     // Catch:{ all -> 0x0075 }
            goto L_0x00ac
        L_0x0098:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0075 }
            r8.<init>(r0)     // Catch:{ all -> 0x0075 }
            int r0 = r5.f22559a     // Catch:{ all -> 0x0075 }
            r8.append(r0)     // Catch:{ all -> 0x0075 }
            r8.append(r6)     // Catch:{ all -> 0x0075 }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x0075 }
            com.google.android.gms.internal.measurement.C2051g2.j(r2, r8)     // Catch:{ all -> 0x0075 }
        L_0x00ac:
            Y4.l r8 = Y4.l.f6971a     // Catch:{ all -> 0x0075 }
            r3.a(r9)
            return r8
        L_0x00b2:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0075 }
            java.lang.String r0 = "Not in a transaction"
            r8.<init>(r0)     // Catch:{ all -> 0x0075 }
            throw r8     // Catch:{ all -> 0x0075 }
        L_0x00ba:
            r3.a(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.u.f(boolean, e5.c):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v16, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: m5.p} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00ab A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(v0.C2719A r10, m5.p r11, e5.C2250c r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof x0.s
            if (r0 == 0) goto L_0x0013
            r0 = r12
            x0.s r0 = (x0.s) r0
            int r1 = r0.f22577w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22577w = r1
            goto L_0x0018
        L_0x0013:
            x0.s r0 = new x0.s
            r0.<init>(r9, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f22575u
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f22577w
            r3 = 0
            r4 = 5
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L_0x0070
            if (r2 == r7) goto L_0x0063
            if (r2 == r6) goto L_0x0054
            if (r2 == r5) goto L_0x004e
            r10 = 4
            if (r2 == r10) goto L_0x0048
            if (r2 == r4) goto L_0x0038
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0038:
            java.lang.Object r10 = r0.f22573s
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            java.lang.Object r11 = r0.f22572r
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            w4.C2801C.A(r12)     // Catch:{ SQLException -> 0x0045 }
            goto L_0x00c9
        L_0x0045:
            r12 = move-exception
            goto L_0x00c4
        L_0x0048:
            java.lang.Object r10 = r0.f22572r
            w4.C2801C.A(r12)
            return r10
        L_0x004e:
            java.lang.Object r10 = r0.f22572r
            w4.C2801C.A(r12)
            return r10
        L_0x0054:
            int r10 = r0.f22574t
            java.lang.Object r11 = r0.f22572r
            x0.u r11 = (x0.u) r11
            w4.C2801C.A(r12)     // Catch:{ all -> 0x005e }
            goto L_0x009d
        L_0x005e:
            r10 = move-exception
            r8 = r11
            r11 = r10
            r10 = r8
            goto L_0x00ad
        L_0x0063:
            java.lang.Object r10 = r0.f22573s
            r11 = r10
            m5.p r11 = (m5.p) r11
            java.lang.Object r10 = r0.f22572r
            x0.u r10 = (x0.u) r10
            w4.C2801C.A(r12)
            goto L_0x0085
        L_0x0070:
            w4.C2801C.A(r12)
            if (r10 != 0) goto L_0x0077
            v0.A r10 = v0.C2719A.f21909r
        L_0x0077:
            r0.f22572r = r9
            r0.f22573s = r11
            r0.f22577w = r7
            java.lang.Object r10 = r9.e(r10, r0)
            if (r10 != r1) goto L_0x0084
            goto L_0x00bb
        L_0x0084:
            r10 = r9
        L_0x0085:
            x0.o r12 = new x0.o     // Catch:{ all -> 0x00ac }
            r2 = 0
            r12.<init>(r2, r10)     // Catch:{ all -> 0x00ac }
            r0.f22572r = r10     // Catch:{ all -> 0x00ac }
            r2 = 0
            r0.f22573s = r2     // Catch:{ all -> 0x00ac }
            r0.f22574t = r7     // Catch:{ all -> 0x00ac }
            r0.f22577w = r6     // Catch:{ all -> 0x00ac }
            java.lang.Object r12 = r11.invoke(r12, r0)     // Catch:{ all -> 0x00ac }
            if (r12 != r1) goto L_0x009b
            goto L_0x00bb
        L_0x009b:
            r11 = r10
            r10 = r7
        L_0x009d:
            if (r10 == 0) goto L_0x00a0
            r3 = r7
        L_0x00a0:
            r0.f22572r = r12
            r0.f22577w = r5
            java.lang.Object r10 = r11.f(r3, r0)
            if (r10 != r1) goto L_0x00ab
            goto L_0x00bb
        L_0x00ab:
            return r12
        L_0x00ac:
            r11 = move-exception
        L_0x00ad:
            throw r11     // Catch:{ all -> 0x00ae }
        L_0x00ae:
            r12 = move-exception
            r0.f22572r = r11     // Catch:{ SQLException -> 0x00c2 }
            r0.f22573s = r12     // Catch:{ SQLException -> 0x00c2 }
            r0.f22577w = r4     // Catch:{ SQLException -> 0x00c2 }
            java.lang.Object r10 = r10.f(r3, r0)     // Catch:{ SQLException -> 0x00c2 }
            if (r10 != r1) goto L_0x00bc
        L_0x00bb:
            return r1
        L_0x00bc:
            r10 = r12
            goto L_0x00c9
        L_0x00be:
            r8 = r12
            r12 = r10
            r10 = r8
            goto L_0x00c4
        L_0x00c2:
            r10 = move-exception
            goto L_0x00be
        L_0x00c4:
            if (r11 == 0) goto L_0x00ca
            o2.C2502a.a(r11, r12)
        L_0x00c9:
            throw r10
        L_0x00ca:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.u.g(v0.A, m5.p, e5.c):java.lang.Object");
    }
}
