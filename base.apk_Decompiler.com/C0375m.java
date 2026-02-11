package Q3;

import java.util.concurrent.Callable;

/* renamed from: Q3.m  reason: case insensitive filesystem */
public final /* synthetic */ class C0375m implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5236a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f5237b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f5238c;

    public /* synthetic */ C0375m(int i6, Object obj, Object obj2) {
        this.f5236a = i6;
        this.f5237b = obj;
        this.f5238c = obj2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v32, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v17, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object call() {
        /*
            r12 = this;
            int r0 = r12.f5236a
            switch(r0) {
                case 0: goto L_0x046a;
                case 1: goto L_0x042c;
                case 2: goto L_0x025e;
                case 3: goto L_0x013b;
                case 4: goto L_0x0063;
                case 5: goto L_0x0037;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r12.f5237b
            k4.b r0 = (k4.b) r0
            java.lang.Object r1 = r12.f5238c
            k4.c r1 = (k4.c) r1
            k4.l r0 = r0.f20278b
            monitor-enter(r0)
            android.content.Context r2 = r0.f20337a     // Catch:{ all -> 0x002e }
            java.lang.String r3 = r0.f20338b     // Catch:{ all -> 0x002e }
            r4 = 0
            java.io.FileOutputStream r2 = r2.openFileOutput(r3, r4)     // Catch:{ all -> 0x002e }
            org.json.JSONObject r1 = r1.f20281a     // Catch:{ all -> 0x0030 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = "UTF-8"
            byte[] r1 = r1.getBytes(r3)     // Catch:{ all -> 0x0030 }
            r2.write(r1)     // Catch:{ all -> 0x0030 }
            r2.close()     // Catch:{ all -> 0x002e }
            monitor-exit(r0)
            r0 = 0
            return r0
        L_0x002e:
            r1 = move-exception
            goto L_0x0035
        L_0x0030:
            r1 = move-exception
            r2.close()     // Catch:{ all -> 0x002e }
            throw r1     // Catch:{ all -> 0x002e }
        L_0x0035:
            monitor-exit(r0)     // Catch:{ all -> 0x002e }
            throw r1
        L_0x0037:
            java.lang.Object r0 = r12.f5237b
            j4.e r0 = (j4.e) r0
            java.lang.Object r1 = r12.f5238c
            com.google.android.gms.internal.ads.k r1 = (com.google.android.gms.internal.ads.C1315k) r1
            k4.k r0 = r0.f20242h
            java.lang.Object r2 = r0.f20332b
            monitor-enter(r2)
            android.content.SharedPreferences r0 = r0.f20331a     // Catch:{ all -> 0x0060 }
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ all -> 0x0060 }
            java.lang.String r3 = "fetch_timeout_in_seconds"
            long r4 = r1.f14764a     // Catch:{ all -> 0x0060 }
            android.content.SharedPreferences$Editor r0 = r0.putLong(r3, r4)     // Catch:{ all -> 0x0060 }
            java.lang.String r3 = "minimum_fetch_interval_in_seconds"
            long r4 = r1.f14765b     // Catch:{ all -> 0x0060 }
            android.content.SharedPreferences$Editor r0 = r0.putLong(r3, r4)     // Catch:{ all -> 0x0060 }
            r0.commit()     // Catch:{ all -> 0x0060 }
            monitor-exit(r2)     // Catch:{ all -> 0x0060 }
            r0 = 0
            return r0
        L_0x0060:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0060 }
            throw r0
        L_0x0063:
            java.lang.Object r0 = r12.f5237b
            j4.e r0 = (j4.e) r0
            java.lang.Object r1 = r12.f5238c
            S3.u r1 = (S3.C0398u) r1
            k4.k r0 = r0.f20242h
            java.util.HashMap r1 = r1.f5629a
            java.lang.Object r2 = r0.f20335e
            monitor-enter(r2)
            java.util.HashMap r3 = r0.b()     // Catch:{ all -> 0x00ab }
            java.util.Set r1 = r1.entrySet()     // Catch:{ all -> 0x00ab }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x00ab }
            r4 = 0
            r5 = r4
        L_0x0080:
            boolean r6 = r1.hasNext()     // Catch:{ all -> 0x00ab }
            if (r6 == 0) goto L_0x00df
            java.lang.Object r6 = r1.next()     // Catch:{ all -> 0x00ab }
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch:{ all -> 0x00ab }
            java.lang.Object r7 = r6.getKey()     // Catch:{ all -> 0x00ab }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x00ab }
            java.lang.Object r6 = r6.getValue()     // Catch:{ all -> 0x00ab }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x00ab }
            int r8 = r7.length()     // Catch:{ all -> 0x00ab }
            r9 = 500(0x1f4, float:7.0E-43)
            r10 = 250(0xfa, float:3.5E-43)
            if (r8 > r10) goto L_0x00c6
            if (r6 == 0) goto L_0x00ae
            int r8 = r6.length()     // Catch:{ all -> 0x00ab }
            if (r8 <= r9) goto L_0x00ae
            goto L_0x00c6
        L_0x00ab:
            r0 = move-exception
            goto L_0x0139
        L_0x00ae:
            r8 = 1
            if (r6 == 0) goto L_0x00bc
            java.lang.Object r7 = r3.put(r7, r6)     // Catch:{ all -> 0x00ab }
            boolean r6 = java.util.Objects.equals(r7, r6)     // Catch:{ all -> 0x00ab }
            r6 = r6 ^ r8
            r5 = r5 | r6
            goto L_0x0080
        L_0x00bc:
            java.lang.Object r6 = r3.remove(r7)     // Catch:{ all -> 0x00ab }
            if (r6 == 0) goto L_0x00c3
            goto L_0x00c4
        L_0x00c3:
            r8 = r4
        L_0x00c4:
            r5 = r5 | r8
            goto L_0x0080
        L_0x00c6:
            java.lang.String r0 = "FirebaseRemoteConfig"
            java.lang.String r1 = "Invalid custom signal: Custom signal keys must be %d characters or less, and values must be %d characters or less."
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x00ab }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x00ab }
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}     // Catch:{ all -> 0x00ab }
            java.lang.String r1 = java.lang.String.format(r1, r3)     // Catch:{ all -> 0x00ab }
            android.util.Log.w(r0, r1)     // Catch:{ all -> 0x00ab }
            monitor-exit(r2)     // Catch:{ all -> 0x00ab }
            goto L_0x0137
        L_0x00df:
            if (r5 != 0) goto L_0x00e3
            monitor-exit(r2)     // Catch:{ all -> 0x00ab }
            goto L_0x0137
        L_0x00e3:
            int r1 = r3.size()     // Catch:{ all -> 0x00ab }
            r4 = 100
            if (r1 <= r4) goto L_0x0100
            java.lang.String r0 = "FirebaseRemoteConfig"
            java.lang.String r1 = "Invalid custom signal: Too many custom signals provided. The maximum allowed is %d."
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x00ab }
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch:{ all -> 0x00ab }
            java.lang.String r1 = java.lang.String.format(r1, r3)     // Catch:{ all -> 0x00ab }
            android.util.Log.w(r0, r1)     // Catch:{ all -> 0x00ab }
            monitor-exit(r2)     // Catch:{ all -> 0x00ab }
            goto L_0x0137
        L_0x0100:
            android.content.SharedPreferences r1 = r0.f20331a     // Catch:{ all -> 0x00ab }
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch:{ all -> 0x00ab }
            java.lang.String r4 = "customSignals"
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ all -> 0x00ab }
            r5.<init>(r3)     // Catch:{ all -> 0x00ab }
            java.lang.String r3 = r5.toString()     // Catch:{ all -> 0x00ab }
            android.content.SharedPreferences$Editor r1 = r1.putString(r4, r3)     // Catch:{ all -> 0x00ab }
            r1.commit()     // Catch:{ all -> 0x00ab }
            java.lang.String r1 = "FirebaseRemoteConfig"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ab }
            r3.<init>()     // Catch:{ all -> 0x00ab }
            java.lang.String r4 = "Keys of updated custom signals: "
            r3.append(r4)     // Catch:{ all -> 0x00ab }
            java.util.HashMap r0 = r0.b()     // Catch:{ all -> 0x00ab }
            java.util.Set r0 = r0.keySet()     // Catch:{ all -> 0x00ab }
            r3.append(r0)     // Catch:{ all -> 0x00ab }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x00ab }
            android.util.Log.d(r1, r0)     // Catch:{ all -> 0x00ab }
            monitor-exit(r2)     // Catch:{ all -> 0x00ab }
        L_0x0137:
            r0 = 0
            return r0
        L_0x0139:
            monitor-exit(r2)     // Catch:{ all -> 0x00ab }
            throw r0
        L_0x013b:
            java.lang.Object r0 = r12.f5237b
            android.content.Context r0 = (android.content.Context) r0
            java.lang.Object r1 = r12.f5238c
            android.content.Intent r1 = (android.content.Intent) r1
            com.google.firebase.messaging.u r2 = com.google.firebase.messaging.u.n()
            r2.getClass()
            java.lang.String r3 = "FirebaseMessaging"
            r4 = 3
            boolean r3 = android.util.Log.isLoggable(r3, r4)
            if (r3 == 0) goto L_0x015a
            java.lang.String r3 = "FirebaseMessaging"
            java.lang.String r5 = "Starting service"
            android.util.Log.d(r3, r5)
        L_0x015a:
            java.lang.Object r3 = r2.f18911v
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3
            r3.offer(r1)
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r3 = "com.google.firebase.MESSAGING_EVENT"
            r1.<init>(r3)
            java.lang.String r3 = r0.getPackageName()
            r1.setPackage(r3)
            java.lang.String r3 = "Error resolving target intent service, skipping classname enforcement. Resolved service was: "
            monitor-enter(r2)
            java.lang.Object r5 = r2.f18908s     // Catch:{ all -> 0x01bd }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x01bd }
            if (r5 == 0) goto L_0x017b
            monitor-exit(r2)
            goto L_0x01f4
        L_0x017b:
            android.content.pm.PackageManager r5 = r0.getPackageManager()     // Catch:{ all -> 0x01bd }
            r6 = 0
            android.content.pm.ResolveInfo r5 = r5.resolveService(r1, r6)     // Catch:{ all -> 0x01bd }
            r6 = 0
            if (r5 == 0) goto L_0x01eb
            android.content.pm.ServiceInfo r5 = r5.serviceInfo     // Catch:{ all -> 0x01bd }
            if (r5 != 0) goto L_0x018c
            goto L_0x01eb
        L_0x018c:
            java.lang.String r7 = r0.getPackageName()     // Catch:{ all -> 0x01bd }
            java.lang.String r8 = r5.packageName     // Catch:{ all -> 0x01bd }
            boolean r7 = r7.equals(r8)     // Catch:{ all -> 0x01bd }
            if (r7 == 0) goto L_0x01cb
            java.lang.String r7 = r5.name     // Catch:{ all -> 0x01bd }
            if (r7 != 0) goto L_0x019d
            goto L_0x01cb
        L_0x019d:
            java.lang.String r3 = "."
            boolean r3 = r7.startsWith(r3)     // Catch:{ all -> 0x01bd }
            if (r3 == 0) goto L_0x01c0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x01bd }
            r3.<init>()     // Catch:{ all -> 0x01bd }
            java.lang.String r6 = r0.getPackageName()     // Catch:{ all -> 0x01bd }
            r3.append(r6)     // Catch:{ all -> 0x01bd }
            java.lang.String r5 = r5.name     // Catch:{ all -> 0x01bd }
            r3.append(r5)     // Catch:{ all -> 0x01bd }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x01bd }
            r2.f18908s = r3     // Catch:{ all -> 0x01bd }
            goto L_0x01c4
        L_0x01bd:
            r0 = move-exception
            goto L_0x025c
        L_0x01c0:
            java.lang.String r3 = r5.name     // Catch:{ all -> 0x01bd }
            r2.f18908s = r3     // Catch:{ all -> 0x01bd }
        L_0x01c4:
            java.lang.Object r3 = r2.f18908s     // Catch:{ all -> 0x01bd }
            r5 = r3
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x01bd }
            monitor-exit(r2)
            goto L_0x01f4
        L_0x01cb:
            java.lang.String r7 = "FirebaseMessaging"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x01bd }
            r8.<init>(r3)     // Catch:{ all -> 0x01bd }
            java.lang.String r3 = r5.packageName     // Catch:{ all -> 0x01bd }
            r8.append(r3)     // Catch:{ all -> 0x01bd }
            java.lang.String r3 = "/"
            r8.append(r3)     // Catch:{ all -> 0x01bd }
            java.lang.String r3 = r5.name     // Catch:{ all -> 0x01bd }
            r8.append(r3)     // Catch:{ all -> 0x01bd }
            java.lang.String r3 = r8.toString()     // Catch:{ all -> 0x01bd }
            android.util.Log.e(r7, r3)     // Catch:{ all -> 0x01bd }
            monitor-exit(r2)
        L_0x01e9:
            r5 = r6
            goto L_0x01f4
        L_0x01eb:
            java.lang.String r3 = "FirebaseMessaging"
            java.lang.String r5 = "Failed to resolve target intent service, skipping classname enforcement"
            android.util.Log.e(r3, r5)     // Catch:{ all -> 0x01bd }
            monitor-exit(r2)
            goto L_0x01e9
        L_0x01f4:
            if (r5 == 0) goto L_0x0210
            java.lang.String r3 = "FirebaseMessaging"
            boolean r3 = android.util.Log.isLoggable(r3, r4)
            if (r3 == 0) goto L_0x0209
            java.lang.String r3 = "FirebaseMessaging"
            java.lang.String r4 = "Restricting intent to a specific service: "
            java.lang.String r4 = r4.concat(r5)
            android.util.Log.d(r3, r4)
        L_0x0209:
            java.lang.String r3 = r0.getPackageName()
            r1.setClassName(r3, r5)
        L_0x0210:
            boolean r2 = r2.q(r0)     // Catch:{ SecurityException -> 0x021d, IllegalStateException -> 0x021b }
            if (r2 == 0) goto L_0x021f
            android.content.ComponentName r0 = com.google.firebase.messaging.D.c(r0, r1)     // Catch:{ SecurityException -> 0x021d, IllegalStateException -> 0x021b }
            goto L_0x022a
        L_0x021b:
            r0 = move-exception
            goto L_0x0238
        L_0x021d:
            r0 = move-exception
            goto L_0x024e
        L_0x021f:
            android.content.ComponentName r0 = r0.startService(r1)     // Catch:{ SecurityException -> 0x021d, IllegalStateException -> 0x021b }
            java.lang.String r1 = "FirebaseMessaging"
            java.lang.String r2 = "Missing wake lock permission, service start may be delayed"
            android.util.Log.d(r1, r2)     // Catch:{ SecurityException -> 0x021d, IllegalStateException -> 0x021b }
        L_0x022a:
            if (r0 != 0) goto L_0x0236
            java.lang.String r0 = "FirebaseMessaging"
            java.lang.String r1 = "Error while delivering the message: ServiceIntent not found."
            android.util.Log.e(r0, r1)     // Catch:{ SecurityException -> 0x021d, IllegalStateException -> 0x021b }
            r0 = 404(0x194, float:5.66E-43)
            goto L_0x0257
        L_0x0236:
            r0 = -1
            goto L_0x0257
        L_0x0238:
            java.lang.String r1 = "FirebaseMessaging"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to start service while in background: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            android.util.Log.e(r1, r0)
            r0 = 402(0x192, float:5.63E-43)
            goto L_0x0257
        L_0x024e:
            java.lang.String r1 = "FirebaseMessaging"
            java.lang.String r2 = "Error while delivering the message to the serviceIntent"
            android.util.Log.e(r1, r2, r0)
            r0 = 401(0x191, float:5.62E-43)
        L_0x0257:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L_0x025c:
            monitor-exit(r2)     // Catch:{ all -> 0x01bd }
            throw r0
        L_0x025e:
            java.lang.Object r0 = r12.f5237b
            Z0.E r0 = (Z0.E) r0
            boolean r1 = r0 instanceof Z0.C
            java.lang.Object r2 = r12.f5238c
            Z0.J r2 = (Z0.J) r2
            r3 = 0
            r4 = 1
            g1.r r5 = r2.f7013a
            java.lang.String r6 = r2.f7015c
            g1.w r7 = r2.j
            if (r1 == 0) goto L_0x0381
            Z0.C r0 = (Z0.C) r0
            Y0.y r0 = r0.f7000a
            Y0.M r1 = r7.d(r6)
            androidx.work.impl.WorkDatabase r8 = r2.f7021i
            g1.o r8 = r8.v()
            r8.getClass()
            g1.b r9 = new g1.b
            r10 = 6
            r9.<init>(r6, r10)
            v0.y r8 = r8.f19547a
            P5.d.x(r8, r3, r4, r9)
            if (r1 != 0) goto L_0x0292
            goto L_0x0421
        L_0x0292:
            Y0.M r8 = Y0.M.f6772s
            if (r1 != r8) goto L_0x0375
            boolean r1 = r0 instanceof Y0.x
            java.lang.String r8 = r2.f7024m
            if (r1 == 0) goto L_0x032b
            java.lang.String r1 = Z0.L.f7028a
            Y0.A r9 = Y0.A.e()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Worker result SUCCESS for "
            r10.<init>(r11)
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            r9.f(r1, r8)
            boolean r1 = r5.c()
            if (r1 == 0) goto L_0x02be
            r2.c()
            goto L_0x0421
        L_0x02be:
            Y0.M r1 = Y0.M.f6773t
            r7.j(r1, r6)
            Y0.x r0 = (Y0.x) r0
            java.lang.String r1 = "getOutputData(...)"
            Y0.k r0 = r0.f6865a
            n5.h.d(r1, r0)
            F5.c r1 = new F5.c
            r5 = 10
            r1.<init>(r5, r0, r6)
            v0.y r0 = r7.f19602a
            P5.d.x(r0, r3, r4, r1)
            Y0.C r0 = r2.f7019g
            r0.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            g1.d r2 = r2.f7022k
            java.util.List r5 = r2.a(r6)
            java.util.Iterator r5 = r5.iterator()
        L_0x02eb:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0421
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            Y0.M r8 = r7.d(r6)
            Y0.M r9 = Y0.M.f6775v
            if (r8 != r9) goto L_0x02eb
            g1.b r8 = new g1.b
            r9 = 2
            r8.<init>(r6, r9)
            v0.y r9 = r2.f19525a
            java.lang.Object r8 = P5.d.x(r9, r4, r3, r8)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x02eb
            java.lang.String r8 = Z0.L.f7028a
            Y0.A r9 = Y0.A.e()
            java.lang.String r10 = "Setting status to enqueued for "
            java.lang.String r10 = r10.concat(r6)
            r9.f(r8, r10)
            Y0.M r8 = Y0.M.f6771r
            r7.j(r8, r6)
            r7.i(r6, r0)
            goto L_0x02eb
        L_0x032b:
            boolean r1 = r0 instanceof Y0.w
            if (r1 == 0) goto L_0x034e
            java.lang.String r0 = Z0.L.f7028a
            Y0.A r1 = Y0.A.e()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Worker result RETRY for "
            r3.<init>(r5)
            r3.append(r8)
            java.lang.String r3 = r3.toString()
            r1.f(r0, r3)
            r0 = -256(0xffffffffffffff00, float:NaN)
            r2.b(r0)
        L_0x034b:
            r3 = r4
            goto L_0x0421
        L_0x034e:
            java.lang.String r1 = Z0.L.f7028a
            Y0.A r4 = Y0.A.e()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Worker result FAILURE for "
            r6.<init>(r7)
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            r4.f(r1, r6)
            boolean r1 = r5.c()
            if (r1 == 0) goto L_0x0370
            r2.c()
            goto L_0x0421
        L_0x0370:
            r2.d(r0)
            goto L_0x0421
        L_0x0375:
            boolean r0 = r1.a()
            if (r0 != 0) goto L_0x0421
            r0 = -512(0xfffffffffffffe00, float:NaN)
            r2.b(r0)
            goto L_0x034b
        L_0x0381:
            boolean r1 = r0 instanceof Z0.B
            if (r1 == 0) goto L_0x038e
            Z0.B r0 = (Z0.B) r0
            Y0.y r0 = r0.f6999a
            r2.d(r0)
            goto L_0x0421
        L_0x038e:
            boolean r1 = r0 instanceof Z0.D
            if (r1 == 0) goto L_0x0426
            Z0.D r0 = (Z0.D) r0
            int r0 = r0.f7001a
            java.lang.Boolean r1 = r5.f19592y
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r1 = n5.h.a(r1, r8)
            if (r1 == 0) goto L_0x03c2
            java.lang.String r1 = Z0.L.f7028a
            Y0.A r3 = Y0.A.e()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Worker "
            r6.<init>(r7)
            java.lang.String r5 = r5.f19571c
            r6.append(r5)
            java.lang.String r5 = " was interrupted. Backing off."
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r3.a(r1, r5)
            r2.b(r0)
            goto L_0x034b
        L_0x03c2:
            Y0.M r1 = r7.d(r6)
            java.lang.String r2 = " is "
            java.lang.String r5 = "Status for "
            if (r1 == 0) goto L_0x0401
            boolean r8 = r1.a()
            if (r8 != 0) goto L_0x0401
            java.lang.String r3 = Z0.L.f7028a
            Y0.A r8 = Y0.A.e()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r5)
            r9.append(r6)
            r9.append(r2)
            r9.append(r1)
            java.lang.String r1 = "; not doing any work and rescheduling for later execution"
            r9.append(r1)
            java.lang.String r1 = r9.toString()
            r8.a(r3, r1)
            Y0.M r1 = Y0.M.f6771r
            r7.j(r1, r6)
            r7.k(r0, r6)
            r0 = -1
            r7.g(r6, r0)
            goto L_0x034b
        L_0x0401:
            java.lang.String r0 = Z0.L.f7028a
            Y0.A r4 = Y0.A.e()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r5)
            r7.append(r6)
            r7.append(r2)
            r7.append(r1)
            java.lang.String r1 = " ; not doing any work"
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            r4.a(r0, r1)
        L_0x0421:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        L_0x0426:
            H0.c r0 = new H0.c
            r0.<init>()
            throw r0
        L_0x042c:
            java.lang.Object r0 = r12.f5237b
            Q3.u r0 = (Q3.u) r0
            S3.m r0 = r0.f5268g
            com.google.android.gms.internal.ads.cd r0 = r0.f5605f
            java.lang.Object r1 = r0.f13673u
            S3.b r1 = (S3.C0380b) r1
            java.lang.Object r2 = r12.f5238c
            T3.h r2 = (T3.h) r2
            U3.d r1 = r1.E(r2)
            if (r1 == 0) goto L_0x044e
            U3.h r3 = r1.f5983b
            boolean r3 = r3 instanceof U3.l
            if (r3 == 0) goto L_0x0449
            goto L_0x044e
        L_0x0449:
            T3.k r0 = T3.k.g(r2)
            goto L_0x0456
        L_0x044e:
            java.lang.Object r0 = r0.f13671s
            S3.E r0 = (S3.E) r0
            T3.k r0 = r0.x(r2)
        L_0x0456:
            if (r1 == 0) goto L_0x0469
            U3.f r2 = U3.f.f5984b
            f3.n r3 = new f3.n
            java.util.Date r4 = new java.util.Date
            r4.<init>()
            r3.<init>(r4)
            U3.h r1 = r1.f5983b
            r1.a(r0, r2, r3)
        L_0x0469:
            return r0
        L_0x046a:
            java.lang.Object r0 = r12.f5237b
            Q3.u r0 = (Q3.u) r0
            S3.m r0 = r0.f5268g
            r1 = 1
            java.lang.Object r2 = r12.f5238c
            Q3.D r2 = (Q3.D) r2
            A.j r0 = r0.b(r2, r1)
            Q3.O r1 = new Q3.O
            java.lang.Object r3 = r0.f100t
            F3.d r3 = (F3.d) r3
            r1.<init>(r2, r3)
            java.lang.Object r0 = r0.f99s
            F3.c r0 = (F3.c) r0
            r2 = 0
            B2.k0 r0 = r1.c(r0, r2)
            r3 = 0
            A.j r0 = r1.a(r0, r2, r3)
            java.lang.Object r0 = r0.f99s
            Q3.P r0 = (Q3.P) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.C0375m.call():java.lang.Object");
    }
}
