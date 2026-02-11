package Q3;

import T3.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import v.C2717e;

/* renamed from: Q3.e  reason: case insensitive filesystem */
public final class C0367e extends C0374l {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5205a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5206b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f5207c;

    public C0367e(int i6, List list) {
        this.f5205a = new ArrayList(list);
        this.f5206b = i6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0024, code lost:
        r2 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a() {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.ArrayList r1 = r4.f5205a
            java.util.Iterator r2 = r1.iterator()
        L_0x000b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x001c
            java.lang.Object r3 = r2.next()
            Q3.l r3 = (Q3.C0374l) r3
            boolean r3 = r3 instanceof Q3.C0367e
            if (r3 == 0) goto L_0x000b
            goto L_0x0024
        L_0x001c:
            boolean r2 = r4.e()
            if (r2 == 0) goto L_0x0024
            r2 = 1
            goto L_0x0025
        L_0x0024:
            r2 = 0
        L_0x0025:
            if (r2 == 0) goto L_0x0044
            java.util.Iterator r1 = r1.iterator()
        L_0x002b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x003f
            java.lang.Object r2 = r1.next()
            Q3.l r2 = (Q3.C0374l) r2
            java.lang.String r2 = r2.a()
            r0.append(r2)
            goto L_0x002b
        L_0x003f:
            java.lang.String r0 = r0.toString()
            return r0
        L_0x0044:
            int r2 = r4.f5206b
            r3 = 1
            if (r2 == r3) goto L_0x0051
            r3 = 2
            if (r2 != r3) goto L_0x004f
            java.lang.String r2 = "or"
            goto L_0x0053
        L_0x004f:
            r0 = 0
            throw r0
        L_0x0051:
            java.lang.String r2 = "and"
        L_0x0053:
            java.lang.String r3 = "("
            java.lang.String r2 = r2.concat(r3)
            r0.append(r2)
            java.lang.String r2 = ","
            java.lang.String r1 = android.text.TextUtils.join(r2, r1)
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.C0367e.a():java.lang.String");
    }

    public final List b() {
        return Collections.unmodifiableList(this.f5205a);
    }

    public final List c() {
        ArrayList arrayList = this.f5207c;
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        this.f5207c = new ArrayList();
        Iterator it = this.f5205a.iterator();
        while (it.hasNext()) {
            this.f5207c.addAll(((C0374l) it.next()).c());
        }
        return Collections.unmodifiableList(this.f5207c);
    }

    public final boolean d(k kVar) {
        boolean e4 = e();
        ArrayList arrayList = this.f5205a;
        if (e4) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((C0374l) it.next()).d(kVar)) {
                    return false;
                }
            }
            return true;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((C0374l) it2.next()).d(kVar)) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        if (this.f5206b == 1) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0367e)) {
            return false;
        }
        C0367e eVar = (C0367e) obj;
        if (this.f5206b != eVar.f5206b || !this.f5205a.equals(eVar.f5205a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f5205a.hashCode() + ((C2717e.d(this.f5206b) + 1147) * 31);
    }

    public final String toString() {
        return a();
    }
}
