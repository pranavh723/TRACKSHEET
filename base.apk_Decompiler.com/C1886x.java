package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.x  reason: case insensitive filesystem */
public final class C1886x {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f17448a;

    /* renamed from: b  reason: collision with root package name */
    public final int f17449b;

    /* renamed from: c  reason: collision with root package name */
    public final int f17450c;

    /* renamed from: d  reason: collision with root package name */
    public final int f17451d;

    /* renamed from: e  reason: collision with root package name */
    public final int f17452e;

    /* renamed from: f  reason: collision with root package name */
    public final int f17453f;

    /* renamed from: g  reason: collision with root package name */
    public final int f17454g;

    /* renamed from: h  reason: collision with root package name */
    public final int f17455h;

    /* renamed from: i  reason: collision with root package name */
    public final int f17456i;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public final float f17457k;

    /* renamed from: l  reason: collision with root package name */
    public final String f17458l;

    public C1886x(ArrayList arrayList, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, float f6, String str) {
        this.f17448a = arrayList;
        this.f17449b = i6;
        this.f17450c = i7;
        this.f17451d = i8;
        this.f17452e = i9;
        this.f17453f = i10;
        this.f17454g = i11;
        this.f17455h = i12;
        this.f17456i = i13;
        this.j = i14;
        this.f17457k = f6;
        this.f17458l = str;
    }

    public static C1886x a(C1128fn fnVar) {
        String str;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f6;
        int i12;
        int i13;
        C1128fn fnVar2 = fnVar;
        try {
            fnVar2.k(4);
            int v6 = (fnVar2.v() & 3) + 1;
            if (v6 != 3) {
                ArrayList arrayList = new ArrayList();
                int v7 = fnVar2.v() & 31;
                for (int i14 = 0; i14 < v7; i14++) {
                    int z3 = fnVar2.z();
                    int i15 = fnVar2.f14190b;
                    fnVar2.k(z3);
                    byte[] bArr = fnVar2.f14189a;
                    byte[] bArr2 = C1254ii.f14577a;
                    byte[] bArr3 = new byte[(z3 + 4)];
                    System.arraycopy(C1254ii.f14577a, 0, bArr3, 0, 4);
                    System.arraycopy(bArr, i15, bArr3, 4, z3);
                    arrayList.add(bArr3);
                }
                int v8 = fnVar2.v();
                for (int i16 = 0; i16 < v8; i16++) {
                    int z6 = fnVar2.z();
                    int i17 = fnVar2.f14190b;
                    fnVar2.k(z6);
                    byte[] bArr4 = fnVar2.f14189a;
                    byte[] bArr5 = C1254ii.f14577a;
                    byte[] bArr6 = new byte[(z6 + 4)];
                    System.arraycopy(C1254ii.f14577a, 0, bArr6, 0, 4);
                    System.arraycopy(bArr4, i17, bArr6, 4, z6);
                    arrayList.add(bArr6);
                }
                if (v7 > 0) {
                    Pr N6 = Ih.N((byte[]) arrayList.get(0), 5, ((byte[]) arrayList.get(0)).length);
                    int i18 = N6.f11436e;
                    int i19 = N6.f11437f;
                    int i20 = N6.j;
                    int i21 = N6.f11441k;
                    int i22 = N6.f11442l;
                    int i23 = N6.f11443m;
                    float f7 = N6.f11438g;
                    int i24 = N6.f11432a;
                    int i25 = N6.f11433b;
                    int i26 = N6.f11434c;
                    byte[] bArr7 = C1254ii.f14577a;
                    str = String.format("avc1.%02X%02X%02X", new Object[]{Integer.valueOf(i24), Integer.valueOf(i25), Integer.valueOf(i26)});
                    i9 = i21;
                    i10 = i22;
                    i11 = i23;
                    f6 = f7;
                    i7 = i19;
                    i8 = N6.f11439h + 8;
                    i12 = N6.f11440i + 8;
                    i13 = i20;
                    i6 = i18;
                } else {
                    str = null;
                    i6 = -1;
                    i7 = -1;
                    i8 = -1;
                    i9 = -1;
                    i10 = -1;
                    i11 = 16;
                    f6 = 1.0f;
                    i12 = -1;
                    i13 = -1;
                }
                return new C1886x(arrayList, v6, i6, i7, i8, i12, i13, i9, i10, i11, f6, str);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e4) {
            throw X5.a(e4, "Error parsing AVC config");
        }
    }
}
