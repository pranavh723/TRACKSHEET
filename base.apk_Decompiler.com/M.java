package N3;

import P5.m;
import Q2.o;
import X3.q;

public final class M implements Comparable {

    /* renamed from: r  reason: collision with root package name */
    public final double f3419r;

    /* renamed from: s  reason: collision with root package name */
    public final double f3420s;

    public M(double d6, double d7) {
        if (Double.isNaN(d6) || d6 < -90.0d || d6 > 90.0d) {
            throw new IllegalArgumentException("Latitude must be in the range of [-90, 90]");
        } else if (Double.isNaN(d7) || d7 < -180.0d || d7 > 180.0d) {
            throw new IllegalArgumentException("Longitude must be in the range of [-180, 180]");
        } else {
            this.f3419r = d6;
            this.f3420s = d7;
        }
    }

    public final int compareTo(Object obj) {
        M m6 = (M) obj;
        double d6 = m6.f3419r;
        o oVar = q.f6745a;
        int u6 = m.u(this.f3419r, d6);
        if (u6 == 0) {
            return m.u(this.f3420s, m6.f3420s);
        }
        return u6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof M)) {
            return false;
        }
        M m6 = (M) obj;
        if (this.f3419r == m6.f3419r && this.f3420s == m6.f3420s) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f3419r);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f3420s);
        return (((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31) + ((int) ((doubleToLongBits2 >>> 32) ^ doubleToLongBits2));
    }

    public final String toString() {
        return "GeoPoint { latitude=" + this.f3419r + ", longitude=" + this.f3420s + " }";
    }
}
