package y0;

import E0.a;
import F0.l;
import com.google.android.gms.internal.measurement.C2051g2;
import n5.h;

/* renamed from: y0.g  reason: case insensitive filesystem */
public final class C2944g extends C2945h {

    /* renamed from: u  reason: collision with root package name */
    public final l f23131u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2944g(a aVar, String str) {
        super(aVar, str);
        h.e("db", aVar);
        h.e("sql", str);
        this.f23131u = aVar.s(str);
    }

    public final long E(int i6) {
        a();
        C2051g2.u(21, "no row");
        throw null;
    }

    public final void G(int i6, String str) {
        h.e("value", str);
        a();
        this.f23131u.n(i6, str);
    }

    public final boolean M(int i6) {
        a();
        C2051g2.u(21, "no row");
        throw null;
    }

    public final String N(int i6) {
        a();
        C2051g2.u(21, "no row");
        throw null;
    }

    public final boolean O() {
        a();
        this.f23131u.f1907s.execute();
        return false;
    }

    public final void c(int i6) {
        a();
        this.f23131u.c(i6);
    }

    public final void close() {
        this.f23131u.close();
        this.f23134t = true;
    }

    public final void d(long j, int i6) {
        a();
        this.f23131u.d(j, i6);
    }

    public final void g(int i6, byte[] bArr) {
        a();
        this.f23131u.g(i6, bArr);
    }

    public final String j(int i6) {
        a();
        C2051g2.u(21, "no row");
        throw null;
    }

    public final int k() {
        a();
        return 0;
    }

    public final byte[] x(int i6) {
        a();
        C2051g2.u(21, "no row");
        throw null;
    }

    public final void reset() {
    }
}
