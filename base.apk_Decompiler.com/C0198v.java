package M4;

import B2.C0044k0;
import com.google.protobuf.D;
import o2.C2502a;

/* renamed from: M4.v  reason: case insensitive filesystem */
public abstract class C0198v extends C0182e {
    public void a(String str, Throwable th) {
        f().a(str, th);
    }

    public void b() {
        f().b();
    }

    public final void c(int i6) {
        f().c(i6);
    }

    public final void d(D d6) {
        f().d(d6);
    }

    public void e(C0199w wVar, Z z3) {
        f().e(wVar, z3);
    }

    public abstract C0182e f();

    public final String toString() {
        C0044k0 s6 = C2502a.s(this);
        s6.c("delegate", f());
        return s6.toString();
    }
}
