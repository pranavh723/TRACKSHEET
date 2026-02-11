package v;

import Y0.V;
import java.util.Arrays;
import n.C2477s;

/* renamed from: v.a  reason: case insensitive filesystem */
public final class C2713a {

    /* renamed from: a  reason: collision with root package name */
    public int f21862a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final C2714b f21863b;

    /* renamed from: c  reason: collision with root package name */
    public final V f21864c;

    /* renamed from: d  reason: collision with root package name */
    public int f21865d = 8;

    /* renamed from: e  reason: collision with root package name */
    public int[] f21866e = new int[8];

    /* renamed from: f  reason: collision with root package name */
    public int[] f21867f = new int[8];

    /* renamed from: g  reason: collision with root package name */
    public float[] f21868g = new float[8];

    /* renamed from: h  reason: collision with root package name */
    public int f21869h = -1;

    /* renamed from: i  reason: collision with root package name */
    public int f21870i = -1;
    public boolean j = false;

    public C2713a(C2714b bVar, V v6) {
        this.f21863b = bVar;
        this.f21864c = v6;
    }

    public final void a(C2718f fVar, float f6, boolean z3) {
        if (f6 <= -0.001f || f6 >= 0.001f) {
            int i6 = this.f21869h;
            C2714b bVar = this.f21863b;
            if (i6 == -1) {
                this.f21869h = 0;
                this.f21868g[0] = f6;
                this.f21866e[0] = fVar.f21901s;
                this.f21867f[0] = -1;
                fVar.f21898B++;
                fVar.a(bVar);
                this.f21862a++;
                if (!this.j) {
                    int i7 = this.f21870i + 1;
                    this.f21870i = i7;
                    int[] iArr = this.f21866e;
                    if (i7 >= iArr.length) {
                        this.j = true;
                        this.f21870i = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i8 = 0;
            int i9 = -1;
            while (i6 != -1 && i8 < this.f21862a) {
                int i10 = this.f21866e[i6];
                int i11 = fVar.f21901s;
                if (i10 == i11) {
                    float[] fArr = this.f21868g;
                    float f7 = fArr[i6] + f6;
                    if (f7 > -0.001f && f7 < 0.001f) {
                        f7 = 0.0f;
                    }
                    fArr[i6] = f7;
                    if (f7 == 0.0f) {
                        if (i6 == this.f21869h) {
                            this.f21869h = this.f21867f[i6];
                        } else {
                            int[] iArr2 = this.f21867f;
                            iArr2[i9] = iArr2[i6];
                        }
                        if (z3) {
                            fVar.b(bVar);
                        }
                        if (this.j) {
                            this.f21870i = i6;
                        }
                        fVar.f21898B--;
                        this.f21862a--;
                        return;
                    }
                    return;
                }
                if (i10 < i11) {
                    i9 = i6;
                }
                i6 = this.f21867f[i6];
                i8++;
            }
            int i12 = this.f21870i;
            int i13 = i12 + 1;
            if (this.j) {
                int[] iArr3 = this.f21866e;
                if (iArr3[i12] != -1) {
                    i12 = iArr3.length;
                }
            } else {
                i12 = i13;
            }
            int[] iArr4 = this.f21866e;
            if (i12 >= iArr4.length && this.f21862a < iArr4.length) {
                int i14 = 0;
                while (true) {
                    int[] iArr5 = this.f21866e;
                    if (i14 >= iArr5.length) {
                        break;
                    } else if (iArr5[i14] == -1) {
                        i12 = i14;
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            int[] iArr6 = this.f21866e;
            if (i12 >= iArr6.length) {
                i12 = iArr6.length;
                int i15 = this.f21865d * 2;
                this.f21865d = i15;
                this.j = false;
                this.f21870i = i12 - 1;
                this.f21868g = Arrays.copyOf(this.f21868g, i15);
                this.f21866e = Arrays.copyOf(this.f21866e, this.f21865d);
                this.f21867f = Arrays.copyOf(this.f21867f, this.f21865d);
            }
            this.f21866e[i12] = fVar.f21901s;
            this.f21868g[i12] = f6;
            if (i9 != -1) {
                int[] iArr7 = this.f21867f;
                iArr7[i12] = iArr7[i9];
                iArr7[i9] = i12;
            } else {
                this.f21867f[i12] = this.f21869h;
                this.f21869h = i12;
            }
            fVar.f21898B++;
            fVar.a(bVar);
            this.f21862a++;
            if (!this.j) {
                this.f21870i++;
            }
            int i16 = this.f21870i;
            int[] iArr8 = this.f21866e;
            if (i16 >= iArr8.length) {
                this.j = true;
                this.f21870i = iArr8.length - 1;
            }
        }
    }

    public final void b() {
        int i6 = this.f21869h;
        int i7 = 0;
        while (i6 != -1 && i7 < this.f21862a) {
            C2718f fVar = ((C2718f[]) this.f21864c.f6799u)[this.f21866e[i6]];
            if (fVar != null) {
                fVar.b(this.f21863b);
            }
            i6 = this.f21867f[i6];
            i7++;
        }
        this.f21869h = -1;
        this.f21870i = -1;
        this.j = false;
        this.f21862a = 0;
    }

    public final float c(C2718f fVar) {
        int i6 = this.f21869h;
        int i7 = 0;
        while (i6 != -1 && i7 < this.f21862a) {
            if (this.f21866e[i6] == fVar.f21901s) {
                return this.f21868g[i6];
            }
            i6 = this.f21867f[i6];
            i7++;
        }
        return 0.0f;
    }

    public final int d() {
        return this.f21862a;
    }

    public final C2718f e(int i6) {
        int i7 = this.f21869h;
        int i8 = 0;
        while (i7 != -1 && i8 < this.f21862a) {
            if (i8 == i6) {
                return ((C2718f[]) this.f21864c.f6799u)[this.f21866e[i7]];
            }
            i7 = this.f21867f[i7];
            i8++;
        }
        return null;
    }

    public final float f(int i6) {
        int i7 = this.f21869h;
        int i8 = 0;
        while (i7 != -1 && i8 < this.f21862a) {
            if (i8 == i6) {
                return this.f21868g[i7];
            }
            i7 = this.f21867f[i7];
            i8++;
        }
        return 0.0f;
    }

    public final void g(C2718f fVar, float f6) {
        if (f6 == 0.0f) {
            h(fVar, true);
            return;
        }
        int i6 = this.f21869h;
        C2714b bVar = this.f21863b;
        if (i6 == -1) {
            this.f21869h = 0;
            this.f21868g[0] = f6;
            this.f21866e[0] = fVar.f21901s;
            this.f21867f[0] = -1;
            fVar.f21898B++;
            fVar.a(bVar);
            this.f21862a++;
            if (!this.j) {
                int i7 = this.f21870i + 1;
                this.f21870i = i7;
                int[] iArr = this.f21866e;
                if (i7 >= iArr.length) {
                    this.j = true;
                    this.f21870i = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i8 = 0;
        int i9 = -1;
        while (i6 != -1 && i8 < this.f21862a) {
            int i10 = this.f21866e[i6];
            int i11 = fVar.f21901s;
            if (i10 == i11) {
                this.f21868g[i6] = f6;
                return;
            }
            if (i10 < i11) {
                i9 = i6;
            }
            i6 = this.f21867f[i6];
            i8++;
        }
        int i12 = this.f21870i;
        int i13 = i12 + 1;
        if (this.j) {
            int[] iArr2 = this.f21866e;
            if (iArr2[i12] != -1) {
                i12 = iArr2.length;
            }
        } else {
            i12 = i13;
        }
        int[] iArr3 = this.f21866e;
        if (i12 >= iArr3.length && this.f21862a < iArr3.length) {
            int i14 = 0;
            while (true) {
                int[] iArr4 = this.f21866e;
                if (i14 >= iArr4.length) {
                    break;
                } else if (iArr4[i14] == -1) {
                    i12 = i14;
                    break;
                } else {
                    i14++;
                }
            }
        }
        int[] iArr5 = this.f21866e;
        if (i12 >= iArr5.length) {
            i12 = iArr5.length;
            int i15 = this.f21865d * 2;
            this.f21865d = i15;
            this.j = false;
            this.f21870i = i12 - 1;
            this.f21868g = Arrays.copyOf(this.f21868g, i15);
            this.f21866e = Arrays.copyOf(this.f21866e, this.f21865d);
            this.f21867f = Arrays.copyOf(this.f21867f, this.f21865d);
        }
        this.f21866e[i12] = fVar.f21901s;
        this.f21868g[i12] = f6;
        if (i9 != -1) {
            int[] iArr6 = this.f21867f;
            iArr6[i12] = iArr6[i9];
            iArr6[i9] = i12;
        } else {
            this.f21867f[i12] = this.f21869h;
            this.f21869h = i12;
        }
        fVar.f21898B++;
        fVar.a(bVar);
        int i16 = this.f21862a + 1;
        this.f21862a = i16;
        if (!this.j) {
            this.f21870i++;
        }
        int[] iArr7 = this.f21866e;
        if (i16 >= iArr7.length) {
            this.j = true;
        }
        if (this.f21870i >= iArr7.length) {
            this.j = true;
            this.f21870i = iArr7.length - 1;
        }
    }

    public final float h(C2718f fVar, boolean z3) {
        int i6 = this.f21869h;
        if (i6 == -1) {
            return 0.0f;
        }
        int i7 = 0;
        int i8 = -1;
        while (i6 != -1 && i7 < this.f21862a) {
            if (this.f21866e[i6] == fVar.f21901s) {
                if (i6 == this.f21869h) {
                    this.f21869h = this.f21867f[i6];
                } else {
                    int[] iArr = this.f21867f;
                    iArr[i8] = iArr[i6];
                }
                if (z3) {
                    fVar.b(this.f21863b);
                }
                fVar.f21898B--;
                this.f21862a--;
                this.f21866e[i6] = -1;
                if (this.j) {
                    this.f21870i = i6;
                }
                return this.f21868g[i6];
            }
            i7++;
            i8 = i6;
            i6 = this.f21867f[i6];
        }
        return 0.0f;
    }

    public final String toString() {
        int i6 = this.f21869h;
        String str = "";
        int i7 = 0;
        while (i6 != -1 && i7 < this.f21862a) {
            StringBuilder c2 = C2717e.c(C2477s.d(str, " -> "));
            c2.append(this.f21868g[i6]);
            c2.append(" : ");
            StringBuilder c6 = C2717e.c(c2.toString());
            c6.append(((C2718f[]) this.f21864c.f6799u)[this.f21866e[i6]]);
            str = c6.toString();
            i6 = this.f21867f[i6];
            i7++;
        }
        return str;
    }
}
