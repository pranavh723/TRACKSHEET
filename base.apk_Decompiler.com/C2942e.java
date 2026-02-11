package y0;

import D0.a;
import e5.C2254g;
import m5.p;
import v0.C2719A;
import v0.C2720B;
import x0.v;

/* renamed from: y0.e  reason: case insensitive filesystem */
public final class C2942e implements C2720B, v {

    /* renamed from: a  reason: collision with root package name */
    public final C2938a f23124a;

    public C2942e(C2938a aVar) {
        this.f23124a = aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0014, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0010, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0011, code lost:
        com.google.android.gms.internal.measurement.M1.d(r1, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.lang.String r1, m5.l r2, e5.C2250c r3) {
        /*
            r0 = this;
            y0.a r3 = r0.f23124a
            y0.h r1 = r3.V(r1)
            java.lang.Object r2 = r2.d(r1)     // Catch:{ all -> 0x000e }
            r1.close()
            return r2
        L_0x000e:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0010 }
        L_0x0010:
            r3 = move-exception
            com.google.android.gms.internal.measurement.M1.d(r1, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.C2942e.a(java.lang.String, m5.l, e5.c):java.lang.Object");
    }

    public final a b() {
        return this.f23124a;
    }

    public final Object c(C2719A a6, p pVar, C2254g gVar) {
        return e(a6, pVar, gVar);
    }

    public final Object d(C2254g gVar) {
        return Boolean.valueOf(this.f23124a.f23116r.A());
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(v0.C2719A r5, m5.p r6, e5.C2250c r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof y0.C2941d
            if (r0 == 0) goto L_0x0013
            r0 = r7
            y0.d r0 = (y0.C2941d) r0
            int r1 = r0.f23123v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23123v = r1
            goto L_0x0018
        L_0x0013:
            y0.d r0 = new y0.d
            r0.<init>(r4, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f23121t
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f23123v
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            E0.a r5 = r0.f23120s
            y0.e r6 = r0.f23119r
            w4.C2801C.A(r7)     // Catch:{ all -> 0x002b }
            goto L_0x0072
        L_0x002b:
            r7 = move-exception
            goto L_0x0087
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0035:
            w4.C2801C.A(r7)
            y0.a r7 = r4.f23124a
            E0.a r7 = r7.f23116r
            r7.A()
            int r5 = r5.ordinal()
            if (r5 == 0) goto L_0x0058
            if (r5 == r3) goto L_0x0054
            r2 = 2
            if (r5 != r2) goto L_0x004e
            r7.i()
            goto L_0x005b
        L_0x004e:
            H0.c r5 = new H0.c
            r5.<init>()
            throw r5
        L_0x0054:
            r7.K()
            goto L_0x005b
        L_0x0058:
            r7.z()
        L_0x005b:
            x0.o r5 = new x0.o     // Catch:{ all -> 0x0082 }
            r2 = 1
            r5.<init>(r2, r4)     // Catch:{ all -> 0x0082 }
            r0.f23119r = r4     // Catch:{ all -> 0x0082 }
            r0.f23120s = r7     // Catch:{ all -> 0x0082 }
            r0.f23123v = r3     // Catch:{ all -> 0x0082 }
            java.lang.Object r5 = r6.invoke(r5, r0)     // Catch:{ all -> 0x0082 }
            if (r5 != r1) goto L_0x006e
            return r1
        L_0x006e:
            r6 = r7
            r7 = r5
            r5 = r6
            r6 = r4
        L_0x0072:
            r5.J()     // Catch:{ all -> 0x002b }
            r5.h()
            boolean r5 = r5.A()
            if (r5 != 0) goto L_0x0081
            r6.getClass()
        L_0x0081:
            return r7
        L_0x0082:
            r5 = move-exception
            r6 = r7
            r7 = r5
            r5 = r6
            r6 = r4
        L_0x0087:
            r5.h()
            boolean r5 = r5.A()
            if (r5 != 0) goto L_0x0093
            r6.getClass()
        L_0x0093:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.C2942e.e(v0.A, m5.p, e5.c):java.lang.Object");
    }
}
