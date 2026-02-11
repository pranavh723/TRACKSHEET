package N3;

import G2.j;
import G2.r;
import Q3.D;
import Q3.q;
import Q3.u;
import X3.l;
import Y0.P;
import java.util.Objects;
import s2.e;

/* renamed from: N3.e  reason: case insensitive filesystem */
public final class C0232e {

    /* renamed from: a  reason: collision with root package name */
    public final b0 f3478a;

    /* renamed from: b  reason: collision with root package name */
    public final a0 f3479b;

    public C0232e(b0 b0Var, a0 a0Var) {
        this.f3478a = b0Var;
        this.f3479b = a0Var;
    }

    /* JADX INFO: finally extract failed */
    public final r a(C0234g gVar) {
        r rVar;
        P.d("AggregateSource must not be null", gVar);
        j jVar = new j();
        e eVar = this.f3478a.f3471b.f18791k;
        synchronized (eVar) {
            try {
                eVar.S();
                u uVar = (u) eVar.f21361t;
                D d6 = this.f3478a.f3470a;
                uVar.e();
                j jVar2 = new j();
                uVar.f5265d.a(new q(uVar, d6, this.f3479b, jVar2, 0));
                rVar = jVar2.f2110a;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        rVar.f(l.f6733b, new A1.l(3, this, jVar));
        return jVar.f2110a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0232e)) {
            return false;
        }
        C0232e eVar = (C0232e) obj;
        if (!this.f3478a.equals(eVar.f3478a) || !this.f3479b.equals(eVar.f3479b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f3478a, this.f3479b});
    }
}
