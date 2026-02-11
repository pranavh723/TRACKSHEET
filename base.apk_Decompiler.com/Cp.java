package com.google.android.gms.internal.ads;

public final class Cp implements M4 {

    /* renamed from: a  reason: collision with root package name */
    public final float f9230a;

    /* renamed from: b  reason: collision with root package name */
    public final float f9231b;

    public Cp(float f6, float f7) {
        boolean z3 = false;
        if (f6 >= -90.0f && f6 <= 90.0f && f7 >= -180.0f && f7 <= 180.0f) {
            z3 = true;
        }
        C7.c0("Invalid latitude or longitude", z3);
        this.f9230a = f6;
        this.f9231b = f7;
    }

    public final /* synthetic */ void a(C1014d4 d4Var) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Cp.class == obj.getClass()) {
            Cp cp = (Cp) obj;
            if (this.f9230a == cp.f9230a && this.f9231b == cp.f9231b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f9230a).hashCode() + 527) * 31) + Float.valueOf(this.f9231b).hashCode();
    }

    public final String toString() {
        return "xyz: latitude=" + this.f9230a + ", longitude=" + this.f9231b;
    }
}
