package S3;

import A3.a;
import B2.C0075v;
import F3.d;
import Q2.o;
import Q3.A;
import U3.h;
import U3.i;
import W3.E;
import X3.q;
import com.google.protobuf.C2201l;
import f3.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import x3.u0;

/* renamed from: S3.v  reason: case insensitive filesystem */
public final class C0399v implements y {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5630a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public d f5631b = new d(Collections.EMPTY_LIST, C0381c.f5570c);

    /* renamed from: c  reason: collision with root package name */
    public int f5632c = 1;

    /* renamed from: d  reason: collision with root package name */
    public C2201l f5633d = E.f6423u;

    /* renamed from: e  reason: collision with root package name */
    public final C0400w f5634e;

    /* renamed from: f  reason: collision with root package name */
    public final A f5635f;

    public C0399v(C0400w wVar) {
        this.f5634e = wVar;
        this.f5635f = wVar.f5638f;
    }

    public final void a() {
        if (this.f5630a.isEmpty()) {
            u0.l("Document leak -- detected dangling mutation references when queue is empty.", this.f5631b.f1992r.isEmpty(), new Object[0]);
        }
    }

    public final void b() {
        if (this.f5630a.isEmpty()) {
            this.f5632c = 1;
        }
    }

    public final i c(int i6) {
        int m6 = m(i6 + 1);
        if (m6 < 0) {
            m6 = 0;
        }
        ArrayList arrayList = this.f5630a;
        if (arrayList.size() > m6) {
            return (i) arrayList.get(m6);
        }
        return null;
    }

    public final int d() {
        if (this.f5630a.isEmpty()) {
            return -1;
        }
        return this.f5632c - 1;
    }

    public final i e(n nVar, ArrayList arrayList, List list) {
        boolean z3 = true;
        u0.l("Mutation batches should not be empty", !list.isEmpty(), new Object[0]);
        int i6 = this.f5632c;
        this.f5632c = i6 + 1;
        ArrayList arrayList2 = this.f5630a;
        int size = arrayList2.size();
        if (size > 0) {
            if (((i) arrayList2.get(size - 1)).f5991a >= i6) {
                z3 = false;
            }
            u0.l("Mutation batchIds must be monotonically increasing order", z3, new Object[0]);
        }
        i iVar = new i(i6, nVar, arrayList, list);
        arrayList2.add(iVar);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            this.f5631b = this.f5631b.b(new C0381c(hVar.f5988a, i6));
            ((C0398u) this.f5635f.f5106s).a(hVar.f5988a.d());
        }
        return iVar;
    }

    public final i f(int i6) {
        boolean z3;
        int m6 = m(i6);
        if (m6 < 0) {
            return null;
        }
        ArrayList arrayList = this.f5630a;
        if (m6 >= arrayList.size()) {
            return null;
        }
        i iVar = (i) arrayList.get(m6);
        if (iVar.f5991a == i6) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.l("If found batch must match", z3, new Object[0]);
        return iVar;
    }

    public final C2201l g() {
        return this.f5633d;
    }

    public final void h(i iVar, C2201l lVar) {
        boolean z3;
        boolean z6;
        int i6 = iVar.f5991a;
        int m6 = m(i6);
        boolean z7 = false;
        ArrayList arrayList = this.f5630a;
        if (m6 < 0 || m6 >= arrayList.size()) {
            z3 = false;
        } else {
            z3 = true;
        }
        u0.l("Batches must exist to be %s", z3, "acknowledged");
        if (m6 == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        u0.l("Can only acknowledge the first batch in the mutation queue", z6, new Object[0]);
        i iVar2 = (i) arrayList.get(m6);
        if (i6 == iVar2.f5991a) {
            z7 = true;
        }
        u0.l("Queue ordering failure: expected batch %d, got batch %d", z7, Integer.valueOf(i6), Integer.valueOf(iVar2.f5991a));
        lVar.getClass();
        this.f5633d = lVar;
    }

    public final void i(i iVar) {
        boolean z3;
        int m6 = m(iVar.f5991a);
        boolean z6 = true;
        ArrayList arrayList = this.f5630a;
        if (m6 < 0 || m6 >= arrayList.size()) {
            z3 = false;
        } else {
            z3 = true;
        }
        u0.l("Batches must exist to be %s", z3, "removed");
        if (m6 != 0) {
            z6 = false;
        }
        u0.l("Can only remove the first entry of the mutation queue", z6, new Object[0]);
        arrayList.remove(0);
        d dVar = this.f5631b;
        for (h hVar : iVar.f5994d) {
            T3.h hVar2 = hVar.f5988a;
            this.f5634e.j.H(hVar2);
            dVar = dVar.f(new C0381c(hVar2, iVar.f5991a));
        }
        this.f5631b = dVar;
    }

    public final void j(C2201l lVar) {
        lVar.getClass();
        this.f5633d = lVar;
    }

    public final List k() {
        return Collections.unmodifiableList(this.f5630a);
    }

    public final ArrayList l(Set set) {
        List list = Collections.EMPTY_LIST;
        o oVar = q.f6745a;
        d dVar = new d(list, new a(12));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            T3.h hVar = (T3.h) it.next();
            C0075v c2 = this.f5631b.c(new C0381c(hVar, 0));
            while (((Iterator) c2.f1356s).hasNext()) {
                C0381c cVar = (C0381c) c2.next();
                if (!hVar.equals(cVar.f5572a)) {
                    break;
                }
                dVar = dVar.b(Integer.valueOf(cVar.f5573b));
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = dVar.iterator();
        while (true) {
            C0075v vVar = (C0075v) it2;
            if (!((Iterator) vVar.f1356s).hasNext()) {
                return arrayList;
            }
            i f6 = f(((Integer) vVar.next()).intValue());
            if (f6 != null) {
                arrayList.add(f6);
            }
        }
    }

    public final int m(int i6) {
        ArrayList arrayList = this.f5630a;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return i6 - ((i) arrayList.get(0)).f5991a;
    }
}
