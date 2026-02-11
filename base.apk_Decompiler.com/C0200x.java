package M4;

import B2.C0044k0;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import o2.C2502a;
import q2.C2600e;
import w4.C2801C;

/* renamed from: M4.x  reason: case insensitive filesystem */
public final class C0200x extends SocketAddress {

    /* renamed from: v  reason: collision with root package name */
    public static final /* synthetic */ int f3229v = 0;

    /* renamed from: r  reason: collision with root package name */
    public final InetSocketAddress f3230r;

    /* renamed from: s  reason: collision with root package name */
    public final InetSocketAddress f3231s;

    /* renamed from: t  reason: collision with root package name */
    public final String f3232t;

    /* renamed from: u  reason: collision with root package name */
    public final String f3233u;

    public C0200x(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) {
        C2801C.i("proxyAddress", inetSocketAddress);
        C2801C.i("targetAddress", inetSocketAddress2);
        C2801C.m(inetSocketAddress, "The proxy address %s is not resolved", !inetSocketAddress.isUnresolved());
        this.f3230r = inetSocketAddress;
        this.f3231s = inetSocketAddress2;
        this.f3232t = str;
        this.f3233u = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0200x)) {
            return false;
        }
        C0200x xVar = (C0200x) obj;
        if (!C2600e.e(this.f3230r, xVar.f3230r) || !C2600e.e(this.f3231s, xVar.f3231s) || !C2600e.e(this.f3232t, xVar.f3232t) || !C2600e.e(this.f3233u, xVar.f3233u)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3230r, this.f3231s, this.f3232t, this.f3233u});
    }

    public final String toString() {
        boolean z3;
        C0044k0 s6 = C2502a.s(this);
        s6.c("proxyAddr", this.f3230r);
        s6.c("targetAddr", this.f3231s);
        s6.c("username", this.f3232t);
        if (this.f3233u != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        s6.d("hasPassword", z3);
        return s6.toString();
    }
}
