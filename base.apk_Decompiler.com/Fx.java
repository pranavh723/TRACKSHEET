package com.google.android.gms.internal.ads;

import java.util.Objects;

public final class Fx extends C0962bx {

    /* renamed from: a  reason: collision with root package name */
    public final String f9685a;

    /* renamed from: b  reason: collision with root package name */
    public final C1576px f9686b;

    public Fx(String str, C1576px pxVar) {
        this.f9685a = str;
        this.f9686b = pxVar;
    }

    public final boolean a() {
        return this.f9686b != C1576px.f16008x;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Fx)) {
            return false;
        }
        Fx fx = (Fx) obj;
        if (!fx.f9685a.equals(this.f9685a) || !fx.f9686b.equals(this.f9686b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Fx.class, this.f9685a, this.f9686b});
    }

    public final String toString() {
        String str = this.f9686b.f16012s;
        return "LegacyKmsAead Parameters (keyUri: " + this.f9685a + ", variant: " + str + ")";
    }
}
