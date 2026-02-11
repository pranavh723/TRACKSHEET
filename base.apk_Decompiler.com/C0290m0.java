package O4;

import B2.C0044k0;
import H5.m;
import M4.C0186i;
import M4.C0193p;
import M4.k0;
import M4.r;
import T4.a;
import com.google.android.gms.internal.ads.C0986cd;
import o2.C2502a;

/* renamed from: O4.m0  reason: case insensitive filesystem */
public final class C0290m0 implements C0309t {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0309t f4189a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0293n0 f4190b;

    public C0290m0(C0293n0 n0Var, C0309t tVar) {
        this.f4190b = n0Var;
        this.f4189a = tVar;
    }

    public final void a(C0186i iVar) {
        this.f4189a.a(iVar);
    }

    public final void b(a aVar) {
        this.f4189a.b(aVar);
    }

    public final void c(int i6) {
        this.f4189a.c(i6);
    }

    public final void d(r rVar) {
        this.f4189a.d(rVar);
    }

    public final void e(m mVar) {
        this.f4189a.e(mVar);
    }

    public final void f(int i6) {
        this.f4189a.f(i6);
    }

    public final void flush() {
        this.f4189a.flush();
    }

    public final void g(int i6) {
        this.f4189a.g(i6);
    }

    public final void h(k0 k0Var) {
        this.f4189a.h(k0Var);
    }

    public final void i(C0193p pVar) {
        this.f4189a.i(pVar);
    }

    public final boolean j() {
        return this.f4189a.j();
    }

    public final void k() {
        this.f4189a.k();
    }

    public final void l() {
        this.f4189a.l();
    }

    public final void m(C0315v vVar) {
        C0986cd cdVar = this.f4190b.f4194b;
        ((A0) cdVar.f13672t).a();
        ((d2) cdVar.f13671s).d();
        this.f4189a.m(new f2(2, this, vVar));
    }

    public final String toString() {
        C0044k0 s6 = C2502a.s(this);
        s6.c("delegate", this.f4189a);
        return s6.toString();
    }
}
