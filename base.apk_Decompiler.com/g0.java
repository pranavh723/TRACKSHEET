package N3;

import U3.f;
import Y0.P;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public final class g0 {

    /* renamed from: c  reason: collision with root package name */
    public static final g0 f3490c = new g0(false, (f) null);

    /* renamed from: d  reason: collision with root package name */
    public static final g0 f3491d = new g0(true, (f) null);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3492a;

    /* renamed from: b  reason: collision with root package name */
    public final f f3493b;

    public g0(boolean z3, f fVar) {
        boolean z6;
        if (fVar == null || z3) {
            z6 = true;
        } else {
            z6 = false;
        }
        P.b("Cannot specify a fieldMask for non-merge sets()", z6, new Object[0]);
        this.f3492a = z3;
        this.f3493b = fVar;
    }

    public static g0 a(List list) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((C0247u) it.next()).f3537a);
        }
        return new g0(true, new f(hashSet));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g0.class != obj.getClass()) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (this.f3492a != g0Var.f3492a) {
            return false;
        }
        f fVar = g0Var.f3493b;
        f fVar2 = this.f3493b;
        if (fVar2 != null) {
            return fVar2.equals(fVar);
        }
        if (fVar == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7 = (this.f3492a ? 1 : 0) * true;
        f fVar = this.f3493b;
        if (fVar != null) {
            i6 = fVar.f5985a.hashCode();
        } else {
            i6 = 0;
        }
        return i7 + i6;
    }
}
