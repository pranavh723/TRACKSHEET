package A5;

import B5.g;
import c5.C0691h;
import e5.C2254g;
import m5.p;
import z5.a;

/* renamed from: A5.c  reason: case insensitive filesystem */
public final class C0002c extends g {

    /* renamed from: u  reason: collision with root package name */
    public final C2254g f369u;

    /* renamed from: v  reason: collision with root package name */
    public final C2254g f370v;

    public C0002c(p pVar, C0691h hVar, int i6, a aVar) {
        super(hVar, i6, aVar);
        C2254g gVar = (C2254g) pVar;
        this.f369u = gVar;
        this.f370v = gVar;
    }

    /* JADX WARNING: type inference failed for: r7v3, types: [e5.g, m5.p] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0053 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(z5.s r6, c5.C0686c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof A5.C0001b
            if (r0 == 0) goto L_0x0013
            r0 = r7
            A5.b r0 = (A5.C0001b) r0
            int r1 = r0.f368u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f368u = r1
            goto L_0x001a
        L_0x0013:
            A5.b r0 = new A5.b
            e5.c r7 = (e5.C2250c) r7
            r0.<init>(r5, r7)
        L_0x001a:
            java.lang.Object r7 = r0.f366s
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f368u
            Y4.l r3 = Y4.l.f6971a
            r4 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r4) goto L_0x002d
            z5.s r6 = r0.f365r
            w4.C2801C.A(r7)
            goto L_0x0049
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            w4.C2801C.A(r7)
            r0.f365r = r6
            r0.f368u = r4
            e5.g r7 = r5.f369u
            java.lang.Object r7 = r7.invoke(r6, r0)
            if (r7 != r1) goto L_0x0045
            goto L_0x0046
        L_0x0045:
            r7 = r3
        L_0x0046:
            if (r7 != r1) goto L_0x0049
            return r1
        L_0x0049:
            z5.r r6 = (z5.r) r6
            z5.e r6 = r6.f23247u
            boolean r6 = r6.w()
            if (r6 == 0) goto L_0x0054
            return r3
        L_0x0054:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: A5.C0002c.b(z5.s, c5.c):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [e5.g, m5.p] */
    public final g c(C0691h hVar, int i6, a aVar) {
        return new C0002c(this.f370v, hVar, i6, aVar);
    }

    public final String toString() {
        return "block[" + this.f369u + "] -> " + super.toString();
    }
}
