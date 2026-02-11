package o4;

import n5.h;

/* renamed from: o4.D  reason: case insensitive filesystem */
public final class C2510D {

    /* renamed from: a  reason: collision with root package name */
    public final String f20923a;

    /* renamed from: b  reason: collision with root package name */
    public final int f20924b;

    /* renamed from: c  reason: collision with root package name */
    public final int f20925c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f20926d;

    public C2510D(int i6, int i7, String str, boolean z3) {
        this.f20923a = str;
        this.f20924b = i6;
        this.f20925c = i7;
        this.f20926d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2510D)) {
            return false;
        }
        C2510D d6 = (C2510D) obj;
        if (h.a(this.f20923a, d6.f20923a) && this.f20924b == d6.f20924b && this.f20925c == d6.f20925c && this.f20926d == d6.f20926d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f20924b);
        int hashCode2 = (Integer.hashCode(this.f20925c) + ((hashCode + (this.f20923a.hashCode() * 31)) * 31)) * 31;
        boolean z3 = this.f20926d;
        if (z3) {
            z3 = true;
        }
        return hashCode2 + (z3 ? 1 : 0);
    }

    public final String toString() {
        return "ProcessDetails(processName=" + this.f20923a + ", pid=" + this.f20924b + ", importance=" + this.f20925c + ", isDefaultProcess=" + this.f20926d + ')';
    }
}
