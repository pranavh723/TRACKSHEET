package com.google.android.gms.internal.ads;

import java.util.Locale;

/* renamed from: com.google.android.gms.internal.ads.z6  reason: case insensitive filesystem */
public final class C1981z6 {

    /* renamed from: d  reason: collision with root package name */
    public static final C1981z6 f17973d = new C1981z6(1.0f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final float f17974a;

    /* renamed from: b  reason: collision with root package name */
    public final float f17975b;

    /* renamed from: c  reason: collision with root package name */
    public final int f17976c;

    static {
        int i6 = So.f11890a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public C1981z6(float f6, float f7) {
        boolean z3;
        boolean z6 = false;
        if (f6 > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        C7.V(f7 > 0.0f ? true : z6);
        this.f17974a = f6;
        this.f17975b = f7;
        this.f17976c = Math.round(f6 * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1981z6.class == obj.getClass()) {
            C1981z6 z6Var = (C1981z6) obj;
            if (this.f17974a == z6Var.f17974a && this.f17975b == z6Var.f17975b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f17975b) + ((Float.floatToRawIntBits(this.f17974a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f17974a), Float.valueOf(this.f17975b)};
        int i6 = So.f11890a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
