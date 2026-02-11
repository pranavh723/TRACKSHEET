package Q3;

import T3.j;
import T3.k;
import T3.o;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import w4.H0;
import x3.u0;

/* renamed from: Q3.k  reason: case insensitive filesystem */
public class C0373k extends C0374l {

    /* renamed from: a  reason: collision with root package name */
    public final C0372j f5233a;

    /* renamed from: b  reason: collision with root package name */
    public final H0 f5234b;

    /* renamed from: c  reason: collision with root package name */
    public final j f5235c;

    public C0373k(j jVar, C0372j jVar2, H0 h02) {
        this.f5235c = jVar;
        this.f5233a = jVar2;
        this.f5234b = h02;
    }

    public static C0373k e(j jVar, C0372j jVar2, H0 h02) {
        boolean z3;
        boolean equals = jVar.equals(j.f5908s);
        C0372j jVar3 = C0372j.ARRAY_CONTAINS_ANY;
        C0372j jVar4 = C0372j.ARRAY_CONTAINS;
        C0372j jVar5 = C0372j.NOT_IN;
        C0372j jVar6 = C0372j.IN;
        if (equals) {
            if (jVar2 == jVar6) {
                return new w(jVar, h02, 0);
            }
            if (jVar2 == jVar5) {
                return new w(jVar, h02, 1);
            }
            if (jVar2 == jVar4 || jVar2 == jVar3) {
                z3 = false;
            } else {
                z3 = true;
            }
            u0.l(jVar2.f5232r.concat("queries don't make sense on document keys"), z3, new Object[0]);
            return new w(jVar, jVar2, h02);
        } else if (jVar2 == jVar4) {
            return new C0363a(jVar, jVar4, h02, 1);
        } else {
            if (jVar2 == jVar6) {
                C0373k kVar = new C0373k(jVar, jVar6, h02);
                u0.l("InFilter expects an ArrayValue", o.f(h02), new Object[0]);
                return kVar;
            } else if (jVar2 == jVar3) {
                C0363a aVar = new C0363a(jVar, jVar3, h02, 0);
                u0.l("ArrayContainsAnyFilter expects an ArrayValue", o.f(h02), new Object[0]);
                return aVar;
            } else if (jVar2 != jVar5) {
                return new C0373k(jVar, jVar2, h02);
            } else {
                C0363a aVar2 = new C0363a(jVar, jVar5, h02, 2);
                u0.l("NotInFilter expects an ArrayValue", o.f(h02), new Object[0]);
                return aVar2;
            }
        }
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5235c.c());
        sb.append(this.f5233a.f5232r);
        H0 h02 = o.f5921a;
        StringBuilder sb2 = new StringBuilder();
        o.a(sb2, this.f5234b);
        sb.append(sb2.toString());
        return sb.toString();
    }

    public final List b() {
        return Collections.singletonList(this);
    }

    public final List c() {
        return Collections.singletonList(this);
    }

    public boolean d(k kVar) {
        H0 f6 = kVar.f5914e.f(this.f5235c);
        C0372j jVar = C0372j.NOT_EQUAL;
        H0 h02 = this.f5234b;
        if (this.f5233a == jVar) {
            if (f6 == null || f6.Q() || !g(o.b(f6, h02))) {
                return false;
            }
            return true;
        } else if (f6 == null || o.l(f6) != o.l(h02) || !g(o.b(f6, h02))) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C0373k)) {
            C0373k kVar = (C0373k) obj;
            if (this.f5233a != kVar.f5233a || !this.f5235c.equals(kVar.f5235c) || !this.f5234b.equals(kVar.f5234b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean f() {
        return Arrays.asList(new C0372j[]{C0372j.LESS_THAN, C0372j.LESS_THAN_OR_EQUAL, C0372j.GREATER_THAN, C0372j.GREATER_THAN_OR_EQUAL, C0372j.NOT_EQUAL, C0372j.NOT_IN}).contains(this.f5233a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0033 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g(int r5) {
        /*
            r4 = this;
            Q3.j r0 = r4.f5233a
            int r1 = r0.ordinal()
            r2 = 1
            if (r1 == 0) goto L_0x0031
            if (r1 == r2) goto L_0x002e
            r3 = 2
            if (r1 == r3) goto L_0x002b
            r3 = 3
            if (r1 == r3) goto L_0x0028
            r3 = 4
            if (r1 == r3) goto L_0x0025
            r3 = 5
            if (r1 != r3) goto L_0x001a
            if (r5 < 0) goto L_0x0034
            goto L_0x0033
        L_0x001a:
            java.lang.String r5 = "Unknown FieldFilter operator: %s"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            x3.u0.g(r5, r0)
            r5 = 0
            throw r5
        L_0x0025:
            if (r5 <= 0) goto L_0x0034
            goto L_0x0033
        L_0x0028:
            if (r5 == 0) goto L_0x0034
            goto L_0x0033
        L_0x002b:
            if (r5 != 0) goto L_0x0034
            goto L_0x0033
        L_0x002e:
            if (r5 > 0) goto L_0x0034
            goto L_0x0033
        L_0x0031:
            if (r5 >= 0) goto L_0x0034
        L_0x0033:
            return r2
        L_0x0034:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.C0373k.g(int):boolean");
    }

    public final int hashCode() {
        int hashCode = this.f5235c.hashCode();
        return this.f5234b.hashCode() + ((hashCode + ((this.f5233a.hashCode() + 1147) * 31)) * 31);
    }

    public final String toString() {
        return a();
    }
}
