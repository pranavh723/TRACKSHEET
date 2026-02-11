package x3;

import A.d;

/* renamed from: x3.c0  reason: case insensitive filesystem */
public final class C2875c0 extends F0 {

    /* renamed from: a  reason: collision with root package name */
    public final Double f22803a;

    /* renamed from: b  reason: collision with root package name */
    public final int f22804b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f22805c;

    /* renamed from: d  reason: collision with root package name */
    public final int f22806d;

    /* renamed from: e  reason: collision with root package name */
    public final long f22807e;

    /* renamed from: f  reason: collision with root package name */
    public final long f22808f;

    public C2875c0(Double d6, int i6, boolean z3, int i7, long j, long j5) {
        this.f22803a = d6;
        this.f22804b = i6;
        this.f22805c = z3;
        this.f22806d = i7;
        this.f22807e = j;
        this.f22808f = j5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F0) {
            F0 f02 = (F0) obj;
            Double d6 = this.f22803a;
            if (d6 != null ? d6.equals(((C2875c0) f02).f22803a) : ((C2875c0) f02).f22803a == null) {
                if (this.f22804b == ((C2875c0) f02).f22804b) {
                    C2875c0 c0Var = (C2875c0) f02;
                    if (this.f22805c == c0Var.f22805c && this.f22806d == c0Var.f22806d && this.f22807e == c0Var.f22807e && this.f22808f == c0Var.f22808f) {
                        return true;
                    }
                    return false;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        Double d6 = this.f22803a;
        if (d6 == null) {
            i6 = 0;
        } else {
            i6 = d6.hashCode();
        }
        int i8 = (((i6 ^ 1000003) * 1000003) ^ this.f22804b) * 1000003;
        if (this.f22805c) {
            i7 = 1231;
        } else {
            i7 = 1237;
        }
        long j = this.f22807e;
        long j5 = this.f22808f;
        return ((((((i8 ^ i7) * 1000003) ^ this.f22806d) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Device{batteryLevel=");
        sb.append(this.f22803a);
        sb.append(", batteryVelocity=");
        sb.append(this.f22804b);
        sb.append(", proximityOn=");
        sb.append(this.f22805c);
        sb.append(", orientation=");
        sb.append(this.f22806d);
        sb.append(", ramUsed=");
        sb.append(this.f22807e);
        sb.append(", diskUsed=");
        return d.m(sb, this.f22808f, "}");
    }
}
