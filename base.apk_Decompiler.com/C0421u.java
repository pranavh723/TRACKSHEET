package T;

import A5.C0007h;
import Y4.l;
import c5.C0686c;
import e5.C2254g;
import m5.p;

/* renamed from: T.u  reason: case insensitive filesystem */
public final class C0421u extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public C0405d f5858r;

    /* renamed from: s  reason: collision with root package name */
    public int f5859s;

    /* renamed from: t  reason: collision with root package name */
    public /* synthetic */ Object f5860t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ P f5861u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0421u(P p6, C0686c cVar) {
        super(2, cVar);
        this.f5861u = p6;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        C0421u uVar = new C0421u(this.f5861u, cVar);
        uVar.f5860t = obj;
        return uVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0421u) create((C0007h) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006c, code lost:
        if (r4.emit(r12, r11) == r0) goto L_0x00c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0079, code lost:
        if ((r1 instanceof T.b0) != false) goto L_0x00c6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00c7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            d5.a r0 = d5.a.f19221r
            int r1 = r11.f5859s
            Y4.l r2 = Y4.l.f6971a
            r3 = 3
            r4 = 1
            T.P r5 = r11.f5861u
            r6 = 2
            r7 = 0
            if (r1 == 0) goto L_0x0033
            if (r1 == r4) goto L_0x002a
            if (r1 == r6) goto L_0x0020
            if (r1 != r3) goto L_0x0018
            w4.C2801C.A(r12)
            return r2
        L_0x0018:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0020:
            T.d r1 = r11.f5858r
            java.lang.Object r4 = r11.f5860t
            A5.h r4 = (A5.C0007h) r4
            w4.C2801C.A(r12)
            goto L_0x007c
        L_0x002a:
            java.lang.Object r1 = r11.f5860t
            A5.h r1 = (A5.C0007h) r1
            w4.C2801C.A(r12)
            r4 = r1
            goto L_0x0053
        L_0x0033:
            w4.C2801C.A(r12)
            java.lang.Object r12 = r11.f5860t
            A5.h r12 = (A5.C0007h) r12
            r11.f5860t = r12
            r11.f5859s = r4
            x5.t r1 = r5.f5722c
            c5.h r1 = r1.e()
            T.H r4 = new T.H
            r4.<init>(r5, r7)
            java.lang.Object r1 = x5.C2931v.y(r1, r4, r11)
            if (r1 != r0) goto L_0x0051
            goto L_0x00c5
        L_0x0051:
            r4 = r12
            r12 = r1
        L_0x0053:
            r1 = r12
            T.l0 r1 = (T.l0) r1
            boolean r12 = r1 instanceof T.C0405d
            if (r12 == 0) goto L_0x006f
            r12 = r1
            T.d r12 = (T.C0405d) r12
            java.lang.Object r12 = r12.f5772b
            r11.f5860t = r4
            r8 = r1
            T.d r8 = (T.C0405d) r8
            r11.f5858r = r8
            r11.f5859s = r6
            java.lang.Object r12 = r4.emit(r12, r11)
            if (r12 != r0) goto L_0x007c
            goto L_0x00c5
        L_0x006f:
            boolean r12 = r1 instanceof T.m0
            if (r12 != 0) goto L_0x00d1
            boolean r12 = r1 instanceof T.d0
            if (r12 != 0) goto L_0x00cc
            boolean r12 = r1 instanceof T.b0
            if (r12 == 0) goto L_0x007c
            goto L_0x00c6
        L_0x007c:
            T.Q r12 = r5.f5727h
            A5.K r12 = r12.f5731a
            T.o r8 = new T.o
            r8.<init>(r5, r7)
            A5.o r9 = new A5.o
            r10 = 0
            r9.<init>(r10, r8, r12)
            T.p r12 = new T.p
            r12.<init>(r6, r7)
            A5.o r6 = new A5.o
            r8 = 4
            r6.<init>(r8, r9, r12)
            T.q r12 = new T.q
            r12.<init>(r1, r7)
            A5.o r1 = new A5.o
            r8 = 3
            r1.<init>(r8, r6, r12)
            A5.D r12 = new A5.D
            r6 = 1
            r12.<init>(r6, r1)
            T.r r1 = new T.r
            r1.<init>((T.P) r5, (c5.C0686c) r7)
            A5.m r5 = new A5.m
            r5.<init>(r12, r1)
            r11.f5860t = r7
            r11.f5858r = r7
            r11.f5859s = r3
            boolean r12 = r4 instanceof A5.M
            if (r12 != 0) goto L_0x00c7
            java.lang.Object r12 = r5.collect(r4, r11)
            if (r12 != r0) goto L_0x00c2
            goto L_0x00c3
        L_0x00c2:
            r12 = r2
        L_0x00c3:
            if (r12 != r0) goto L_0x00c6
        L_0x00c5:
            return r0
        L_0x00c6:
            return r2
        L_0x00c7:
            A5.M r4 = (A5.M) r4
            java.lang.Throwable r12 = r4.f360r
            throw r12
        L_0x00cc:
            T.d0 r1 = (T.d0) r1
            java.lang.Throwable r12 = r1.f5774b
            throw r12
        L_0x00d1:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            r12.<init>(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: T.C0421u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
