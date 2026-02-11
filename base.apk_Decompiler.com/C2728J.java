package v0;

import Y4.l;
import c5.C0686c;
import e5.C2254g;
import m5.p;

/* renamed from: v0.J  reason: case insensitive filesystem */
public final class C2728J extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f21940r;

    /* renamed from: s  reason: collision with root package name */
    public /* synthetic */ Object f21941s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Q f21942t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2728J(Q q6, C0686c cVar) {
        super(2, cVar);
        this.f21942t = q6;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        C2728J j = new C2728J(this.f21942t, cVar);
        j.f21941s = obj;
        return j;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2728J) create((C2720B) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: v0.B} */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0032, code lost:
        if (r8 == r0) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0050, code lost:
        if (r8 == r0) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0052, code lost:
        return r0;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            d5.a r0 = d5.a.f19221r
            int r1 = r7.f21940r
            Z4.v r2 = Z4.v.f7152r
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0022
            if (r1 == r4) goto L_0x001a
            if (r1 != r3) goto L_0x0012
            w4.C2801C.A(r8)     // Catch:{ SQLException -> 0x0056 }
            goto L_0x0053
        L_0x0012:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x001a:
            java.lang.Object r1 = r7.f21941s
            v0.B r1 = (v0.C2720B) r1
            w4.C2801C.A(r8)
            goto L_0x0035
        L_0x0022:
            w4.C2801C.A(r8)
            java.lang.Object r8 = r7.f21941s
            r1 = r8
            v0.B r1 = (v0.C2720B) r1
            r7.f21941s = r1
            r7.f21940r = r4
            java.lang.Object r8 = r1.d(r7)
            if (r8 != r0) goto L_0x0035
            goto L_0x0052
        L_0x0035:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x003e
            goto L_0x0056
        L_0x003e:
            v0.A r8 = v0.C2719A.f21910s     // Catch:{ SQLException -> 0x0056 }
            v0.I r4 = new v0.I     // Catch:{ SQLException -> 0x0056 }
            v0.Q r5 = r7.f21942t     // Catch:{ SQLException -> 0x0056 }
            r6 = 0
            r4.<init>(r5, r6)     // Catch:{ SQLException -> 0x0056 }
            r7.f21941s = r6     // Catch:{ SQLException -> 0x0056 }
            r7.f21940r = r3     // Catch:{ SQLException -> 0x0056 }
            java.lang.Object r8 = r1.c(r8, r4, r7)     // Catch:{ SQLException -> 0x0056 }
            if (r8 != r0) goto L_0x0053
        L_0x0052:
            return r0
        L_0x0053:
            java.util.Set r8 = (java.util.Set) r8     // Catch:{ SQLException -> 0x0056 }
            return r8
        L_0x0056:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.C2728J.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
