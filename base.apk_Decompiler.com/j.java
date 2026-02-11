package o3;

import M3.b;
import M3.c;
import M3.d;
import f3.C2269b;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p3.k;

public final class j implements d, c {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f20890a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public ArrayDeque f20891b = new ArrayDeque();

    /* renamed from: c  reason: collision with root package name */
    public final k f20892c;

    public j() {
        k kVar = k.f21157r;
        this.f20892c = kVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0010, code lost:
        monitor-enter(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r0 = (java.util.Map) r5.f20890a.get(f3.C2269b.class);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001b, code lost:
        if (r0 != null) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001d, code lost:
        r0 = java.util.Collections.EMPTY_SET;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0020, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0022, code lost:
        r0 = r0.entrySet();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0026, code lost:
        monitor-exit(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0027, code lost:
        r0 = r0.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x002f, code lost:
        if (r0.hasNext() == false) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0031, code lost:
        r1 = (java.util.Map.Entry) r0.next();
        ((java.util.concurrent.Executor) r1.getValue()).execute(new io.flutter.plugins.firebase.firebaseremoteconfig.b(7, r1, r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0047, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0049, code lost:
        throw r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(M3.a r6) {
        /*
            r5 = this;
            r6.getClass()
            monitor-enter(r5)
            java.util.ArrayDeque r0 = r5.f20891b     // Catch:{ all -> 0x000d }
            if (r0 == 0) goto L_0x000f
            r0.add(r6)     // Catch:{ all -> 0x000d }
            monitor-exit(r5)     // Catch:{ all -> 0x000d }
            return
        L_0x000d:
            r6 = move-exception
            goto L_0x004a
        L_0x000f:
            monitor-exit(r5)     // Catch:{ all -> 0x000d }
            monitor-enter(r5)
            java.util.HashMap r0 = r5.f20890a     // Catch:{ all -> 0x0020 }
            java.lang.Class<f3.b> r1 = f3.C2269b.class
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x0020 }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ all -> 0x0020 }
            if (r0 != 0) goto L_0x0022
            java.util.Set r0 = java.util.Collections.EMPTY_SET     // Catch:{ all -> 0x0020 }
            goto L_0x0026
        L_0x0020:
            r6 = move-exception
            goto L_0x0048
        L_0x0022:
            java.util.Set r0 = r0.entrySet()     // Catch:{ all -> 0x0020 }
        L_0x0026:
            monitor-exit(r5)
            java.util.Iterator r0 = r0.iterator()
        L_0x002b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0047
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            java.util.concurrent.Executor r2 = (java.util.concurrent.Executor) r2
            io.flutter.plugins.firebase.firebaseremoteconfig.b r3 = new io.flutter.plugins.firebase.firebaseremoteconfig.b
            r4 = 7
            r3.<init>(r4, r1, r6)
            r2.execute(r3)
            goto L_0x002b
        L_0x0047:
            return
        L_0x0048:
            monitor-exit(r5)     // Catch:{ all -> 0x0020 }
            throw r6
        L_0x004a:
            monitor-exit(r5)     // Catch:{ all -> 0x000d }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.j.a(M3.a):void");
    }

    public final synchronized void b(Executor executor, b bVar) {
        Class<C2269b> cls = C2269b.class;
        synchronized (this) {
            try {
                executor.getClass();
                if (!this.f20890a.containsKey(cls)) {
                    this.f20890a.put(cls, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.f20890a.get(cls)).put(bVar, executor);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void c(com.google.firebase.messaging.n r3) {
        /*
            r2 = this;
            java.lang.Class<f3.b> r0 = f3.C2269b.class
            monitor-enter(r2)
            r3.getClass()     // Catch:{ all -> 0x0027 }
            java.util.HashMap r1 = r2.f20890a     // Catch:{ all -> 0x0027 }
            boolean r1 = r1.containsKey(r0)     // Catch:{ all -> 0x0027 }
            if (r1 != 0) goto L_0x0010
            monitor-exit(r2)
            return
        L_0x0010:
            java.util.HashMap r1 = r2.f20890a     // Catch:{ all -> 0x0027 }
            java.lang.Object r1 = r1.get(r0)     // Catch:{ all -> 0x0027 }
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1     // Catch:{ all -> 0x0027 }
            r1.remove(r3)     // Catch:{ all -> 0x0027 }
            boolean r3 = r1.isEmpty()     // Catch:{ all -> 0x0027 }
            if (r3 == 0) goto L_0x0029
            java.util.HashMap r3 = r2.f20890a     // Catch:{ all -> 0x0027 }
            r3.remove(r0)     // Catch:{ all -> 0x0027 }
            goto L_0x0029
        L_0x0027:
            r3 = move-exception
            goto L_0x002b
        L_0x0029:
            monitor-exit(r2)
            return
        L_0x002b:
            monitor-exit(r2)     // Catch:{ all -> 0x0027 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.j.c(com.google.firebase.messaging.n):void");
    }
}
