package v;

import Y0.V;
import java.util.ArrayList;

/* renamed from: v.b  reason: case insensitive filesystem */
public class C2714b {

    /* renamed from: a  reason: collision with root package name */
    public C2718f f21871a = null;

    /* renamed from: b  reason: collision with root package name */
    public float f21872b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f21873c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final C2713a f21874d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f21875e = false;

    public C2714b(V v6) {
        this.f21874d = new C2713a(this, v6);
    }

    public final void a(C2715c cVar, int i6) {
        this.f21874d.g(cVar.j(i6), 1.0f);
        this.f21874d.g(cVar.j(i6), -1.0f);
    }

    public final void b(C2718f fVar, C2718f fVar2, C2718f fVar3, int i6) {
        boolean z3 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z3 = true;
            }
            this.f21872b = (float) i6;
        }
        if (!z3) {
            this.f21874d.g(fVar, -1.0f);
            this.f21874d.g(fVar2, 1.0f);
            this.f21874d.g(fVar3, 1.0f);
            return;
        }
        this.f21874d.g(fVar, 1.0f);
        this.f21874d.g(fVar2, -1.0f);
        this.f21874d.g(fVar3, -1.0f);
    }

    public final void c(C2718f fVar, C2718f fVar2, C2718f fVar3, int i6) {
        boolean z3 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z3 = true;
            }
            this.f21872b = (float) i6;
        }
        if (!z3) {
            this.f21874d.g(fVar, -1.0f);
            this.f21874d.g(fVar2, 1.0f);
            this.f21874d.g(fVar3, -1.0f);
            return;
        }
        this.f21874d.g(fVar, 1.0f);
        this.f21874d.g(fVar2, -1.0f);
        this.f21874d.g(fVar3, 1.0f);
    }

    public C2718f d(boolean[] zArr) {
        return f(zArr, (C2718f) null);
    }

    public boolean e() {
        if (this.f21871a == null && this.f21872b == 0.0f && this.f21874d.d() == 0) {
            return true;
        }
        return false;
    }

    public final C2718f f(boolean[] zArr, C2718f fVar) {
        int i6;
        int d6 = this.f21874d.d();
        C2718f fVar2 = null;
        float f6 = 0.0f;
        for (int i7 = 0; i7 < d6; i7++) {
            float f7 = this.f21874d.f(i7);
            if (f7 < 0.0f) {
                C2718f e4 = this.f21874d.e(i7);
                if ((zArr == null || !zArr[e4.f21901s]) && e4 != fVar && (((i6 = e4.f21899C) == 3 || i6 == 4) && f7 < f6)) {
                    f6 = f7;
                    fVar2 = e4;
                }
            }
        }
        return fVar2;
    }

    public final void g(C2718f fVar) {
        C2718f fVar2 = this.f21871a;
        if (fVar2 != null) {
            this.f21874d.g(fVar2, -1.0f);
            this.f21871a.f21902t = -1;
            this.f21871a = null;
        }
        float h6 = this.f21874d.h(fVar, true) * -1.0f;
        this.f21871a = fVar;
        if (h6 != 1.0f) {
            this.f21872b /= h6;
            C2713a aVar = this.f21874d;
            int i6 = aVar.f21869h;
            int i7 = 0;
            while (i6 != -1 && i7 < aVar.f21862a) {
                float[] fArr = aVar.f21868g;
                fArr[i6] = fArr[i6] / h6;
                i6 = aVar.f21867f[i6];
                i7++;
            }
        }
    }

    public final void h(C2715c cVar, C2718f fVar, boolean z3) {
        if (fVar != null && fVar.f21905w) {
            float c2 = this.f21874d.c(fVar);
            this.f21872b = (fVar.f21904v * c2) + this.f21872b;
            this.f21874d.h(fVar, z3);
            if (z3) {
                fVar.b(this);
            }
            if (this.f21874d.d() == 0) {
                this.f21875e = true;
                cVar.f21878a = true;
            }
        }
    }

    public void i(C2715c cVar, C2714b bVar, boolean z3) {
        C2713a aVar = this.f21874d;
        aVar.getClass();
        float c2 = aVar.c(bVar.f21871a);
        aVar.h(bVar.f21871a, z3);
        C2713a aVar2 = bVar.f21874d;
        int d6 = aVar2.d();
        for (int i6 = 0; i6 < d6; i6++) {
            C2718f e4 = aVar2.e(i6);
            aVar.a(e4, aVar2.c(e4) * c2, z3);
        }
        this.f21872b = (bVar.f21872b * c2) + this.f21872b;
        if (z3) {
            bVar.f21871a.b(this);
        }
        if (this.f21871a != null && this.f21874d.d() == 0) {
            this.f21875e = true;
            cVar.f21878a = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0047, code lost:
        r7 = r10.f21874d.f(r4);
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0081  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r10 = this;
            v.f r0 = r10.f21871a
            if (r0 != 0) goto L_0x0007
            java.lang.String r0 = "0"
            goto L_0x0017
        L_0x0007:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            v.f r1 = r10.f21871a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L_0x0017:
            java.lang.String r1 = " = "
            java.lang.String r0 = n.C2477s.d(r0, r1)
            float r1 = r10.f21872b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0035
            java.lang.StringBuilder r0 = v.C2717e.c(r0)
            float r1 = r10.f21872b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r3
            goto L_0x0036
        L_0x0035:
            r1 = r4
        L_0x0036:
            v.a r5 = r10.f21874d
            int r5 = r5.d()
        L_0x003c:
            if (r4 >= r5) goto L_0x009c
            v.a r6 = r10.f21874d
            v.f r6 = r6.e(r4)
            if (r6 != 0) goto L_0x0047
            goto L_0x0099
        L_0x0047:
            v.a r7 = r10.f21874d
            float r7 = r7.f(r4)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L_0x0052
            goto L_0x0099
        L_0x0052:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L_0x0066
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x0076
            java.lang.String r1 = "- "
            java.lang.String r0 = n.C2477s.d(r0, r1)
        L_0x0064:
            float r7 = r7 * r9
            goto L_0x0076
        L_0x0066:
            if (r8 <= 0) goto L_0x006f
            java.lang.String r1 = " + "
            java.lang.String r0 = n.C2477s.d(r0, r1)
            goto L_0x0076
        L_0x006f:
            java.lang.String r1 = " - "
            java.lang.String r0 = n.C2477s.d(r0, r1)
            goto L_0x0064
        L_0x0076:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0081
            java.lang.String r0 = n.C2477s.d(r0, r6)
            goto L_0x0098
        L_0x0081:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L_0x0098:
            r1 = r3
        L_0x0099:
            int r4 = r4 + 1
            goto L_0x003c
        L_0x009c:
            if (r1 != 0) goto L_0x00a4
            java.lang.String r1 = "0.0"
            java.lang.String r0 = n.C2477s.d(r0, r1)
        L_0x00a4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v.C2714b.toString():java.lang.String");
    }
}
