package N3;

import B2.C0075v;
import Q3.P;
import T3.k;
import com.google.protobuf.C2199k;
import com.google.protobuf.C2201l;
import com.google.protobuf.C2212q0;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class d0 implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f3475r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final Object f3476s;

    /* renamed from: t  reason: collision with root package name */
    public Iterable f3477t;

    public d0(e0 e0Var, C0075v vVar) {
        this.f3477t = e0Var;
        this.f3476s = vVar;
    }

    public C2199k a() {
        C2199k kVar;
        C2199k kVar2 = (C2199k) this.f3477t;
        if (kVar2 != null) {
            while (true) {
                ArrayDeque arrayDeque = (ArrayDeque) this.f3476s;
                if (arrayDeque != null && !arrayDeque.isEmpty()) {
                    C2201l lVar = ((C2212q0) arrayDeque.pop()).f19109w;
                    while (lVar instanceof C2212q0) {
                        C2212q0 q0Var = (C2212q0) lVar;
                        arrayDeque.push(q0Var);
                        lVar = q0Var.f19108v;
                    }
                    kVar = (C2199k) lVar;
                    if (!kVar.isEmpty()) {
                        break;
                    }
                } else {
                    kVar = null;
                }
            }
            this.f3477t = kVar;
            return kVar2;
        }
        throw new NoSuchElementException();
    }

    public final boolean hasNext() {
        switch (this.f3475r) {
            case 0:
                return ((Iterator) ((C0075v) this.f3476s).f1356s).hasNext();
            default:
                if (((C2199k) this.f3477t) != null) {
                    return true;
                }
                return false;
        }
    }

    public final Object next() {
        switch (this.f3475r) {
            case 0:
                k kVar = (k) ((C0075v) this.f3476s).next();
                e0 e0Var = (e0) this.f3477t;
                P p6 = e0Var.f3481s;
                return new r(e0Var.f3482t, kVar.f5910a, kVar, p6.f5190e, p6.f5191f.f1992r.b(kVar.f5910a));
            default:
                return a();
        }
    }

    public final void remove() {
        switch (this.f3475r) {
            case 0:
                throw new UnsupportedOperationException("QuerySnapshot does not support remove().");
            default:
                throw new UnsupportedOperationException();
        }
    }

    public d0(C2201l lVar) {
        if (lVar instanceof C2212q0) {
            C2212q0 q0Var = (C2212q0) lVar;
            ArrayDeque arrayDeque = new ArrayDeque(q0Var.f19111y);
            this.f3476s = arrayDeque;
            arrayDeque.push(q0Var);
            C2201l lVar2 = q0Var.f19108v;
            while (lVar2 instanceof C2212q0) {
                C2212q0 q0Var2 = (C2212q0) lVar2;
                ((ArrayDeque) this.f3476s).push(q0Var2);
                lVar2 = q0Var2.f19108v;
            }
            this.f3477t = (C2199k) lVar2;
            return;
        }
        this.f3476s = null;
        this.f3477t = (C2199k) lVar;
    }
}
