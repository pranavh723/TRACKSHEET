package com.google.android.gms.internal.ads;

import A.d;
import N2.c;

public abstract class Gv extends C1399lw implements Runnable {

    /* renamed from: B  reason: collision with root package name */
    public static final /* synthetic */ int f9804B = 0;

    /* renamed from: A  reason: collision with root package name */
    public Object f9805A;

    /* renamed from: y  reason: collision with root package name */
    public c f9806y;

    /* renamed from: z  reason: collision with root package name */
    public Class f9807z;

    public Gv(c cVar, Class cls, Object obj) {
        cVar.getClass();
        this.f9806y = cVar;
        this.f9807z = cls;
        this.f9805A = obj;
    }

    public final String d() {
        String str;
        c cVar = this.f9806y;
        Class cls = this.f9807z;
        Object obj = this.f9805A;
        String d6 = super.d();
        if (cVar != null) {
            str = d.k("inputFuture=[", cVar.toString(), "], ");
        } else {
            str = "";
        }
        if (cls != null && obj != null) {
            String obj2 = cls.toString();
            String obj3 = obj.toString();
            return str + "exceptionType=[" + obj2 + "], fallback=[" + obj3 + "]";
        } else if (d6 != null) {
            return str.concat(d6);
        } else {
            return null;
        }
    }

    public final void e() {
        k(this.f9806y);
        this.f9806y = null;
        this.f9807z = null;
        this.f9805A = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x006b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r10 = this;
            N2.c r0 = r10.f9806y
            java.lang.Class r1 = r10.f9807z
            java.lang.Object r2 = r10.f9805A
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L_0x000c
            r5 = r4
            goto L_0x000d
        L_0x000c:
            r5 = r3
        L_0x000d:
            if (r1 != 0) goto L_0x0011
            r6 = r4
            goto L_0x0012
        L_0x0011:
            r6 = r3
        L_0x0012:
            r5 = r5 | r6
            if (r2 != 0) goto L_0x0016
            r3 = r4
        L_0x0016:
            r3 = r3 | r5
            if (r3 != 0) goto L_0x009a
            java.lang.Object r3 = r10.f11915r
            boolean r3 = r3 instanceof com.google.android.gms.internal.ads.Iv
            if (r3 == 0) goto L_0x0021
            goto L_0x009a
        L_0x0021:
            r3 = 0
            r10.f9806y = r3
            boolean r4 = r0 instanceof com.google.android.gms.internal.ads.Hw     // Catch:{ ExecutionException -> 0x0032, all -> 0x0030 }
            if (r4 == 0) goto L_0x0034
            r4 = r0
            com.google.android.gms.internal.ads.Hw r4 = (com.google.android.gms.internal.ads.Hw) r4     // Catch:{ ExecutionException -> 0x0032, all -> 0x0030 }
            java.lang.Throwable r4 = r4.b()     // Catch:{ ExecutionException -> 0x0032, all -> 0x0030 }
            goto L_0x0035
        L_0x0030:
            r4 = move-exception
            goto L_0x003c
        L_0x0032:
            r4 = move-exception
            goto L_0x003e
        L_0x0034:
            r4 = r3
        L_0x0035:
            if (r4 != 0) goto L_0x003c
            java.lang.Object r5 = com.google.android.gms.internal.ads.C7.G0(r0)     // Catch:{ ExecutionException -> 0x0032, all -> 0x0030 }
            goto L_0x0065
        L_0x003c:
            r5 = r3
            goto L_0x0065
        L_0x003e:
            java.lang.Throwable r5 = r4.getCause()
            if (r5 != 0) goto L_0x0063
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.Class r6 = r0.getClass()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r7 = "Future type "
            java.lang.String r8 = " threw "
            java.lang.String r9 = " without a cause"
            java.lang.String r4 = A.d.l(r7, r6, r8, r4, r9)
            r5.<init>(r4)
        L_0x0063:
            r4 = r5
            goto L_0x003c
        L_0x0065:
            if (r4 != 0) goto L_0x006b
            r10.f(r5)
            return
        L_0x006b:
            boolean r1 = r1.isInstance(r4)
            if (r1 == 0) goto L_0x0097
            java.lang.Object r0 = r10.s(r2, r4)     // Catch:{ all -> 0x007d }
            r10.f9807z = r3
            r10.f9805A = r3
            r10.t(r0)
            return
        L_0x007d:
            r0 = move-exception
            boolean r1 = r0 instanceof java.lang.InterruptedException     // Catch:{ all -> 0x0091 }
            if (r1 == 0) goto L_0x0089
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0091 }
            r1.interrupt()     // Catch:{ all -> 0x0091 }
        L_0x0089:
            r10.g(r0)     // Catch:{ all -> 0x0091 }
            r10.f9807z = r3
            r10.f9805A = r3
            return
        L_0x0091:
            r0 = move-exception
            r10.f9807z = r3
            r10.f9805A = r3
            throw r0
        L_0x0097:
            r10.l(r0)
        L_0x009a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Gv.run():void");
    }

    public abstract Object s(Object obj, Throwable th);

    public abstract void t(Object obj);
}
