package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class E8 {

    /* renamed from: a  reason: collision with root package name */
    public final Object f9446a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9447b;

    /* renamed from: c  reason: collision with root package name */
    public final B3 f9448c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f9449d;

    /* renamed from: e  reason: collision with root package name */
    public final int f9450e;

    /* renamed from: f  reason: collision with root package name */
    public final long f9451f;

    /* renamed from: g  reason: collision with root package name */
    public final long f9452g;

    /* renamed from: h  reason: collision with root package name */
    public final int f9453h;

    /* renamed from: i  reason: collision with root package name */
    public final int f9454i;

    static {
        int i6 = So.f11890a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
    }

    public E8(Object obj, int i6, B3 b32, Object obj2, int i7, long j, long j5, int i8, int i9) {
        this.f9446a = obj;
        this.f9447b = i6;
        this.f9448c = b32;
        this.f9449d = obj2;
        this.f9450e = i7;
        this.f9451f = j;
        this.f9452g = j5;
        this.f9453h = i8;
        this.f9454i = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && E8.class == obj.getClass()) {
            E8 e8 = (E8) obj;
            if (this.f9447b == e8.f9447b && this.f9450e == e8.f9450e && this.f9451f == e8.f9451f && this.f9452g == e8.f9452g && this.f9453h == e8.f9453h && this.f9454i == e8.f9454i && J7.r(this.f9448c, e8.f9448c) && J7.r(this.f9446a, e8.f9446a) && J7.r(this.f9449d, e8.f9449d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9446a, Integer.valueOf(this.f9447b), this.f9448c, this.f9449d, Integer.valueOf(this.f9450e), Long.valueOf(this.f9451f), Long.valueOf(this.f9452g), Integer.valueOf(this.f9453h), Integer.valueOf(this.f9454i)});
    }
}
