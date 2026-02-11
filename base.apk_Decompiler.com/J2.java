package com.google.android.gms.internal.measurement;

public final class J2 {

    /* renamed from: a  reason: collision with root package name */
    public final V1 f18166a;

    /* renamed from: b  reason: collision with root package name */
    public final String f18167b;

    /* renamed from: c  reason: collision with root package name */
    public final Object[] f18168c;

    /* renamed from: d  reason: collision with root package name */
    public final int f18169d;

    public J2(V1 v12, String str, Object[] objArr) {
        this.f18166a = v12;
        this.f18167b = str;
        this.f18168c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f18169d = charAt;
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
                this.f18169d = c2 | (charAt2 << i6);
                return;
            }
        }
    }

    public final int a() {
        int i6 = this.f18169d;
        if ((i6 & 1) != 0) {
            return 1;
        }
        return (i6 & 4) == 4 ? 3 : 2;
    }
}
