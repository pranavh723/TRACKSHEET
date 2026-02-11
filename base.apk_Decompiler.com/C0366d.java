package Q3;

import T3.h;
import T3.j;
import T3.k;
import T3.o;
import java.util.List;
import v.C2717e;
import w4.H0;
import x3.u0;

/* renamed from: Q3.d  reason: case insensitive filesystem */
public final class C0366d {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5203a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f5204b;

    public C0366d(List list, boolean z3) {
        this.f5204b = list;
        this.f5203a = z3;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.List, java.lang.Object] */
    public final int a(List list, k kVar) {
        boolean z3;
        int i6;
        boolean z6;
        ? r02 = this.f5204b;
        if (r02.size() <= list.size()) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.l("Bound has more components than query's orderBy", z3, new Object[0]);
        int i7 = 0;
        for (int i8 = 0; i8 < r02.size(); i8++) {
            C c2 = (C) list.get(i8);
            H0 h02 = (H0) r02.get(i8);
            if (c2.f5117b.equals(j.f5908s)) {
                u0.l("Bound has a non-key value where the key path is being used %s", o.i(h02), h02);
                i6 = h.c(h02.M()).compareTo(kVar.f5910a);
            } else {
                H0 f6 = kVar.f5914e.f(c2.f5117b);
                if (f6 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                u0.l("Field should exist since document matched the orderBy already.", z6, new Object[0]);
                i6 = o.b(h02, f6);
            }
            if (C2717e.b(c2.f5116a, 2)) {
                i6 *= -1;
            }
            i7 = i6;
            if (i7 != 0) {
                return i7;
            }
        }
        return i7;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.util.List, java.lang.Object] */
    public final String b() {
        StringBuilder sb = new StringBuilder();
        boolean z3 = true;
        for (H0 h02 : this.f5204b) {
            if (!z3) {
                sb.append(",");
            }
            H0 h03 = o.f5921a;
            StringBuilder sb2 = new StringBuilder();
            o.a(sb2, h02);
            sb.append(sb2.toString());
            z3 = false;
        }
        return sb.toString();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.util.List, java.lang.Object] */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0366d.class != obj.getClass()) {
            return false;
        }
        C0366d dVar = (C0366d) obj;
        if (this.f5203a != dVar.f5203a || !this.f5204b.equals(dVar.f5204b)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.util.List, java.lang.Object] */
    public final int hashCode() {
        return this.f5204b.hashCode() + (this.f5203a * 31);
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.util.List, java.lang.Object] */
    public final String toString() {
        StringBuilder sb = new StringBuilder("Bound(inclusive=");
        sb.append(this.f5203a);
        sb.append(", position=");
        int i6 = 0;
        while (true) {
            ? r22 = this.f5204b;
            if (i6 < r22.size()) {
                if (i6 > 0) {
                    sb.append(" and ");
                }
                H0 h02 = o.f5921a;
                StringBuilder sb2 = new StringBuilder();
                o.a(sb2, (H0) r22.get(i6));
                sb.append(sb2.toString());
                i6++;
            } else {
                sb.append(")");
                return sb.toString();
            }
        }
    }
}
