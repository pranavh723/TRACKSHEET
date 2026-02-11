package o4;

import Y4.l;
import c5.C0686c;
import e5.C2254g;
import f3.C2274g;
import m5.p;
import s4.j;
import x5.C2929t;

/* renamed from: o4.Q  reason: case insensitive filesystem */
public final class C2523Q extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public C2508B f20955r;

    /* renamed from: s  reason: collision with root package name */
    public C2525T f20956s;

    /* renamed from: t  reason: collision with root package name */
    public C2521O f20957t;

    /* renamed from: u  reason: collision with root package name */
    public C2274g f20958u;

    /* renamed from: v  reason: collision with root package name */
    public C2519M f20959v;

    /* renamed from: w  reason: collision with root package name */
    public j f20960w;

    /* renamed from: x  reason: collision with root package name */
    public int f20961x;

    /* renamed from: y  reason: collision with root package name */
    public final /* synthetic */ C2525T f20962y;

    /* renamed from: z  reason: collision with root package name */
    public final /* synthetic */ C2519M f20963z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2523Q(C2525T t4, C2519M m6, C0686c cVar) {
        super(2, cVar);
        this.f20962y = t4;
        this.f20963z = m6;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2523Q(this.f20962y, this.f20963z, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2523Q) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0045, code lost:
        if (r2 == r0) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005a, code lost:
        if (r2 == r0) goto L_0x007e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00d3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r17
            d5.a r0 = d5.a.f19221r
            int r2 = r1.f20961x
            o4.T r3 = r1.f20962y
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 == r6) goto L_0x0036
            if (r2 == r5) goto L_0x0030
            if (r2 != r4) goto L_0x0028
            s4.j r0 = r1.f20960w
            o4.M r2 = r1.f20959v
            f3.g r3 = r1.f20958u
            o4.O r4 = r1.f20957t
            o4.T r5 = r1.f20956s
            o4.B r6 = r1.f20955r
            w4.C2801C.A(r18)
            r7 = r3
            r3 = r5
            r5 = r4
            r4 = r18
            goto L_0x0082
        L_0x0028:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0030:
            w4.C2801C.A(r18)
            r2 = r18
            goto L_0x005d
        L_0x0036:
            w4.C2801C.A(r18)
            r2 = r18
            goto L_0x0048
        L_0x003c:
            w4.C2801C.A(r18)
            r1.f20961x = r6
            java.lang.Object r2 = o4.C2525T.a(r3, r1)
            if (r2 != r0) goto L_0x0048
            goto L_0x007e
        L_0x0048:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x010f
            o4.w r2 = o4.C2508B.f20917c
            r1.f20961x = r5
            b4.e r5 = r3.f20971b
            java.lang.Object r2 = r2.a(r5, r1)
            if (r2 != r0) goto L_0x005d
            goto L_0x007e
        L_0x005d:
            r6 = r2
            o4.B r6 = (o4.C2508B) r6
            o4.O r2 = o4.C2521O.f20953a
            p4.c r5 = p4.C2588c.f21171a
            r1.f20955r = r6
            r1.f20956s = r3
            r1.f20957t = r2
            f3.g r7 = r3.f20970a
            r1.f20958u = r7
            o4.M r8 = r1.f20963z
            r1.f20959v = r8
            s4.j r9 = r3.f20972c
            r1.f20960w = r9
            r1.f20961x = r4
            java.lang.Object r4 = r5.b(r1)
            if (r4 != r0) goto L_0x007f
        L_0x007e:
            return r0
        L_0x007f:
            r5 = r2
            r2 = r8
            r0 = r9
        L_0x0082:
            java.util.Map r4 = (java.util.Map) r4
            java.lang.String r15 = r6.f20918a
            r5.getClass()
            java.lang.String r5 = "firebaseApp"
            n5.h.e(r5, r7)
            java.lang.String r5 = "sessionDetails"
            n5.h.e(r5, r2)
            java.lang.String r5 = "sessionsSettings"
            n5.h.e(r5, r0)
            java.lang.String r5 = "subscribers"
            n5.h.e(r5, r4)
            java.lang.String r5 = r6.f20919b
            java.lang.String r6 = "firebaseAuthenticationToken"
            n5.h.e(r6, r5)
            o4.N r6 = new o4.N
            o4.W r8 = new o4.W
            o4.k r14 = new o4.k
            p4.d r9 = p4.C2589d.f21174s
            java.lang.Object r9 = r4.get(r9)
            u3.h r9 = (u3.C2693h) r9
            o4.j r10 = o4.C2547j.COLLECTION_DISABLED
            o4.j r11 = o4.C2547j.COLLECTION_ENABLED
            o4.j r12 = o4.C2547j.COLLECTION_SDK_NOT_INSTALLED
            if (r9 != 0) goto L_0x00bc
            r9 = r12
            goto L_0x00c7
        L_0x00bc:
            u3.u r9 = r9.f21741a
            boolean r9 = r9.g()
            if (r9 == 0) goto L_0x00c6
            r9 = r11
            goto L_0x00c7
        L_0x00c6:
            r9 = r10
        L_0x00c7:
            p4.d r13 = p4.C2589d.f21173r
            java.lang.Object r4 = r4.get(r13)
            u3.h r4 = (u3.C2693h) r4
            if (r4 != 0) goto L_0x00d3
            r10 = r12
            goto L_0x00dc
        L_0x00d3:
            u3.u r4 = r4.f21741a
            boolean r4 = r4.g()
            if (r4 == 0) goto L_0x00dc
            r10 = r11
        L_0x00dc:
            double r11 = r0.a()
            r14.<init>(r9, r10, r11)
            java.lang.String r9 = r2.f20947a
            java.lang.String r10 = r2.f20948b
            int r11 = r2.f20949c
            long r12 = r2.f20950d
            r16 = r5
            r8.<init>(r9, r10, r11, r12, r14, r15, r16)
            o4.b r0 = o4.C2521O.a(r7)
            r6.<init>(r8, r0)
            int r0 = o4.C2525T.f20969g
            r3.getClass()
            java.lang.String r2 = "SessionFirelogPublisher"
            o4.l r0 = r3.f20973d     // Catch:{ RuntimeException -> 0x0109 }
            r0.a(r6)     // Catch:{ RuntimeException -> 0x0109 }
            java.lang.String r0 = "Successfully logged Session Start event."
            android.util.Log.d(r2, r0)     // Catch:{ RuntimeException -> 0x0109 }
            goto L_0x010f
        L_0x0109:
            r0 = move-exception
            java.lang.String r3 = "Error logging Session Start event to DataTransport: "
            android.util.Log.e(r2, r3, r0)
        L_0x010f:
            Y4.l r0 = Y4.l.f6971a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o4.C2523Q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
