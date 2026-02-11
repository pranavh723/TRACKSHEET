package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.aC  reason: case insensitive filesystem */
public final class C0888aC {

    /* renamed from: a  reason: collision with root package name */
    public final C0976cB f13204a;

    /* renamed from: b  reason: collision with root package name */
    public final String f13205b;

    /* renamed from: c  reason: collision with root package name */
    public final Object[] f13206c;

    /* renamed from: d  reason: collision with root package name */
    public final int f13207d;

    public C0888aC(C0976cB cBVar, String str, Object[] objArr) {
        this.f13204a = cBVar;
        this.f13205b = str;
        this.f13206c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f13207d = charAt;
            return;
        }
        char c2 = charAt & 8191;
        int i6 = 13;
        int i7 = 1;
        while (true) {
            int i8 = i7 + 1;
            char charAt2 = str.charAt(i7);
            if (charAt2 >= 55296) {
                c2 |= (charAt2 & 8191) << i6;
                i6 += 13;
                i7 = i8;
            } else {
                this.f13207d = c2 | (charAt2 << i6);
                return;
            }
        }
    }

    public final int a() {
        int i6 = this.f13207d;
        if ((i6 & 1) != 0) {
            return 1;
        }
        return (i6 & 4) == 4 ? 3 : 2;
    }
}
