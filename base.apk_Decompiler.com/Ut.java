package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.List;

public final class Ut implements Serializable, Tt {

    /* renamed from: r  reason: collision with root package name */
    public final List f12314r;

    public /* synthetic */ Ut(List list) {
        this.f12314r = list;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Ut) {
            return this.f12314r.equals(((Ut) obj).f12314r);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12314r.hashCode() + 306654252;
    }

    public final boolean k(Object obj) {
        int i6 = 0;
        while (true) {
            List list = this.f12314r;
            if (i6 >= list.size()) {
                return true;
            }
            if (!((Tt) list.get(i6)).k(obj)) {
                return false;
            }
            i6++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z3 = true;
        for (Object next : this.f12314r) {
            if (!z3) {
                sb.append(',');
            }
            sb.append(next);
            z3 = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
