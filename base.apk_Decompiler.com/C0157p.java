package M1;

/* renamed from: M1.p  reason: case insensitive filesystem */
public abstract class C0157p {

    /* renamed from: a  reason: collision with root package name */
    public static final T f3028a;

    /* JADX WARNING: type inference failed for: r3v5, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.String r0 = "com.google.android.gms.ads.internal.client.IClientApi"
            r1 = 0
            java.lang.Class<M1.n> r2 = M1.C0153n.class
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = "com.google.android.gms.ads.internal.ClientApi"
            java.lang.Class r2 = r2.loadClass(r3)     // Catch:{ Exception -> 0x003e }
            r3 = 0
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ Exception -> 0x003e }
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r4)     // Catch:{ Exception -> 0x003e }
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x003e }
            java.lang.Object r2 = r2.newInstance(r3)     // Catch:{ Exception -> 0x003e }
            boolean r3 = r2 instanceof android.os.IBinder     // Catch:{ Exception -> 0x003e }
            if (r3 != 0) goto L_0x0026
            java.lang.String r0 = "ClientApi class is not an instance of IBinder."
            Q1.j.i(r0)     // Catch:{ Exception -> 0x003e }
            goto L_0x0043
        L_0x0026:
            android.os.IBinder r2 = (android.os.IBinder) r2     // Catch:{ Exception -> 0x003e }
            if (r2 != 0) goto L_0x002b
            goto L_0x0043
        L_0x002b:
            android.os.IInterface r3 = r2.queryLocalInterface(r0)     // Catch:{ Exception -> 0x003e }
            boolean r4 = r3 instanceof M1.T     // Catch:{ Exception -> 0x003e }
            if (r4 == 0) goto L_0x0037
            M1.T r3 = (M1.T) r3     // Catch:{ Exception -> 0x003e }
        L_0x0035:
            r1 = r3
            goto L_0x0043
        L_0x0037:
            M1.S r3 = new M1.S     // Catch:{ Exception -> 0x003e }
            r4 = 0
            r3.<init>(r2, r0, r4)     // Catch:{ Exception -> 0x003e }
            goto L_0x0035
        L_0x003e:
            java.lang.String r0 = "Failed to instantiate ClientApi class."
            Q1.j.i(r0)
        L_0x0043:
            f3028a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M1.C0157p.<clinit>():void");
    }

    public abstract Object a();

    public abstract Object b(T t4);

    public abstract Object c();

    /* JADX WARNING: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(android.content.Context r11, boolean r12) {
        /*
            r10 = this;
            r0 = 1
            if (r12 != 0) goto L_0x0019
            M1.q r1 = M1.C0159q.f3029f
            Q1.e r1 = r1.f3030a
            f2.f r1 = f2.f.f19415b
            r2 = 12451000(0xbdfcb8, float:1.7447567E-38)
            int r1 = r1.c(r11, r2)
            if (r1 != 0) goto L_0x0013
            goto L_0x0019
        L_0x0013:
            java.lang.String r12 = "Google Play Services is not available."
            Q1.j.d(r12)
            r12 = r0
        L_0x0019:
            java.lang.String r1 = "com.google.android.gms.ads.dynamite"
            int r2 = q2.C2599d.a(r11, r1)
            r3 = 0
            int r1 = q2.C2599d.d(r11, r1, r3)
            if (r2 <= r1) goto L_0x0028
            r1 = r3
            goto L_0x0029
        L_0x0028:
            r1 = r0
        L_0x0029:
            r1 = r1 ^ r0
            com.google.android.gms.internal.ads.H7.a(r11)
            com.google.android.gms.internal.ads.J3 r2 = com.google.android.gms.internal.ads.C1106f8.f14112a
            java.lang.Object r2 = r2.p()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x003d
            r12 = r3
            goto L_0x0052
        L_0x003d:
            com.google.android.gms.internal.ads.J3 r2 = com.google.android.gms.internal.ads.C1106f8.f14113b
            java.lang.Object r2 = r2.p()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x004e
            r12 = r0
            r3 = r12
            goto L_0x0052
        L_0x004e:
            r12 = r12 | r1
            r9 = r3
            r3 = r12
            r12 = r9
        L_0x0052:
            java.lang.String r1 = "Cannot invoke remote loader."
            java.lang.String r2 = "ClientApi class cannot be loaded."
            java.lang.String r4 = "Cannot invoke local loader using ClientApi class."
            M1.T r5 = f3028a
            r6 = 0
            if (r3 == 0) goto L_0x007d
            if (r5 == 0) goto L_0x006a
            java.lang.Object r11 = r10.b(r5)     // Catch:{ RemoteException -> 0x0064 }
            goto L_0x006e
        L_0x0064:
            r11 = move-exception
            Q1.j.j(r4, r11)
        L_0x0068:
            r11 = r6
            goto L_0x006e
        L_0x006a:
            Q1.j.i(r2)
            goto L_0x0068
        L_0x006e:
            if (r11 != 0) goto L_0x00d4
            if (r12 != 0) goto L_0x00d4
            java.lang.Object r6 = r10.c()     // Catch:{ RemoteException -> 0x0077 }
            goto L_0x007b
        L_0x0077:
            r11 = move-exception
            Q1.j.j(r1, r11)
        L_0x007b:
            r11 = r6
            goto L_0x00d4
        L_0x007d:
            java.lang.Object r12 = r10.c()     // Catch:{ RemoteException -> 0x0082 }
            goto L_0x0087
        L_0x0082:
            r12 = move-exception
            Q1.j.j(r1, r12)
            r12 = r6
        L_0x0087:
            if (r12 != 0) goto L_0x00c1
            com.google.android.gms.internal.ads.J3 r1 = com.google.android.gms.internal.ads.C1675s8.f16427a
            java.lang.Object r1 = r1.p()
            java.lang.Long r1 = (java.lang.Long) r1
            int r1 = r1.intValue()
            M1.q r3 = M1.C0159q.f3029f
            java.util.Random r7 = r3.f3034e
            int r1 = r7.nextInt(r1)
            if (r1 != 0) goto L_0x00c1
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r7 = "action"
            java.lang.String r8 = "dynamite_load"
            r1.putString(r7, r8)
            java.lang.String r7 = "is_missing"
            r1.putInt(r7, r0)
            Q1.a r0 = r3.f3033d
            java.lang.String r0 = r0.f5011r
            Q1.e r3 = r3.f3030a
            r3.getClass()
            B2.D r7 = new B2.D
            r7.<init>((Q1.e) r3)
            Q1.e.n(r11, r0, r1, r7)
        L_0x00c1:
            if (r12 != 0) goto L_0x00d3
            if (r5 == 0) goto L_0x00cf
            java.lang.Object r6 = r10.b(r5)     // Catch:{ RemoteException -> 0x00ca }
            goto L_0x007b
        L_0x00ca:
            r11 = move-exception
            Q1.j.j(r4, r11)
            goto L_0x007b
        L_0x00cf:
            Q1.j.i(r2)
            goto L_0x007b
        L_0x00d3:
            r11 = r12
        L_0x00d4:
            if (r11 != 0) goto L_0x00da
            java.lang.Object r11 = r10.a()
        L_0x00da:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: M1.C0157p.d(android.content.Context, boolean):java.lang.Object");
    }
}
