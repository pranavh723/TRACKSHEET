package O4;

import A.j;
import M4.C0188k;
import M4.k0;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: O4.k0  reason: case insensitive filesystem */
public final class C0284k0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f4165r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ k0 f4166s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0304r0 f4167t;

    public /* synthetic */ C0284k0(C0304r0 r0Var, k0 k0Var, int i6) {
        this.f4165r = i6;
        this.f4167t = r0Var;
        this.f4166s = k0Var;
    }

    public final void run() {
        switch (this.f4165r) {
            case 0:
                C0188k kVar = this.f4167t.f4240w.f3185a;
                C0188k kVar2 = C0188k.f3168v;
                if (kVar != kVar2) {
                    C0304r0 r0Var = this.f4167t;
                    r0Var.f4241x = this.f4166s;
                    C0293n0 n0Var = r0Var.f4239v;
                    C0304r0 r0Var2 = this.f4167t;
                    C0293n0 n0Var2 = r0Var2.f4238u;
                    r0Var2.f4239v = null;
                    C0304r0 r0Var3 = this.f4167t;
                    r0Var3.f4238u = null;
                    C0304r0.g(r0Var3, kVar2);
                    this.f4167t.f4229l.d();
                    if (this.f4167t.f4236s.isEmpty()) {
                        C0304r0 r0Var4 = this.f4167t;
                        r0Var4.getClass();
                        r0Var4.f4228k.execute(new C0281j0(r0Var4, 2));
                    }
                    C0304r0 r0Var5 = this.f4167t;
                    r0Var5.f4228k.d();
                    j jVar = r0Var5.f4233p;
                    if (jVar != null) {
                        jVar.k();
                        r0Var5.f4233p = null;
                        r0Var5.f4231n = null;
                    }
                    j jVar2 = this.f4167t.f4234q;
                    if (jVar2 != null) {
                        jVar2.k();
                        this.f4167t.f4235r.d(this.f4166s);
                        C0304r0 r0Var6 = this.f4167t;
                        r0Var6.f4234q = null;
                        r0Var6.f4235r = null;
                    }
                    if (n0Var != null) {
                        n0Var.d(this.f4166s);
                    }
                    if (n0Var2 != null) {
                        n0Var2.d(this.f4166s);
                        return;
                    }
                    return;
                }
                return;
            default:
                Iterator it = new ArrayList(this.f4167t.f4236s).iterator();
                while (it.hasNext()) {
                    ((Y0) it.next()).f(this.f4166s);
                }
                return;
        }
    }
}
