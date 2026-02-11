package v;

import M.b;
import Y0.V;
import java.util.Arrays;
import u3.C2694i;
import x.C2847c;

/* renamed from: v.c  reason: case insensitive filesystem */
public final class C2715c {

    /* renamed from: p  reason: collision with root package name */
    public static boolean f21876p = false;

    /* renamed from: q  reason: collision with root package name */
    public static int f21877q = 1000;

    /* renamed from: a  reason: collision with root package name */
    public boolean f21878a;

    /* renamed from: b  reason: collision with root package name */
    public int f21879b;

    /* renamed from: c  reason: collision with root package name */
    public final C2716d f21880c;

    /* renamed from: d  reason: collision with root package name */
    public int f21881d;

    /* renamed from: e  reason: collision with root package name */
    public int f21882e;

    /* renamed from: f  reason: collision with root package name */
    public C2714b[] f21883f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f21884g;

    /* renamed from: h  reason: collision with root package name */
    public boolean[] f21885h;

    /* renamed from: i  reason: collision with root package name */
    public int f21886i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public int f21887k;

    /* renamed from: l  reason: collision with root package name */
    public final V f21888l;

    /* renamed from: m  reason: collision with root package name */
    public C2718f[] f21889m;

    /* renamed from: n  reason: collision with root package name */
    public int f21890n;

    /* renamed from: o  reason: collision with root package name */
    public C2714b f21891o;

    /* JADX WARNING: type inference failed for: r1v2, types: [v.b, v.d] */
    public C2715c() {
        this.f21878a = false;
        this.f21879b = 0;
        this.f21881d = 32;
        this.f21882e = 32;
        this.f21883f = null;
        this.f21884g = false;
        this.f21885h = new boolean[32];
        this.f21886i = 1;
        this.j = 0;
        this.f21887k = 32;
        this.f21889m = new C2718f[f21877q];
        this.f21890n = 0;
        this.f21883f = new C2714b[32];
        s();
        V v6 = new V(18, false);
        v6.f6797s = new b();
        v6.f6798t = new b();
        v6.f6799u = new C2718f[32];
        this.f21888l = v6;
        ? bVar = new C2714b(v6);
        bVar.f21892f = new C2718f[128];
        bVar.f21893g = new C2718f[128];
        bVar.f21894h = 0;
        bVar.f21895i = new C2694i((C2716d) bVar);
        this.f21880c = bVar;
        this.f21891o = new C2714b(v6);
    }

    public static int n(Object obj) {
        C2718f fVar = ((C2847c) obj).f22410i;
        if (fVar != null) {
            return (int) (fVar.f21904v + 0.5f);
        }
        return 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: v.f} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final v.C2718f a(int r6) {
        /*
            r5 = this;
            Y0.V r0 = r5.f21888l
            java.lang.Object r0 = r0.f6798t
            M.b r0 = (M.b) r0
            int r1 = r0.f2839b
            r2 = 0
            if (r1 <= 0) goto L_0x0016
            int r1 = r1 + -1
            java.lang.Object[] r3 = r0.f2838a
            r4 = r3[r1]
            r3[r1] = r2
            r0.f2839b = r1
            r2 = r4
        L_0x0016:
            v.f r2 = (v.C2718f) r2
            if (r2 != 0) goto L_0x0022
            v.f r2 = new v.f
            r2.<init>(r6)
            r2.f21899C = r6
            goto L_0x0027
        L_0x0022:
            r2.c()
            r2.f21899C = r6
        L_0x0027:
            int r6 = r5.f21890n
            int r0 = f21877q
            if (r6 < r0) goto L_0x003b
            int r0 = r0 * 2
            f21877q = r0
            v.f[] r6 = r5.f21889m
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
            v.f[] r6 = (v.C2718f[]) r6
            r5.f21889m = r6
        L_0x003b:
            v.f[] r6 = r5.f21889m
            int r0 = r5.f21890n
            int r1 = r0 + 1
            r5.f21890n = r1
            r6[r0] = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: v.C2715c.a(int):v.f");
    }

    public final void b(C2718f fVar, C2718f fVar2, int i6, float f6, C2718f fVar3, C2718f fVar4, int i7, int i8) {
        C2714b l5 = l();
        if (fVar2 == fVar3) {
            l5.f21874d.g(fVar, 1.0f);
            l5.f21874d.g(fVar4, 1.0f);
            l5.f21874d.g(fVar2, -2.0f);
        } else if (f6 == 0.5f) {
            l5.f21874d.g(fVar, 1.0f);
            l5.f21874d.g(fVar2, -1.0f);
            l5.f21874d.g(fVar3, -1.0f);
            l5.f21874d.g(fVar4, 1.0f);
            if (i6 > 0 || i7 > 0) {
                l5.f21872b = (float) ((-i6) + i7);
            }
        } else if (f6 <= 0.0f) {
            l5.f21874d.g(fVar, -1.0f);
            l5.f21874d.g(fVar2, 1.0f);
            l5.f21872b = (float) i6;
        } else if (f6 >= 1.0f) {
            l5.f21874d.g(fVar4, -1.0f);
            l5.f21874d.g(fVar3, 1.0f);
            l5.f21872b = (float) (-i7);
        } else {
            float f7 = 1.0f - f6;
            l5.f21874d.g(fVar, f7 * 1.0f);
            l5.f21874d.g(fVar2, f7 * -1.0f);
            l5.f21874d.g(fVar3, -1.0f * f6);
            l5.f21874d.g(fVar4, 1.0f * f6);
            if (i6 > 0 || i7 > 0) {
                l5.f21872b = (((float) i7) * f6) + (((float) (-i6)) * f7);
            }
        }
        if (i8 != 8) {
            l5.a(this, i8);
        }
        c(l5);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00d3, code lost:
        if (r4.f21898B <= 1) goto L_0x00e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00e0, code lost:
        if (r4.f21898B <= 1) goto L_0x00e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00f5, code lost:
        if (r4.f21898B <= 1) goto L_0x010b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0102, code lost:
        if (r4.f21898B <= 1) goto L_0x010b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01b3  */
    /* JADX WARNING: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(v.C2714b r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r0.j
            r3 = 1
            int r2 = r2 + r3
            int r4 = r0.f21887k
            if (r2 >= r4) goto L_0x0013
            int r2 = r0.f21886i
            int r2 = r2 + r3
            int r4 = r0.f21882e
            if (r2 < r4) goto L_0x0016
        L_0x0013:
            r0.o()
        L_0x0016:
            boolean r2 = r1.f21875e
            if (r2 != 0) goto L_0x01be
            v.b[] r2 = r0.f21883f
            int r2 = r2.length
            r5 = -1
            if (r2 != 0) goto L_0x0021
            goto L_0x007d
        L_0x0021:
            r2 = 0
        L_0x0022:
            if (r2 != 0) goto L_0x006d
            v.a r6 = r1.f21874d
            int r6 = r6.d()
            r7 = 0
        L_0x002b:
            java.util.ArrayList r8 = r1.f21873c
            if (r7 >= r6) goto L_0x0044
            v.a r9 = r1.f21874d
            v.f r9 = r9.e(r7)
            int r10 = r9.f21902t
            if (r10 != r5) goto L_0x003e
            boolean r10 = r9.f21905w
            if (r10 != 0) goto L_0x003e
            goto L_0x0041
        L_0x003e:
            r8.add(r9)
        L_0x0041:
            int r7 = r7 + 1
            goto L_0x002b
        L_0x0044:
            int r6 = r8.size()
            if (r6 <= 0) goto L_0x006b
            r7 = 0
        L_0x004b:
            if (r7 >= r6) goto L_0x0067
            java.lang.Object r9 = r8.get(r7)
            v.f r9 = (v.C2718f) r9
            boolean r10 = r9.f21905w
            if (r10 == 0) goto L_0x005b
            r1.h(r0, r9, r3)
            goto L_0x0064
        L_0x005b:
            v.b[] r10 = r0.f21883f
            int r9 = r9.f21902t
            r9 = r10[r9]
            r1.i(r0, r9, r3)
        L_0x0064:
            int r7 = r7 + 1
            goto L_0x004b
        L_0x0067:
            r8.clear()
            goto L_0x0022
        L_0x006b:
            r2 = r3
            goto L_0x0022
        L_0x006d:
            v.f r2 = r1.f21871a
            if (r2 == 0) goto L_0x007d
            v.a r2 = r1.f21874d
            int r2 = r2.d()
            if (r2 != 0) goto L_0x007d
            r1.f21875e = r3
            r0.f21878a = r3
        L_0x007d:
            boolean r2 = r1.e()
            if (r2 == 0) goto L_0x0085
            goto L_0x01c4
        L_0x0085:
            float r2 = r1.f21872b
            r6 = 0
            int r7 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r7 >= 0) goto L_0x00ad
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r2 = r2 * r7
            r1.f21872b = r2
            v.a r2 = r1.f21874d
            int r7 = r2.f21869h
            r8 = 0
        L_0x0096:
            r9 = -1
            if (r7 == r9) goto L_0x00ad
            int r9 = r2.f21862a
            if (r8 >= r9) goto L_0x00ad
            float[] r9 = r2.f21868g
            r10 = r9[r7]
            r11 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r10 = r10 * r11
            r9[r7] = r10
            int[] r9 = r2.f21867f
            r7 = r9[r7]
            int r8 = r8 + 1
            goto L_0x0096
        L_0x00ad:
            v.a r2 = r1.f21874d
            int r2 = r2.d()
            r7 = 0
            r11 = r6
            r13 = r11
            r9 = r7
            r10 = r9
            r8 = 0
            r12 = 0
            r14 = 0
        L_0x00bb:
            if (r8 >= r2) goto L_0x0112
            v.a r15 = r1.f21874d
            float r15 = r15.f(r8)
            v.a r4 = r1.f21874d
            v.f r4 = r4.e(r8)
            r16 = r6
            int r6 = r4.f21899C
            if (r6 != r3) goto L_0x00eb
            if (r9 != 0) goto L_0x00da
            int r6 = r4.f21898B
            if (r6 > r3) goto L_0x00d6
            goto L_0x00e9
        L_0x00d6:
            r12 = 0
        L_0x00d7:
            r9 = r4
            r11 = r15
            goto L_0x010d
        L_0x00da:
            int r6 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r6 <= 0) goto L_0x00e3
            int r6 = r4.f21898B
            if (r6 > r3) goto L_0x00d6
            goto L_0x00e9
        L_0x00e3:
            if (r12 != 0) goto L_0x010d
            int r6 = r4.f21898B
            if (r6 > r3) goto L_0x010d
        L_0x00e9:
            r12 = r3
            goto L_0x00d7
        L_0x00eb:
            if (r9 != 0) goto L_0x010d
            int r6 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
            if (r6 >= 0) goto L_0x010d
            if (r10 != 0) goto L_0x00fc
            int r6 = r4.f21898B
            if (r6 > r3) goto L_0x00f8
            goto L_0x010b
        L_0x00f8:
            r14 = 0
        L_0x00f9:
            r10 = r4
            r13 = r15
            goto L_0x010d
        L_0x00fc:
            int r6 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r6 <= 0) goto L_0x0105
            int r6 = r4.f21898B
            if (r6 > r3) goto L_0x00f8
            goto L_0x010b
        L_0x0105:
            if (r14 != 0) goto L_0x010d
            int r6 = r4.f21898B
            if (r6 > r3) goto L_0x010d
        L_0x010b:
            r14 = r3
            goto L_0x00f9
        L_0x010d:
            int r8 = r8 + 1
            r6 = r16
            goto L_0x00bb
        L_0x0112:
            r16 = r6
            if (r9 == 0) goto L_0x0117
            goto L_0x0118
        L_0x0117:
            r9 = r10
        L_0x0118:
            if (r9 != 0) goto L_0x011c
            r2 = r3
            goto L_0x0120
        L_0x011c:
            r1.g(r9)
            r2 = 0
        L_0x0120:
            v.a r4 = r1.f21874d
            int r4 = r4.d()
            if (r4 != 0) goto L_0x012a
            r1.f21875e = r3
        L_0x012a:
            if (r2 == 0) goto L_0x01ae
            int r2 = r0.f21886i
            int r2 = r2 + r3
            int r4 = r0.f21882e
            if (r2 < r4) goto L_0x0136
            r0.o()
        L_0x0136:
            r2 = 3
            v.f r2 = r0.a(r2)
            int r4 = r0.f21879b
            int r4 = r4 + r3
            r0.f21879b = r4
            int r6 = r0.f21886i
            int r6 = r6 + r3
            r0.f21886i = r6
            r2.f21901s = r4
            Y0.V r6 = r0.f21888l
            java.lang.Object r8 = r6.f6799u
            v.f[] r8 = (v.C2718f[]) r8
            r8[r4] = r2
            r1.f21871a = r2
            int r4 = r0.j
            r17.h(r18)
            int r8 = r0.j
            int r4 = r4 + r3
            if (r8 != r4) goto L_0x01ae
            v.b r4 = r0.f21891o
            r4.f21871a = r7
            v.a r8 = r4.f21874d
            r8.b()
            r8 = 0
        L_0x0165:
            v.a r9 = r1.f21874d
            int r9 = r9.d()
            if (r8 >= r9) goto L_0x0181
            v.a r9 = r1.f21874d
            v.f r9 = r9.e(r8)
            v.a r10 = r1.f21874d
            float r10 = r10.f(r8)
            v.a r11 = r4.f21874d
            r11.a(r9, r10, r3)
            int r8 = r8 + 1
            goto L_0x0165
        L_0x0181:
            v.b r4 = r0.f21891o
            r0.r(r4)
            int r4 = r2.f21902t
            if (r4 != r5) goto L_0x01ac
            v.f r4 = r1.f21871a
            if (r4 != r2) goto L_0x0197
            v.f r2 = r1.f(r7, r2)
            if (r2 == 0) goto L_0x0197
            r1.g(r2)
        L_0x0197:
            boolean r2 = r1.f21875e
            if (r2 != 0) goto L_0x01a0
            v.f r2 = r1.f21871a
            r2.e(r0, r1)
        L_0x01a0:
            java.lang.Object r2 = r6.f6797s
            M.b r2 = (M.b) r2
            r2.a(r1)
            int r2 = r0.j
            int r2 = r2 - r3
            r0.j = r2
        L_0x01ac:
            r4 = r3
            goto L_0x01af
        L_0x01ae:
            r4 = 0
        L_0x01af:
            v.f r2 = r1.f21871a
            if (r2 == 0) goto L_0x01c4
            int r2 = r2.f21899C
            if (r2 == r3) goto L_0x01bf
            float r2 = r1.f21872b
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 < 0) goto L_0x01c4
            goto L_0x01bf
        L_0x01be:
            r4 = 0
        L_0x01bf:
            if (r4 != 0) goto L_0x01c4
            r17.h(r18)
        L_0x01c4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.C2715c.c(v.b):void");
    }

    public final void d(C2718f fVar, int i6) {
        int i7 = fVar.f21902t;
        if (i7 == -1) {
            fVar.d(this, (float) i6);
            for (int i8 = 0; i8 < this.f21879b + 1; i8++) {
                C2718f fVar2 = ((C2718f[]) this.f21888l.f6799u)[i8];
            }
        } else if (i7 != -1) {
            C2714b bVar = this.f21883f[i7];
            if (bVar.f21875e) {
                bVar.f21872b = (float) i6;
            } else if (bVar.f21874d.d() == 0) {
                bVar.f21875e = true;
                bVar.f21872b = (float) i6;
            } else {
                C2714b l5 = l();
                if (i6 < 0) {
                    l5.f21872b = (float) (i6 * -1);
                    l5.f21874d.g(fVar, 1.0f);
                } else {
                    l5.f21872b = (float) i6;
                    l5.f21874d.g(fVar, -1.0f);
                }
                c(l5);
            }
        } else {
            C2714b l6 = l();
            l6.f21871a = fVar;
            float f6 = (float) i6;
            fVar.f21904v = f6;
            l6.f21872b = f6;
            l6.f21875e = true;
            c(l6);
        }
    }

    public final void e(C2718f fVar, C2718f fVar2, int i6, int i7) {
        if (i7 == 8 && fVar2.f21905w && fVar.f21902t == -1) {
            fVar.d(this, fVar2.f21904v + ((float) i6));
            return;
        }
        C2714b l5 = l();
        boolean z3 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z3 = true;
            }
            l5.f21872b = (float) i6;
        }
        if (!z3) {
            l5.f21874d.g(fVar, -1.0f);
            l5.f21874d.g(fVar2, 1.0f);
        } else {
            l5.f21874d.g(fVar, 1.0f);
            l5.f21874d.g(fVar2, -1.0f);
        }
        if (i7 != 8) {
            l5.a(this, i7);
        }
        c(l5);
    }

    public final void f(C2718f fVar, C2718f fVar2, int i6, int i7) {
        C2714b l5 = l();
        C2718f m6 = m();
        m6.f21903u = 0;
        l5.b(fVar, fVar2, m6, i6);
        if (i7 != 8) {
            l5.f21874d.g(j(i7), (float) ((int) (l5.f21874d.c(m6) * -1.0f)));
        }
        c(l5);
    }

    public final void g(C2718f fVar, C2718f fVar2, int i6, int i7) {
        C2714b l5 = l();
        C2718f m6 = m();
        m6.f21903u = 0;
        l5.c(fVar, fVar2, m6, i6);
        if (i7 != 8) {
            l5.f21874d.g(j(i7), (float) ((int) (l5.f21874d.c(m6) * -1.0f)));
        }
        c(l5);
    }

    public final void h(C2714b bVar) {
        int i6;
        if (bVar.f21875e) {
            bVar.f21871a.d(this, bVar.f21872b);
        } else {
            C2714b[] bVarArr = this.f21883f;
            int i7 = this.j;
            bVarArr[i7] = bVar;
            C2718f fVar = bVar.f21871a;
            fVar.f21902t = i7;
            this.j = i7 + 1;
            fVar.e(this, bVar);
        }
        if (this.f21878a) {
            int i8 = 0;
            while (i8 < this.j) {
                if (this.f21883f[i8] == null) {
                    System.out.println("WTF");
                }
                C2714b bVar2 = this.f21883f[i8];
                if (bVar2 != null && bVar2.f21875e) {
                    bVar2.f21871a.d(this, bVar2.f21872b);
                    ((b) this.f21888l.f6797s).a(bVar2);
                    this.f21883f[i8] = null;
                    int i9 = i8 + 1;
                    int i10 = i9;
                    while (true) {
                        i6 = this.j;
                        if (i9 >= i6) {
                            break;
                        }
                        C2714b[] bVarArr2 = this.f21883f;
                        int i11 = i9 - 1;
                        C2714b bVar3 = bVarArr2[i9];
                        bVarArr2[i11] = bVar3;
                        C2718f fVar2 = bVar3.f21871a;
                        if (fVar2.f21902t == i9) {
                            fVar2.f21902t = i11;
                        }
                        i10 = i9;
                        i9++;
                    }
                    if (i10 < i6) {
                        this.f21883f[i10] = null;
                    }
                    this.j = i6 - 1;
                    i8--;
                }
                i8++;
            }
            this.f21878a = false;
        }
    }

    public final void i() {
        for (int i6 = 0; i6 < this.j; i6++) {
            C2714b bVar = this.f21883f[i6];
            bVar.f21871a.f21904v = bVar.f21872b;
        }
    }

    public final C2718f j(int i6) {
        if (this.f21886i + 1 >= this.f21882e) {
            o();
        }
        C2718f a6 = a(4);
        int i7 = this.f21879b + 1;
        this.f21879b = i7;
        this.f21886i++;
        a6.f21901s = i7;
        a6.f21903u = i6;
        ((C2718f[]) this.f21888l.f6799u)[i7] = a6;
        C2716d dVar = this.f21880c;
        dVar.f21895i.f21744s = a6;
        float[] fArr = a6.f21907y;
        Arrays.fill(fArr, 0.0f);
        fArr[a6.f21903u] = 1.0f;
        dVar.j(a6);
        return a6;
    }

    public final C2718f k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f21886i + 1 >= this.f21882e) {
            o();
        }
        if (!(obj instanceof C2847c)) {
            return null;
        }
        C2847c cVar = (C2847c) obj;
        C2718f fVar = cVar.f22410i;
        if (fVar == null) {
            cVar.h();
            fVar = cVar.f22410i;
        }
        int i6 = fVar.f21901s;
        V v6 = this.f21888l;
        if (i6 != -1 && i6 <= this.f21879b && ((C2718f[]) v6.f6799u)[i6] != null) {
            return fVar;
        }
        if (i6 != -1) {
            fVar.c();
        }
        int i7 = this.f21879b + 1;
        this.f21879b = i7;
        this.f21886i++;
        fVar.f21901s = i7;
        fVar.f21899C = 1;
        ((C2718f[]) v6.f6799u)[i7] = fVar;
        return fVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: v.b} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final v.C2714b l() {
        /*
            r6 = this;
            Y0.V r0 = r6.f21888l
            java.lang.Object r1 = r0.f6797s
            M.b r1 = (M.b) r1
            int r2 = r1.f2839b
            r3 = 0
            if (r2 <= 0) goto L_0x0016
            int r2 = r2 + -1
            java.lang.Object[] r4 = r1.f2838a
            r5 = r4[r2]
            r4[r2] = r3
            r1.f2839b = r2
            goto L_0x0017
        L_0x0016:
            r5 = r3
        L_0x0017:
            v.b r5 = (v.C2714b) r5
            if (r5 != 0) goto L_0x0021
            v.b r5 = new v.b
            r5.<init>(r0)
            goto L_0x002e
        L_0x0021:
            r5.f21871a = r3
            v.a r0 = r5.f21874d
            r0.b()
            r0 = 0
            r5.f21872b = r0
            r0 = 0
            r5.f21875e = r0
        L_0x002e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: v.C2715c.l():v.b");
    }

    public final C2718f m() {
        if (this.f21886i + 1 >= this.f21882e) {
            o();
        }
        C2718f a6 = a(3);
        int i6 = this.f21879b + 1;
        this.f21879b = i6;
        this.f21886i++;
        a6.f21901s = i6;
        ((C2718f[]) this.f21888l.f6799u)[i6] = a6;
        return a6;
    }

    public final void o() {
        int i6 = this.f21881d * 2;
        this.f21881d = i6;
        this.f21883f = (C2714b[]) Arrays.copyOf(this.f21883f, i6);
        V v6 = this.f21888l;
        v6.f6799u = (C2718f[]) Arrays.copyOf((C2718f[]) v6.f6799u, this.f21881d);
        int i7 = this.f21881d;
        this.f21885h = new boolean[i7];
        this.f21882e = i7;
        this.f21887k = i7;
    }

    public final void p() {
        C2716d dVar = this.f21880c;
        if (dVar.e()) {
            i();
        } else if (this.f21884g) {
            for (int i6 = 0; i6 < this.j; i6++) {
                if (!this.f21883f[i6].f21875e) {
                    q(dVar);
                    return;
                }
            }
            i();
        } else {
            q(dVar);
        }
    }

    public final void q(C2716d dVar) {
        int i6 = 0;
        while (true) {
            if (i6 >= this.j) {
                break;
            }
            C2714b bVar = this.f21883f[i6];
            int i7 = 1;
            if (bVar.f21871a.f21899C != 1) {
                float f6 = 0.0f;
                if (bVar.f21872b < 0.0f) {
                    boolean z3 = false;
                    int i8 = 0;
                    while (!z3) {
                        i8 += i7;
                        float f7 = Float.MAX_VALUE;
                        int i9 = -1;
                        int i10 = -1;
                        int i11 = 0;
                        int i12 = 0;
                        while (i11 < this.j) {
                            C2714b bVar2 = this.f21883f[i11];
                            if (bVar2.f21871a.f21899C != i7 && !bVar2.f21875e && bVar2.f21872b < f6) {
                                int d6 = bVar2.f21874d.d();
                                int i13 = 0;
                                while (i13 < d6) {
                                    C2718f e4 = bVar2.f21874d.e(i13);
                                    float c2 = bVar2.f21874d.c(e4);
                                    if (c2 > f6) {
                                        for (int i14 = 0; i14 < 9; i14++) {
                                            float f8 = e4.f21906x[i14] / c2;
                                            if ((f8 < f7 && i14 == i12) || i14 > i12) {
                                                i12 = i14;
                                                i10 = e4.f21901s;
                                                i9 = i11;
                                                f7 = f8;
                                            }
                                        }
                                    }
                                    i13++;
                                    f6 = 0.0f;
                                }
                            }
                            i11++;
                            f6 = 0.0f;
                            i7 = 1;
                        }
                        if (i9 != -1) {
                            C2714b bVar3 = this.f21883f[i9];
                            bVar3.f21871a.f21902t = -1;
                            bVar3.g(((C2718f[]) this.f21888l.f6799u)[i10]);
                            C2718f fVar = bVar3.f21871a;
                            fVar.f21902t = i9;
                            fVar.e(this, bVar3);
                        } else {
                            z3 = true;
                        }
                        if (i8 > this.f21886i / 2) {
                            z3 = true;
                        }
                        f6 = 0.0f;
                        i7 = 1;
                    }
                }
            }
            i6++;
        }
        r(dVar);
        i();
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0092 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(v.C2714b r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 0
            r3 = r2
        L_0x0006:
            int r4 = r0.f21886i
            if (r3 >= r4) goto L_0x0011
            boolean[] r4 = r0.f21885h
            r4[r3] = r2
            int r3 = r3 + 1
            goto L_0x0006
        L_0x0011:
            r3 = r2
            r4 = r3
        L_0x0013:
            if (r3 != 0) goto L_0x00b0
            r5 = 1
            int r4 = r4 + r5
            int r6 = r0.f21886i
            int r6 = r6 * 2
            if (r4 < r6) goto L_0x001f
            goto L_0x00b0
        L_0x001f:
            v.f r6 = r1.f21871a
            if (r6 == 0) goto L_0x0029
            boolean[] r7 = r0.f21885h
            int r6 = r6.f21901s
            r7[r6] = r5
        L_0x0029:
            boolean[] r6 = r0.f21885h
            v.f r6 = r1.d(r6)
            if (r6 == 0) goto L_0x003d
            boolean[] r7 = r0.f21885h
            int r8 = r6.f21901s
            boolean r9 = r7[r8]
            if (r9 == 0) goto L_0x003b
            goto L_0x00b0
        L_0x003b:
            r7[r8] = r5
        L_0x003d:
            if (r6 == 0) goto L_0x00ac
            r7 = -1
            r8 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r9 = r2
            r10 = r7
        L_0x0045:
            int r11 = r0.j
            if (r9 >= r11) goto L_0x0097
            v.b[] r11 = r0.f21883f
            r11 = r11[r9]
            v.f r12 = r11.f21871a
            int r12 = r12.f21899C
            if (r12 != r5) goto L_0x0054
            goto L_0x0092
        L_0x0054:
            boolean r12 = r11.f21875e
            if (r12 == 0) goto L_0x0059
            goto L_0x0092
        L_0x0059:
            v.a r12 = r11.f21874d
            int r13 = r12.f21869h
            r15 = -1
            if (r13 != r15) goto L_0x0061
            goto L_0x007a
        L_0x0061:
            r2 = 0
        L_0x0062:
            if (r13 == r15) goto L_0x007a
            int r5 = r12.f21862a
            if (r2 >= r5) goto L_0x007a
            int[] r5 = r12.f21866e
            r5 = r5[r13]
            int r14 = r6.f21901s
            if (r5 != r14) goto L_0x0072
            r14 = 1
            goto L_0x007b
        L_0x0072:
            int[] r5 = r12.f21867f
            r13 = r5[r13]
            int r2 = r2 + 1
            r5 = 1
            goto L_0x0062
        L_0x007a:
            r14 = 0
        L_0x007b:
            if (r14 == 0) goto L_0x0092
            v.a r2 = r11.f21874d
            float r2 = r2.c(r6)
            r5 = 0
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 >= 0) goto L_0x0092
            float r5 = r11.f21872b
            float r5 = -r5
            float r5 = r5 / r2
            int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r2 >= 0) goto L_0x0092
            r8 = r5
            r10 = r9
        L_0x0092:
            int r9 = r9 + 1
            r2 = 0
            r5 = 1
            goto L_0x0045
        L_0x0097:
            if (r10 <= r7) goto L_0x00ad
            v.b[] r2 = r0.f21883f
            r2 = r2[r10]
            v.f r5 = r2.f21871a
            r5.f21902t = r7
            r2.g(r6)
            v.f r5 = r2.f21871a
            r5.f21902t = r10
            r5.e(r0, r2)
            goto L_0x00ad
        L_0x00ac:
            r3 = 1
        L_0x00ad:
            r2 = 0
            goto L_0x0013
        L_0x00b0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.C2715c.r(v.b):void");
    }

    public final void s() {
        for (int i6 = 0; i6 < this.j; i6++) {
            C2714b bVar = this.f21883f[i6];
            if (bVar != null) {
                ((b) this.f21888l.f6797s).a(bVar);
            }
            this.f21883f[i6] = null;
        }
    }

    public final void t() {
        V v6;
        int i6 = 0;
        while (true) {
            v6 = this.f21888l;
            C2718f[] fVarArr = (C2718f[]) v6.f6799u;
            if (i6 >= fVarArr.length) {
                break;
            }
            C2718f fVar = fVarArr[i6];
            if (fVar != null) {
                fVar.c();
            }
            i6++;
        }
        b bVar = (b) v6.f6798t;
        C2718f[] fVarArr2 = this.f21889m;
        int i7 = this.f21890n;
        bVar.getClass();
        if (i7 > fVarArr2.length) {
            i7 = fVarArr2.length;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            C2718f fVar2 = fVarArr2[i8];
            int i9 = bVar.f2839b;
            Object[] objArr = bVar.f2838a;
            if (i9 < objArr.length) {
                objArr[i9] = fVar2;
                bVar.f2839b = i9 + 1;
            }
        }
        this.f21890n = 0;
        Arrays.fill((C2718f[]) v6.f6799u, (Object) null);
        this.f21879b = 0;
        C2716d dVar = this.f21880c;
        dVar.f21894h = 0;
        dVar.f21872b = 0.0f;
        this.f21886i = 1;
        for (int i10 = 0; i10 < this.j; i10++) {
            C2714b bVar2 = this.f21883f[i10];
        }
        s();
        this.j = 0;
        this.f21891o = new C2714b(v6);
    }
}
