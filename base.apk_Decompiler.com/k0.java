package N3;

import A1.l;
import A3.e;
import G2.i;
import G2.j;
import G2.r;
import L5.c;
import M4.a0;
import M4.b0;
import Q3.K;
import Q3.M;
import T3.h;
import W3.o;
import W5.b;
import X3.f;
import Y0.P;
import com.google.android.gms.internal.ads.C0986cd;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.C2218u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import w4.C2801C;
import w4.C2812f;
import w4.C2814g;
import w4.C2816h;
import x3.u0;

public final class k0 {

    /* renamed from: a  reason: collision with root package name */
    public final K f3509a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f3510b;

    public k0(K k5, FirebaseFirestore firebaseFirestore) {
        k5.getClass();
        this.f3509a = k5;
        firebaseFirestore.getClass();
        this.f3510b = firebaseFirestore;
    }

    public final r a(C0243p pVar) {
        this.f3510b.k(pVar);
        try {
            return (r) b.e(b(pVar));
        } catch (ExecutionException e4) {
            if (e4.getCause() instanceof J) {
                throw ((J) e4.getCause());
            }
            throw new RuntimeException(e4.getCause());
        } catch (InterruptedException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final i b(C0243p pVar) {
        i iVar;
        K k5 = this.f3509a;
        List<h> singletonList = Collections.singletonList(pVar.f3524a);
        u0.l("A transaction object cannot be used after its update callback has been invoked.", !k5.f5165d, new Object[0]);
        if (k5.f5164c.size() != 0) {
            iVar = b.o(new J("Firestore transactions require all reads to be executed before all writes.", I.INVALID_ARGUMENT));
        } else {
            W3.i iVar2 = k5.f5162a;
            iVar2.getClass();
            C2812f w6 = C2814g.w();
            w6.d();
            C2814g.t((C2814g) w6.f18952s, (String) iVar2.f6461a.f6148t);
            for (h p6 : singletonList) {
                String p7 = iVar2.f6461a.p(p6);
                w6.d();
                C2814g.u((C2814g) w6.f18952s, p7);
            }
            ArrayList arrayList = new ArrayList();
            j jVar = new j();
            o oVar = iVar2.f6463c;
            b0 b0Var = C2801C.f22308a;
            if (b0Var == null) {
                synchronized (C2801C.class) {
                    try {
                        b0Var = C2801C.f22308a;
                        if (b0Var == null) {
                            c c2 = b0.c();
                            c2.f2779u = a0.f3101s;
                            c2.f2780v = b0.b("google.firestore.v1.Firestore", "BatchGetDocuments");
                            c2.f2776r = true;
                            C2814g v6 = C2814g.v();
                            C2218u uVar = T4.c.f5943a;
                            c2.f2777s = new T4.b(v6);
                            c2.f2778t = new T4.b(C2816h.t());
                            b0 f6 = c2.f();
                            C2801C.f22308a = f6;
                            b0Var = f6;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            b0 b0Var2 = b0Var;
            C0986cd cdVar = new C0986cd(iVar2, arrayList, singletonList, jVar, 11, false);
            e eVar = oVar.f6489d;
            ((r) eVar.f289r).g(((f) eVar.f290s).f6715a, new l(13, eVar, b0Var2)).c(oVar.f6486a.f6715a, new B1.f(oVar, cdVar, (C2814g) w6.b(), 9));
            iVar = jVar.f2110a.g(X3.l.f6733b, new A1.h(11, k5));
        }
        return iVar.f(X3.l.f6733b, new A1.h(8, this));
    }

    public final void c(C0243p pVar, Map map, g0 g0Var) {
        M m6;
        FirebaseFirestore firebaseFirestore = this.f3510b;
        firebaseFirestore.k(pVar);
        P.d("Provided options must not be null.", g0Var);
        boolean z3 = g0Var.f3492a;
        N0.h hVar = firebaseFirestore.f18789h;
        if (z3) {
            m6 = hVar.k(map, g0Var.f3493b);
        } else {
            m6 = hVar.m(map);
        }
        K k5 = this.f3509a;
        h hVar2 = pVar.f3524a;
        List singletonList = Collections.singletonList(m6.a(hVar2, k5.a(hVar2)));
        u0.l("A transaction object cannot be used after its update callback has been invoked.", !k5.f5165d, new Object[0]);
        k5.f5164c.addAll(singletonList);
        k5.f5167f.add(hVar2);
    }
}
