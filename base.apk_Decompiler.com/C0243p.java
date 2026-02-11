package N3;

import G2.i;
import G2.j;
import G2.k;
import G2.r;
import H2.a;
import Q2.o;
import Q3.C0365c;
import Q3.C0370h;
import Q3.C0375m;
import Q3.D;
import Q3.M;
import Q3.u;
import T3.h;
import U3.f;
import U3.m;
import X3.l;
import X3.q;
import Y0.P;
import com.google.android.gms.internal.measurement.L1;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import s2.e;
import w4.H0;
import x3.u0;

/* renamed from: N3.p  reason: case insensitive filesystem */
public final class C0243p {

    /* renamed from: a  reason: collision with root package name */
    public final h f3524a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f3525b;

    public C0243p(h hVar, FirebaseFirestore firebaseFirestore) {
        hVar.getClass();
        this.f3524a = hVar;
        this.f3525b = firebaseFirestore;
    }

    public final C0242o a(Executor executor, C0370h hVar, C0245s sVar) {
        C0242o oVar;
        C0365c cVar = new C0365c(executor, new C0240m(0, this, sVar));
        D d6 = new D(this.f3524a.f5905r, (String) null);
        e eVar = this.f3525b.f18791k;
        synchronized (eVar) {
            eVar.S();
            u uVar = (u) eVar.f21361t;
            oVar = new C0242o(cVar, uVar, uVar.b(d6, hVar, cVar), 0);
        }
        return oVar;
    }

    public final i b() {
        r f6;
        List singletonList = Collections.singletonList(new U3.h(this.f3524a, m.f6000c));
        e eVar = this.f3525b.f18791k;
        synchronized (eVar) {
            eVar.S();
            f6 = ((u) eVar.f21361t).f(singletonList);
        }
        return f6.f(l.f6733b, q.f6745a);
    }

    public final i c(i0 i0Var) {
        i f6;
        if (i0Var == i0.f3499t) {
            e eVar = this.f3525b.f18791k;
            synchronized (eVar) {
                eVar.S();
                u uVar = (u) eVar.f21361t;
                uVar.e();
                r a6 = uVar.f5265d.f6715a.a(new C0375m(1, uVar, this.f3524a));
                o oVar = new o(5);
                a6.getClass();
                f6 = a6.f(k.f2111a, oVar);
            }
            return f6.f(l.f6733b, new A1.h(6, this));
        }
        j jVar = new j();
        j jVar2 = new j();
        C0370h hVar = new C0370h();
        hVar.f5215a = true;
        hVar.f5216b = true;
        hVar.f5217c = true;
        jVar2.b(a(l.f6733b, hVar, new C0241n(jVar, jVar2, i0Var, 0)));
        return jVar.f2110a;
    }

    public final String d() {
        return this.f3524a.f5905r.c();
    }

    public final i e(Map map, g0 g0Var) {
        M m6;
        r f6;
        P.d("Provided options must not be null.", g0Var);
        if (g0Var.f3492a) {
            m6 = this.f3525b.f18789h.k(map, g0Var.f3493b);
        } else {
            m6 = this.f3525b.f18789h.m(map);
        }
        List singletonList = Collections.singletonList(m6.a(this.f3524a, m.f6000c));
        e eVar = this.f3525b.f18791k;
        synchronized (eVar) {
            eVar.S();
            f6 = ((u) eVar.f21361t).f(singletonList);
        }
        return f6.f(l.f6733b, q.f6745a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0243p)) {
            return false;
        }
        C0243p pVar = (C0243p) obj;
        if (!this.f3524a.equals(pVar.f3524a) || !this.f3525b.equals(pVar.f3525b)) {
            return false;
        }
        return true;
    }

    public final i f(C0247u uVar, Object obj, Object... objArr) {
        boolean z3;
        r f6;
        boolean z6;
        T3.j jVar;
        N0.h hVar = this.f3525b.f18789h;
        o oVar = q.f6745a;
        if (objArr.length % 2 != 1) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(uVar);
            arrayList.add(obj);
            Collections.addAll(arrayList, objArr);
            int i6 = 0;
            while (i6 < arrayList.size()) {
                Object obj2 = arrayList.get(i6);
                if ((obj2 instanceof String) || (obj2 instanceof C0247u)) {
                    i6 += 2;
                } else {
                    throw new IllegalArgumentException("Excepted field name at argument position " + (i6 + 2) + " but got " + obj2 + " in call to update.  The arguments to update should alternate between field names and values");
                }
            }
            if (arrayList.size() % 2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            u0.l("Expected fieldAndValues to contain an even number of elements", z3, new Object[0]);
            a aVar = new a(3, 3);
            L1 i7 = aVar.i();
            T3.l lVar = new T3.l();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Object next2 = it.next();
                boolean z7 = next instanceof String;
                if (z7 || (next instanceof C0247u)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                u0.l("Expected argument to be String or FieldPath.", z6, new Object[0]);
                if (z7) {
                    jVar = C0247u.a((String) next).f3537a;
                } else {
                    jVar = ((C0247u) next).f3537a;
                }
                if (next2 instanceof C0250x) {
                    i7.a(jVar);
                } else {
                    H0 j = hVar.j(X3.k.b(next2, X3.j.f6727d), i7.c(jVar));
                    if (j != null) {
                        i7.a(jVar);
                        lVar.g(jVar, j);
                    }
                }
            }
            List singletonList = Collections.singletonList(new U3.l(this.f3524a, lVar, new f((HashSet) aVar.f2153d), m.a(true), Collections.unmodifiableList((ArrayList) aVar.f2152c)));
            e eVar = this.f3525b.f18791k;
            synchronized (eVar) {
                try {
                    eVar.S();
                    f6 = ((u) eVar.f21361t).f(singletonList);
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            return f6.f(l.f6733b, q.f6745a);
        }
        throw new IllegalArgumentException("Missing value in call to update().  There must be an even number of arguments that alternate between field names and values");
    }

    public final int hashCode() {
        return this.f3525b.hashCode() + (this.f3524a.f5905r.hashCode() * 31);
    }
}
