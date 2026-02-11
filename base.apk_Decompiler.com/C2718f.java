package v;

import java.util.Arrays;

/* renamed from: v.f  reason: case insensitive filesystem */
public final class C2718f implements Comparable {

    /* renamed from: A  reason: collision with root package name */
    public int f21897A = 0;

    /* renamed from: B  reason: collision with root package name */
    public int f21898B = 0;

    /* renamed from: C  reason: collision with root package name */
    public int f21899C;

    /* renamed from: r  reason: collision with root package name */
    public boolean f21900r;

    /* renamed from: s  reason: collision with root package name */
    public int f21901s = -1;

    /* renamed from: t  reason: collision with root package name */
    public int f21902t = -1;

    /* renamed from: u  reason: collision with root package name */
    public int f21903u = 0;

    /* renamed from: v  reason: collision with root package name */
    public float f21904v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f21905w = false;

    /* renamed from: x  reason: collision with root package name */
    public final float[] f21906x = new float[9];

    /* renamed from: y  reason: collision with root package name */
    public final float[] f21907y = new float[9];

    /* renamed from: z  reason: collision with root package name */
    public C2714b[] f21908z = new C2714b[16];

    public C2718f(int i6) {
        this.f21899C = i6;
    }

    public final void a(C2714b bVar) {
        int i6 = 0;
        while (true) {
            int i7 = this.f21897A;
            if (i6 >= i7) {
                C2714b[] bVarArr = this.f21908z;
                if (i7 >= bVarArr.length) {
                    this.f21908z = (C2714b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                C2714b[] bVarArr2 = this.f21908z;
                int i8 = this.f21897A;
                bVarArr2[i8] = bVar;
                this.f21897A = i8 + 1;
                return;
            } else if (this.f21908z[i6] != bVar) {
                i6++;
            } else {
                return;
            }
        }
    }

    public final void b(C2714b bVar) {
        int i6 = this.f21897A;
        int i7 = 0;
        while (i7 < i6) {
            if (this.f21908z[i7] == bVar) {
                while (i7 < i6 - 1) {
                    C2714b[] bVarArr = this.f21908z;
                    int i8 = i7 + 1;
                    bVarArr[i7] = bVarArr[i8];
                    i7 = i8;
                }
                this.f21897A--;
                return;
            }
            i7++;
        }
    }

    public final void c() {
        this.f21899C = 5;
        this.f21903u = 0;
        this.f21901s = -1;
        this.f21902t = -1;
        this.f21904v = 0.0f;
        this.f21905w = false;
        int i6 = this.f21897A;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f21908z[i7] = null;
        }
        this.f21897A = 0;
        this.f21898B = 0;
        this.f21900r = false;
        Arrays.fill(this.f21907y, 0.0f);
    }

    public final int compareTo(Object obj) {
        return this.f21901s - ((C2718f) obj).f21901s;
    }

    public final void d(C2715c cVar, float f6) {
        this.f21904v = f6;
        this.f21905w = true;
        int i6 = this.f21897A;
        this.f21902t = -1;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f21908z[i7].h(cVar, this, false);
        }
        this.f21897A = 0;
    }

    public final void e(C2715c cVar, C2714b bVar) {
        int i6 = this.f21897A;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f21908z[i7].i(cVar, bVar, false);
        }
        this.f21897A = 0;
    }

    public final String toString() {
        return "" + this.f21901s;
    }
}
