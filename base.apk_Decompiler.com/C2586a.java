package p4;

import F5.e;
import n5.h;
import u3.C2693h;

/* renamed from: p4.a  reason: case insensitive filesystem */
public final class C2586a {

    /* renamed from: a  reason: collision with root package name */
    public final e f21160a;

    /* renamed from: b  reason: collision with root package name */
    public C2693h f21161b = null;

    public C2586a(e eVar) {
        this.f21160a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2586a)) {
            return false;
        }
        C2586a aVar = (C2586a) obj;
        if (this.f21160a.equals(aVar.f21160a) && h.a(this.f21161b, aVar.f21161b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f21160a.hashCode() * 31;
        C2693h hVar = this.f21161b;
        if (hVar == null) {
            i6 = 0;
        } else {
            i6 = hVar.hashCode();
        }
        return hashCode + i6;
    }

    public final String toString() {
        return "Dependency(mutex=" + this.f21160a + ", subscriber=" + this.f21161b + ')';
    }
}
