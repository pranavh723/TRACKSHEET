package x5;

import c5.C0684a;
import n5.h;

/* renamed from: x5.s  reason: case insensitive filesystem */
public final class C2928s extends C0684a {

    /* renamed from: t  reason: collision with root package name */
    public static final r f23051t = new Object();

    /* renamed from: s  reason: collision with root package name */
    public final String f23052s = "Room Invalidation Tracker Refresh";

    public C2928s() {
        super(f23051t);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C2928s) && h.a(this.f23052s, ((C2928s) obj).f23052s)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f23052s.hashCode();
    }

    public final String toString() {
        return "CoroutineName(" + this.f23052s + ')';
    }
}
