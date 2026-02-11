package N3;

import B2.C0044k0;
import G2.a;
import G2.i;
import Q3.B;
import Q3.D;
import Q3.u;
import X3.f;
import X3.n;
import com.google.firebase.firestore.FirebaseFirestore;

public final /* synthetic */ class E implements a, n {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ FirebaseFirestore f3386r;

    public /* synthetic */ E(FirebaseFirestore firebaseFirestore) {
        this.f3386r = firebaseFirestore;
    }

    public Object apply(Object obj) {
        u uVar;
        FirebaseFirestore firebaseFirestore = this.f3386r;
        f fVar = (f) obj;
        synchronized (firebaseFirestore.f18791k) {
            T3.f fVar2 = firebaseFirestore.f18784c;
            String str = firebaseFirestore.f18785d;
            K k5 = firebaseFirestore.j;
            uVar = new u(firebaseFirestore.f18783b, new C0044k0(fVar2, str, k5.f3408a, k5.f3409b), firebaseFirestore.f18786e, firebaseFirestore.f18787f, fVar, firebaseFirestore.f18792l, (B) firebaseFirestore.f18782a.apply(k5));
        }
        return uVar;
    }

    public Object i(i iVar) {
        FirebaseFirestore firebaseFirestore = this.f3386r;
        firebaseFirestore.getClass();
        D d6 = (D) iVar.i();
        if (d6 != null) {
            return new b0(d6, firebaseFirestore);
        }
        return null;
    }
}
