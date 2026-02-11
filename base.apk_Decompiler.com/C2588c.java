package p4;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import n5.h;

/* renamed from: p4.c  reason: case insensitive filesystem */
public final class C2588c {

    /* renamed from: a  reason: collision with root package name */
    public static final C2588c f21171a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final Map f21172b = Collections.synchronizedMap(new LinkedHashMap());

    public static C2586a a(C2589d dVar) {
        Map map = f21172b;
        h.d("dependencies", map);
        Object obj = map.get(dVar);
        if (obj != null) {
            return (C2586a) obj;
        }
        throw new IllegalStateException("Cannot get dependency " + dVar + ". Dependencies should be added at class load time.");
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: p4.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: F5.e} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(e5.C2250c r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof p4.C2587b
            if (r0 == 0) goto L_0x0013
            r0 = r11
            p4.b r0 = (p4.C2587b) r0
            int r1 = r0.f21170z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f21170z = r1
            goto L_0x0018
        L_0x0013:
            p4.b r0 = new p4.b
            r0.<init>(r10, r11)
        L_0x0018:
            java.lang.Object r11 = r0.f21168x
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f21170z
            r3 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 != r3) goto L_0x0033
            java.lang.Object r2 = r0.f21167w
            java.util.Map r4 = r0.f21166v
            F5.a r5 = r0.f21165u
            p4.d r6 = r0.f21164t
            java.util.Iterator r7 = r0.f21163s
            java.util.Map r8 = r0.f21162r
            w4.C2801C.A(r11)
            goto L_0x0091
        L_0x0033:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x003b:
            w4.C2801C.A(r11)
            java.util.Map r11 = f21172b
            java.lang.String r2 = "dependencies"
            n5.h.d(r2, r11)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            int r4 = r11.size()
            int r4 = Z4.x.Z(r4)
            r2.<init>(r4)
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
            r7 = r11
            r4 = r2
        L_0x005c:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L_0x00c5
            java.lang.Object r11 = r7.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r2 = r11.getKey()
            java.lang.Object r5 = r11.getKey()
            r6 = r5
            p4.d r6 = (p4.C2589d) r6
            java.lang.Object r11 = r11.getValue()
            p4.a r11 = (p4.C2586a) r11
            F5.e r5 = r11.f21160a
            r0.f21162r = r4
            r0.f21163s = r7
            r0.f21164t = r6
            r0.f21165u = r5
            r0.f21166v = r4
            r0.f21167w = r2
            r0.f21170z = r3
            java.lang.Object r11 = r5.b(r0)
            if (r11 != r1) goto L_0x0090
            return r1
        L_0x0090:
            r8 = r4
        L_0x0091:
            r11 = 0
            java.lang.String r9 = "subscriberName"
            n5.h.e(r9, r6)     // Catch:{ all -> 0x00c0 }
            p4.a r9 = a(r6)     // Catch:{ all -> 0x00c0 }
            u3.h r9 = r9.f21161b     // Catch:{ all -> 0x00c0 }
            if (r9 == 0) goto L_0x00a7
            r5.a(r11)
            r4.put(r2, r9)
            r4 = r8
            goto L_0x005c
        L_0x00a7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00c0 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c0 }
            java.lang.String r2 = "Subscriber "
            r1.<init>(r2)     // Catch:{ all -> 0x00c0 }
            r1.append(r6)     // Catch:{ all -> 0x00c0 }
            java.lang.String r2 = " has not been registered."
            r1.append(r2)     // Catch:{ all -> 0x00c0 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00c0 }
            r0.<init>(r1)     // Catch:{ all -> 0x00c0 }
            throw r0     // Catch:{ all -> 0x00c0 }
        L_0x00c0:
            r0 = move-exception
            r5.a(r11)
            throw r0
        L_0x00c5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p4.C2588c.b(e5.c):java.lang.Object");
    }
}
