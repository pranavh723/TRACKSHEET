package B2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import f2.C2267b;
import i2.C2338b;
import i2.C2339c;
import i2.y;
import java.util.Objects;

public final class B1 implements ServiceConnection, C2338b, C2339c {

    /* renamed from: r  reason: collision with root package name */
    public volatile boolean f565r;

    /* renamed from: s  reason: collision with root package name */
    public volatile U f566s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C1 f567t;

    public B1(C1 c12) {
        Objects.requireNonNull(c12);
        this.f567t = c12;
    }

    public final void N(C2267b bVar) {
        C1 c12 = this.f567t;
        C0076v0 v0Var = ((C0088z0) c12.f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.w();
        Z z3 = ((C0088z0) c12.f768s).f1414w;
        if (z3 == null || !z3.f773t) {
            z3 = null;
        }
        if (z3 != null) {
            z3.f906F.g("Service connection failed", bVar);
        }
        synchronized (this) {
            this.f565r = false;
            this.f566s = null;
        }
        C0076v0 v0Var2 = ((C0088z0) this.f567t.f768s).f1415x;
        C0088z0.l(v0Var2);
        v0Var2.A(new C0058p(this, bVar));
    }

    public final void O(int i6) {
        C0088z0 z0Var = (C0088z0) this.f567t.f768s;
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        v0Var.w();
        Z z3 = z0Var.f1414w;
        C0088z0.l(z3);
        z3.E.f("Service connection suspended");
        C0076v0 v0Var2 = z0Var.f1415x;
        C0088z0.l(v0Var2);
        v0Var2.A(new C0026e0(this));
    }

    public final void R() {
        C0076v0 v0Var = ((C0088z0) this.f567t.f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.w();
        synchronized (this) {
            try {
                y.h(this.f566s);
                C0076v0 v0Var2 = ((C0088z0) this.f567t.f768s).f1415x;
                C0088z0.l(v0Var2);
                v0Var2.A(new C0089z1(this, (K) this.f566s.t(), 1));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f566s = null;
                this.f565r = false;
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:20|21) */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r5 = ((B2.C0088z0) r3.f567t.f768s).f1414w;
        B2.C0088z0.l(r5);
        r5.f910x.f("Service connect failed to get IMeasurementService");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0072 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onServiceConnected(android.content.ComponentName r4, android.os.IBinder r5) {
        /*
            r3 = this;
            B2.C1 r4 = r3.f567t
            java.lang.Object r4 = r4.f768s
            B2.z0 r4 = (B2.C0088z0) r4
            B2.v0 r4 = r4.f1415x
            B2.C0088z0.l(r4)
            r4.w()
            monitor-enter(r3)
            r4 = 0
            if (r5 != 0) goto L_0x002b
            r3.f565r = r4     // Catch:{ all -> 0x0028 }
            B2.C1 r4 = r3.f567t     // Catch:{ all -> 0x0028 }
            java.lang.Object r4 = r4.f768s     // Catch:{ all -> 0x0028 }
            B2.z0 r4 = (B2.C0088z0) r4     // Catch:{ all -> 0x0028 }
            B2.Z r4 = r4.f1414w     // Catch:{ all -> 0x0028 }
            B2.C0088z0.l(r4)     // Catch:{ all -> 0x0028 }
            B2.X r4 = r4.f910x     // Catch:{ all -> 0x0028 }
            java.lang.String r5 = "Service connected with null binder"
            r4.f(r5)     // Catch:{ all -> 0x0028 }
            monitor-exit(r3)     // Catch:{ all -> 0x0028 }
            return
        L_0x0028:
            r4 = move-exception
            goto L_0x00b0
        L_0x002b:
            r0 = 0
            java.lang.String r1 = r5.getInterfaceDescriptor()     // Catch:{ RemoteException -> 0x0072 }
            java.lang.String r2 = "com.google.android.gms.measurement.internal.IMeasurementService"
            boolean r2 = r2.equals(r1)     // Catch:{ RemoteException -> 0x0072 }
            if (r2 == 0) goto L_0x005f
            java.lang.String r1 = "com.google.android.gms.measurement.internal.IMeasurementService"
            android.os.IInterface r1 = r5.queryLocalInterface(r1)     // Catch:{ RemoteException -> 0x0072 }
            boolean r2 = r1 instanceof B2.K     // Catch:{ RemoteException -> 0x0072 }
            if (r2 == 0) goto L_0x0046
            B2.K r1 = (B2.K) r1     // Catch:{ RemoteException -> 0x0072 }
        L_0x0044:
            r0 = r1
            goto L_0x004c
        L_0x0046:
            B2.I r1 = new B2.I     // Catch:{ RemoteException -> 0x0072 }
            r1.<init>(r5)     // Catch:{ RemoteException -> 0x0072 }
            goto L_0x0044
        L_0x004c:
            B2.C1 r5 = r3.f567t     // Catch:{ RemoteException -> 0x0072 }
            java.lang.Object r5 = r5.f768s     // Catch:{ RemoteException -> 0x0072 }
            B2.z0 r5 = (B2.C0088z0) r5     // Catch:{ RemoteException -> 0x0072 }
            B2.Z r5 = r5.f1414w     // Catch:{ RemoteException -> 0x0072 }
            B2.C0088z0.l(r5)     // Catch:{ RemoteException -> 0x0072 }
            B2.X r5 = r5.f906F     // Catch:{ RemoteException -> 0x0072 }
            java.lang.String r1 = "Bound to IMeasurementService interface"
            r5.f(r1)     // Catch:{ RemoteException -> 0x0072 }
            goto L_0x0084
        L_0x005f:
            B2.C1 r5 = r3.f567t     // Catch:{ RemoteException -> 0x0072 }
            java.lang.Object r5 = r5.f768s     // Catch:{ RemoteException -> 0x0072 }
            B2.z0 r5 = (B2.C0088z0) r5     // Catch:{ RemoteException -> 0x0072 }
            B2.Z r5 = r5.f1414w     // Catch:{ RemoteException -> 0x0072 }
            B2.C0088z0.l(r5)     // Catch:{ RemoteException -> 0x0072 }
            B2.X r5 = r5.f910x     // Catch:{ RemoteException -> 0x0072 }
            java.lang.String r2 = "Got binder with a wrong descriptor"
            r5.g(r2, r1)     // Catch:{ RemoteException -> 0x0072 }
            goto L_0x0084
        L_0x0072:
            B2.C1 r5 = r3.f567t     // Catch:{ all -> 0x0028 }
            java.lang.Object r5 = r5.f768s     // Catch:{ all -> 0x0028 }
            B2.z0 r5 = (B2.C0088z0) r5     // Catch:{ all -> 0x0028 }
            B2.Z r5 = r5.f1414w     // Catch:{ all -> 0x0028 }
            B2.C0088z0.l(r5)     // Catch:{ all -> 0x0028 }
            B2.X r5 = r5.f910x     // Catch:{ all -> 0x0028 }
            java.lang.String r1 = "Service connect failed to get IMeasurementService"
            r5.f(r1)     // Catch:{ all -> 0x0028 }
        L_0x0084:
            if (r0 != 0) goto L_0x009a
            r3.f565r = r4     // Catch:{ all -> 0x0028 }
            l2.a r4 = l2.C2388a.b()     // Catch:{ IllegalArgumentException -> 0x00ae }
            B2.C1 r5 = r3.f567t     // Catch:{ IllegalArgumentException -> 0x00ae }
            java.lang.Object r0 = r5.f768s     // Catch:{ IllegalArgumentException -> 0x00ae }
            B2.z0 r0 = (B2.C0088z0) r0     // Catch:{ IllegalArgumentException -> 0x00ae }
            android.content.Context r0 = r0.f1409r     // Catch:{ IllegalArgumentException -> 0x00ae }
            B2.B1 r5 = r5.f588u     // Catch:{ IllegalArgumentException -> 0x00ae }
            r4.c(r0, r5)     // Catch:{ IllegalArgumentException -> 0x00ae }
            goto L_0x00ae
        L_0x009a:
            B2.C1 r4 = r3.f567t     // Catch:{ all -> 0x0028 }
            java.lang.Object r4 = r4.f768s     // Catch:{ all -> 0x0028 }
            B2.z0 r4 = (B2.C0088z0) r4     // Catch:{ all -> 0x0028 }
            B2.v0 r4 = r4.f1415x     // Catch:{ all -> 0x0028 }
            B2.C0088z0.l(r4)     // Catch:{ all -> 0x0028 }
            B2.z1 r5 = new B2.z1     // Catch:{ all -> 0x0028 }
            r1 = 0
            r5.<init>(r3, r0, r1)     // Catch:{ all -> 0x0028 }
            r4.A(r5)     // Catch:{ all -> 0x0028 }
        L_0x00ae:
            monitor-exit(r3)     // Catch:{ all -> 0x0028 }
            return
        L_0x00b0:
            monitor-exit(r3)     // Catch:{ all -> 0x0028 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.B1.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        C0088z0 z0Var = (C0088z0) this.f567t.f768s;
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        v0Var.w();
        Z z3 = z0Var.f1414w;
        C0088z0.l(z3);
        z3.E.f("Service disconnected");
        C0076v0 v0Var2 = z0Var.f1415x;
        C0088z0.l(v0Var2);
        v0Var2.A(new C0058p(this, componentName, 11, false));
    }
}
