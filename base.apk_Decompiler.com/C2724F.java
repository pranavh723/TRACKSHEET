package v0;

import A5.C0007h;
import n5.p;

/* renamed from: v0.F  reason: case insensitive filesystem */
public final class C2724F implements C0007h {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ p f21923r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0007h f21924s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String[] f21925t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ int[] f21926u;

    public C2724F(p pVar, C0007h hVar, String[] strArr, int[] iArr) {
        this.f21923r = pVar;
        this.f21924s = hVar;
        this.f21925t = strArr;
        this.f21926u = iArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0052, code lost:
        if (r6.emit(r15, r0) == r1) goto L_0x0098;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0096, code lost:
        if (r6.emit(r15, r0) == r1) goto L_0x0098;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object emit(int[] r14, c5.C0686c r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof v0.C2723E
            if (r0 == 0) goto L_0x0013
            r0 = r15
            v0.E r0 = (v0.C2723E) r0
            int r1 = r0.f21922v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f21922v = r1
            goto L_0x0018
        L_0x0013:
            v0.E r0 = new v0.E
            r0.<init>(r13, r15)
        L_0x0018:
            java.lang.Object r15 = r0.f21920t
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f21922v
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L_0x0037
            if (r2 == r3) goto L_0x002f
            if (r2 != r4) goto L_0x0027
            goto L_0x002f
        L_0x0027:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x002f:
            int[] r14 = r0.f21919s
            v0.F r0 = r0.f21918r
            w4.C2801C.A(r15)
            goto L_0x009a
        L_0x0037:
            w4.C2801C.A(r15)
            n5.p r15 = r13.f21923r
            java.lang.Object r2 = r15.f20840r
            java.lang.String[] r5 = r13.f21925t
            A5.h r6 = r13.f21924s
            if (r2 != 0) goto L_0x0055
            java.util.Set r15 = Z4.j.K(r5)
            r0.f21918r = r13
            r0.f21919s = r14
            r0.f21922v = r3
            java.lang.Object r15 = r6.emit(r15, r0)
            if (r15 != r1) goto L_0x0099
            goto L_0x0098
        L_0x0055:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r5.length
            r7 = 0
            r8 = r7
        L_0x005d:
            if (r7 >= r3) goto L_0x0082
            r9 = r5[r7]
            int r10 = r8 + 1
            java.lang.Object r11 = r15.f20840r
            if (r11 == 0) goto L_0x007a
            int[] r11 = (int[]) r11
            int[] r12 = r13.f21926u
            r8 = r12[r8]
            r11 = r11[r8]
            r8 = r14[r8]
            if (r11 == r8) goto L_0x0076
            r2.add(r9)
        L_0x0076:
            int r7 = r7 + 1
            r8 = r10
            goto L_0x005d
        L_0x007a:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "Required value was null."
            r14.<init>(r15)
            throw r14
        L_0x0082:
            boolean r15 = r2.isEmpty()
            if (r15 != 0) goto L_0x0099
            java.util.Set r15 = Z4.l.n0(r2)
            r0.f21918r = r13
            r0.f21919s = r14
            r0.f21922v = r4
            java.lang.Object r15 = r6.emit(r15, r0)
            if (r15 != r1) goto L_0x0099
        L_0x0098:
            return r1
        L_0x0099:
            r0 = r13
        L_0x009a:
            n5.p r15 = r0.f21923r
            r15.f20840r = r14
            Y4.l r14 = Y4.l.f6971a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.C2724F.emit(int[], c5.c):java.lang.Object");
    }
}
