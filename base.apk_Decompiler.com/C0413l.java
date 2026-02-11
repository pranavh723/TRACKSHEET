package T;

import F5.a;
import n5.n;
import n5.p;

/* renamed from: T.l  reason: case insensitive filesystem */
public final class C0413l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f5825a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n f5826b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p f5827c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ P f5828d;

    public C0413l(a aVar, n nVar, p pVar, P p6) {
        this.f5825a = aVar;
        this.f5826b = nVar;
        this.f5827c = pVar;
        this.f5828d = p6;
    }

    /* JADX WARNING: type inference failed for: r8v3, types: [m5.p] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0094 A[Catch:{ all -> 0x00d2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b4 A[Catch:{ all -> 0x0054 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00cb A[Catch:{ all -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(T.C0409h r10, e5.C2250c r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof T.C0412k
            if (r0 == 0) goto L_0x0013
            r0 = r11
            T.k r0 = (T.C0412k) r0
            int r1 = r0.f5821y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f5821y = r1
            goto L_0x0018
        L_0x0013:
            T.k r0 = new T.k
            r0.<init>(r9, r11)
        L_0x0018:
            java.lang.Object r11 = r0.f5819w
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f5821y
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0070
            if (r2 == r5) goto L_0x0058
            if (r2 == r4) goto L_0x0044
            if (r2 != r3) goto L_0x003c
            java.lang.Object r10 = r0.f5816t
            java.lang.Object r1 = r0.f5815s
            n5.p r1 = (n5.p) r1
            java.lang.Object r0 = r0.f5814r
            F5.a r0 = (F5.a) r0
            w4.C2801C.A(r11)     // Catch:{ all -> 0x0039 }
            goto L_0x00c7
        L_0x0039:
            r10 = move-exception
            goto L_0x00dd
        L_0x003c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0044:
            java.lang.Object r10 = r0.f5816t
            T.P r10 = (T.P) r10
            java.lang.Object r2 = r0.f5815s
            n5.p r2 = (n5.p) r2
            java.lang.Object r4 = r0.f5814r
            F5.a r4 = (F5.a) r4
            w4.C2801C.A(r11)     // Catch:{ all -> 0x0054 }
            goto L_0x00ac
        L_0x0054:
            r10 = move-exception
            r0 = r4
            goto L_0x00dd
        L_0x0058:
            T.P r10 = r0.f5818v
            n5.p r2 = r0.f5817u
            java.lang.Object r5 = r0.f5816t
            n5.n r5 = (n5.n) r5
            java.lang.Object r7 = r0.f5815s
            F5.a r7 = (F5.a) r7
            java.lang.Object r8 = r0.f5814r
            m5.p r8 = (m5.p) r8
            w4.C2801C.A(r11)
            r11 = r8
            r8 = r10
            r10 = r11
            r11 = r7
            goto L_0x0090
        L_0x0070:
            w4.C2801C.A(r11)
            r0.f5814r = r10
            F5.a r11 = r9.f5825a
            r0.f5815s = r11
            n5.n r2 = r9.f5826b
            r0.f5816t = r2
            n5.p r7 = r9.f5827c
            r0.f5817u = r7
            T.P r8 = r9.f5828d
            r0.f5818v = r8
            r0.f5821y = r5
            java.lang.Object r5 = r11.b(r0)
            if (r5 != r1) goto L_0x008e
            goto L_0x00c3
        L_0x008e:
            r5 = r2
            r2 = r7
        L_0x0090:
            boolean r5 = r5.f20838r     // Catch:{ all -> 0x00d2 }
            if (r5 != 0) goto L_0x00d5
            java.lang.Object r5 = r2.f20840r     // Catch:{ all -> 0x00d2 }
            r0.f5814r = r11     // Catch:{ all -> 0x00d2 }
            r0.f5815s = r2     // Catch:{ all -> 0x00d2 }
            r0.f5816t = r8     // Catch:{ all -> 0x00d2 }
            r0.f5817u = r6     // Catch:{ all -> 0x00d2 }
            r0.f5818v = r6     // Catch:{ all -> 0x00d2 }
            r0.f5821y = r4     // Catch:{ all -> 0x00d2 }
            java.lang.Object r10 = r10.invoke(r5, r0)     // Catch:{ all -> 0x00d2 }
            if (r10 != r1) goto L_0x00a9
            goto L_0x00c3
        L_0x00a9:
            r4 = r11
            r11 = r10
            r10 = r8
        L_0x00ac:
            java.lang.Object r5 = r2.f20840r     // Catch:{ all -> 0x0054 }
            boolean r5 = n5.h.a(r11, r5)     // Catch:{ all -> 0x0054 }
            if (r5 != 0) goto L_0x00cb
            r0.f5814r = r4     // Catch:{ all -> 0x0054 }
            r0.f5815s = r2     // Catch:{ all -> 0x0054 }
            r0.f5816t = r11     // Catch:{ all -> 0x0054 }
            r0.f5821y = r3     // Catch:{ all -> 0x0054 }
            r3 = 0
            java.lang.Object r10 = r10.j(r11, r3, r0)     // Catch:{ all -> 0x0054 }
            if (r10 != r1) goto L_0x00c4
        L_0x00c3:
            return r1
        L_0x00c4:
            r10 = r11
            r1 = r2
            r0 = r4
        L_0x00c7:
            r1.f20840r = r10     // Catch:{ all -> 0x0039 }
            r2 = r1
            goto L_0x00cc
        L_0x00cb:
            r0 = r4
        L_0x00cc:
            java.lang.Object r10 = r2.f20840r     // Catch:{ all -> 0x0039 }
            r0.a(r6)
            return r10
        L_0x00d2:
            r10 = move-exception
            r0 = r11
            goto L_0x00dd
        L_0x00d5:
            java.lang.String r10 = "InitializerApi.updateData should not be called after initialization is complete."
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00d2 }
            r0.<init>(r10)     // Catch:{ all -> 0x00d2 }
            throw r0     // Catch:{ all -> 0x00d2 }
        L_0x00dd:
            r0.a(r6)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: T.C0413l.a(T.h, e5.c):java.lang.Object");
    }
}
