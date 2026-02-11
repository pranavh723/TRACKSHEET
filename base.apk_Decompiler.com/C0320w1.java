package O4;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Logger;

/* renamed from: O4.w1  reason: case insensitive filesystem */
public final class C0320w1 implements A0 {

    /* renamed from: b  reason: collision with root package name */
    public static final Logger f4284b = Logger.getLogger(C0320w1.class.getName());

    /* renamed from: c  reason: collision with root package name */
    public static final Constructor f4285c;

    /* renamed from: d  reason: collision with root package name */
    public static final Method f4286d;

    /* renamed from: e  reason: collision with root package name */
    public static final RuntimeException f4287e;

    /* renamed from: f  reason: collision with root package name */
    public static final Object[] f4288f = {1L};

    /* renamed from: a  reason: collision with root package name */
    public final Object f4289a;

    /* JADX WARNING: Removed duplicated region for block: B:17:0x004e A[ADDED_TO_REGION] */
    static {
        /*
            java.lang.Class<O4.w1> r0 = O4.C0320w1.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            f4284b = r0
            r0 = 0
            java.lang.String r1 = "java.util.concurrent.atomic.LongAdder"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ all -> 0x0040 }
            java.lang.String r2 = "add"
            java.lang.Class r3 = java.lang.Long.TYPE     // Catch:{ all -> 0x0040 }
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch:{ all -> 0x0040 }
            java.lang.reflect.Method r2 = r1.getMethod(r2, r3)     // Catch:{ all -> 0x0040 }
            java.lang.String r3 = "sum"
            r4 = 0
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch:{ all -> 0x003b }
            r1.getMethod(r3, r5)     // Catch:{ all -> 0x003b }
            java.lang.reflect.Constructor[] r1 = r1.getConstructors()     // Catch:{ all -> 0x003b }
            int r3 = r1.length     // Catch:{ all -> 0x003b }
        L_0x002c:
            if (r4 >= r3) goto L_0x003d
            r5 = r1[r4]     // Catch:{ all -> 0x003b }
            java.lang.Class[] r6 = r5.getParameterTypes()     // Catch:{ all -> 0x003b }
            int r6 = r6.length     // Catch:{ all -> 0x003b }
            if (r6 != 0) goto L_0x0038
            goto L_0x003e
        L_0x0038:
            int r4 = r4 + 1
            goto L_0x002c
        L_0x003b:
            r1 = move-exception
            goto L_0x0042
        L_0x003d:
            r5 = r0
        L_0x003e:
            r1 = r0
            goto L_0x004c
        L_0x0040:
            r1 = move-exception
            r2 = r0
        L_0x0042:
            java.util.logging.Logger r3 = f4284b
            java.util.logging.Level r4 = java.util.logging.Level.FINE
            java.lang.String r5 = "LongAdder can not be found via reflection, this is normal for JDK7 and below"
            r3.log(r4, r5, r1)
            r5 = r0
        L_0x004c:
            if (r1 != 0) goto L_0x0057
            if (r5 == 0) goto L_0x0057
            f4285c = r5
            f4286d = r2
            f4287e = r0
            goto L_0x0062
        L_0x0057:
            f4285c = r0
            f4286d = r0
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            f4287e = r0
        L_0x0062:
            r0 = 1
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            f4288f = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: O4.C0320w1.<clinit>():void");
    }

    public C0320w1() {
        RuntimeException runtimeException = f4287e;
        if (runtimeException == null) {
            try {
                this.f4289a = f4285c.newInstance(new Object[0]);
            } catch (InstantiationException e4) {
                throw new RuntimeException(e4);
            } catch (IllegalAccessException e6) {
                throw new RuntimeException(e6);
            } catch (InvocationTargetException e7) {
                throw new RuntimeException(e7);
            }
        } else {
            throw runtimeException;
        }
    }

    public final void a() {
        try {
            f4286d.invoke(this.f4289a, f4288f);
        } catch (IllegalAccessException e4) {
            throw new RuntimeException(e4);
        } catch (InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }
}
