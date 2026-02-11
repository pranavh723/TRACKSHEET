package N3;

import B2.C0075v;
import F3.c;
import F3.d;
import Q3.C0368f;
import Q3.C0369g;
import Q3.P;
import T3.h;
import T3.i;
import T3.k;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import x3.u0;

public final class e0 implements Iterable {

    /* renamed from: r  reason: collision with root package name */
    public final b0 f3480r;

    /* renamed from: s  reason: collision with root package name */
    public final P f3481s;

    /* renamed from: t  reason: collision with root package name */
    public final FirebaseFirestore f3482t;

    /* renamed from: u  reason: collision with root package name */
    public List f3483u;

    /* renamed from: v  reason: collision with root package name */
    public X f3484v;

    /* renamed from: w  reason: collision with root package name */
    public final h0 f3485w;

    public e0(b0 b0Var, P p6, FirebaseFirestore firebaseFirestore) {
        b0Var.getClass();
        this.f3480r = b0Var;
        p6.getClass();
        this.f3481s = p6;
        firebaseFirestore.getClass();
        this.f3482t = firebaseFirestore;
        this.f3485w = new h0(!p6.f5191f.f1992r.isEmpty(), p6.f5190e);
    }

    /* JADX WARNING: type inference failed for: r9v3, types: [N3.c0, N3.r] */
    /* JADX WARNING: type inference failed for: r9v5, types: [N3.c0, N3.r] */
    public final List b() {
        C0237j jVar;
        C0237j jVar2;
        Iterator it;
        int i6;
        i iVar;
        int i7;
        boolean z3;
        int i8;
        boolean z6;
        boolean z7;
        boolean z8;
        X x6 = X.f3466r;
        boolean equals = X.f3467s.equals(x6);
        P p6 = this.f3481s;
        if (!equals || !p6.f5193h) {
            if (this.f3483u == null || this.f3484v != x6) {
                ArrayList arrayList = new ArrayList();
                boolean isEmpty = p6.f5188c.f5906r.isEmpty();
                C0237j jVar3 = C0237j.f3501r;
                ArrayList arrayList2 = p6.f5189d;
                FirebaseFirestore firebaseFirestore = this.f3482t;
                d dVar = p6.f5191f;
                boolean z9 = p6.f5190e;
                if (isEmpty) {
                    Iterator it2 = arrayList2.iterator();
                    k kVar = null;
                    int i9 = 0;
                    while (it2.hasNext()) {
                        C0369g gVar = (C0369g) it2.next();
                        k kVar2 = gVar.f5214b;
                        d dVar2 = dVar;
                        C0369g gVar2 = gVar;
                        boolean b6 = dVar.f1992r.b(kVar2.f5910a);
                        int i10 = i9;
                        ? rVar = new r(firebaseFirestore, kVar2.f5910a, kVar2, z9, b6);
                        if (gVar2.f5213a == C0368f.f5209s) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        Iterator it3 = it2;
                        u0.l("Invalid added event for first snapshot", z7, new Object[0]);
                        if (kVar == null || p6.f5186a.a().compare(kVar, kVar2) < 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        u0.l("Got added events in wrong order", z8, new Object[0]);
                        i9 = i10 + 1;
                        arrayList.add(new C0238k(rVar, jVar3, -1, i10));
                        dVar = dVar2;
                        kVar = kVar2;
                        it2 = it3;
                    }
                } else {
                    d dVar3 = dVar;
                    Iterator it4 = arrayList2.iterator();
                    i iVar2 = p6.f5188c;
                    while (it4.hasNext()) {
                        C0369g gVar3 = (C0369g) it4.next();
                        if (gVar3.f5213a != C0368f.f5211u) {
                            k kVar3 = gVar3.f5214b;
                            ? rVar2 = new r(firebaseFirestore, kVar3.f5910a, kVar3, z9, dVar3.f1992r.b(kVar3.f5910a));
                            C0368f fVar = gVar3.f5213a;
                            int ordinal = fVar.ordinal();
                            C0237j jVar4 = C0237j.f3503t;
                            if (ordinal == 0) {
                                jVar = jVar4;
                            } else if (ordinal == 1) {
                                jVar = jVar3;
                            } else if (ordinal == 2 || ordinal == 3) {
                                jVar = C0237j.f3502s;
                            } else {
                                throw new IllegalArgumentException("Unknown view change type: " + fVar);
                            }
                            if (jVar != jVar3) {
                                c cVar = iVar2.f5906r;
                                h hVar = kVar3.f5910a;
                                k kVar4 = (k) cVar.c(hVar);
                                if (kVar4 == null) {
                                    it = it4;
                                    i8 = -1;
                                } else {
                                    it = it4;
                                    i8 = iVar2.f5907s.f1992r.j(kVar4);
                                }
                                if (i8 >= 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                int i11 = i8;
                                jVar2 = jVar3;
                                u0.l("Index for document not found", z6, new Object[0]);
                                iVar2 = iVar2.b(hVar);
                                i6 = i11;
                            } else {
                                it = it4;
                                jVar2 = jVar3;
                                i6 = -1;
                            }
                            if (jVar != jVar4) {
                                iVar2.getClass();
                                h hVar2 = kVar3.f5910a;
                                i b7 = iVar2.b(hVar2);
                                c k5 = b7.f5906r.k(hVar2, kVar3);
                                d b8 = b7.f5907s.b(kVar3);
                                iVar = new i(k5, b8);
                                k kVar5 = (k) k5.c(hVar2);
                                if (kVar5 == null) {
                                    i7 = -1;
                                } else {
                                    i7 = b8.f1992r.j(kVar5);
                                }
                                if (i7 >= 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                u0.l("Index for document not found", z3, new Object[0]);
                            } else {
                                iVar = iVar2;
                                i7 = -1;
                            }
                            arrayList.add(new C0238k(rVar2, jVar, i6, i7));
                            iVar2 = iVar;
                            it4 = it;
                            jVar3 = jVar2;
                        }
                    }
                }
                this.f3483u = Collections.unmodifiableList(arrayList);
                this.f3484v = x6;
            }
            return this.f3483u;
        }
        throw new IllegalArgumentException("To include metadata changes with your document changes, you must also pass MetadataChanges.INCLUDE to addSnapshotListener().");
    }

    public final ArrayList c() {
        P p6 = this.f3481s;
        ArrayList arrayList = new ArrayList(p6.f5187b.f5906r.size());
        Iterator it = p6.f5187b.f5907s.iterator();
        while (true) {
            C0075v vVar = (C0075v) it;
            if (!((Iterator) vVar.f1356s).hasNext()) {
                return arrayList;
            }
            k kVar = (k) vVar.next();
            arrayList.add(new r(this.f3482t, kVar.f5910a, kVar, p6.f5190e, p6.f5191f.f1992r.b(kVar.f5910a)));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (!this.f3482t.equals(e0Var.f3482t) || !this.f3480r.equals(e0Var.f3480r) || !this.f3481s.equals(e0Var.f3481s) || !this.f3485w.equals(e0Var.f3485w)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.f3480r.hashCode();
        int hashCode2 = this.f3481s.hashCode();
        return this.f3485w.hashCode() + ((hashCode2 + ((hashCode + (this.f3482t.hashCode() * 31)) * 31)) * 31);
    }

    public final Iterator iterator() {
        return new d0(this, (C0075v) this.f3481s.f5187b.f5907s.iterator());
    }
}
