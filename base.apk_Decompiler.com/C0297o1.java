package O4;

import B2.C0044k0;
import M4.C0179b;
import M4.C0199w;
import M4.I;
import M4.K;
import V4.l;
import V4.r;
import V4.t;
import w4.C2801C;

/* renamed from: O4.o1  reason: case insensitive filesystem */
public final class C0297o1 extends K {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4202a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4203b;

    public C0297o1(I i6) {
        C2801C.i("result", i6);
        this.f4203b = i6;
    }

    public final I a(C0305r1 r1Var) {
        switch (this.f4202a) {
            case 0:
                return (I) this.f4203b;
            default:
                I a6 = ((K) this.f4203b).a(r1Var);
                C0199w wVar = a6.f3067a;
                if (wVar == null) {
                    return a6;
                }
                C0179b c2 = wVar.c();
                return I.b(wVar, new r((l) c2.f3105a.get(t.f6187n), a6.f3068b));
        }
    }

    public String toString() {
        switch (this.f4202a) {
            case 0:
                C0044k0 k0Var = new C0044k0(C0297o1.class.getSimpleName());
                k0Var.c("result", (I) this.f4203b);
                return k0Var.toString();
            default:
                return super.toString();
        }
    }

    public C0297o1(K k5) {
        this.f4203b = k5;
    }
}
