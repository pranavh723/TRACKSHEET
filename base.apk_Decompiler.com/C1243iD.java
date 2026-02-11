package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.iD  reason: case insensitive filesystem */
public final class C1243iD {
    public static final C1243iD j = new C1243iD(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: k  reason: collision with root package name */
    public static final C1243iD f14536k = new C1243iD(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: l  reason: collision with root package name */
    public static final C1243iD f14537l = new C1243iD(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: m  reason: collision with root package name */
    public static final C1243iD f14538m = new C1243iD(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: a  reason: collision with root package name */
    public final double f14539a;

    /* renamed from: b  reason: collision with root package name */
    public final double f14540b;

    /* renamed from: c  reason: collision with root package name */
    public final double f14541c;

    /* renamed from: d  reason: collision with root package name */
    public final double f14542d;

    /* renamed from: e  reason: collision with root package name */
    public final double f14543e;

    /* renamed from: f  reason: collision with root package name */
    public final double f14544f;

    /* renamed from: g  reason: collision with root package name */
    public final double f14545g;

    /* renamed from: h  reason: collision with root package name */
    public final double f14546h;

    /* renamed from: i  reason: collision with root package name */
    public final double f14547i;

    public C1243iD(double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14) {
        this.f14539a = d10;
        this.f14540b = d11;
        this.f14541c = d12;
        this.f14542d = d6;
        this.f14543e = d7;
        this.f14544f = d8;
        this.f14545g = d9;
        this.f14546h = d13;
        this.f14547i = d14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1243iD.class != obj.getClass()) {
            return false;
        }
        C1243iD iDVar = (C1243iD) obj;
        if (Double.compare(iDVar.f14542d, this.f14542d) == 0 && Double.compare(iDVar.f14543e, this.f14543e) == 0 && Double.compare(iDVar.f14544f, this.f14544f) == 0 && Double.compare(iDVar.f14545g, this.f14545g) == 0 && Double.compare(iDVar.f14546h, this.f14546h) == 0 && Double.compare(iDVar.f14547i, this.f14547i) == 0 && Double.compare(iDVar.f14539a, this.f14539a) == 0 && Double.compare(iDVar.f14540b, this.f14540b) == 0 && Double.compare(iDVar.f14541c, this.f14541c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f14539a);
        long j5 = doubleToLongBits ^ (doubleToLongBits >>> 32);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f14540b);
        long j6 = doubleToLongBits2 ^ (doubleToLongBits2 >>> 32);
        long doubleToLongBits3 = Double.doubleToLongBits(this.f14541c);
        long j7 = doubleToLongBits3 ^ (doubleToLongBits3 >>> 32);
        long doubleToLongBits4 = Double.doubleToLongBits(this.f14542d);
        long j8 = doubleToLongBits4 ^ (doubleToLongBits4 >>> 32);
        long doubleToLongBits5 = Double.doubleToLongBits(this.f14543e);
        long j9 = doubleToLongBits5 ^ (doubleToLongBits5 >>> 32);
        long doubleToLongBits6 = Double.doubleToLongBits(this.f14544f);
        long j10 = doubleToLongBits6 ^ (doubleToLongBits6 >>> 32);
        long doubleToLongBits7 = Double.doubleToLongBits(this.f14545g);
        long doubleToLongBits8 = Double.doubleToLongBits(this.f14546h);
        long j11 = doubleToLongBits8 ^ (doubleToLongBits8 >>> 32);
        long doubleToLongBits9 = Double.doubleToLongBits(this.f14547i);
        return (((((((((((((((((int) j5) * 31) + ((int) j6)) * 31) + ((int) j7)) * 31) + ((int) j8)) * 31) + ((int) j9)) * 31) + ((int) j10)) * 31) + ((int) (doubleToLongBits7 ^ (doubleToLongBits7 >>> 32)))) * 31) + ((int) j11)) * 31) + ((int) (doubleToLongBits9 ^ (doubleToLongBits9 >>> 32)));
    }

    public final String toString() {
        if (equals(j)) {
            return "Rotate 0°";
        }
        if (equals(f14536k)) {
            return "Rotate 90°";
        }
        if (equals(f14537l)) {
            return "Rotate 180°";
        }
        if (equals(f14538m)) {
            return "Rotate 270°";
        }
        StringBuilder sb = new StringBuilder(260);
        sb.append("Matrix{u=");
        sb.append(this.f14539a);
        sb.append(", v=");
        sb.append(this.f14540b);
        sb.append(", w=");
        sb.append(this.f14541c);
        sb.append(", a=");
        sb.append(this.f14542d);
        sb.append(", b=");
        sb.append(this.f14543e);
        sb.append(", c=");
        sb.append(this.f14544f);
        sb.append(", d=");
        sb.append(this.f14545g);
        sb.append(", tx=");
        sb.append(this.f14546h);
        sb.append(", ty=");
        sb.append(this.f14547i);
        sb.append("}");
        return sb.toString();
    }
}
