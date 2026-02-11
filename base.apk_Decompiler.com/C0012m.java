package A5;

import T.r;

/* renamed from: A5.m  reason: case insensitive filesystem */
public final class C0012m implements C0006g {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ D f395r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ r f396s;

    public C0012m(D d6, r rVar) {
        this.f395r = d6;
        this.f396s = rVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x009d, code lost:
        if (A5.H.a(r10, r2, r9, r0) != r1) goto L_0x00a0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object collect(A5.C0007h r9, c5.C0686c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof A5.C0011l
            if (r0 == 0) goto L_0x0013
            r0 = r10
            A5.l r0 = (A5.C0011l) r0
            int r1 = r0.f391s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f391s = r1
            goto L_0x0018
        L_0x0013:
            A5.l r0 = new A5.l
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f390r
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f391s
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0050
            if (r2 == r5) goto L_0x0044
            if (r2 == r4) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            java.lang.Object r9 = r0.f393u
            B5.u r9 = (B5.u) r9
            w4.C2801C.A(r10)     // Catch:{ all -> 0x0032 }
            goto L_0x007c
        L_0x0032:
            r10 = move-exception
            goto L_0x0086
        L_0x0034:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003c:
            java.lang.Object r9 = r0.f393u
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            w4.C2801C.A(r10)
            goto L_0x00a0
        L_0x0044:
            A5.h r9 = r0.f394v
            java.lang.Object r2 = r0.f393u
            A5.m r2 = (A5.C0012m) r2
            w4.C2801C.A(r10)     // Catch:{ all -> 0x004e }
            goto L_0x0063
        L_0x004e:
            r9 = move-exception
            goto L_0x008c
        L_0x0050:
            w4.C2801C.A(r10)
            A5.D r10 = r8.f395r     // Catch:{ all -> 0x008a }
            r0.f393u = r8     // Catch:{ all -> 0x008a }
            r0.f394v = r9     // Catch:{ all -> 0x008a }
            r0.f391s = r5     // Catch:{ all -> 0x008a }
            java.lang.Object r10 = r10.collect(r9, r0)     // Catch:{ all -> 0x008a }
            if (r10 != r1) goto L_0x0062
            goto L_0x009f
        L_0x0062:
            r2 = r8
        L_0x0063:
            B5.u r10 = new B5.u
            c5.h r4 = r0.getContext()
            r10.<init>(r9, r4)
            T.r r9 = r2.f396s     // Catch:{ all -> 0x0082 }
            r0.f393u = r10     // Catch:{ all -> 0x0082 }
            r0.f394v = r6     // Catch:{ all -> 0x0082 }
            r0.f391s = r3     // Catch:{ all -> 0x0082 }
            java.lang.Object r9 = r9.b(r10, r6, r0)     // Catch:{ all -> 0x0082 }
            if (r9 != r1) goto L_0x007b
            goto L_0x009f
        L_0x007b:
            r9 = r10
        L_0x007c:
            r9.releaseIntercepted()
            Y4.l r9 = Y4.l.f6971a
            return r9
        L_0x0082:
            r9 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
        L_0x0086:
            r9.releaseIntercepted()
            throw r10
        L_0x008a:
            r9 = move-exception
            r2 = r8
        L_0x008c:
            A5.M r10 = new A5.M
            r10.<init>(r9)
            T.r r2 = r2.f396s
            r0.f393u = r9
            r0.f394v = r6
            r0.f391s = r4
            java.lang.Object r10 = A5.H.a(r10, r2, r9, r0)
            if (r10 != r1) goto L_0x00a0
        L_0x009f:
            return r1
        L_0x00a0:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: A5.C0012m.collect(A5.h, c5.c):java.lang.Object");
    }
}
