package O5;

import B2.D;
import U5.i;
import io.flutter.plugins.firebase.analytics.Constants;
import n5.h;

/* renamed from: O5.b  reason: case insensitive filesystem */
public final class C0331b {

    /* renamed from: d  reason: collision with root package name */
    public static final i f4322d = D.n(":");

    /* renamed from: e  reason: collision with root package name */
    public static final i f4323e = D.n(":status");

    /* renamed from: f  reason: collision with root package name */
    public static final i f4324f = D.n(":method");

    /* renamed from: g  reason: collision with root package name */
    public static final i f4325g = D.n(":path");

    /* renamed from: h  reason: collision with root package name */
    public static final i f4326h = D.n(":scheme");

    /* renamed from: i  reason: collision with root package name */
    public static final i f4327i = D.n(":authority");

    /* renamed from: a  reason: collision with root package name */
    public final i f4328a;

    /* renamed from: b  reason: collision with root package name */
    public final i f4329b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4330c;

    static {
        i iVar = i.f6025u;
    }

    public C0331b(i iVar, i iVar2) {
        h.e(Constants.NAME, iVar);
        h.e("value", iVar2);
        this.f4328a = iVar;
        this.f4329b = iVar2;
        this.f4330c = iVar2.b() + iVar.b() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0331b)) {
            return false;
        }
        C0331b bVar = (C0331b) obj;
        if (h.a(this.f4328a, bVar.f4328a) && h.a(this.f4329b, bVar.f4329b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4329b.hashCode() + (this.f4328a.hashCode() * 31);
    }

    public final String toString() {
        return this.f4328a.k() + ": " + this.f4329b.k();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0331b(String str, String str2) {
        this(D.n(str), D.n(str2));
        h.e(Constants.NAME, str);
        h.e("value", str2);
        i iVar = i.f6025u;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0331b(i iVar, String str) {
        this(iVar, D.n(str));
        h.e(Constants.NAME, iVar);
        h.e("value", str);
        i iVar2 = i.f6025u;
    }
}
