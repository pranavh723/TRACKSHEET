package A5;

import B5.A;
import C5.b;
import T.C0418q;
import Y0.C0466i;
import c5.C0686c;
import c5.C0691h;
import n5.n;
import n5.p;
import v0.y;

/* renamed from: A5.e  reason: case insensitive filesystem */
public final class C0004e implements C0007h {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f374r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final Object f375s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f376t;

    /* renamed from: u  reason: collision with root package name */
    public final Object f377u;

    public C0004e(C0005f fVar, p pVar, C0007h hVar) {
        this.f376t = fVar;
        this.f377u = pVar;
        this.f375s = hVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object emit(java.lang.Object r8, c5.C0686c r9) {
        /*
            r7 = this;
            int r0 = r7.f374r
            switch(r0) {
                case 0: goto L_0x0108;
                case 1: goto L_0x007e;
                case 2: goto L_0x0068;
                default: goto L_0x0005;
            }
        L_0x0005:
            boolean r0 = r9 instanceof x0.j
            if (r0 == 0) goto L_0x0018
            r0 = r9
            x0.j r0 = (x0.j) r0
            int r1 = r0.f22536s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0018
            int r1 = r1 - r2
            r0.f22536s = r1
            goto L_0x001d
        L_0x0018:
            x0.j r0 = new x0.j
            r0.<init>(r7, r9)
        L_0x001d:
            java.lang.Object r9 = r0.f22535r
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f22536s
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 == r4) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            w4.C2801C.A(r9)
            goto L_0x0065
        L_0x002f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0037:
            A5.h r8 = r0.f22537t
            w4.C2801C.A(r9)
            goto L_0x0059
        L_0x003d:
            w4.C2801C.A(r9)
            java.util.Set r8 = (java.util.Set) r8
            java.lang.Object r8 = r7.f375s
            A5.h r8 = (A5.C0007h) r8
            r0.f22537t = r8
            r0.f22536s = r4
            java.lang.Object r9 = r7.f376t
            v0.y r9 = (v0.y) r9
            java.lang.Object r2 = r7.f377u
            Y0.i r2 = (Y0.C0466i) r2
            java.lang.Object r9 = P5.d.y(r9, r4, r2, r0)
            if (r9 != r1) goto L_0x0059
            goto L_0x0067
        L_0x0059:
            r2 = 0
            r0.f22537t = r2
            r0.f22536s = r3
            java.lang.Object r8 = r8.emit(r9, r0)
            if (r8 != r1) goto L_0x0065
            goto L_0x0067
        L_0x0065:
            Y4.l r1 = Y4.l.f6971a
        L_0x0067:
            return r1
        L_0x0068:
            java.lang.Object r0 = r7.f376t
            c5.h r0 = (c5.C0691h) r0
            java.lang.Object r1 = r7.f377u
            java.lang.Object r2 = r7.f375s
            B5.A r2 = (B5.A) r2
            java.lang.Object r8 = B5.c.b(r0, r8, r1, r2, r9)
            d5.a r9 = d5.a.f19221r
            if (r8 != r9) goto L_0x007b
            goto L_0x007d
        L_0x007b:
            Y4.l r8 = Y4.l.f6971a
        L_0x007d:
            return r8
        L_0x007e:
            boolean r0 = r9 instanceof A5.u
            if (r0 == 0) goto L_0x0091
            r0 = r9
            A5.u r0 = (A5.u) r0
            int r1 = r0.f432v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0091
            int r1 = r1 - r2
            r0.f432v = r1
            goto L_0x0096
        L_0x0091:
            A5.u r0 = new A5.u
            r0.<init>(r7, r9)
        L_0x0096:
            java.lang.Object r9 = r0.f430t
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f432v
            Y4.l r3 = Y4.l.f6971a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x00be
            if (r2 == r6) goto L_0x00a9
            if (r2 == r5) goto L_0x00b6
            if (r2 != r4) goto L_0x00ae
        L_0x00a9:
            w4.C2801C.A(r9)
        L_0x00ac:
            r1 = r3
            goto L_0x0107
        L_0x00ae:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x00b6:
            java.lang.Object r8 = r0.f429s
            A5.e r2 = r0.f428r
            w4.C2801C.A(r9)
            goto L_0x00e8
        L_0x00be:
            w4.C2801C.A(r9)
            java.lang.Object r9 = r7.f376t
            n5.n r9 = (n5.n) r9
            boolean r9 = r9.f20838r
            if (r9 == 0) goto L_0x00d6
            r0.f432v = r6
            java.lang.Object r9 = r7.f375s
            A5.h r9 = (A5.C0007h) r9
            java.lang.Object r8 = r9.emit(r8, r0)
            if (r8 != r1) goto L_0x00ac
            goto L_0x0107
        L_0x00d6:
            r0.f428r = r7
            r0.f429s = r8
            r0.f432v = r5
            java.lang.Object r9 = r7.f377u
            T.q r9 = (T.C0418q) r9
            java.lang.Object r9 = r9.invoke(r8, r0)
            if (r9 != r1) goto L_0x00e7
            goto L_0x0107
        L_0x00e7:
            r2 = r7
        L_0x00e8:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L_0x00ac
            java.lang.Object r9 = r2.f376t
            n5.n r9 = (n5.n) r9
            r9.f20838r = r6
            r9 = 0
            r0.f428r = r9
            r0.f429s = r9
            r0.f432v = r4
            java.lang.Object r9 = r2.f375s
            A5.h r9 = (A5.C0007h) r9
            java.lang.Object r8 = r9.emit(r8, r0)
            if (r8 != r1) goto L_0x00ac
        L_0x0107:
            return r1
        L_0x0108:
            boolean r0 = r9 instanceof A5.C0003d
            if (r0 == 0) goto L_0x011b
            r0 = r9
            A5.d r0 = (A5.C0003d) r0
            int r1 = r0.f373t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x011b
            int r1 = r1 - r2
            r0.f373t = r1
            goto L_0x0120
        L_0x011b:
            A5.d r0 = new A5.d
            r0.<init>(r7, r9)
        L_0x0120:
            java.lang.Object r9 = r0.f371r
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f373t
            Y4.l r3 = Y4.l.f6971a
            r4 = 1
            if (r2 == 0) goto L_0x013a
            if (r2 != r4) goto L_0x0132
            w4.C2801C.A(r9)
        L_0x0130:
            r1 = r3
            goto L_0x0162
        L_0x0132:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x013a:
            w4.C2801C.A(r9)
            java.lang.Object r9 = r7.f376t
            A5.f r9 = (A5.C0005f) r9
            r9.getClass()
            java.lang.Object r9 = r7.f377u
            n5.p r9 = (n5.p) r9
            java.lang.Object r2 = r9.f20840r
            C3.a r5 = B5.c.f1458b
            if (r2 == r5) goto L_0x0154
            boolean r2 = n5.h.a(r2, r8)
            if (r2 != 0) goto L_0x0130
        L_0x0154:
            r9.f20840r = r8
            r0.f373t = r4
            java.lang.Object r9 = r7.f375s
            A5.h r9 = (A5.C0007h) r9
            java.lang.Object r8 = r9.emit(r8, r0)
            if (r8 != r1) goto L_0x0130
        L_0x0162:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: A5.C0004e.emit(java.lang.Object, c5.c):java.lang.Object");
    }

    public C0004e(C0007h hVar, y yVar, C0466i iVar) {
        this.f375s = hVar;
        this.f376t = yVar;
        this.f377u = iVar;
    }

    public C0004e(n nVar, C0007h hVar, C0418q qVar) {
        this.f376t = nVar;
        this.f375s = hVar;
        this.f377u = qVar;
    }

    public C0004e(C0007h hVar, C0691h hVar2) {
        this.f376t = hVar2;
        this.f377u = b.m(hVar2);
        this.f375s = new A(hVar, (C0686c) null);
    }
}
