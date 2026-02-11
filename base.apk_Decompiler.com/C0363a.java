package Q3;

import T3.j;
import T3.k;
import T3.o;
import w4.H0;

/* renamed from: Q3.a  reason: case insensitive filesystem */
public final class C0363a extends C0373k {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5195d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0363a(j jVar, C0372j jVar2, H0 h02, int i6) {
        super(jVar, jVar2, h02);
        this.f5195d = i6;
    }

    public final boolean d(k kVar) {
        H0 f6;
        switch (this.f5195d) {
            case 0:
                H0 f7 = kVar.f5914e.f(this.f5235c);
                if (!o.f(f7)) {
                    return false;
                }
                for (H0 d6 : f7.E().a()) {
                    if (o.d(this.f5234b.E(), d6)) {
                        return true;
                    }
                }
                return false;
            case 1:
                H0 f8 = kVar.f5914e.f(this.f5235c);
                if (!o.f(f8) || !o.d(f8.E(), this.f5234b)) {
                    return false;
                }
                return true;
            default:
                H0 h02 = this.f5234b;
                if (!o.d(h02.E(), o.f5922b) && (f6 = kVar.f5914e.f(this.f5235c)) != null && !f6.Q() && !o.d(h02.E(), f6)) {
                    return true;
                }
                return false;
        }
    }
}
