package x0;

import Y4.l;
import c5.C0686c;
import e5.C2254g;
import m5.p;
import x5.C2923m;
import x5.C2929t;

public final class w extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f22589r;

    /* renamed from: s  reason: collision with root package name */
    public /* synthetic */ Object f22590s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C2923m f22591t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C2254g f22592u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w(C2923m mVar, p pVar, C0686c cVar) {
        super(2, cVar);
        this.f22591t = mVar;
        this.f22592u = (C2254g) pVar;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [e5.g, m5.p] */
    public final C0686c create(Object obj, C0686c cVar) {
        w wVar = new w(this.f22591t, this.f22592u, cVar);
        wVar.f22590s = obj;
        return wVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((w) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [e5.g, m5.p] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            d5.a r0 = d5.a.f19221r
            int r1 = r4.f22589r
            r2 = 1
            if (r1 == 0) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            java.lang.Object r0 = r4.f22590s
            x5.l r0 = (x5.C2922l) r0
            w4.C2801C.A(r5)     // Catch:{ all -> 0x0011 }
            goto L_0x0039
        L_0x0011:
            r5 = move-exception
            goto L_0x0035
        L_0x0013:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x001b:
            w4.C2801C.A(r5)
            java.lang.Object r5 = r4.f22590s
            x5.t r5 = (x5.C2929t) r5
            x5.m r1 = r4.f22591t
            e5.g r3 = r4.f22592u
            r4.f22590s = r1     // Catch:{ all -> 0x0033 }
            r4.f22589r = r2     // Catch:{ all -> 0x0033 }
            java.lang.Object r5 = r3.invoke(r5, r4)     // Catch:{ all -> 0x0033 }
            if (r5 != r0) goto L_0x0031
            return r0
        L_0x0031:
            r0 = r1
            goto L_0x0039
        L_0x0033:
            r5 = move-exception
            r0 = r1
        L_0x0035:
            Y4.h r5 = w4.C2801C.o(r5)
        L_0x0039:
            java.lang.Throwable r1 = Y4.i.a(r5)
            x5.m r0 = (x5.C2923m) r0
            if (r1 != 0) goto L_0x0045
            r0.N(r5)
            goto L_0x0051
        L_0x0045:
            r0.getClass()
            x5.o r5 = new x5.o
            r2 = 0
            r5.<init>(r1, r2)
            r0.N(r5)
        L_0x0051:
            Y4.l r5 = Y4.l.f6971a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
