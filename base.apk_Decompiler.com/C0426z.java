package T;

import Y4.l;
import c5.C0686c;
import e5.C2254g;
import m5.p;
import x5.C2929t;

/* renamed from: T.z  reason: case insensitive filesystem */
public final class C0426z extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f5880r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ P f5881s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0426z(P p6, C0686c cVar) {
        super(2, cVar);
        this.f5881s = p6;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C0426z(this.f5881s, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0426z) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0033, code lost:
        if (r7 == r0) goto L_0x004e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            d5.a r0 = d5.a.f19221r
            int r1 = r6.f5880r
            Y4.l r2 = Y4.l.f6971a
            T.P r3 = r6.f5881s
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x0020
            if (r1 == r5) goto L_0x001c
            if (r1 != r4) goto L_0x0014
            w4.C2801C.A(r7)
            return r2
        L_0x0014:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001c:
            w4.C2801C.A(r7)
            goto L_0x0036
        L_0x0020:
            w4.C2801C.A(r7)
            r6.f5880r = r5
            com.google.firebase.messaging.u r7 = r3.f5728i
            java.lang.Object r7 = r7.f18909t
            x5.m r7 = (x5.C2923m) r7
            java.lang.Object r7 = r7.c0(r6)
            if (r7 != r0) goto L_0x0032
            goto L_0x0033
        L_0x0032:
            r7 = r2
        L_0x0033:
            if (r7 != r0) goto L_0x0036
            goto L_0x004e
        L_0x0036:
            T.k0 r7 = r3.g()
            A5.D r7 = r7.f5824c
            A5.g r7 = A5.H.d(r7)
            Q0.a r1 = new Q0.a
            r5 = 1
            r1.<init>(r5, r3)
            r6.f5880r = r4
            java.lang.Object r7 = r7.collect(r1, r6)
            if (r7 != r0) goto L_0x004f
        L_0x004e:
            return r0
        L_0x004f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: T.C0426z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
