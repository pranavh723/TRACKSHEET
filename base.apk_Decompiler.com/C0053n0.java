package B2;

import android.util.Log;
import o2.C2503b;

/* renamed from: B2.n0  reason: case insensitive filesystem */
public final class C0053n0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1241a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final C0088z0 f1242b;

    public C0053n0(Z1 z12) {
        this.f1242b = z12.f924C;
    }

    public final boolean a() {
        switch (this.f1241a) {
            case 0:
                C0088z0 z0Var = this.f1242b;
                try {
                    a2 a6 = C2503b.a(z0Var.f1409r);
                    if (a6 == null) {
                        Z z3 = z0Var.f1414w;
                        C0088z0.l(z3);
                        z3.f906F.f("Failed to get PackageManager for Install Referrer Play Store compatibility check");
                        return false;
                    } else if (a6.d(128, "com.android.vending").versionCode >= 80837300) {
                        return true;
                    } else {
                        return false;
                    }
                } catch (Exception e4) {
                    Z z6 = z0Var.f1414w;
                    C0088z0.l(z6);
                    z6.f906F.g("Failed to retrieve Play Store version for Install Referrer", e4);
                    return false;
                }
            default:
                Z z7 = this.f1242b.f1414w;
                C0088z0.l(z7);
                return Log.isLoggable(z7.B(), 3);
        }
    }

    public C0053n0(C0088z0 z0Var, S0 s02) {
        this.f1242b = z0Var;
    }
}
