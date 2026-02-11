package com.google.android.gms.internal.ads;

import M1.r;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.google.android.gms.internal.ads.q5  reason: case insensitive filesystem */
public final class C1585q5 extends C1980z5 {

    /* renamed from: k  reason: collision with root package name */
    public static final C1528ot f16046k = new C1528ot(5);

    /* renamed from: h  reason: collision with root package name */
    public final C1102f4 f16047h;

    /* renamed from: i  reason: collision with root package name */
    public final Context f16048i;
    public final Kq j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1585q5(C1191h5 h5Var, C1190h4 h4Var, int i6, Context context, C1102f4 f4Var, Kq kq) {
        super(h5Var, "Ve21h85y8zyXmD7mYX40CbhQPgnShWjzbHE4yCJKJ6FL+RV7KGtw6p1aNaOQtQCP", "DdaQauG5oPDgpLWEm8FjS9mWezFUY9FDIRvqk+aVXxI=", h4Var, i6, 27);
        this.f16048i = context;
        this.f16047h = f4Var;
        this.j = kq;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003e A[Catch:{ all -> 0x003f }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0095 A[Catch:{ all -> 0x003f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r8 = this;
            r0 = 0
            com.google.android.gms.internal.ads.ot r1 = f16046k
            android.content.Context r2 = r8.f16048i
            java.lang.String r2 = r2.getPackageName()
            java.util.concurrent.atomic.AtomicReference r1 = r1.e(r2)
            monitor-enter(r1)
            java.lang.Object r2 = r1.get()     // Catch:{ all -> 0x003f }
            com.google.android.gms.internal.ads.D4 r2 = (com.google.android.gms.internal.ads.D4) r2     // Catch:{ all -> 0x003f }
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0042
            java.lang.String r5 = r2.f9289F     // Catch:{ all -> 0x003f }
            char[] r6 = com.google.android.gms.internal.ads.C1277j5.f14660a     // Catch:{ all -> 0x003f }
            if (r5 == 0) goto L_0x0027
            boolean r5 = r5.isEmpty()     // Catch:{ all -> 0x003f }
            if (r5 == 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r5 = r3
            goto L_0x0028
        L_0x0027:
            r5 = r4
        L_0x0028:
            if (r5 != 0) goto L_0x0042
            java.lang.String r5 = r2.f9289F     // Catch:{ all -> 0x003f }
            java.lang.String r6 = "E"
            boolean r5 = r5.equals(r6)     // Catch:{ all -> 0x003f }
            if (r5 != 0) goto L_0x0042
            java.lang.String r2 = r2.f9289F     // Catch:{ all -> 0x003f }
            java.lang.String r5 = "0000000000000000000000000000000000000000000000000000000000000000"
            boolean r2 = r2.equals(r5)     // Catch:{ all -> 0x003f }
            if (r2 == 0) goto L_0x00ef
            goto L_0x0042
        L_0x003f:
            r0 = move-exception
            goto L_0x0148
        L_0x0042:
            char[] r2 = com.google.android.gms.internal.ads.C1277j5.f14660a     // Catch:{ all -> 0x003f }
            com.google.android.gms.internal.ads.Kq r2 = r8.j     // Catch:{ all -> 0x003f }
            if (r2 == 0) goto L_0x004e
            com.google.android.gms.internal.ads.D4 r0 = r8.c()     // Catch:{ all -> 0x003f }
            goto L_0x00ec
        L_0x004e:
            com.google.android.gms.internal.ads.f4 r2 = r8.f16047h     // Catch:{ all -> 0x003f }
            boolean r2 = r2.y()     // Catch:{ all -> 0x003f }
            r2 = r2 ^ r4
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch:{ all -> 0x003f }
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10136w2     // Catch:{ all -> 0x003f }
            M1.r r6 = M1.r.f3035d     // Catch:{ all -> 0x003f }
            com.google.android.gms.internal.ads.F7 r7 = r6.f3038c     // Catch:{ all -> 0x003f }
            java.lang.Object r5 = r7.a(r5)     // Catch:{ all -> 0x003f }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x003f }
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.f10129v2     // Catch:{ all -> 0x003f }
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c     // Catch:{ all -> 0x003f }
            java.lang.Object r6 = r6.a(r7)     // Catch:{ all -> 0x003f }
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x003f }
            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x003f }
            if (r6 == 0) goto L_0x007a
            java.lang.String r6 = r8.b()     // Catch:{ all -> 0x003f }
            goto L_0x007b
        L_0x007a:
            r6 = r0
        L_0x007b:
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x003f }
            if (r5 == 0) goto L_0x00c3
            com.google.android.gms.internal.ads.h5 r5 = r8.f17966a     // Catch:{ all -> 0x003f }
            boolean r5 = r5.f14378l     // Catch:{ all -> 0x003f }
            if (r5 == 0) goto L_0x00c3
            if (r6 == 0) goto L_0x0092
            boolean r5 = r6.isEmpty()     // Catch:{ all -> 0x003f }
            if (r5 == 0) goto L_0x0090
            goto L_0x0092
        L_0x0090:
            r5 = r3
            goto L_0x0093
        L_0x0092:
            r5 = r4
        L_0x0093:
            if (r5 == 0) goto L_0x00c3
            com.google.android.gms.internal.ads.h5 r5 = r8.f17966a     // Catch:{ all -> 0x003f }
            com.google.android.gms.internal.ads.X4 r6 = r5.j     // Catch:{ InterruptedException | ExecutionException -> 0x00c2 }
            if (r6 == 0) goto L_0x00a0
            java.lang.Object r7 = r6.f12678s     // Catch:{ InterruptedException | ExecutionException -> 0x00c2 }
            com.google.android.gms.internal.ads.Gw r7 = (com.google.android.gms.internal.ads.Gw) r7     // Catch:{ InterruptedException | ExecutionException -> 0x00c2 }
            goto L_0x00a2
        L_0x00a0:
            java.util.concurrent.Future r7 = r5.f14376i     // Catch:{ InterruptedException | ExecutionException -> 0x00c2 }
        L_0x00a2:
            if (r7 == 0) goto L_0x00b0
            if (r6 == 0) goto L_0x00ab
            java.lang.Object r6 = r6.f12678s     // Catch:{ InterruptedException | ExecutionException -> 0x00c2 }
            com.google.android.gms.internal.ads.Gw r6 = (com.google.android.gms.internal.ads.Gw) r6     // Catch:{ InterruptedException | ExecutionException -> 0x00c2 }
            goto L_0x00ad
        L_0x00ab:
            java.util.concurrent.Future r6 = r5.f14376i     // Catch:{ InterruptedException | ExecutionException -> 0x00c2 }
        L_0x00ad:
            r6.get()     // Catch:{ InterruptedException | ExecutionException -> 0x00c2 }
        L_0x00b0:
            com.google.android.gms.internal.ads.r4 r5 = r5.b()     // Catch:{ InterruptedException | ExecutionException -> 0x00c2 }
            if (r5 == 0) goto L_0x00c2
            boolean r6 = r5.c0()     // Catch:{ InterruptedException | ExecutionException -> 0x00c2 }
            if (r6 == 0) goto L_0x00c2
            java.lang.String r5 = r5.n0()     // Catch:{ InterruptedException | ExecutionException -> 0x00c2 }
            r6 = r5
            goto L_0x00c3
        L_0x00c2:
            r6 = r0
        L_0x00c3:
            java.lang.reflect.Method r5 = r8.f17970e     // Catch:{ all -> 0x003f }
            android.content.Context r7 = r8.f16048i     // Catch:{ all -> 0x003f }
            java.lang.Object[] r2 = new java.lang.Object[]{r7, r2, r6}     // Catch:{ all -> 0x003f }
            java.lang.Object r0 = r5.invoke(r0, r2)     // Catch:{ all -> 0x003f }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x003f }
            com.google.android.gms.internal.ads.D4 r2 = new com.google.android.gms.internal.ads.D4     // Catch:{ all -> 0x003f }
            r2.<init>(r0)     // Catch:{ all -> 0x003f }
            java.lang.String r0 = r2.f9289F     // Catch:{ all -> 0x003f }
            if (r0 == 0) goto L_0x00e0
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x003f }
            if (r0 == 0) goto L_0x00e1
        L_0x00e0:
            r3 = r4
        L_0x00e1:
            if (r3 != 0) goto L_0x00eb
            java.lang.String r0 = r2.f9289F     // Catch:{ all -> 0x003f }
            java.lang.String r3 = "E"
            boolean r0 = r0.equals(r3)     // Catch:{ all -> 0x003f }
        L_0x00eb:
            r0 = r2
        L_0x00ec:
            r1.set(r0)     // Catch:{ all -> 0x003f }
        L_0x00ef:
            java.lang.Object r0 = r1.get()     // Catch:{ all -> 0x003f }
            com.google.android.gms.internal.ads.D4 r0 = (com.google.android.gms.internal.ads.D4) r0     // Catch:{ all -> 0x003f }
            monitor-exit(r1)     // Catch:{ all -> 0x003f }
            com.google.android.gms.internal.ads.h4 r2 = r8.f17969d
            monitor-enter(r2)
            if (r0 == 0) goto L_0x0144
            com.google.android.gms.internal.ads.h4 r1 = r8.f17969d     // Catch:{ all -> 0x0142 }
            java.lang.String r3 = r0.f9289F     // Catch:{ all -> 0x0142 }
            r1.d()     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.yB r1 = r1.f17338s     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.r4 r1 = (com.google.android.gms.internal.ads.C1627r4) r1     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.C1627r4.y(r1, r3)     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.h4 r1 = r8.f17969d     // Catch:{ all -> 0x0142 }
            long r3 = r0.f9290G     // Catch:{ all -> 0x0142 }
            r1.d()     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.yB r1 = r1.f17338s     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.r4 r1 = (com.google.android.gms.internal.ads.C1627r4) r1     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.C1627r4.Z(r1, r3)     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.h4 r1 = r8.f17969d     // Catch:{ all -> 0x0142 }
            java.lang.String r3 = r0.f9291H     // Catch:{ all -> 0x0142 }
            r1.d()     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.yB r1 = r1.f17338s     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.r4 r1 = (com.google.android.gms.internal.ads.C1627r4) r1     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.C1627r4.b0(r1, r3)     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.h4 r1 = r8.f17969d     // Catch:{ all -> 0x0142 }
            java.lang.String r3 = r0.I     // Catch:{ all -> 0x0142 }
            r1.d()     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.yB r1 = r1.f17338s     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.r4 r1 = (com.google.android.gms.internal.ads.C1627r4) r1     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.C1627r4.w0(r1, r3)     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.h4 r1 = r8.f17969d     // Catch:{ all -> 0x0142 }
            java.lang.String r0 = r0.f9292J     // Catch:{ all -> 0x0142 }
            r1.d()     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.yB r1 = r1.f17338s     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.r4 r1 = (com.google.android.gms.internal.ads.C1627r4) r1     // Catch:{ all -> 0x0142 }
            com.google.android.gms.internal.ads.C1627r4.x(r1, r0)     // Catch:{ all -> 0x0142 }
            goto L_0x0144
        L_0x0142:
            r0 = move-exception
            goto L_0x0146
        L_0x0144:
            monitor-exit(r2)     // Catch:{ all -> 0x0142 }
            return
        L_0x0146:
            monitor-exit(r2)     // Catch:{ all -> 0x0142 }
            throw r0
        L_0x0148:
            monitor-exit(r1)     // Catch:{ all -> 0x003f }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1585q5.a():void");
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [com.google.android.gms.internal.ads.Bw, com.google.android.gms.internal.ads.Sv, java.lang.Object] */
    public final String b() {
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            D7 d7 = H7.f10143x2;
            r rVar = r.f3035d;
            byte[] b6 = C1277j5.b((String) rVar.f3038c.a(d7));
            ArrayList arrayList = new ArrayList();
            arrayList.add(instance.generateCertificate(new ByteArrayInputStream(b6)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(instance.generateCertificate(new ByteArrayInputStream(C1277j5.b((String) rVar.f3038c.a(H7.y2)))));
            }
            Context context = this.f16048i;
            String packageName = context.getPackageName();
            this.f17966a.getClass();
            if (Build.VERSION.SDK_INT <= 30 && !Build.VERSION.CODENAME.equals("S")) {
                return null;
            }
            ? obj = new Object();
            context.getPackageManager().requestChecksums(packageName, false, 8, arrayList, new F4(obj));
            return (String) obj.get();
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }

    public final D4 c() {
        int i6;
        String str;
        Gw gw;
        D7 d7 = H7.I2;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            i6 = ((Integer) rVar.f3038c.a(H7.f9910N2)).intValue();
        } else {
            i6 = this.f16047h.w();
        }
        D4 d42 = new D4((String) this.f17970e.invoke((Object) null, new Object[]{this.f16048i, Boolean.FALSE, ""}));
        Kq kq = this.j;
        if (!(kq == null || (gw = (Gw) kq.f10598s) == null)) {
            try {
                str = (String) gw.get((long) i6, TimeUnit.MILLISECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            }
            d42.f9289F = str;
            return d42;
        }
        str = "E";
        d42.f9289F = str;
        return d42;
    }
}
