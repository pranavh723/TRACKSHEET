package B2;

import android.util.Pair;
import com.google.android.gms.internal.ads.C1200hE;
import com.google.android.gms.internal.ads.OF;
import com.google.android.gms.internal.ads.TF;
import com.google.android.gms.internal.measurement.L;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: B2.t1  reason: case insensitive filesystem */
public final class C0071t1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1333r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f1334s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f1335t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f1336u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ boolean f1337v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ Object f1338w;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ Object f1339x;

    public /* synthetic */ C0071t1(C1200hE hEVar, Pair pair, OF of, TF tf, IOException iOException, boolean z3) {
        this.f1334s = hEVar;
        this.f1335t = pair;
        this.f1336u = of;
        this.f1339x = tf;
        this.f1338w = iOException;
        this.f1337v = z3;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r10 = this;
            int r0 = r10.f1333r
            switch(r0) {
                case 0: goto L_0x00d7;
                case 1: goto L_0x0036;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r10.f1334s
            com.google.android.gms.internal.ads.hE r0 = (com.google.android.gms.internal.ads.C1200hE) r0
            W3.t r0 = r0.f14403b
            java.lang.Object r0 = r0.f6514z
            r1 = r0
            com.google.android.gms.internal.ads.AE r1 = (com.google.android.gms.internal.ads.AE) r1
            java.lang.Object r0 = r10.f1335t
            android.util.Pair r0 = (android.util.Pair) r0
            java.lang.Object r2 = r0.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.second
            r3 = r0
            com.google.android.gms.internal.ads.WF r3 = (com.google.android.gms.internal.ads.WF) r3
            java.lang.Object r0 = r10.f1338w
            r6 = r0
            java.io.IOException r6 = (java.io.IOException) r6
            boolean r7 = r10.f1337v
            java.lang.Object r0 = r10.f1336u
            r4 = r0
            com.google.android.gms.internal.ads.OF r4 = (com.google.android.gms.internal.ads.OF) r4
            java.lang.Object r0 = r10.f1339x
            r5 = r0
            com.google.android.gms.internal.ads.TF r5 = (com.google.android.gms.internal.ads.TF) r5
            r1.d(r2, r3, r4, r5, r6, r7)
            return
        L_0x0036:
            java.lang.Object r0 = r10.f1339x
            r1 = r0
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1
            monitor-enter(r1)
            r2 = 0
            java.lang.Object r0 = r10.f1338w     // Catch:{ RemoteException -> 0x006b }
            B2.C1 r0 = (B2.C1) r0     // Catch:{ RemoteException -> 0x006b }
            B2.K r3 = r0.f589v     // Catch:{ RemoteException -> 0x006b }
            if (r3 != 0) goto L_0x006d
            java.lang.Object r0 = r0.f768s     // Catch:{ RemoteException -> 0x006b }
            B2.z0 r0 = (B2.C0088z0) r0     // Catch:{ RemoteException -> 0x006b }
            B2.Z r0 = r0.f1414w     // Catch:{ RemoteException -> 0x006b }
            B2.C0088z0.l(r0)     // Catch:{ RemoteException -> 0x006b }
            B2.X r0 = r0.f910x     // Catch:{ RemoteException -> 0x006b }
            java.lang.String r3 = "(legacy) Failed to get user properties; not connected to service"
            java.lang.Object r4 = r10.f1334s     // Catch:{ RemoteException -> 0x006b }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ RemoteException -> 0x006b }
            java.lang.Object r5 = r10.f1335t     // Catch:{ RemoteException -> 0x006b }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ RemoteException -> 0x006b }
            r0.i(r3, r2, r4, r5)     // Catch:{ RemoteException -> 0x006b }
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch:{ RemoteException -> 0x006b }
            r1.set(r0)     // Catch:{ RemoteException -> 0x006b }
            r1.notify()     // Catch:{ all -> 0x0067 }
            monitor-exit(r1)     // Catch:{ all -> 0x0067 }
            goto L_0x00cc
        L_0x0067:
            r0 = move-exception
            goto L_0x00d5
        L_0x0069:
            r0 = move-exception
            goto L_0x00cd
        L_0x006b:
            r0 = move-exception
            goto L_0x00a5
        L_0x006d:
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch:{ RemoteException -> 0x006b }
            if (r4 == 0) goto L_0x0089
            java.lang.Object r4 = r10.f1336u     // Catch:{ RemoteException -> 0x006b }
            B2.h2 r4 = (B2.h2) r4     // Catch:{ RemoteException -> 0x006b }
            java.lang.Object r5 = r10.f1334s     // Catch:{ RemoteException -> 0x006b }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ RemoteException -> 0x006b }
            java.lang.Object r6 = r10.f1335t     // Catch:{ RemoteException -> 0x006b }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ RemoteException -> 0x006b }
            boolean r7 = r10.f1337v     // Catch:{ RemoteException -> 0x006b }
            java.util.List r3 = r3.O0(r5, r6, r7, r4)     // Catch:{ RemoteException -> 0x006b }
            r1.set(r3)     // Catch:{ RemoteException -> 0x006b }
            goto L_0x009a
        L_0x0089:
            java.lang.Object r4 = r10.f1334s     // Catch:{ RemoteException -> 0x006b }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ RemoteException -> 0x006b }
            java.lang.Object r5 = r10.f1335t     // Catch:{ RemoteException -> 0x006b }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ RemoteException -> 0x006b }
            boolean r6 = r10.f1337v     // Catch:{ RemoteException -> 0x006b }
            java.util.List r3 = r3.z0(r2, r4, r5, r6)     // Catch:{ RemoteException -> 0x006b }
            r1.set(r3)     // Catch:{ RemoteException -> 0x006b }
        L_0x009a:
            r0.E()     // Catch:{ RemoteException -> 0x006b }
            java.lang.Object r0 = r10.f1339x     // Catch:{ all -> 0x0067 }
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0     // Catch:{ all -> 0x0067 }
        L_0x00a1:
            r0.notify()     // Catch:{ all -> 0x0067 }
            goto L_0x00cb
        L_0x00a5:
            java.lang.Object r3 = r10.f1338w     // Catch:{ all -> 0x0069 }
            B2.C1 r3 = (B2.C1) r3     // Catch:{ all -> 0x0069 }
            java.lang.Object r3 = r3.f768s     // Catch:{ all -> 0x0069 }
            B2.z0 r3 = (B2.C0088z0) r3     // Catch:{ all -> 0x0069 }
            B2.Z r3 = r3.f1414w     // Catch:{ all -> 0x0069 }
            B2.C0088z0.l(r3)     // Catch:{ all -> 0x0069 }
            B2.X r3 = r3.f910x     // Catch:{ all -> 0x0069 }
            java.lang.String r4 = "(legacy) Failed to get user properties; remote exception"
            java.lang.Object r5 = r10.f1334s     // Catch:{ all -> 0x0069 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0069 }
            r3.i(r4, r2, r5, r0)     // Catch:{ all -> 0x0069 }
            java.lang.Object r0 = r10.f1339x     // Catch:{ all -> 0x0069 }
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0     // Catch:{ all -> 0x0069 }
            java.util.List r2 = java.util.Collections.EMPTY_LIST     // Catch:{ all -> 0x0069 }
            r0.set(r2)     // Catch:{ all -> 0x0069 }
            java.lang.Object r0 = r10.f1339x     // Catch:{ all -> 0x0067 }
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0     // Catch:{ all -> 0x0067 }
            goto L_0x00a1
        L_0x00cb:
            monitor-exit(r1)     // Catch:{ all -> 0x0067 }
        L_0x00cc:
            return
        L_0x00cd:
            java.lang.Object r2 = r10.f1339x     // Catch:{ all -> 0x0067 }
            java.util.concurrent.atomic.AtomicReference r2 = (java.util.concurrent.atomic.AtomicReference) r2     // Catch:{ all -> 0x0067 }
            r2.notify()     // Catch:{ all -> 0x0067 }
            throw r0     // Catch:{ all -> 0x0067 }
        L_0x00d5:
            monitor-exit(r1)     // Catch:{ all -> 0x0067 }
            throw r0
        L_0x00d7:
            java.lang.Object r0 = r10.f1334s
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r10.f1339x
            r2 = r0
            com.google.android.gms.internal.measurement.L r2 = (com.google.android.gms.internal.measurement.L) r2
            java.lang.Object r0 = r10.f1338w
            r3 = r0
            B2.C1 r3 = (B2.C1) r3
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            B2.K r0 = r3.f589v     // Catch:{ RemoteException -> 0x0110 }
            java.lang.Object r5 = r10.f1335t
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r3.f768s
            B2.z0 r6 = (B2.C0088z0) r6
            if (r0 != 0) goto L_0x0112
            B2.Z r0 = r6.f1414w     // Catch:{ RemoteException -> 0x0110 }
            B2.C0088z0.l(r0)     // Catch:{ RemoteException -> 0x0110 }
            B2.X r0 = r0.f910x     // Catch:{ RemoteException -> 0x0110 }
            java.lang.String r7 = "Failed to get user properties; not connected to service"
            r0.h(r1, r5, r7)     // Catch:{ RemoteException -> 0x0110 }
            B2.f2 r0 = r6.f1417z
        L_0x0105:
            B2.C0088z0.j(r0)
            r0.d0(r2, r4)
            goto L_0x017e
        L_0x010d:
            r0 = move-exception
            goto L_0x017f
        L_0x0110:
            r0 = move-exception
            goto L_0x0167
        L_0x0112:
            java.lang.Object r7 = r10.f1336u     // Catch:{ RemoteException -> 0x0110 }
            B2.h2 r7 = (B2.h2) r7     // Catch:{ RemoteException -> 0x0110 }
            boolean r8 = r10.f1337v     // Catch:{ RemoteException -> 0x0110 }
            java.util.List r0 = r0.O0(r1, r5, r8, r7)     // Catch:{ RemoteException -> 0x0110 }
            android.os.Bundle r5 = new android.os.Bundle     // Catch:{ RemoteException -> 0x0110 }
            r5.<init>()     // Catch:{ RemoteException -> 0x0110 }
            if (r0 != 0) goto L_0x0124
            goto L_0x0156
        L_0x0124:
            java.util.Iterator r0 = r0.iterator()     // Catch:{ RemoteException -> 0x0110 }
        L_0x0128:
            boolean r7 = r0.hasNext()     // Catch:{ RemoteException -> 0x0110 }
            if (r7 == 0) goto L_0x0156
            java.lang.Object r7 = r0.next()     // Catch:{ RemoteException -> 0x0110 }
            B2.c2 r7 = (B2.c2) r7     // Catch:{ RemoteException -> 0x0110 }
            java.lang.String r8 = r7.f1010v     // Catch:{ RemoteException -> 0x0110 }
            java.lang.String r9 = r7.f1007s
            if (r8 == 0) goto L_0x013e
            r5.putString(r9, r8)     // Catch:{ RemoteException -> 0x0110 }
            goto L_0x0128
        L_0x013e:
            java.lang.Long r8 = r7.f1009u     // Catch:{ RemoteException -> 0x0110 }
            if (r8 == 0) goto L_0x014a
            long r7 = r8.longValue()     // Catch:{ RemoteException -> 0x0110 }
            r5.putLong(r9, r7)     // Catch:{ RemoteException -> 0x0110 }
            goto L_0x0128
        L_0x014a:
            java.lang.Double r7 = r7.f1012x     // Catch:{ RemoteException -> 0x0110 }
            if (r7 == 0) goto L_0x0128
            double r7 = r7.doubleValue()     // Catch:{ RemoteException -> 0x0110 }
            r5.putDouble(r9, r7)     // Catch:{ RemoteException -> 0x0110 }
            goto L_0x0128
        L_0x0156:
            r3.E()     // Catch:{ RemoteException -> 0x0165, all -> 0x0162 }
            B2.f2 r0 = r6.f1417z
            B2.C0088z0.j(r0)
            r0.d0(r2, r5)
            goto L_0x017e
        L_0x0162:
            r0 = move-exception
            r4 = r5
            goto L_0x017f
        L_0x0165:
            r0 = move-exception
            r4 = r5
        L_0x0167:
            java.lang.Object r5 = r3.f768s     // Catch:{ all -> 0x010d }
            B2.z0 r5 = (B2.C0088z0) r5     // Catch:{ all -> 0x010d }
            B2.Z r5 = r5.f1414w     // Catch:{ all -> 0x010d }
            B2.C0088z0.l(r5)     // Catch:{ all -> 0x010d }
            B2.X r5 = r5.f910x     // Catch:{ all -> 0x010d }
            java.lang.String r6 = "Failed to get user properties; remote exception"
            r5.h(r1, r0, r6)     // Catch:{ all -> 0x010d }
            java.lang.Object r0 = r3.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.f2 r0 = r0.f1417z
            goto L_0x0105
        L_0x017e:
            return
        L_0x017f:
            java.lang.Object r1 = r3.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            B2.f2 r1 = r1.f1417z
            B2.C0088z0.j(r1)
            r1.d0(r2, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0071t1.run():void");
    }

    public C0071t1(C1 c12, String str, String str2, h2 h2Var, boolean z3, L l5) {
        this.f1334s = str;
        this.f1335t = str2;
        this.f1336u = h2Var;
        this.f1337v = z3;
        this.f1339x = l5;
        this.f1338w = c12;
    }

    public C0071t1(C1 c12, AtomicReference atomicReference, String str, String str2, h2 h2Var, boolean z3) {
        this.f1339x = atomicReference;
        this.f1334s = str;
        this.f1335t = str2;
        this.f1336u = h2Var;
        this.f1337v = z3;
        this.f1338w = c12;
    }
}
