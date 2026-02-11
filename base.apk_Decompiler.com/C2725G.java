package v0;

import A5.C0007h;
import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;

/* renamed from: v0.G  reason: case insensitive filesystem */
public final class C2725G extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f21927r;

    /* renamed from: s  reason: collision with root package name */
    public /* synthetic */ Object f21928s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Q f21929t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ int[] f21930u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ String[] f21931v;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2725G(Q q6, int[] iArr, String[] strArr, C0686c cVar) {
        super(2, cVar);
        this.f21929t = q6;
        this.f21930u = iArr;
        this.f21931v = strArr;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        C2725G g6 = new C2725G(this.f21929t, this.f21930u, this.f21931v, cVar);
        g6.f21928s = obj;
        return g6;
    }

    public final Object invoke(Object obj, Object obj2) {
        ((C2725G) create((C0007h) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
        return a.f19221r;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, n5.p] */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0065, code lost:
        if (x5.C2931v.y((c5.C0691h) r11, r6, r10) == r0) goto L_0x0067;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            d5.a r0 = d5.a.f19221r
            int r1 = r10.f21927r
            int[] r2 = r10.f21930u
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            v0.Q r7 = r10.f21929t
            if (r1 == 0) goto L_0x0037
            if (r1 == r6) goto L_0x002f
            if (r1 == r5) goto L_0x0027
            if (r1 == r4) goto L_0x001c
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x001c:
            w4.C2801C.A(r11)     // Catch:{ all -> 0x0025 }
            H0.c r11 = new H0.c     // Catch:{ all -> 0x0025 }
            r11.<init>()     // Catch:{ all -> 0x0025 }
            throw r11     // Catch:{ all -> 0x0025 }
        L_0x0025:
            r11 = move-exception
            goto L_0x007f
        L_0x0027:
            java.lang.Object r1 = r10.f21928s
            A5.h r1 = (A5.C0007h) r1
            w4.C2801C.A(r11)
            goto L_0x0068
        L_0x002f:
            java.lang.Object r1 = r10.f21928s
            A5.h r1 = (A5.C0007h) r1
            w4.C2801C.A(r11)
            goto L_0x0056
        L_0x0037:
            w4.C2801C.A(r11)
            java.lang.Object r11 = r10.f21928s
            A5.h r11 = (A5.C0007h) r11
            B2.k0 r1 = r7.f21989h
            boolean r1 = r1.g(r2)
            if (r1 == 0) goto L_0x0069
            androidx.work.impl.WorkDatabase_Impl r1 = r7.f21982a
            r10.f21928s = r11
            r10.f21927r = r6
            c5.h r1 = P5.d.o(r1, r10)
            if (r1 != r0) goto L_0x0053
            goto L_0x0067
        L_0x0053:
            r9 = r1
            r1 = r11
            r11 = r9
        L_0x0056:
            c5.h r11 = (c5.C0691h) r11
            v0.D r6 = new v0.D
            r6.<init>(r7, r3)
            r10.f21928s = r1
            r10.f21927r = r5
            java.lang.Object r11 = x5.C2931v.y(r11, r6, r10)
            if (r11 != r0) goto L_0x0068
        L_0x0067:
            return r0
        L_0x0068:
            r11 = r1
        L_0x0069:
            n5.p r1 = new n5.p     // Catch:{ all -> 0x0025 }
            r1.<init>()     // Catch:{ all -> 0x0025 }
            T.Q r5 = r7.f21990i     // Catch:{ all -> 0x0025 }
            v0.F r6 = new v0.F     // Catch:{ all -> 0x0025 }
            java.lang.String[] r8 = r10.f21931v     // Catch:{ all -> 0x0025 }
            r6.<init>(r1, r11, r8, r2)     // Catch:{ all -> 0x0025 }
            r10.f21928s = r3     // Catch:{ all -> 0x0025 }
            r10.f21927r = r4     // Catch:{ all -> 0x0025 }
            r5.a(r6, r10)     // Catch:{ all -> 0x0025 }
            return r0
        L_0x007f:
            B2.k0 r0 = r7.f21989h
            r0.h(r2)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.C2725G.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
