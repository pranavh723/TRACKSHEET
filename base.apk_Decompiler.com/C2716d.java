package v;

import B0.i;
import java.util.Arrays;
import u3.C2694i;

/* renamed from: v.d  reason: case insensitive filesystem */
public final class C2716d extends C2714b {

    /* renamed from: f  reason: collision with root package name */
    public C2718f[] f21892f;

    /* renamed from: g  reason: collision with root package name */
    public C2718f[] f21893g;

    /* renamed from: h  reason: collision with root package name */
    public int f21894h;

    /* renamed from: i  reason: collision with root package name */
    public C2694i f21895i;

    public final C2718f d(boolean[] zArr) {
        int i6 = -1;
        for (int i7 = 0; i7 < this.f21894h; i7++) {
            C2718f[] fVarArr = this.f21892f;
            C2718f fVar = fVarArr[i7];
            if (!zArr[fVar.f21901s]) {
                C2694i iVar = this.f21895i;
                iVar.f21744s = fVar;
                int i8 = 8;
                if (i6 != -1) {
                    C2718f fVar2 = fVarArr[i6];
                    while (true) {
                        if (i8 < 0) {
                            break;
                        }
                        float f6 = fVar2.f21907y[i8];
                        float f7 = ((C2718f) iVar.f21744s).f21907y[i8];
                        if (f7 == f6) {
                            i8--;
                        } else if (f7 >= f6) {
                        }
                    }
                } else {
                    while (true) {
                        if (i8 < 0) {
                            break;
                        }
                        float f8 = ((C2718f) iVar.f21744s).f21907y[i8];
                        if (f8 > 0.0f) {
                            break;
                        } else if (f8 < 0.0f) {
                            break;
                        } else {
                            i8--;
                        }
                    }
                }
                i6 = i7;
            }
        }
        if (i6 == -1) {
            return null;
        }
        return this.f21892f[i6];
    }

    public final boolean e() {
        if (this.f21894h == 0) {
            return true;
        }
        return false;
    }

    public final void i(C2715c cVar, C2714b bVar, boolean z3) {
        C2714b bVar2 = bVar;
        C2718f fVar = bVar2.f21871a;
        if (fVar != null) {
            C2713a aVar = bVar2.f21874d;
            int d6 = aVar.d();
            for (int i6 = 0; i6 < d6; i6++) {
                C2718f e4 = aVar.e(i6);
                float f6 = aVar.f(i6);
                C2694i iVar = this.f21895i;
                iVar.f21744s = e4;
                boolean z6 = e4.f21900r;
                float[] fArr = fVar.f21907y;
                if (z6) {
                    boolean z7 = true;
                    for (int i7 = 0; i7 < 9; i7++) {
                        float[] fArr2 = ((C2718f) iVar.f21744s).f21907y;
                        float f7 = (fArr[i7] * f6) + fArr2[i7];
                        fArr2[i7] = f7;
                        if (Math.abs(f7) < 1.0E-4f) {
                            ((C2718f) iVar.f21744s).f21907y[i7] = 0.0f;
                        } else {
                            z7 = false;
                        }
                    }
                    if (z7) {
                        ((C2716d) iVar.f21745t).k((C2718f) iVar.f21744s);
                    }
                } else {
                    for (int i8 = 0; i8 < 9; i8++) {
                        float f8 = fArr[i8];
                        if (f8 != 0.0f) {
                            float f9 = f8 * f6;
                            if (Math.abs(f9) < 1.0E-4f) {
                                f9 = 0.0f;
                            }
                            ((C2718f) iVar.f21744s).f21907y[i8] = f9;
                        } else {
                            ((C2718f) iVar.f21744s).f21907y[i8] = 0.0f;
                        }
                    }
                    j(e4);
                }
                this.f21872b = (bVar2.f21872b * f6) + this.f21872b;
            }
            k(fVar);
        }
    }

    public final void j(C2718f fVar) {
        int i6;
        int i7 = this.f21894h + 1;
        C2718f[] fVarArr = this.f21892f;
        if (i7 > fVarArr.length) {
            C2718f[] fVarArr2 = (C2718f[]) Arrays.copyOf(fVarArr, fVarArr.length * 2);
            this.f21892f = fVarArr2;
            this.f21893g = (C2718f[]) Arrays.copyOf(fVarArr2, fVarArr2.length * 2);
        }
        C2718f[] fVarArr3 = this.f21892f;
        int i8 = this.f21894h;
        fVarArr3[i8] = fVar;
        int i9 = i8 + 1;
        this.f21894h = i9;
        if (i9 > 1 && fVarArr3[i8].f21901s > fVar.f21901s) {
            int i10 = 0;
            while (true) {
                i6 = this.f21894h;
                if (i10 >= i6) {
                    break;
                }
                this.f21893g[i10] = this.f21892f[i10];
                i10++;
            }
            Arrays.sort(this.f21893g, 0, i6, new i(6));
            for (int i11 = 0; i11 < this.f21894h; i11++) {
                this.f21892f[i11] = this.f21893g[i11];
            }
        }
        fVar.f21900r = true;
        fVar.a(this);
    }

    public final void k(C2718f fVar) {
        int i6 = 0;
        while (i6 < this.f21894h) {
            if (this.f21892f[i6] == fVar) {
                while (true) {
                    int i7 = this.f21894h;
                    if (i6 < i7 - 1) {
                        C2718f[] fVarArr = this.f21892f;
                        int i8 = i6 + 1;
                        fVarArr[i6] = fVarArr[i8];
                        i6 = i8;
                    } else {
                        this.f21894h = i7 - 1;
                        fVar.f21900r = false;
                        return;
                    }
                }
            } else {
                i6++;
            }
        }
    }

    public final String toString() {
        String str = " goal -> (" + this.f21872b + ") : ";
        for (int i6 = 0; i6 < this.f21894h; i6++) {
            C2718f fVar = this.f21892f[i6];
            C2694i iVar = this.f21895i;
            iVar.f21744s = fVar;
            str = str + iVar + " ";
        }
        return str;
    }
}
