package X2;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X2.b  reason: case insensitive filesystem */
public final class C0444b {

    /* renamed from: a  reason: collision with root package name */
    public final Map f6654a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f6655b;

    public C0444b() {
        this.f6654a = Collections.synchronizedMap(new WeakHashMap());
        this.f6655b = Collections.synchronizedMap(new WeakHashMap());
    }

    public Object a(Enum enumR) {
        Object obj = this.f6654a.get(enumR);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: " + enumR);
    }

    public Enum b(Object obj) {
        Enum enumR = (Enum) this.f6655b.get(obj);
        if (enumR != null) {
            return enumR;
        }
        throw new GeneralSecurityException("Unable to convert object enum: " + obj);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(boolean r5, com.google.android.gms.common.api.Status r6) {
        /*
            r4 = this;
            java.util.Map r0 = r4.f6654a
            monitor-enter(r0)
            java.util.HashMap r1 = new java.util.HashMap     // Catch:{ all -> 0x007b }
            java.util.Map r2 = r4.f6654a     // Catch:{ all -> 0x007b }
            r1.<init>(r2)     // Catch:{ all -> 0x007b }
            monitor-exit(r0)     // Catch:{ all -> 0x007b }
            java.util.Map r2 = r4.f6655b
            monitor-enter(r2)
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ all -> 0x0078 }
            java.util.Map r3 = r4.f6655b     // Catch:{ all -> 0x0078 }
            r0.<init>(r3)     // Catch:{ all -> 0x0078 }
            monitor-exit(r2)     // Catch:{ all -> 0x0078 }
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x001e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0046
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            if (r5 != 0) goto L_0x0039
            java.lang.Object r3 = r2.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L_0x0039
            goto L_0x001e
        L_0x0039:
            java.lang.Object r5 = r2.getKey()
            r5.getClass()
            java.lang.ClassCastException r5 = new java.lang.ClassCastException
            r5.<init>()
            throw r5
        L_0x0046:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x004e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0077
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            if (r5 != 0) goto L_0x0068
            java.lang.Object r2 = r1.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x004e
        L_0x0068:
            java.lang.Object r1 = r1.getKey()
            G2.j r1 = (G2.j) r1
            g2.d r2 = new g2.d
            r2.<init>(r6)
            r1.c(r2)
            goto L_0x004e
        L_0x0077:
            return
        L_0x0078:
            r5 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0078 }
            throw r5
        L_0x007b:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x007b }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X2.C0444b.c(boolean, com.google.android.gms.common.api.Status):void");
    }

    public C0444b(Map map, Map map2) {
        this.f6654a = map;
        this.f6655b = map2;
    }
}
