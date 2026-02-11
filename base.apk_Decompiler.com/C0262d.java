package O4;

import android.support.v4.media.session.b;
import com.google.android.gms.internal.ads.UD;
import java.util.ArrayList;
import java.util.List;

/* renamed from: O4.d  reason: case insensitive filesystem */
public final class C0262d implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f4079r;

    /* renamed from: s  reason: collision with root package name */
    public final int f4080s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f4081t;

    public /* synthetic */ C0262d(UD ud, int i6, boolean z3) {
        this.f4079r = 7;
        this.f4081t = ud;
        this.f4080s = i6;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:15|(3:17|18|19)|20|21|24|(1:(1:84)(2:37|(1:85)(2:39|(2:41|81)(1:83))))(1:82)) */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00a0, code lost:
        r0 = null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x007e */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r8 = this;
            int r0 = r8.f4079r
            switch(r0) {
                case 0: goto L_0x0135;
                case 1: goto L_0x0129;
                case 2: goto L_0x00fe;
                case 3: goto L_0x0070;
                case 4: goto L_0x004e;
                case 5: goto L_0x0040;
                case 6: goto L_0x0032;
                case 7: goto L_0x000f;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r8.f4081t
            h2.k r0 = (h2.C2331k) r0
            int r1 = r8.f4080s
            r0.f(r1)
            return
        L_0x000f:
            java.lang.Object r0 = r8.f4081t
            com.google.android.gms.internal.ads.UD r0 = (com.google.android.gms.internal.ads.UD) r0
            J0.G[] r1 = r0.f12151r
            int r2 = r8.f4080s
            r1 = r1[r2]
            java.lang.Object r1 = r1.f2407e
            com.google.android.gms.internal.ads.xF r1 = (com.google.android.gms.internal.ads.C1902xF) r1
            int r1 = r1.f17550s
            com.google.android.gms.internal.ads.AE r0 = r0.f12125L
            com.google.android.gms.internal.ads.vE r1 = r0.l()
            com.google.android.gms.internal.ads.KD r2 = new com.google.android.gms.internal.ads.KD
            r3 = 24
            r2.<init>(r3)
            r3 = 1033(0x409, float:1.448E-42)
            r0.i(r1, r3, r2)
            return
        L_0x0032:
            java.lang.Object r0 = r8.f4081t
            com.google.android.gms.internal.ads.ce r0 = (com.google.android.gms.internal.ads.C0987ce) r0
            com.google.android.gms.internal.ads.Qd r0 = r0.f13688x
            if (r0 == 0) goto L_0x003f
            int r1 = r8.f4080s
            r0.onWindowVisibilityChanged(r1)
        L_0x003f:
            return
        L_0x0040:
            java.lang.Object r0 = r8.f4081t
            com.google.android.gms.internal.ads.Md r0 = (com.google.android.gms.internal.ads.C0780Md) r0
            com.google.android.gms.internal.ads.Qd r0 = r0.f10822H
            if (r0 == 0) goto L_0x004d
            int r1 = r8.f4080s
            r0.onWindowVisibilityChanged(r1)
        L_0x004d:
            return
        L_0x004e:
            java.lang.Object r0 = r8.f4081t
            com.google.android.gms.internal.ads.R7 r0 = (com.google.android.gms.internal.ads.R7) r0
            com.google.android.gms.internal.ads.Yk r0 = r0.f11614u
            if (r0 == 0) goto L_0x006f
            com.google.android.gms.internal.ads.Vb r0 = r0.a()
            java.lang.String r1 = "action"
            java.lang.String r2 = "cct_nav"
            r0.l(r1, r2)
            int r1 = r8.f4080s
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "cct_navs"
            r0.l(r2, r1)
            r0.s()
        L_0x006f:
            return
        L_0x0070:
            int r0 = r8.f4080s
            java.lang.Object r1 = r8.f4081t
            com.google.android.gms.internal.ads.h5 r1 = (com.google.android.gms.internal.ads.C1191h5) r1
            if (r0 <= 0) goto L_0x007e
            int r0 = r0 * 1000
            long r2 = (long) r0
            java.lang.Thread.sleep(r2)     // Catch:{ InterruptedException -> 0x007e }
        L_0x007e:
            android.content.Context r0 = r1.f14368a     // Catch:{ all -> 0x00a0 }
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch:{ all -> 0x00a0 }
            android.content.Context r2 = r1.f14368a     // Catch:{ all -> 0x00a0 }
            java.lang.String r2 = r2.getPackageName()     // Catch:{ all -> 0x00a0 }
            r3 = 0
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r2, r3)     // Catch:{ all -> 0x00a0 }
            android.content.Context r1 = r1.f14368a     // Catch:{ all -> 0x00a0 }
            java.lang.String r2 = r1.getPackageName()     // Catch:{ all -> 0x00a0 }
            int r0 = r0.versionCode     // Catch:{ all -> 0x00a0 }
            java.lang.String r0 = java.lang.Integer.toString(r0)     // Catch:{ all -> 0x00a0 }
            com.google.android.gms.internal.ads.r4 r0 = com.google.android.gms.internal.ads.C7.g(r1, r2, r0)     // Catch:{ all -> 0x00a0 }
            goto L_0x00a1
        L_0x00a0:
            r0 = 0
        L_0x00a1:
            java.lang.Object r1 = r8.f4081t
            com.google.android.gms.internal.ads.h5 r1 = (com.google.android.gms.internal.ads.C1191h5) r1
            r1.f14375h = r0
            int r1 = r8.f4080s
            r2 = 4
            if (r1 >= r2) goto L_0x00fd
            if (r0 != 0) goto L_0x00af
            goto L_0x00e0
        L_0x00af:
            boolean r1 = r0.c0()
            if (r1 == 0) goto L_0x00e0
            java.lang.String r1 = r0.n0()
            java.lang.String r2 = "0000000000000000000000000000000000000000000000000000000000000000"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x00e0
            boolean r1 = r0.d0()
            if (r1 == 0) goto L_0x00e0
            com.google.android.gms.internal.ads.x4 r1 = r0.m0()
            boolean r1 = r1.A()
            if (r1 == 0) goto L_0x00e0
            com.google.android.gms.internal.ads.x4 r0 = r0.m0()
            long r0 = r0.w()
            r2 = -2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x00e0
            goto L_0x00fd
        L_0x00e0:
            java.lang.Object r0 = r8.f4081t
            com.google.android.gms.internal.ads.h5 r0 = (com.google.android.gms.internal.ads.C1191h5) r0
            int r1 = r8.f4080s
            int r1 = r1 + 1
            boolean r2 = r0.f14378l
            if (r2 != 0) goto L_0x00ed
            goto L_0x00fd
        L_0x00ed:
            java.util.concurrent.ExecutorService r2 = r0.f14369b
            O4.d r3 = new O4.d
            r4 = 3
            r3.<init>((java.lang.Object) r0, (int) r1, (int) r4)
            java.util.concurrent.Future r2 = r2.submit(r3)
            if (r1 != 0) goto L_0x00fd
            r0.f14376i = r2
        L_0x00fd:
            return
        L_0x00fe:
            java.lang.Object r0 = r8.f4081t
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            int r2 = r8.f4080s
            r3 = 1
            r4 = 0
            if (r2 == r3) goto L_0x011a
        L_0x010c:
            if (r4 >= r1) goto L_0x0128
            java.lang.Object r2 = r0.get(r4)
            X.h r2 = (X.h) r2
            r2.a()
            int r4 = r4 + 1
            goto L_0x010c
        L_0x011a:
            if (r4 >= r1) goto L_0x0128
            java.lang.Object r2 = r0.get(r4)
            X.h r2 = (X.h) r2
            r2.b()
            int r4 = r4 + 1
            goto L_0x011a
        L_0x0128:
            return
        L_0x0129:
            java.lang.Object r0 = r8.f4081t
            O4.M0 r0 = (O4.M0) r0
            M4.e r0 = r0.f3784f
            int r1 = r8.f4080s
            r0.c(r1)
            return
        L_0x0135:
            java.lang.Object r0 = r8.f4081t
            P4.j r0 = (P4.j) r0
            W4.b.c()     // Catch:{ all -> 0x0172 }
            W4.a r1 = W4.b.f6540a     // Catch:{ all -> 0x0166 }
            r1.getClass()     // Catch:{ all -> 0x0166 }
            O4.a1 r2 = r0.f4008a     // Catch:{ all -> 0x0166 }
            int r3 = r8.f4080s     // Catch:{ all -> 0x0166 }
            r2.getClass()     // Catch:{ all -> 0x0166 }
            if (r3 <= 0) goto L_0x014c
            r4 = 1
            goto L_0x014d
        L_0x014c:
            r4 = 0
        L_0x014d:
            java.lang.String r5 = "numMessages must be > 0"
            w4.C2801C.f(r5, r4)     // Catch:{ all -> 0x0166 }
            boolean r4 = r2.b()     // Catch:{ all -> 0x0166 }
            if (r4 == 0) goto L_0x0159
            goto L_0x0162
        L_0x0159:
            long r4 = r2.f4026D     // Catch:{ all -> 0x0166 }
            long r6 = (long) r3     // Catch:{ all -> 0x0166 }
            long r4 = r4 + r6
            r2.f4026D = r4     // Catch:{ all -> 0x0166 }
            r2.a()     // Catch:{ all -> 0x0166 }
        L_0x0162:
            r1.getClass()     // Catch:{ all -> 0x0172 }
            goto L_0x0176
        L_0x0166:
            r1 = move-exception
            W4.a r2 = W4.b.f6540a     // Catch:{ all -> 0x016d }
            r2.getClass()     // Catch:{ all -> 0x016d }
            goto L_0x0171
        L_0x016d:
            r2 = move-exception
            r1.addSuppressed(r2)     // Catch:{ all -> 0x0172 }
        L_0x0171:
            throw r1     // Catch:{ all -> 0x0172 }
        L_0x0172:
            r1 = move-exception
            r0.m(r1)
        L_0x0176:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: O4.C0262d.run():void");
    }

    public /* synthetic */ C0262d(Object obj, int i6, int i7) {
        this.f4079r = i7;
        this.f4081t = obj;
        this.f4080s = i6;
    }

    public C0262d(List list, int i6, Throwable th) {
        this.f4079r = 2;
        b.c("initCallbacks cannot be null", list);
        this.f4081t = new ArrayList(list);
        this.f4080s = i6;
    }
}
