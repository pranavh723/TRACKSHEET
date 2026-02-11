package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class YD {

    /* renamed from: a  reason: collision with root package name */
    public final long f12808a;

    /* renamed from: b  reason: collision with root package name */
    public final float f12809b;

    /* renamed from: c  reason: collision with root package name */
    public final long f12810c;

    public /* synthetic */ YD(XD xd) {
        this.f12808a = xd.f12697a;
        this.f12809b = xd.f12698b;
        this.f12810c = xd.f12699c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YD)) {
            return false;
        }
        YD yd = (YD) obj;
        if (this.f12808a == yd.f12808a && this.f12809b == yd.f12809b && this.f12810c == yd.f12810c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f12808a), Float.valueOf(this.f12809b), Long.valueOf(this.f12810c)});
    }
}
