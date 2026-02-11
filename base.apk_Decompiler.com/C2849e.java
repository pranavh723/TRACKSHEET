package x;

import A.g;
import Y0.V;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import u3.u;
import v.C2715c;
import y.C2937b;

/* renamed from: x.e  reason: case insensitive filesystem */
public final class C2849e extends C2848d {

    /* renamed from: A0  reason: collision with root package name */
    public C2846b[] f22472A0;

    /* renamed from: B0  reason: collision with root package name */
    public C2846b[] f22473B0;

    /* renamed from: C0  reason: collision with root package name */
    public int f22474C0;

    /* renamed from: D0  reason: collision with root package name */
    public boolean f22475D0;

    /* renamed from: E0  reason: collision with root package name */
    public boolean f22476E0;

    /* renamed from: F0  reason: collision with root package name */
    public WeakReference f22477F0;

    /* renamed from: G0  reason: collision with root package name */
    public WeakReference f22478G0;

    /* renamed from: H0  reason: collision with root package name */
    public WeakReference f22479H0;

    /* renamed from: I0  reason: collision with root package name */
    public WeakReference f22480I0;

    /* renamed from: J0  reason: collision with root package name */
    public HashSet f22481J0;

    /* renamed from: K0  reason: collision with root package name */
    public C2937b f22482K0;

    /* renamed from: p0  reason: collision with root package name */
    public ArrayList f22483p0;

    /* renamed from: q0  reason: collision with root package name */
    public V f22484q0;

    /* renamed from: r0  reason: collision with root package name */
    public u f22485r0;

    /* renamed from: s0  reason: collision with root package name */
    public int f22486s0;

    /* renamed from: t0  reason: collision with root package name */
    public g f22487t0;

    /* renamed from: u0  reason: collision with root package name */
    public boolean f22488u0;

    /* renamed from: v0  reason: collision with root package name */
    public C2715c f22489v0;

    /* renamed from: w0  reason: collision with root package name */
    public int f22490w0;

    /* renamed from: x0  reason: collision with root package name */
    public int f22491x0;

    /* renamed from: y0  reason: collision with root package name */
    public int f22492y0;

    /* renamed from: z0  reason: collision with root package name */
    public int f22493z0;

    public static void R(C2848d dVar, g gVar, C2937b bVar) {
        boolean z3;
        boolean z6;
        boolean z7;
        boolean z8;
        int i6;
        int i7;
        if (gVar != null) {
            if (dVar.f22445f0 == 8 || (dVar instanceof C2850f) || (dVar instanceof C2845a)) {
                bVar.f23076e = 0;
                bVar.f23077f = 0;
                return;
            }
            int[] iArr = dVar.f22460o0;
            bVar.f23072a = iArr[0];
            boolean z9 = true;
            bVar.f23073b = iArr[1];
            bVar.f23074c = dVar.o();
            bVar.f23075d = dVar.i();
            bVar.f23080i = false;
            bVar.j = 0;
            if (bVar.f23072a == 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (bVar.f23073b == 3) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (!z3 || dVar.f22429V <= 0.0f) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!z6 || dVar.f22429V <= 0.0f) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (z3 && dVar.r(0) && dVar.f22463r == 0 && !z7) {
                bVar.f23072a = 2;
                if (z6 && dVar.f22464s == 0) {
                    bVar.f23072a = 1;
                }
                z3 = false;
            }
            if (z6 && dVar.r(1) && dVar.f22464s == 0 && !z8) {
                bVar.f23073b = 2;
                if (z3 && dVar.f22463r == 0) {
                    bVar.f23073b = 1;
                }
                z6 = false;
            }
            if (dVar.y()) {
                bVar.f23072a = 1;
                z3 = false;
            }
            if (dVar.z()) {
                bVar.f23073b = 1;
                z6 = false;
            }
            int[] iArr2 = dVar.f22465t;
            if (z7) {
                if (iArr2[0] == 4) {
                    bVar.f23072a = 1;
                } else if (!z6) {
                    if (bVar.f23073b == 1) {
                        i7 = bVar.f23075d;
                    } else {
                        bVar.f23072a = 2;
                        gVar.b(dVar, bVar);
                        i7 = bVar.f23077f;
                    }
                    bVar.f23072a = 1;
                    bVar.f23074c = (int) (dVar.f22429V * ((float) i7));
                }
            }
            if (z8) {
                if (iArr2[1] == 4) {
                    bVar.f23073b = 1;
                } else if (!z3) {
                    if (bVar.f23072a == 1) {
                        i6 = bVar.f23074c;
                    } else {
                        bVar.f23073b = 2;
                        gVar.b(dVar, bVar);
                        i6 = bVar.f23076e;
                    }
                    bVar.f23073b = 1;
                    if (dVar.f22430W == -1) {
                        bVar.f23075d = (int) (((float) i6) / dVar.f22429V);
                    } else {
                        bVar.f23075d = (int) (dVar.f22429V * ((float) i6));
                    }
                }
            }
            gVar.b(dVar, bVar);
            dVar.K(bVar.f23076e);
            dVar.H(bVar.f23077f);
            dVar.E = bVar.f23079h;
            int i8 = bVar.f23078g;
            dVar.f22433Z = i8;
            if (i8 <= 0) {
                z9 = false;
            }
            dVar.E = z9;
            bVar.j = 0;
        }
    }

    public final void A() {
        this.f22489v0.t();
        this.f22490w0 = 0;
        this.f22491x0 = 0;
        this.f22483p0.clear();
        super.A();
    }

    public final void C(V v6) {
        super.C(v6);
        int size = this.f22483p0.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C2848d) this.f22483p0.get(i6)).C(v6);
        }
    }

    public final void L(boolean z3, boolean z6) {
        super.L(z3, z6);
        int size = this.f22483p0.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C2848d) this.f22483p0.get(i6)).L(z3, z6);
        }
    }

    public final void N(C2848d dVar, int i6) {
        if (i6 == 0) {
            int i7 = this.f22492y0 + 1;
            C2846b[] bVarArr = this.f22473B0;
            if (i7 >= bVarArr.length) {
                this.f22473B0 = (C2846b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            C2846b[] bVarArr2 = this.f22473B0;
            int i8 = this.f22492y0;
            bVarArr2[i8] = new C2846b(dVar, 0, this.f22488u0);
            this.f22492y0 = i8 + 1;
        } else if (i6 == 1) {
            int i9 = this.f22493z0 + 1;
            C2846b[] bVarArr3 = this.f22472A0;
            if (i9 >= bVarArr3.length) {
                this.f22472A0 = (C2846b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            C2846b[] bVarArr4 = this.f22472A0;
            int i10 = this.f22493z0;
            bVarArr4[i10] = new C2846b(dVar, 1, this.f22488u0);
            this.f22493z0 = i10 + 1;
        }
    }

    public final void O(C2715c cVar) {
        C2715c cVar2;
        C2849e eVar;
        int i6;
        boolean S5 = S(64);
        b(cVar, S5);
        int size = this.f22483p0.size();
        boolean z3 = false;
        for (int i7 = 0; i7 < size; i7++) {
            C2848d dVar = (C2848d) this.f22483p0.get(i7);
            boolean[] zArr = dVar.f22426R;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar instanceof C2845a) {
                z3 = true;
            }
        }
        if (z3) {
            for (int i8 = 0; i8 < size; i8++) {
                C2848d dVar2 = (C2848d) this.f22483p0.get(i8);
                if (dVar2 instanceof C2845a) {
                    C2845a aVar = (C2845a) dVar2;
                    for (int i9 = 0; i9 < aVar.f22381q0; i9++) {
                        C2848d dVar3 = aVar.f22380p0[i9];
                        if (aVar.f22383s0 || dVar3.c()) {
                            int i10 = aVar.f22382r0;
                            if (i10 == 0 || i10 == 1) {
                                dVar3.f22426R[0] = true;
                            } else if (i10 == 2 || i10 == 3) {
                                dVar3.f22426R[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f22481J0;
        hashSet.clear();
        for (int i11 = 0; i11 < size; i11++) {
            C2848d dVar4 = (C2848d) this.f22483p0.get(i11);
            dVar4.getClass();
            if (dVar4 instanceof C2850f) {
                dVar4.b(cVar, S5);
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            if (it.hasNext()) {
                ((C2848d) it.next()).getClass();
                throw new ClassCastException();
            } else if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((C2848d) it2.next()).b(cVar, S5);
                }
                hashSet.clear();
            }
        }
        if (C2715c.f21876p) {
            HashSet hashSet2 = new HashSet();
            for (int i12 = 0; i12 < size; i12++) {
                C2848d dVar5 = (C2848d) this.f22483p0.get(i12);
                dVar5.getClass();
                if (!(dVar5 instanceof C2850f)) {
                    hashSet2.add(dVar5);
                }
            }
            if (this.f22460o0[0] == 2) {
                i6 = 0;
            } else {
                i6 = 1;
            }
            eVar = this;
            cVar2 = cVar;
            eVar.a(this, cVar2, hashSet2, i6, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                C2848d dVar6 = (C2848d) it3.next();
                C2851g.b(this, cVar2, dVar6);
                dVar6.b(cVar2, S5);
            }
        } else {
            eVar = this;
            cVar2 = cVar;
            for (int i13 = 0; i13 < size; i13++) {
                C2848d dVar7 = (C2848d) eVar.f22483p0.get(i13);
                if (dVar7 instanceof C2849e) {
                    int[] iArr = dVar7.f22460o0;
                    int i14 = iArr[0];
                    int i15 = iArr[1];
                    if (i14 == 2) {
                        dVar7.I(1);
                    }
                    if (i15 == 2) {
                        dVar7.J(1);
                    }
                    dVar7.b(cVar2, S5);
                    if (i14 == 2) {
                        dVar7.I(i14);
                    }
                    if (i15 == 2) {
                        dVar7.J(i15);
                    }
                } else {
                    C2851g.b(this, cVar2, dVar7);
                    if (!(dVar7 instanceof C2850f)) {
                        dVar7.b(cVar2, S5);
                    }
                }
            }
        }
        if (eVar.f22492y0 > 0) {
            C2851g.a(this, cVar2, (ArrayList) null, 0);
        }
        if (eVar.f22493z0 > 0) {
            C2851g.a(this, cVar2, (ArrayList) null, 1);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x010c A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean P(int r14, boolean r15) {
        /*
            r13 = this;
            u3.u r0 = r13.f22485r0
            java.lang.Object r1 = r0.f21818c
            x.e r1 = (x.C2849e) r1
            r2 = 0
            int r3 = r1.h(r2)
            r4 = 1
            int r5 = r1.h(r4)
            int r6 = r1.p()
            int r7 = r1.q()
            java.lang.Object r8 = r0.f21820e
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            if (r15 == 0) goto L_0x0073
            r9 = 2
            if (r3 == r9) goto L_0x0023
            if (r5 != r9) goto L_0x0073
        L_0x0023:
            java.util.Iterator r10 = r8.iterator()
        L_0x0027:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x003e
            java.lang.Object r11 = r10.next()
            y.n r11 = (y.n) r11
            int r12 = r11.f23112f
            if (r12 != r14) goto L_0x0027
            boolean r11 = r11.k()
            if (r11 != 0) goto L_0x0027
            r15 = r2
        L_0x003e:
            if (r14 != 0) goto L_0x005a
            if (r15 == 0) goto L_0x0073
            if (r3 != r9) goto L_0x0073
            r1.I(r4)
            int r15 = r0.d(r1, r2)
            r1.K(r15)
            y.j r15 = r1.f22440d
            y.f r15 = r15.f23111e
            int r9 = r1.o()
            r15.d(r9)
            goto L_0x0073
        L_0x005a:
            if (r15 == 0) goto L_0x0073
            if (r5 != r9) goto L_0x0073
            r1.J(r4)
            int r15 = r0.d(r1, r4)
            r1.H(r15)
            y.l r15 = r1.f22442e
            y.f r15 = r15.f23111e
            int r9 = r1.i()
            r15.d(r9)
        L_0x0073:
            int[] r15 = r1.f22460o0
            r9 = 4
            if (r14 != 0) goto L_0x0094
            r15 = r15[r2]
            if (r15 == r4) goto L_0x007e
            if (r15 != r9) goto L_0x009b
        L_0x007e:
            int r15 = r1.o()
            int r15 = r15 + r6
            y.j r7 = r1.f22440d
            y.e r7 = r7.f23115i
            r7.d(r15)
            y.j r7 = r1.f22440d
            y.f r7 = r7.f23111e
            int r15 = r15 - r6
            r7.d(r15)
        L_0x0092:
            r15 = r4
            goto L_0x00b2
        L_0x0094:
            r15 = r15[r4]
            if (r15 == r4) goto L_0x009d
            if (r15 != r9) goto L_0x009b
            goto L_0x009d
        L_0x009b:
            r15 = r2
            goto L_0x00b2
        L_0x009d:
            int r15 = r1.i()
            int r15 = r15 + r7
            y.l r6 = r1.f22442e
            y.e r6 = r6.f23115i
            r6.d(r15)
            y.l r6 = r1.f22442e
            y.f r6 = r6.f23111e
            int r15 = r15 - r7
            r6.d(r15)
            goto L_0x0092
        L_0x00b2:
            r0.j()
            java.util.Iterator r0 = r8.iterator()
        L_0x00b9:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x00d7
            java.lang.Object r6 = r0.next()
            y.n r6 = (y.n) r6
            int r7 = r6.f23112f
            if (r7 == r14) goto L_0x00ca
            goto L_0x00b9
        L_0x00ca:
            x.d r7 = r6.f23108b
            if (r7 != r1) goto L_0x00d3
            boolean r7 = r6.f23113g
            if (r7 != 0) goto L_0x00d3
            goto L_0x00b9
        L_0x00d3:
            r6.e()
            goto L_0x00b9
        L_0x00d7:
            java.util.Iterator r0 = r8.iterator()
        L_0x00db:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x010c
            java.lang.Object r6 = r0.next()
            y.n r6 = (y.n) r6
            int r7 = r6.f23112f
            if (r7 == r14) goto L_0x00ec
            goto L_0x00db
        L_0x00ec:
            if (r15 != 0) goto L_0x00f3
            x.d r7 = r6.f23108b
            if (r7 != r1) goto L_0x00f3
            goto L_0x00db
        L_0x00f3:
            y.e r7 = r6.f23114h
            boolean r7 = r7.j
            if (r7 != 0) goto L_0x00fa
            goto L_0x010d
        L_0x00fa:
            y.e r7 = r6.f23115i
            boolean r7 = r7.j
            if (r7 != 0) goto L_0x0101
            goto L_0x010d
        L_0x0101:
            boolean r7 = r6 instanceof y.c
            if (r7 != 0) goto L_0x00db
            y.f r6 = r6.f23111e
            boolean r6 = r6.j
            if (r6 != 0) goto L_0x00db
            goto L_0x010d
        L_0x010c:
            r2 = r4
        L_0x010d:
            r1.I(r3)
            r1.J(r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: x.C2849e.P(int, boolean):boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v0, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v1, resolved type: x.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v12, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v13, resolved type: x.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v16, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v68, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v17, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v18, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v19, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v19, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v20, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v20, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v21, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v22, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v24, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v21, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v78, resolved type: y.m} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v92, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v122, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v26, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v1, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v2, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v27, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v40, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v28, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v40, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v54, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v41, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v47, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v48, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v49, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v55, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v57, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v50, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v51, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v52, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v53, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v68, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v54, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v70, resolved type: int} */
    /* JADX WARNING: type inference failed for: r14v3, types: [boolean] */
    /* JADX WARNING: type inference failed for: r14v7 */
    /* JADX WARNING: type inference failed for: r14v8 */
    /* JADX WARNING: type inference failed for: r6v134, types: [java.lang.Object, y.b] */
    /* JADX WARNING: type inference failed for: r23v37 */
    /* JADX WARNING: type inference failed for: r23v38 */
    /* JADX WARNING: type inference failed for: r23v39 */
    /* JADX WARNING: type inference failed for: r23v71 */
    /* JADX WARNING: type inference failed for: r23v72 */
    /* JADX WARNING: Code restructure failed: missing block: B:359:0x0632, code lost:
        if (r9 != null) goto L_0x0634;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:361:0x0635, code lost:
        if (r8 != 2) goto L_0x064a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:363:0x063b, code lost:
        if (r0 >= o()) goto L_0x0646;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:364:0x063d, code lost:
        if (r0 <= 0) goto L_0x0646;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:365:0x063f, code lost:
        K(r0);
        r1.f22475D0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:366:0x0646, code lost:
        r0 = o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:368:0x064b, code lost:
        if (r7 != 2) goto L_0x0660;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:370:0x0651, code lost:
        if (r4 >= i()) goto L_0x065c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:371:0x0653, code lost:
        if (r4 <= 0) goto L_0x065c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:372:0x0655, code lost:
        H(r4);
        r1.f22476E0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:373:0x065c, code lost:
        r4 = i();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:374:0x0660, code lost:
        r5 = r4;
        r4 = r0;
        r0 = true;
        r24 = r24;
        r23 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:591:0x05be, code lost:
        r24 = r24;
        r23 = r23;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x0378  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x03ac  */
    /* JADX WARNING: Removed duplicated region for block: B:346:0x0604  */
    /* JADX WARNING: Removed duplicated region for block: B:467:0x07c9  */
    /* JADX WARNING: Removed duplicated region for block: B:476:0x080a  */
    /* JADX WARNING: Removed duplicated region for block: B:487:0x0834 A[LOOP:34: B:486:0x0832->B:487:0x0834, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:499:0x089a  */
    /* JADX WARNING: Removed duplicated region for block: B:500:0x08a7  */
    /* JADX WARNING: Removed duplicated region for block: B:503:0x08ba  */
    /* JADX WARNING: Removed duplicated region for block: B:504:0x08c3  */
    /* JADX WARNING: Removed duplicated region for block: B:506:0x08c7  */
    /* JADX WARNING: Removed duplicated region for block: B:519:0x08ff  */
    /* JADX WARNING: Removed duplicated region for block: B:521:0x0903  */
    /* JADX WARNING: Removed duplicated region for block: B:522:0x0905  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Q() {
        /*
            r32 = this;
            r1 = r32
            r2 = 0
            r1.f22431X = r2
            r1.f22432Y = r2
            r1.f22475D0 = r2
            r1.f22476E0 = r2
            java.util.ArrayList r0 = r1.f22483p0
            int r3 = r0.size()
            int r0 = r1.o()
            int r0 = java.lang.Math.max(r2, r0)
            int r4 = r1.i()
            int r4 = java.lang.Math.max(r2, r4)
            int[] r5 = r1.f22460o0
            r6 = 1
            r7 = r5[r6]
            r8 = r5[r2]
            int r9 = r1.f22486s0
            x.c r10 = r1.I
            x.c r11 = r1.f22417H
            if (r9 != 0) goto L_0x0254
            int r9 = r1.f22474C0
            boolean r9 = x.C2851g.c(r9, r6)
            if (r9 == 0) goto L_0x0254
            A.g r9 = r1.f22487t0
            r14 = r5[r2]
            r15 = r5[r6]
            r1.B()
            java.util.ArrayList r12 = r1.f22483p0
            int r13 = r12.size()
        L_0x0047:
            if (r2 >= r13) goto L_0x0055
            java.lang.Object r18 = r12.get(r2)
            x.d r18 = (x.C2848d) r18
            r18.B()
            int r2 = r2 + 1
            goto L_0x0047
        L_0x0055:
            boolean r2 = r1.f22488u0
            if (r14 != r6) goto L_0x0062
            int r14 = r1.o()
            r6 = 0
            r1.F(r6, r14)
            goto L_0x0068
        L_0x0062:
            r6 = 0
            r11.i(r6)
            r1.f22431X = r6
        L_0x0068:
            r6 = 0
            r14 = 0
            r19 = 0
        L_0x006c:
            r20 = 1056964608(0x3f000000, float:0.5)
            if (r6 >= r13) goto L_0x00d7
            java.lang.Object r21 = r12.get(r6)
            r22 = r5
            r5 = r21
            x.d r5 = (x.C2848d) r5
            r21 = r6
            boolean r6 = r5 instanceof x.C2850f
            if (r6 == 0) goto L_0x00c0
            x.f r5 = (x.C2850f) r5
            int r6 = r5.f22498t0
            r23 = r14
            r14 = 1
            if (r6 != r14) goto L_0x00bd
            int r6 = r5.f22495q0
            r14 = -1
            if (r6 == r14) goto L_0x0092
            r5.N(r6)
            goto L_0x00bb
        L_0x0092:
            int r6 = r5.f22496r0
            if (r6 == r14) goto L_0x00a7
            boolean r6 = r1.y()
            if (r6 == 0) goto L_0x00a7
            int r6 = r1.o()
            int r14 = r5.f22496r0
            int r6 = r6 - r14
            r5.N(r6)
            goto L_0x00bb
        L_0x00a7:
            boolean r6 = r1.y()
            if (r6 == 0) goto L_0x00bb
            float r6 = r5.f22494p0
            int r14 = r1.o()
            float r14 = (float) r14
            float r6 = r6 * r14
            float r6 = r6 + r20
            int r6 = (int) r6
            r5.N(r6)
        L_0x00bb:
            r23 = 1
        L_0x00bd:
            r14 = r23
            goto L_0x00d2
        L_0x00c0:
            r23 = r14
            boolean r6 = r5 instanceof x.C2845a
            if (r6 == 0) goto L_0x00bd
            x.a r5 = (x.C2845a) r5
            int r5 = r5.P()
            if (r5 != 0) goto L_0x00bd
            r14 = r23
            r19 = 1
        L_0x00d2:
            int r6 = r21 + 1
            r5 = r22
            goto L_0x006c
        L_0x00d7:
            r22 = r5
            r23 = r14
            if (r23 == 0) goto L_0x0101
            r5 = 0
        L_0x00de:
            if (r5 >= r13) goto L_0x0101
            java.lang.Object r6 = r12.get(r5)
            x.d r6 = (x.C2848d) r6
            boolean r14 = r6 instanceof x.C2850f
            if (r14 == 0) goto L_0x00fa
            x.f r6 = (x.C2850f) r6
            int r14 = r6.f22498t0
            r21 = r5
            r5 = 1
            if (r14 != r5) goto L_0x00f8
            r5 = 0
            y.g.c(r5, r9, r6, r2)
            goto L_0x00fd
        L_0x00f8:
            r5 = 0
            goto L_0x00fd
        L_0x00fa:
            r21 = r5
            goto L_0x00f8
        L_0x00fd:
            int r6 = r21 + 1
            r5 = r6
            goto L_0x00de
        L_0x0101:
            r5 = 0
            y.g.c(r5, r9, r1, r2)
            if (r19 == 0) goto L_0x012b
            r5 = 0
        L_0x0108:
            if (r5 >= r13) goto L_0x012b
            java.lang.Object r6 = r12.get(r5)
            x.d r6 = (x.C2848d) r6
            boolean r14 = r6 instanceof x.C2845a
            if (r14 == 0) goto L_0x0127
            x.a r6 = (x.C2845a) r6
            int r14 = r6.P()
            if (r14 != 0) goto L_0x0127
            boolean r14 = r6.O()
            if (r14 == 0) goto L_0x0127
            r14 = 1
            y.g.c(r14, r9, r6, r2)
            goto L_0x0128
        L_0x0127:
            r14 = 1
        L_0x0128:
            int r5 = r5 + 1
            goto L_0x0108
        L_0x012b:
            r14 = 1
            if (r15 != r14) goto L_0x0137
            int r5 = r1.i()
            r6 = 0
            r1.G(r6, r5)
            goto L_0x013d
        L_0x0137:
            r6 = 0
            r10.i(r6)
            r1.f22432Y = r6
        L_0x013d:
            r5 = 0
            r6 = 0
            r14 = 0
        L_0x0140:
            if (r5 >= r13) goto L_0x0199
            java.lang.Object r15 = r12.get(r5)
            x.d r15 = (x.C2848d) r15
            r19 = r5
            boolean r5 = r15 instanceof x.C2850f
            if (r5 == 0) goto L_0x0188
            x.f r15 = (x.C2850f) r15
            int r5 = r15.f22498t0
            if (r5 != 0) goto L_0x0196
            int r5 = r15.f22495q0
            r6 = -1
            if (r5 == r6) goto L_0x015d
            r15.N(r5)
            goto L_0x0186
        L_0x015d:
            int r5 = r15.f22496r0
            if (r5 == r6) goto L_0x0172
            boolean r5 = r1.z()
            if (r5 == 0) goto L_0x0172
            int r5 = r1.i()
            int r6 = r15.f22496r0
            int r5 = r5 - r6
            r15.N(r5)
            goto L_0x0186
        L_0x0172:
            boolean r5 = r1.z()
            if (r5 == 0) goto L_0x0186
            float r5 = r15.f22494p0
            int r6 = r1.i()
            float r6 = (float) r6
            float r5 = r5 * r6
            float r5 = r5 + r20
            int r5 = (int) r5
            r15.N(r5)
        L_0x0186:
            r6 = 1
            goto L_0x0196
        L_0x0188:
            boolean r5 = r15 instanceof x.C2845a
            if (r5 == 0) goto L_0x0196
            x.a r15 = (x.C2845a) r15
            int r5 = r15.P()
            r15 = 1
            if (r5 != r15) goto L_0x0196
            r14 = 1
        L_0x0196:
            int r5 = r19 + 1
            goto L_0x0140
        L_0x0199:
            if (r6 == 0) goto L_0x01b5
            r5 = 0
        L_0x019c:
            if (r5 >= r13) goto L_0x01b5
            java.lang.Object r6 = r12.get(r5)
            x.d r6 = (x.C2848d) r6
            boolean r15 = r6 instanceof x.C2850f
            if (r15 == 0) goto L_0x01b2
            x.f r6 = (x.C2850f) r6
            int r15 = r6.f22498t0
            if (r15 != 0) goto L_0x01b2
            r15 = 1
            y.g.i(r15, r9, r6)
        L_0x01b2:
            int r5 = r5 + 1
            goto L_0x019c
        L_0x01b5:
            r6 = 0
            y.g.i(r6, r9, r1)
            if (r14 == 0) goto L_0x01dd
            r5 = 0
        L_0x01bc:
            if (r5 >= r13) goto L_0x01dd
            java.lang.Object r6 = r12.get(r5)
            x.d r6 = (x.C2848d) r6
            boolean r14 = r6 instanceof x.C2845a
            if (r14 == 0) goto L_0x01da
            x.a r6 = (x.C2845a) r6
            int r14 = r6.P()
            r15 = 1
            if (r14 != r15) goto L_0x01da
            boolean r14 = r6.O()
            if (r14 == 0) goto L_0x01da
            y.g.i(r15, r9, r6)
        L_0x01da:
            int r5 = r5 + 1
            goto L_0x01bc
        L_0x01dd:
            r5 = 0
        L_0x01de:
            if (r5 >= r13) goto L_0x0216
            java.lang.Object r6 = r12.get(r5)
            x.d r6 = (x.C2848d) r6
            boolean r14 = r6.x()
            if (r14 == 0) goto L_0x0213
            boolean r14 = y.g.a(r6)
            if (r14 == 0) goto L_0x0213
            y.b r14 = y.g.f23095a
            R(r6, r9, r14)
            boolean r14 = r6 instanceof x.C2850f
            if (r14 == 0) goto L_0x020c
            r14 = r6
            x.f r14 = (x.C2850f) r14
            int r14 = r14.f22498t0
            if (r14 != 0) goto L_0x0207
            r14 = 0
            y.g.i(r14, r9, r6)
            goto L_0x0213
        L_0x0207:
            r14 = 0
            y.g.c(r14, r9, r6, r2)
            goto L_0x0213
        L_0x020c:
            r14 = 0
            y.g.c(r14, r9, r6, r2)
            y.g.i(r14, r9, r6)
        L_0x0213:
            int r5 = r5 + 1
            goto L_0x01de
        L_0x0216:
            r2 = 0
        L_0x0217:
            if (r2 >= r3) goto L_0x0256
            java.util.ArrayList r5 = r1.f22483p0
            java.lang.Object r5 = r5.get(r2)
            x.d r5 = (x.C2848d) r5
            boolean r6 = r5.x()
            if (r6 == 0) goto L_0x0251
            boolean r6 = r5 instanceof x.C2850f
            if (r6 != 0) goto L_0x0251
            boolean r6 = r5 instanceof x.C2845a
            if (r6 != 0) goto L_0x0251
            r6 = 0
            int r9 = r5.h(r6)
            r15 = 1
            int r6 = r5.h(r15)
            r12 = 3
            if (r9 != r12) goto L_0x0247
            int r9 = r5.f22463r
            if (r9 == r15) goto L_0x0247
            if (r6 != r12) goto L_0x0247
            int r6 = r5.f22464s
            if (r6 == r15) goto L_0x0247
            goto L_0x0251
        L_0x0247:
            y.b r6 = new y.b
            r6.<init>()
            A.g r9 = r1.f22487t0
            R(r5, r9, r6)
        L_0x0251:
            int r2 = r2 + 1
            goto L_0x0217
        L_0x0254:
            r22 = r5
        L_0x0256:
            v.c r2 = r1.f22489v0
            r6 = 2
            if (r3 <= r6) goto L_0x0260
            if (r8 == r6) goto L_0x0264
            if (r7 != r6) goto L_0x0260
            goto L_0x0264
        L_0x0260:
            r31 = r11
            goto L_0x0664
        L_0x0264:
            int r12 = r1.f22474C0
            r13 = 1024(0x400, float:1.435E-42)
            boolean r12 = x.C2851g.c(r12, r13)
            if (r12 == 0) goto L_0x0260
            A.g r12 = r1.f22487t0
            java.util.ArrayList r13 = r1.f22483p0
            int r14 = r13.size()
            r15 = 0
        L_0x0277:
            if (r15 >= r14) goto L_0x029e
            java.lang.Object r19 = r13.get(r15)
            r9 = r19
            x.d r9 = (x.C2848d) r9
            r17 = 0
            r6 = r22[r17]
            r18 = 1
            r5 = r22[r18]
            int[] r9 = r9.f22460o0
            r23 = r9
            r9 = r23[r17]
            r24 = r15
            r15 = r23[r18]
            boolean r5 = y.g.h(r6, r5, r9, r15)
            if (r5 != 0) goto L_0x029a
            goto L_0x0260
        L_0x029a:
            int r15 = r24 + 1
            r6 = 2
            goto L_0x0277
        L_0x029e:
            r5 = 0
            r6 = 0
            r9 = 0
            r15 = 0
            r23 = 0
            r24 = 0
            r25 = 0
        L_0x02a8:
            if (r5 >= r14) goto L_0x03c0
            java.lang.Object r26 = r13.get(r5)
            r27 = r5
            r5 = r26
            x.d r5 = (x.C2848d) r5
            r26 = r6
            r17 = 0
            r6 = r22[r17]
            r28 = r9
            r18 = 1
            r9 = r22[r18]
            r29 = r15
            int[] r15 = r5.f22460o0
            r30 = r15
            r15 = r30[r17]
            r31 = r11
            r11 = r30[r18]
            boolean r6 = y.g.h(r6, r9, r15, r11)
            if (r6 != 0) goto L_0x02d7
            y.b r6 = r1.f22482K0
            R(r5, r12, r6)
        L_0x02d7:
            boolean r6 = r5 instanceof x.C2850f
            if (r6 == 0) goto L_0x030a
            r9 = r5
            x.f r9 = (x.C2850f) r9
            int r11 = r9.f22498t0
            if (r11 != 0) goto L_0x02f0
            if (r29 != 0) goto L_0x02ea
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            goto L_0x02ec
        L_0x02ea:
            r15 = r29
        L_0x02ec:
            r15.add(r9)
            goto L_0x02f2
        L_0x02f0:
            r15 = r29
        L_0x02f2:
            int r11 = r9.f22498t0
            r30 = r6
            r6 = 1
            if (r11 != r6) goto L_0x0307
            if (r26 != 0) goto L_0x0301
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            goto L_0x0303
        L_0x0301:
            r6 = r26
        L_0x0303:
            r6.add(r9)
            goto L_0x0310
        L_0x0307:
            r6 = r26
            goto L_0x0310
        L_0x030a:
            r30 = r6
            r6 = r26
            r15 = r29
        L_0x0310:
            boolean r9 = r5 instanceof x.C2845a
            if (r9 == 0) goto L_0x036f
            boolean r9 = r5 instanceof x.C2845a
            if (r9 == 0) goto L_0x034e
            r9 = r5
            x.a r9 = (x.C2845a) r9
            int r11 = r9.P()
            if (r11 != 0) goto L_0x0331
            if (r28 != 0) goto L_0x0329
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            goto L_0x032b
        L_0x0329:
            r11 = r28
        L_0x032b:
            r11.add(r9)
        L_0x032e:
            r26 = r6
            goto L_0x0334
        L_0x0331:
            r11 = r28
            goto L_0x032e
        L_0x0334:
            int r6 = r9.P()
            r28 = r11
            r11 = 1
            if (r6 != r11) goto L_0x034b
            if (r23 != 0) goto L_0x0344
            java.util.ArrayList r23 = new java.util.ArrayList
            r23.<init>()
        L_0x0344:
            r6 = r23
            r6.add(r9)
            r23 = r6
        L_0x034b:
            r9 = r28
            goto L_0x0372
        L_0x034e:
            r26 = r6
            r6 = r5
            x.a r6 = (x.C2845a) r6
            if (r28 != 0) goto L_0x035b
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            goto L_0x035d
        L_0x035b:
            r9 = r28
        L_0x035d:
            r9.add(r6)
            if (r23 != 0) goto L_0x0367
            java.util.ArrayList r23 = new java.util.ArrayList
            r23.<init>()
        L_0x0367:
            r11 = r23
            r11.add(r6)
            r23 = r11
            goto L_0x0372
        L_0x036f:
            r26 = r6
            goto L_0x034b
        L_0x0372:
            x.c r6 = r5.f22417H
            x.c r6 = r6.f22407f
            if (r6 != 0) goto L_0x0392
            x.c r6 = r5.f22418J
            x.c r6 = r6.f22407f
            if (r6 != 0) goto L_0x0392
            if (r30 != 0) goto L_0x0392
            boolean r6 = r5 instanceof x.C2845a
            if (r6 != 0) goto L_0x0392
            if (r24 != 0) goto L_0x038b
            java.util.ArrayList r24 = new java.util.ArrayList
            r24.<init>()
        L_0x038b:
            r6 = r24
            r6.add(r5)
            r24 = r6
        L_0x0392:
            x.c r6 = r5.I
            x.c r6 = r6.f22407f
            if (r6 != 0) goto L_0x03b8
            x.c r6 = r5.f22419K
            x.c r6 = r6.f22407f
            if (r6 != 0) goto L_0x03b8
            x.c r6 = r5.f22420L
            x.c r6 = r6.f22407f
            if (r6 != 0) goto L_0x03b8
            if (r30 != 0) goto L_0x03b8
            boolean r6 = r5 instanceof x.C2845a
            if (r6 != 0) goto L_0x03b8
            if (r25 != 0) goto L_0x03b1
            java.util.ArrayList r25 = new java.util.ArrayList
            r25.<init>()
        L_0x03b1:
            r6 = r25
            r6.add(r5)
            r25 = r6
        L_0x03b8:
            int r5 = r27 + 1
            r6 = r26
            r11 = r31
            goto L_0x02a8
        L_0x03c0:
            r26 = r6
            r28 = r9
            r31 = r11
            r29 = r15
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            if (r26 == 0) goto L_0x03e5
            java.util.Iterator r6 = r26.iterator()
        L_0x03d3:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x03e5
            java.lang.Object r9 = r6.next()
            x.f r9 = (x.C2850f) r9
            r11 = 0
            r12 = 0
            y.g.b(r9, r11, r5, r12)
            goto L_0x03d3
        L_0x03e5:
            r11 = 0
            r12 = 0
            if (r28 == 0) goto L_0x0406
            java.util.Iterator r6 = r28.iterator()
        L_0x03ed:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x0406
            java.lang.Object r9 = r6.next()
            x.a r9 = (x.C2845a) r9
            y.m r15 = y.g.b(r9, r11, r5, r12)
            r9.N(r11, r5, r15)
            r15.a(r5)
            r11 = 0
            r12 = 0
            goto L_0x03ed
        L_0x0406:
            r6 = 2
            x.c r9 = r1.g(r6)
            java.util.HashSet r6 = r9.f22402a
            if (r6 == 0) goto L_0x0427
            java.util.Iterator r6 = r6.iterator()
        L_0x0413:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x0427
            java.lang.Object r9 = r6.next()
            x.c r9 = (x.C2847c) r9
            x.d r9 = r9.f22405d
            r11 = 0
            r12 = 0
            y.g.b(r9, r11, r5, r12)
            goto L_0x0413
        L_0x0427:
            r6 = 4
            x.c r6 = r1.g(r6)
            java.util.HashSet r6 = r6.f22402a
            if (r6 == 0) goto L_0x0448
            java.util.Iterator r6 = r6.iterator()
        L_0x0434:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x0448
            java.lang.Object r9 = r6.next()
            x.c r9 = (x.C2847c) r9
            x.d r9 = r9.f22405d
            r11 = 0
            r12 = 0
            y.g.b(r9, r11, r5, r12)
            goto L_0x0434
        L_0x0448:
            r6 = 7
            x.c r9 = r1.g(r6)
            java.util.HashSet r9 = r9.f22402a
            if (r9 == 0) goto L_0x0469
            java.util.Iterator r9 = r9.iterator()
        L_0x0455:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto L_0x0469
            java.lang.Object r11 = r9.next()
            x.c r11 = (x.C2847c) r11
            x.d r11 = r11.f22405d
            r12 = 0
            r15 = 0
            y.g.b(r11, r12, r5, r15)
            goto L_0x0455
        L_0x0469:
            r12 = 0
            r15 = 0
            if (r24 == 0) goto L_0x0481
            java.util.Iterator r9 = r24.iterator()
        L_0x0471:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto L_0x0481
            java.lang.Object r11 = r9.next()
            x.d r11 = (x.C2848d) r11
            y.g.b(r11, r12, r5, r15)
            goto L_0x0471
        L_0x0481:
            if (r29 == 0) goto L_0x0498
            java.util.Iterator r9 = r29.iterator()
        L_0x0487:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto L_0x0498
            java.lang.Object r11 = r9.next()
            x.f r11 = (x.C2850f) r11
            r12 = 1
            y.g.b(r11, r12, r5, r15)
            goto L_0x0487
        L_0x0498:
            r12 = 1
            if (r23 == 0) goto L_0x04b9
            java.util.Iterator r9 = r23.iterator()
        L_0x049f:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto L_0x04b9
            java.lang.Object r11 = r9.next()
            x.a r11 = (x.C2845a) r11
            y.m r6 = y.g.b(r11, r12, r5, r15)
            r11.N(r12, r5, r6)
            r6.a(r5)
            r6 = 7
            r12 = 1
            r15 = 0
            goto L_0x049f
        L_0x04b9:
            r12 = 3
            x.c r6 = r1.g(r12)
            java.util.HashSet r6 = r6.f22402a
            if (r6 == 0) goto L_0x04da
            java.util.Iterator r6 = r6.iterator()
        L_0x04c6:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x04da
            java.lang.Object r9 = r6.next()
            x.c r9 = (x.C2847c) r9
            x.d r9 = r9.f22405d
            r12 = 0
            r15 = 1
            y.g.b(r9, r15, r5, r12)
            goto L_0x04c6
        L_0x04da:
            r6 = 6
            x.c r6 = r1.g(r6)
            java.util.HashSet r6 = r6.f22402a
            if (r6 == 0) goto L_0x04fb
            java.util.Iterator r6 = r6.iterator()
        L_0x04e7:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x04fb
            java.lang.Object r9 = r6.next()
            x.c r9 = (x.C2847c) r9
            x.d r9 = r9.f22405d
            r12 = 0
            r15 = 1
            y.g.b(r9, r15, r5, r12)
            goto L_0x04e7
        L_0x04fb:
            r6 = 5
            x.c r9 = r1.g(r6)
            java.util.HashSet r6 = r9.f22402a
            if (r6 == 0) goto L_0x051c
            java.util.Iterator r6 = r6.iterator()
        L_0x0508:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x051c
            java.lang.Object r9 = r6.next()
            x.c r9 = (x.C2847c) r9
            x.d r9 = r9.f22405d
            r12 = 0
            r15 = 1
            y.g.b(r9, r15, r5, r12)
            goto L_0x0508
        L_0x051c:
            r6 = 7
            x.c r6 = r1.g(r6)
            java.util.HashSet r6 = r6.f22402a
            if (r6 == 0) goto L_0x053d
            java.util.Iterator r6 = r6.iterator()
        L_0x0529:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x053d
            java.lang.Object r9 = r6.next()
            x.c r9 = (x.C2847c) r9
            x.d r9 = r9.f22405d
            r12 = 0
            r15 = 1
            y.g.b(r9, r15, r5, r12)
            goto L_0x0529
        L_0x053d:
            r12 = 0
            r15 = 1
            if (r25 == 0) goto L_0x0555
            java.util.Iterator r6 = r25.iterator()
        L_0x0545:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x0555
            java.lang.Object r9 = r6.next()
            x.d r9 = (x.C2848d) r9
            y.g.b(r9, r15, r5, r12)
            goto L_0x0545
        L_0x0555:
            r6 = 0
        L_0x0556:
            if (r6 >= r14) goto L_0x05c1
            java.lang.Object r9 = r13.get(r6)
            x.d r9 = (x.C2848d) r9
            int[] r11 = r9.f22460o0
            r17 = 0
            r12 = r11[r17]
            r15 = 3
            if (r12 != r15) goto L_0x05bc
            r18 = 1
            r11 = r11[r18]
            if (r11 != r15) goto L_0x05bc
            int r11 = r9.f22457m0
            int r12 = r5.size()
            r15 = 0
        L_0x0574:
            if (r15 >= r12) goto L_0x058e
            java.lang.Object r23 = r5.get(r15)
            r24 = r6
            r6 = r23
            y.m r6 = (y.m) r6
            r23 = r12
            int r12 = r6.f23103b
            if (r11 != r12) goto L_0x0587
            goto L_0x0591
        L_0x0587:
            int r15 = r15 + 1
            r12 = r23
            r6 = r24
            goto L_0x0574
        L_0x058e:
            r24 = r6
            r6 = 0
        L_0x0591:
            int r9 = r9.n0
            int r11 = r5.size()
            r12 = 0
        L_0x0598:
            if (r12 >= r11) goto L_0x05ac
            java.lang.Object r15 = r5.get(r12)
            y.m r15 = (y.m) r15
            r23 = r11
            int r11 = r15.f23103b
            if (r9 != r11) goto L_0x05a7
            goto L_0x05ad
        L_0x05a7:
            int r12 = r12 + 1
            r11 = r23
            goto L_0x0598
        L_0x05ac:
            r15 = 0
        L_0x05ad:
            if (r6 == 0) goto L_0x05be
            if (r15 == 0) goto L_0x05be
            r11 = 0
            r6.c(r11, r15)
            r9 = 2
            r15.f23104c = r9
            r5.remove(r6)
            goto L_0x05be
        L_0x05bc:
            r24 = r6
        L_0x05be:
            int r6 = r24 + 1
            goto L_0x0556
        L_0x05c1:
            int r6 = r5.size()
            r15 = 1
            if (r6 > r15) goto L_0x05ca
            goto L_0x0664
        L_0x05ca:
            r17 = 0
            r6 = r22[r17]
            r9 = 2
            if (r6 != r9) goto L_0x05fd
            java.util.Iterator r6 = r5.iterator()
            r9 = 0
            r11 = 0
        L_0x05d7:
            boolean r12 = r6.hasNext()
            if (r12 == 0) goto L_0x05f3
            java.lang.Object r12 = r6.next()
            y.m r12 = (y.m) r12
            int r13 = r12.f23104c
            r15 = 1
            if (r13 != r15) goto L_0x05e9
            goto L_0x05d7
        L_0x05e9:
            r14 = 0
            int r13 = r12.b(r2, r14)
            if (r13 <= r9) goto L_0x05d7
            r11 = r12
            r9 = r13
            goto L_0x05d7
        L_0x05f3:
            r15 = 1
            if (r11 == 0) goto L_0x05fe
            r1.I(r15)
            r1.K(r9)
            goto L_0x05ff
        L_0x05fd:
            r15 = 1
        L_0x05fe:
            r11 = 0
        L_0x05ff:
            r6 = r22[r15]
            r9 = 2
            if (r6 != r9) goto L_0x062f
            java.util.Iterator r5 = r5.iterator()
            r6 = 0
            r9 = 0
        L_0x060a:
            boolean r12 = r5.hasNext()
            if (r12 == 0) goto L_0x0625
            java.lang.Object r12 = r5.next()
            y.m r12 = (y.m) r12
            int r13 = r12.f23104c
            if (r13 != 0) goto L_0x061b
            goto L_0x060a
        L_0x061b:
            r15 = 1
            int r13 = r12.b(r2, r15)
            if (r13 <= r6) goto L_0x060a
            r9 = r12
            r6 = r13
            goto L_0x060a
        L_0x0625:
            r15 = 1
            if (r9 == 0) goto L_0x062f
            r1.J(r15)
            r1.H(r6)
            goto L_0x0630
        L_0x062f:
            r9 = 0
        L_0x0630:
            if (r11 != 0) goto L_0x0634
            if (r9 == 0) goto L_0x0664
        L_0x0634:
            r9 = 2
            if (r8 != r9) goto L_0x064a
            int r5 = r1.o()
            if (r0 >= r5) goto L_0x0646
            if (r0 <= 0) goto L_0x0646
            r1.K(r0)
            r15 = 1
            r1.f22475D0 = r15
            goto L_0x064a
        L_0x0646:
            int r0 = r1.o()
        L_0x064a:
            r9 = 2
            if (r7 != r9) goto L_0x0660
            int r5 = r1.i()
            if (r4 >= r5) goto L_0x065c
            if (r4 <= 0) goto L_0x065c
            r1.H(r4)
            r15 = 1
            r1.f22476E0 = r15
            goto L_0x0660
        L_0x065c:
            int r4 = r1.i()
        L_0x0660:
            r5 = r4
            r4 = r0
            r0 = 1
            goto L_0x0667
        L_0x0664:
            r5 = r4
            r4 = r0
            r0 = 0
        L_0x0667:
            r6 = 64
            boolean r9 = r1.S(r6)
            if (r9 != 0) goto L_0x067a
            r9 = 128(0x80, float:1.794E-43)
            boolean r9 = r1.S(r9)
            if (r9 == 0) goto L_0x0678
            goto L_0x067a
        L_0x0678:
            r9 = 0
            goto L_0x067b
        L_0x067a:
            r9 = 1
        L_0x067b:
            r2.getClass()
            r11 = 0
            r2.f21884g = r11
            int r12 = r1.f22474C0
            if (r12 == 0) goto L_0x068b
            if (r9 == 0) goto L_0x068b
            r15 = 1
            r2.f21884g = r15
            goto L_0x068c
        L_0x068b:
            r15 = 1
        L_0x068c:
            java.util.ArrayList r9 = r1.f22483p0
            r12 = r22[r11]
            r13 = 2
            if (r12 == r13) goto L_0x069a
            r12 = r22[r15]
            if (r12 != r13) goto L_0x0698
            goto L_0x069a
        L_0x0698:
            r12 = r11
            goto L_0x069b
        L_0x069a:
            r12 = 1
        L_0x069b:
            r1.f22492y0 = r11
            r1.f22493z0 = r11
            r11 = 0
        L_0x06a0:
            if (r11 >= r3) goto L_0x06b6
            java.util.ArrayList r13 = r1.f22483p0
            java.lang.Object r13 = r13.get(r11)
            x.d r13 = (x.C2848d) r13
            boolean r14 = r13 instanceof x.C2849e
            if (r14 == 0) goto L_0x06b3
            x.e r13 = (x.C2849e) r13
            r13.Q()
        L_0x06b3:
            int r11 = r11 + 1
            goto L_0x06a0
        L_0x06b6:
            boolean r11 = r1.S(r6)
            r13 = r0
            r0 = 0
            r14 = 1
        L_0x06bd:
            if (r14 == 0) goto L_0x090f
            r18 = 1
            int r15 = r0 + 1
            r2.t()     // Catch:{ Exception -> 0x06df }
            r6 = 0
            r1.f22492y0 = r6     // Catch:{ Exception -> 0x06df }
            r1.f22493z0 = r6     // Catch:{ Exception -> 0x06df }
            r1.e(r2)     // Catch:{ Exception -> 0x06df }
            r0 = 0
        L_0x06cf:
            if (r0 >= r3) goto L_0x06e8
            java.util.ArrayList r6 = r1.f22483p0     // Catch:{ Exception -> 0x06df }
            java.lang.Object r6 = r6.get(r0)     // Catch:{ Exception -> 0x06df }
            x.d r6 = (x.C2848d) r6     // Catch:{ Exception -> 0x06df }
            r6.e(r2)     // Catch:{ Exception -> 0x06df }
            int r0 = r0 + 1
            goto L_0x06cf
        L_0x06df:
            r0 = move-exception
            r23 = r10
            r24 = r12
            r6 = 0
            r12 = 5
            goto L_0x07af
        L_0x06e8:
            r1.O(r2)     // Catch:{ Exception -> 0x06df }
            java.lang.ref.WeakReference r0 = r1.f22477F0     // Catch:{ Exception -> 0x071a }
            if (r0 == 0) goto L_0x0720
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x071a }
            if (r0 == 0) goto L_0x0720
            java.lang.ref.WeakReference r0 = r1.f22477F0     // Catch:{ Exception -> 0x071a }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x071a }
            x.c r0 = (x.C2847c) r0     // Catch:{ Exception -> 0x071a }
            v.f r6 = r2.k(r10)     // Catch:{ Exception -> 0x071a }
            v.c r14 = r1.f22489v0     // Catch:{ Exception -> 0x071a }
            v.f r0 = r14.k(r0)     // Catch:{ Exception -> 0x071a }
            r23 = r10
            r24 = r12
            r10 = 0
            r12 = 5
            r14.f(r0, r6, r10, r12)     // Catch:{ Exception -> 0x0714 }
            r12 = 0
            r1.f22477F0 = r12     // Catch:{ Exception -> 0x0714 }
            goto L_0x0724
        L_0x0714:
            r0 = move-exception
        L_0x0715:
            r6 = 0
            r12 = 5
        L_0x0717:
            r14 = 1
            goto L_0x07af
        L_0x071a:
            r0 = move-exception
            r23 = r10
            r24 = r12
            goto L_0x0715
        L_0x0720:
            r23 = r10
            r24 = r12
        L_0x0724:
            java.lang.ref.WeakReference r0 = r1.f22479H0     // Catch:{ Exception -> 0x0714 }
            if (r0 == 0) goto L_0x074a
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0714 }
            if (r0 == 0) goto L_0x074a
            java.lang.ref.WeakReference r0 = r1.f22479H0     // Catch:{ Exception -> 0x0714 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0714 }
            x.c r0 = (x.C2847c) r0     // Catch:{ Exception -> 0x0714 }
            x.c r6 = r1.f22419K     // Catch:{ Exception -> 0x0714 }
            v.f r6 = r2.k(r6)     // Catch:{ Exception -> 0x0714 }
            v.c r10 = r1.f22489v0     // Catch:{ Exception -> 0x0714 }
            v.f r0 = r10.k(r0)     // Catch:{ Exception -> 0x0714 }
            r12 = 5
            r14 = 0
            r10.f(r6, r0, r14, r12)     // Catch:{ Exception -> 0x0714 }
            r12 = 0
            r1.f22479H0 = r12     // Catch:{ Exception -> 0x0714 }
        L_0x074a:
            java.lang.ref.WeakReference r0 = r1.f22478G0     // Catch:{ Exception -> 0x0714 }
            if (r0 == 0) goto L_0x0777
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0714 }
            if (r0 == 0) goto L_0x0777
            java.lang.ref.WeakReference r0 = r1.f22478G0     // Catch:{ Exception -> 0x0714 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0714 }
            x.c r0 = (x.C2847c) r0     // Catch:{ Exception -> 0x0714 }
            r6 = r31
            v.f r10 = r2.k(r6)     // Catch:{ Exception -> 0x0773 }
            v.c r12 = r1.f22489v0     // Catch:{ Exception -> 0x0773 }
            v.f r0 = r12.k(r0)     // Catch:{ Exception -> 0x0773 }
            r31 = r6
            r6 = 5
            r14 = 0
            r12.f(r0, r10, r14, r6)     // Catch:{ Exception -> 0x0714 }
            r12 = 0
            r1.f22478G0 = r12     // Catch:{ Exception -> 0x0714 }
            goto L_0x0777
        L_0x0773:
            r0 = move-exception
            r31 = r6
            goto L_0x0715
        L_0x0777:
            java.lang.ref.WeakReference r0 = r1.f22480I0     // Catch:{ Exception -> 0x0714 }
            if (r0 == 0) goto L_0x07a8
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0714 }
            if (r0 == 0) goto L_0x07a8
            java.lang.ref.WeakReference r0 = r1.f22480I0     // Catch:{ Exception -> 0x0714 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0714 }
            x.c r0 = (x.C2847c) r0     // Catch:{ Exception -> 0x0714 }
            x.c r6 = r1.f22418J     // Catch:{ Exception -> 0x0714 }
            v.f r6 = r2.k(r6)     // Catch:{ Exception -> 0x0714 }
            v.c r10 = r1.f22489v0     // Catch:{ Exception -> 0x07a5 }
            v.f r0 = r10.k(r0)     // Catch:{ Exception -> 0x07a5 }
            r12 = 5
            r14 = 0
            r10.f(r6, r0, r14, r12)     // Catch:{ Exception -> 0x07a1 }
            r6 = 0
            r1.f22480I0 = r6     // Catch:{ Exception -> 0x079e }
            goto L_0x07aa
        L_0x079e:
            r0 = move-exception
            goto L_0x0717
        L_0x07a1:
            r0 = move-exception
            r6 = 0
            goto L_0x0717
        L_0x07a5:
            r0 = move-exception
            goto L_0x0715
        L_0x07a8:
            r6 = 0
            r12 = 5
        L_0x07aa:
            r2.p()     // Catch:{ Exception -> 0x079e }
            r14 = 1
            goto L_0x07c5
        L_0x07af:
            r0.printStackTrace()
            java.io.PrintStream r10 = java.lang.System.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r12 = "EXCEPTION : "
            r6.<init>(r12)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            r10.println(r0)
        L_0x07c5:
            boolean[] r0 = x.C2851g.f22500a
            if (r14 == 0) goto L_0x080a
            r17 = 0
            r19 = 2
            r0[r19] = r17
            r6 = 64
            boolean r10 = r1.S(r6)
            r1.M(r2, r10)
            java.util.ArrayList r12 = r1.f22483p0
            int r12 = r12.size()
            r14 = 0
            r16 = 0
        L_0x07e1:
            if (r14 >= r12) goto L_0x0806
            java.util.ArrayList r6 = r1.f22483p0
            java.lang.Object r6 = r6.get(r14)
            x.d r6 = (x.C2848d) r6
            r6.M(r2, r10)
            r26 = r0
            int r0 = r6.f22448h
            r27 = r10
            r10 = -1
            if (r0 != r10) goto L_0x07fb
            int r0 = r6.f22450i
            if (r0 == r10) goto L_0x07fd
        L_0x07fb:
            r16 = 1
        L_0x07fd:
            int r14 = r14 + 1
            r0 = r26
            r10 = r27
            r6 = 64
            goto L_0x07e1
        L_0x0806:
            r26 = r0
            r10 = -1
            goto L_0x0823
        L_0x080a:
            r26 = r0
            r10 = -1
            r1.M(r2, r11)
            r0 = 0
        L_0x0811:
            if (r0 >= r3) goto L_0x0821
            java.util.ArrayList r6 = r1.f22483p0
            java.lang.Object r6 = r6.get(r0)
            x.d r6 = (x.C2848d) r6
            r6.M(r2, r11)
            int r0 = r0 + 1
            goto L_0x0811
        L_0x0821:
            r16 = 0
        L_0x0823:
            r0 = 8
            if (r24 == 0) goto L_0x088a
            if (r15 >= r0) goto L_0x088a
            r19 = 2
            boolean r6 = r26[r19]
            if (r6 == 0) goto L_0x088a
            r6 = 0
            r12 = 0
            r14 = 0
        L_0x0832:
            if (r6 >= r3) goto L_0x0859
            java.util.ArrayList r10 = r1.f22483p0
            java.lang.Object r10 = r10.get(r6)
            x.d r10 = (x.C2848d) r10
            int r0 = r10.f22431X
            int r27 = r10.o()
            int r0 = r27 + r0
            int r12 = java.lang.Math.max(r12, r0)
            int r0 = r10.f22432Y
            int r10 = r10.i()
            int r10 = r10 + r0
            int r14 = java.lang.Math.max(r14, r10)
            int r6 = r6 + 1
            r0 = 8
            r10 = -1
            goto L_0x0832
        L_0x0859:
            int r0 = r1.f22435a0
            int r0 = java.lang.Math.max(r0, r12)
            int r6 = r1.f22437b0
            int r6 = java.lang.Math.max(r6, r14)
            r10 = 2
            if (r8 != r10) goto L_0x0878
            int r12 = r1.o()
            if (r12 >= r0) goto L_0x0878
            r1.K(r0)
            r17 = 0
            r22[r17] = r10
            r13 = 1
            r16 = 1
        L_0x0878:
            if (r7 != r10) goto L_0x088a
            int r0 = r1.i()
            if (r0 >= r6) goto L_0x088a
            r1.H(r6)
            r18 = 1
            r22[r18] = r10
            r13 = 1
            r16 = 1
        L_0x088a:
            int r0 = r1.f22435a0
            int r6 = r1.o()
            int r0 = java.lang.Math.max(r0, r6)
            int r6 = r1.o()
            if (r0 <= r6) goto L_0x08a7
            r1.K(r0)
            r14 = 1
            r17 = 0
            r22[r17] = r14
            r16 = r14
            r18 = r16
            goto L_0x08aa
        L_0x08a7:
            r14 = 1
            r18 = r13
        L_0x08aa:
            int r0 = r1.f22437b0
            int r6 = r1.i()
            int r0 = java.lang.Math.max(r0, r6)
            int r6 = r1.i()
            if (r0 <= r6) goto L_0x08c3
            r1.H(r0)
            r22[r14] = r14
            r0 = r14
            r16 = r0
            goto L_0x08c5
        L_0x08c3:
            r0 = r18
        L_0x08c5:
            if (r0 != 0) goto L_0x08ff
            r17 = 0
            r6 = r22[r17]
            r10 = 2
            if (r6 != r10) goto L_0x08e0
            if (r4 <= 0) goto L_0x08e0
            int r6 = r1.o()
            if (r6 <= r4) goto L_0x08e0
            r1.f22475D0 = r14
            r22[r17] = r14
            r1.K(r4)
            r0 = r14
            r16 = r0
        L_0x08e0:
            r6 = r22[r14]
            r10 = 2
            if (r6 != r10) goto L_0x08f9
            if (r5 <= 0) goto L_0x08f9
            int r6 = r1.i()
            if (r6 <= r5) goto L_0x08f9
            r1.f22476E0 = r14
            r22[r14] = r14
            r1.H(r5)
            r0 = 8
            r6 = 1
            r13 = 1
            goto L_0x0901
        L_0x08f9:
            r13 = r0
            r6 = r16
            r0 = 8
            goto L_0x0901
        L_0x08ff:
            r10 = 2
            goto L_0x08f9
        L_0x0901:
            if (r15 <= r0) goto L_0x0905
            r14 = 0
            goto L_0x0906
        L_0x0905:
            r14 = r6
        L_0x0906:
            r0 = r15
            r10 = r23
            r12 = r24
            r6 = 64
            goto L_0x06bd
        L_0x090f:
            r1.f22483p0 = r9
            if (r13 == 0) goto L_0x091b
            r17 = 0
            r22[r17] = r8
            r18 = 1
            r22[r18] = r7
        L_0x091b:
            Y0.V r0 = r2.f21888l
            r1.C(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x.C2849e.Q():void");
    }

    public final boolean S(int i6) {
        if ((this.f22474C0 & i6) == i6) {
            return true;
        }
        return false;
    }

    public final void l(StringBuilder sb) {
        sb.append(this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.f22428T);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.U);
        sb.append("\n");
        Iterator it = this.f22483p0.iterator();
        while (it.hasNext()) {
            ((C2848d) it.next()).l(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
