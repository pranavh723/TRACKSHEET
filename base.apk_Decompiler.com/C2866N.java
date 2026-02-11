package x3;

import n.C2477s;

/* renamed from: x3.N  reason: case insensitive filesystem */
public final class C2866N extends w0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f22710a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22711b;

    /* renamed from: c  reason: collision with root package name */
    public final int f22712c;

    /* renamed from: d  reason: collision with root package name */
    public final long f22713d;

    /* renamed from: e  reason: collision with root package name */
    public final long f22714e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f22715f;

    /* renamed from: g  reason: collision with root package name */
    public final int f22716g;

    /* renamed from: h  reason: collision with root package name */
    public final String f22717h;

    /* renamed from: i  reason: collision with root package name */
    public final String f22718i;

    public C2866N(int i6, String str, int i7, long j, long j5, boolean z3, int i8, String str2, String str3) {
        this.f22710a = i6;
        this.f22711b = str;
        this.f22712c = i7;
        this.f22713d = j;
        this.f22714e = j5;
        this.f22715f = z3;
        this.f22716g = i8;
        this.f22717h = str2;
        this.f22718i = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w0) {
            w0 w0Var = (w0) obj;
            if (this.f22710a == ((C2866N) w0Var).f22710a) {
                C2866N n6 = (C2866N) w0Var;
                if (this.f22711b.equals(n6.f22711b) && this.f22712c == n6.f22712c && this.f22713d == n6.f22713d && this.f22714e == n6.f22714e && this.f22715f == n6.f22715f && this.f22716g == n6.f22716g && this.f22717h.equals(n6.f22717h) && this.f22718i.equals(n6.f22718i)) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        long j = this.f22713d;
        long j5 = this.f22714e;
        int hashCode = (((((((((this.f22710a ^ 1000003) * 1000003) ^ this.f22711b.hashCode()) * 1000003) ^ this.f22712c) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        if (this.f22715f) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return ((((((hashCode ^ i6) * 1000003) ^ this.f22716g) * 1000003) ^ this.f22717h.hashCode()) * 1000003) ^ this.f22718i.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Device{arch=");
        sb.append(this.f22710a);
        sb.append(", model=");
        sb.append(this.f22711b);
        sb.append(", cores=");
        sb.append(this.f22712c);
        sb.append(", ram=");
        sb.append(this.f22713d);
        sb.append(", diskSpace=");
        sb.append(this.f22714e);
        sb.append(", simulator=");
        sb.append(this.f22715f);
        sb.append(", state=");
        sb.append(this.f22716g);
        sb.append(", manufacturer=");
        sb.append(this.f22717h);
        sb.append(", modelClass=");
        return C2477s.h(sb, this.f22718i, "}");
    }
}
