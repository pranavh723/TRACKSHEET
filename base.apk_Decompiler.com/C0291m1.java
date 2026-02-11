package O4;

import M4.C0181d;
import M4.C0188k;
import M4.C0189l;
import M4.C0199w;
import M4.I;
import M4.K;
import M4.L;
import V4.r;

/* renamed from: O4.m1  reason: case insensitive filesystem */
public final class C0291m1 implements L {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0199w f4191a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0300p1 f4192b;

    public C0291m1(C0300p1 p1Var, C0199w wVar) {
        this.f4192b = p1Var;
        this.f4191a = wVar;
    }

    public final void a(C0189l lVar) {
        K k5;
        C0300p1 p1Var = this.f4192b;
        p1Var.getClass();
        C0188k kVar = lVar.f3185a;
        if (kVar != C0188k.f3168v) {
            C0188k kVar2 = C0188k.f3166t;
            C0188k kVar3 = C0188k.f3167u;
            C0181d dVar = p1Var.f4209f;
            if (kVar == kVar2 || kVar == kVar3) {
                dVar.q();
            }
            if (p1Var.f4211h == kVar2) {
                if (kVar != C0188k.f3164r) {
                    if (kVar == kVar3) {
                        p1Var.e();
                        return;
                    }
                } else {
                    return;
                }
            }
            int ordinal = kVar.ordinal();
            if (ordinal != 0) {
                C0199w wVar = this.f4191a;
                if (ordinal == 1) {
                    k5 = new C0297o1(I.b(wVar, (r) null));
                } else if (ordinal == 2) {
                    k5 = new C0297o1(I.a(lVar.f3186b));
                } else if (ordinal == 3) {
                    k5 = new C0282j1(p1Var, wVar);
                } else {
                    throw new IllegalArgumentException("Unsupported state:" + kVar);
                }
            } else {
                k5 = new C0297o1(I.f3066e);
            }
            p1Var.f4211h = kVar;
            dVar.t(kVar, k5);
        }
    }
}
