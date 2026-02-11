package androidx.lifecycle;

import java.lang.reflect.Method;

/* renamed from: androidx.lifecycle.c  reason: case insensitive filesystem */
public final class C0595c {

    /* renamed from: a  reason: collision with root package name */
    public final int f8236a;

    /* renamed from: b  reason: collision with root package name */
    public final Method f8237b;

    public C0595c(Method method, int i6) {
        this.f8236a = i6;
        this.f8237b = method;
        method.setAccessible(true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (androidx.lifecycle.C0595c) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof androidx.lifecycle.C0595c
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            androidx.lifecycle.c r5 = (androidx.lifecycle.C0595c) r5
            int r1 = r5.f8236a
            int r3 = r4.f8236a
            if (r3 != r1) goto L_0x0025
            java.lang.reflect.Method r1 = r4.f8237b
            java.lang.String r1 = r1.getName()
            java.lang.reflect.Method r5 = r5.f8237b
            java.lang.String r5 = r5.getName()
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x0025
            return r0
        L_0x0025:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0595c.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return this.f8237b.getName().hashCode() + (this.f8236a * 31);
    }
}
