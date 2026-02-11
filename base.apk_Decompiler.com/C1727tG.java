package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Random;

/* renamed from: com.google.android.gms.internal.ads.tG  reason: case insensitive filesystem */
public final class C1727tG {

    /* renamed from: a  reason: collision with root package name */
    public final Random f16712a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f16713b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f16714c;

    public C1727tG() {
        this(new Random());
    }

    public final C1727tG a(int i6) {
        Random random;
        int[] iArr;
        int[] iArr2 = new int[i6];
        int[] iArr3 = new int[i6];
        int i7 = 0;
        while (true) {
            random = this.f16712a;
            iArr = this.f16713b;
            if (i7 >= i6) {
                break;
            }
            iArr2[i7] = random.nextInt(iArr.length + 1);
            int i8 = i7 + 1;
            int nextInt = random.nextInt(i8);
            iArr3[i7] = iArr3[nextInt];
            iArr3[nextInt] = i7;
            i7 = i8;
        }
        Arrays.sort(iArr2);
        int[] iArr4 = new int[(iArr.length + i6)];
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < iArr.length + i6; i11++) {
            if (i9 >= i6 || i10 != iArr2[i9]) {
                int i12 = i10 + 1;
                int i13 = iArr[i10];
                iArr4[i11] = i13;
                if (i13 >= 0) {
                    iArr4[i11] = i13 + i6;
                }
                i10 = i12;
            } else {
                iArr4[i11] = iArr3[i9];
                i9++;
            }
        }
        return new C1727tG(iArr4, new Random(random.nextLong()));
    }

    public C1727tG(Random random) {
        this(new int[0], random);
    }

    public C1727tG(int[] iArr, Random random) {
        this.f16713b = iArr;
        this.f16712a = random;
        this.f16714c = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.f16714c[iArr[i6]] = i6;
        }
    }
}
