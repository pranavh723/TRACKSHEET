package N3;

import A.d;
import G2.i;
import G2.r;
import Q3.C;
import Q3.C0365c;
import Q3.C0366d;
import Q3.C0367e;
import Q3.C0370h;
import Q3.C0372j;
import Q3.C0373k;
import Q3.C0374l;
import Q3.C0375m;
import Q3.D;
import Q3.u;
import T3.h;
import T3.j;
import T3.m;
import T3.o;
import X3.l;
import X3.q;
import Y0.P;
import androidx.fragment.app.C0564w;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import n.C2477s;
import s2.e;
import v.C2717e;
import w4.C2806c;
import w4.C2808d;
import w4.G0;
import w4.H0;
import x3.u0;

public class b0 {

    /* renamed from: a  reason: collision with root package name */
    public final D f3470a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f3471b;

    public b0(D d6, FirebaseFirestore firebaseFirestore) {
        this.f3470a = d6;
        firebaseFirestore.getClass();
        this.f3471b = firebaseFirestore;
    }

    public static void i(Object obj, C0372j jVar) {
        if (!(obj instanceof List) || ((List) obj).size() == 0) {
            throw new IllegalArgumentException(C2477s.h(new StringBuilder("Invalid Query. A non-empty array is required for '"), jVar.f5232r, "' filters."));
        }
    }

    public final C0242o a(Executor executor, C0370h hVar, C0245s sVar) {
        C0242o oVar;
        D d6 = this.f3470a;
        if (!C2717e.b(d6.f5128i, 2) || !d6.f5120a.isEmpty()) {
            C0365c cVar = new C0365c(executor, new C0240m(1, this, sVar));
            e eVar = this.f3471b.f18791k;
            synchronized (eVar) {
                eVar.S();
                u uVar = (u) eVar.f21361t;
                oVar = new C0242o(cVar, uVar, uVar.b(this.f3470a, hVar, cVar), 1);
            }
            return oVar;
        }
        throw new IllegalStateException("limitToLast() queries require specifying at least one orderBy() clause");
    }

    public final C0366d b(String str, boolean z3, Object[] objArr) {
        D d6 = this.f3470a;
        int length = objArr.length;
        List list = d6.f5120a;
        if (length <= list.size()) {
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < objArr.length; i6++) {
                String str2 = objArr[i6];
                boolean equals = ((C) list.get(i6)).f5117b.equals(j.f5908s);
                FirebaseFirestore firebaseFirestore = this.f3471b;
                if (!equals) {
                    arrayList.add(firebaseFirestore.f18789h.l(str2, false));
                } else if (str2 instanceof String) {
                    String str3 = str2;
                    if (d6.f5126g == null && str3.contains("/")) {
                        throw new IllegalArgumentException(d.l("Invalid query. When querying a collection and ordering by FieldPath.documentId(), the value passed to ", str, "() must be a plain document ID, but '", str3, "' contains a slash."));
                    }
                    m mVar = (m) d6.f5125f.a(m.l(str3));
                    if (h.e(mVar)) {
                        arrayList.add(o.k(firebaseFirestore.f18784c, new h(mVar)));
                    } else {
                        throw new IllegalArgumentException("Invalid query. When querying a collection group and ordering by FieldPath.documentId(), the value passed to " + str + "() must result in a valid document path, but '" + mVar + "' is not because it contains an odd number of segments.");
                    }
                } else {
                    throw new IllegalArgumentException("Invalid query. Expected a string for document ID in " + str + "(), but got " + str2 + ".");
                }
            }
            return new C0366d(arrayList, z3);
        }
        throw new IllegalArgumentException(d.k("Too many arguments provided to ", str, "(). The number of arguments must be less than or equal to the number of orderBy() clauses."));
    }

    public final i c(i0 i0Var) {
        r a6;
        D d6 = this.f3470a;
        if (C2717e.b(d6.f5128i, 2) && d6.f5120a.isEmpty()) {
            throw new IllegalStateException("limitToLast() queries require specifying at least one orderBy() clause");
        } else if (i0Var == i0.f3499t) {
            e eVar = this.f3471b.f18791k;
            synchronized (eVar) {
                eVar.S();
                u uVar = (u) eVar.f21361t;
                uVar.e();
                a6 = uVar.f5265d.f6715a.a(new C0375m(0, uVar, this.f3470a));
            }
            return a6.f(l.f6733b, new A1.h(7, this));
        } else {
            G2.j jVar = new G2.j();
            G2.j jVar2 = new G2.j();
            C0370h hVar = new C0370h();
            hVar.f5215a = true;
            hVar.f5216b = true;
            hVar.f5217c = true;
            jVar2.b(a(l.f6733b, hVar, new C0241n(jVar, jVar2, i0Var, 1)));
            return jVar.f2110a;
        }
    }

    public final b0 d(long j) {
        if (j > 0) {
            return new b0(this.f3470a.f(j), this.f3471b);
        }
        throw new IllegalArgumentException("Invalid Query. Query limit (" + j + ") is invalid. Limit must be positive.");
    }

    public final b0 e(long j) {
        if (j > 0) {
            D d6 = this.f3470a;
            String str = d6.f5126g;
            C0366d dVar = d6.f5129k;
            D d7 = d6;
            D d8 = d7;
            D d9 = d8;
            return new b0(new D(d7.f5125f, str, d8.f5124e, d9.f5120a, j, 2, d9.j, dVar), this.f3471b);
        }
        throw new IllegalArgumentException("Invalid Query. Query limitToLast (" + j + ") is invalid. Limit must be positive.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (!this.f3470a.equals(b0Var.f3470a) || !this.f3471b.equals(b0Var.f3471b)) {
            return false;
        }
        return true;
    }

    public final b0 f(C0247u uVar, int i6) {
        int i7;
        C0247u uVar2 = uVar;
        int i8 = i6;
        P.d("Provided field path must not be null.", uVar2);
        if (i8 != 0) {
            D d6 = this.f3470a;
            if (d6.j != null) {
                throw new IllegalArgumentException("Invalid query. You must not call Query.startAt() or Query.startAfter() before calling Query.orderBy().");
            } else if (d6.f5129k == null) {
                if (i8 == 1) {
                    i7 = 1;
                } else {
                    i7 = 2;
                }
                C c2 = new C(i7, uVar2.f3537a);
                u0.l("No ordering is allowed for document query", !d6.e(), new Object[0]);
                ArrayList arrayList = new ArrayList(d6.f5120a);
                arrayList.add(c2);
                return new b0(new D(d6.f5125f, d6.f5126g, d6.f5124e, arrayList, d6.f5127h, d6.f5128i, d6.j, d6.f5129k), this.f3471b);
            } else {
                throw new IllegalArgumentException("Invalid query. You must not call Query.endAt() or Query.endBefore() before calling Query.orderBy().");
            }
        } else {
            throw new NullPointerException(String.valueOf("Provided direction must not be null."));
        }
    }

    public final H0 g(Object obj) {
        String str;
        boolean z3 = obj instanceof String;
        FirebaseFirestore firebaseFirestore = this.f3471b;
        if (z3) {
            String str2 = (String) obj;
            if (!str2.isEmpty()) {
                D d6 = this.f3470a;
                if (d6.f5126g == null && str2.contains("/")) {
                    throw new IllegalArgumentException(d.k("Invalid query. When querying a collection by FieldPath.documentId() you must provide a plain document ID, but '", str2, "' contains a '/' character."));
                }
                m mVar = (m) d6.f5125f.a(m.l(str2));
                if (h.e(mVar)) {
                    return o.k(firebaseFirestore.f18784c, new h(mVar));
                }
                throw new IllegalArgumentException("Invalid query. When querying a collection group by FieldPath.documentId(), the value provided must result in a valid document path, but '" + mVar + "' is not because it has an odd number of segments (" + mVar.f5899r.size() + ").");
            }
            throw new IllegalArgumentException("Invalid query. When querying with FieldPath.documentId() you must provide a valid document ID, but it was an empty string.");
        } else if (obj instanceof C0243p) {
            return o.k(firebaseFirestore.f18784c, ((C0243p) obj).f3524a);
        } else {
            Q2.o oVar = q.f6745a;
            if (obj == null) {
                str = "null";
            } else {
                str = obj.getClass().getName();
            }
            throw new IllegalArgumentException("Invalid query. When querying with FieldPath.documentId() you must provide a valid String or DocumentReference, but it was of type: ".concat(str));
        }
    }

    public final C0374l h(D d6) {
        boolean z3;
        H0 h02;
        boolean z6 = d6 instanceof C;
        boolean z7 = true;
        if (z6 || (d6 instanceof B)) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.l("Parsing is only supported for Filter.UnaryFilter and Filter.CompositeFilter.", z3, new Object[0]);
        if (z6) {
            C c2 = (C) d6;
            C0247u uVar = c2.f3383a;
            P.d("Provided field path must not be null.", uVar);
            C0372j jVar = c2.f3384b;
            j jVar2 = j.f5908s;
            j jVar3 = uVar.f3537a;
            boolean equals = jVar3.equals(jVar2);
            C0372j jVar4 = C0372j.IN;
            C0372j jVar5 = C0372j.ARRAY_CONTAINS_ANY;
            C0372j jVar6 = C0372j.NOT_IN;
            Object obj = c2.f3385c;
            if (!equals) {
                if (jVar == jVar4 || jVar == jVar6 || jVar == jVar5) {
                    i(obj, jVar);
                }
                N0.h hVar = this.f3471b.f18789h;
                if (!(jVar == jVar4 || jVar == jVar6)) {
                    z7 = false;
                }
                h02 = hVar.l(obj, z7);
            } else if (jVar == C0372j.ARRAY_CONTAINS || jVar == jVar5) {
                throw new IllegalArgumentException(C2477s.h(new StringBuilder("Invalid query. You can't perform '"), jVar.f5232r, "' queries on FieldPath.documentId()."));
            } else if (jVar == jVar4 || jVar == jVar6) {
                i(obj, jVar);
                C2806c z8 = C2808d.z();
                for (Object g6 : (List) obj) {
                    H0 g7 = g(g6);
                    z8.d();
                    C2808d.t((C2808d) z8.f18952s, g7);
                }
                G0 R6 = H0.R();
                R6.f(z8);
                h02 = (H0) R6.b();
            } else {
                h02 = g(obj);
            }
            return C0373k.e(jVar3, jVar, h02);
        }
        B b6 = (B) d6;
        ArrayList arrayList = new ArrayList();
        for (D h6 : b6.f3381a) {
            C0374l h7 = h(h6);
            if (!h7.b().isEmpty()) {
                arrayList.add(h7);
            }
        }
        if (arrayList.size() == 1) {
            return (C0374l) arrayList.get(0);
        }
        return new C0367e(b6.f3382b, arrayList);
    }

    public final int hashCode() {
        return this.f3471b.hashCode() + (this.f3470a.hashCode() * 31);
    }

    public final b0 j(D d6) {
        List list;
        C0372j jVar;
        C0374l h6 = h(d6);
        if (h6.b().isEmpty()) {
            return this;
        }
        D d7 = this.f3470a;
        D d8 = d7;
        for (C0373k kVar : h6.c()) {
            C0372j jVar2 = kVar.f5233a;
            int ordinal = jVar2.ordinal();
            C0372j jVar3 = C0372j.NOT_EQUAL;
            C0372j jVar4 = C0372j.NOT_IN;
            if (ordinal == 3) {
                list = Arrays.asList(new C0372j[]{jVar3, jVar4});
            } else if (ordinal == 7 || ordinal == 8) {
                list = Arrays.asList(new C0372j[]{jVar4});
            } else if (ordinal != 9) {
                list = new ArrayList();
            } else {
                list = Arrays.asList(new C0372j[]{C0372j.ARRAY_CONTAINS_ANY, C0372j.IN, jVar4, jVar3});
            }
            Iterator it = d8.f5124e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    jVar = null;
                    break;
                }
                Iterator it2 = ((C0374l) it.next()).c().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        C0373k kVar2 = (C0373k) it2.next();
                        if (list.contains(kVar2.f5233a)) {
                            jVar = kVar2.f5233a;
                            break;
                        }
                    }
                }
            }
            if (jVar != null) {
                String str = jVar2.f5232r;
                if (jVar == jVar2) {
                    throw new IllegalArgumentException(d.k("Invalid Query. You cannot use more than one '", str, "' filter."));
                }
                throw new IllegalArgumentException(C2477s.h(C0564w.n("Invalid Query. You cannot use '", str, "' filters with '"), jVar.f5232r, "' filters."));
            }
            d8 = d8.b(kVar);
        }
        return new b0(d7.b(h6), this.f3471b);
    }
}
