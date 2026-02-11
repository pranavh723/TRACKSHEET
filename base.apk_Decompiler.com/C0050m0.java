package B2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import java.util.Objects;

/* renamed from: B2.m0  reason: case insensitive filesystem */
public final class C0050m0 implements ServiceConnection {

    /* renamed from: r  reason: collision with root package name */
    public final String f1231r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0053n0 f1232s;

    public C0050m0(C0053n0 n0Var, String str) {
        Objects.requireNonNull(n0Var);
        this.f1232s = n0Var;
        this.f1231r = str;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onServiceConnected(android.content.ComponentName r4, android.os.IBinder r5) {
        /*
            r3 = this;
            B2.n0 r4 = r3.f1232s
            if (r5 == 0) goto L_0x0057
            int r0 = com.google.android.gms.internal.measurement.A.f18099r     // Catch:{ RuntimeException -> 0x002a }
            java.lang.String r0 = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService"
            android.os.IInterface r1 = r5.queryLocalInterface(r0)     // Catch:{ RuntimeException -> 0x002a }
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.B     // Catch:{ RuntimeException -> 0x002a }
            if (r2 == 0) goto L_0x0013
            com.google.android.gms.internal.measurement.B r1 = (com.google.android.gms.internal.measurement.B) r1     // Catch:{ RuntimeException -> 0x002a }
            goto L_0x0019
        L_0x0013:
            com.google.android.gms.internal.measurement.z r1 = new com.google.android.gms.internal.measurement.z     // Catch:{ RuntimeException -> 0x002a }
            r2 = 1
            r1.<init>(r5, r0, r2)     // Catch:{ RuntimeException -> 0x002a }
        L_0x0019:
            if (r1 != 0) goto L_0x002c
            B2.z0 r5 = r4.f1242b     // Catch:{ RuntimeException -> 0x002a }
            B2.Z r5 = r5.f1414w     // Catch:{ RuntimeException -> 0x002a }
            B2.C0088z0.l(r5)     // Catch:{ RuntimeException -> 0x002a }
            B2.X r5 = r5.f902A     // Catch:{ RuntimeException -> 0x002a }
            java.lang.String r0 = "Install Referrer Service implementation was not found"
            r5.f(r0)     // Catch:{ RuntimeException -> 0x002a }
            return
        L_0x002a:
            r5 = move-exception
            goto L_0x0048
        L_0x002c:
            B2.z0 r5 = r4.f1242b     // Catch:{ RuntimeException -> 0x002a }
            B2.Z r0 = r5.f1414w     // Catch:{ RuntimeException -> 0x002a }
            B2.C0088z0.l(r0)     // Catch:{ RuntimeException -> 0x002a }
            B2.X r0 = r0.f906F     // Catch:{ RuntimeException -> 0x002a }
            java.lang.String r2 = "Install Referrer Service connected"
            r0.f(r2)     // Catch:{ RuntimeException -> 0x002a }
            B2.v0 r5 = r5.f1415x     // Catch:{ RuntimeException -> 0x002a }
            B2.C0088z0.l(r5)     // Catch:{ RuntimeException -> 0x002a }
            B2.p r0 = new B2.p     // Catch:{ RuntimeException -> 0x002a }
            r0.<init>((B2.C0050m0) r3, (com.google.android.gms.internal.measurement.B) r1, (B2.C0050m0) r3)     // Catch:{ RuntimeException -> 0x002a }
            r5.A(r0)     // Catch:{ RuntimeException -> 0x002a }
            return
        L_0x0048:
            B2.z0 r4 = r4.f1242b
            B2.Z r4 = r4.f1414w
            B2.C0088z0.l(r4)
            java.lang.String r0 = "Exception occurred while calling Install Referrer API"
            B2.X r4 = r4.f902A
            r4.g(r0, r5)
            return
        L_0x0057:
            B2.z0 r4 = r4.f1242b
            B2.Z r4 = r4.f1414w
            B2.C0088z0.l(r4)
            java.lang.String r5 = "Install Referrer connection returned with null binder"
            B2.X r4 = r4.f902A
            r4.f(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0050m0.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        Z z3 = this.f1232s.f1242b.f1414w;
        C0088z0.l(z3);
        z3.f906F.f("Install Referrer Service disconnected");
    }
}
