package com.google.protobuf;

/* renamed from: com.google.protobuf.o0  reason: case insensitive filesystem */
public final class C2208o0 {

    /* renamed from: a  reason: collision with root package name */
    public final C2179a f19093a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19094b;

    /* renamed from: c  reason: collision with root package name */
    public final Object[] f19095c;

    /* renamed from: d  reason: collision with root package name */
    public final int f19096d;

    public C2208o0(C2179a aVar, String str, Object[] objArr) {
        this.f19093a = aVar;
        this.f19094b = str;
        this.f19095c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f19096d = charAt;
            return;
        }
        char c2 = charAt & 8191;
        int i6 = 1;
        int i7 = 13;
        while (true) {
            int i8 = i6 + 1;
            char charAt2 = str.charAt(i6);
            if (charAt2 >= 55296) {
                c2 |= (charAt2 & 8191) << i7;
                i7 += 13;
                i6 = i8;
            } else {
                this.f19096d = c2 | (charAt2 << i7);
                return;
            }
        }
    }

    public final int a() {
        int i6 = this.f19096d;
        if ((i6 & 1) != 0) {
            return 1;
        }
        if ((i6 & 4) == 4) {
            return 3;
        }
        return 2;
    }
}
