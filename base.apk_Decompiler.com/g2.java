package B2;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.Q;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

public final class g2 implements R0 {

    /* renamed from: a  reason: collision with root package name */
    public final Q f1112a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f1113b;

    public g2(AppMeasurementDynamiteService appMeasurementDynamiteService, Q q6) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f1113b = appMeasurementDynamiteService;
        this.f1112a = q6;
    }

    public final void a(long j, Bundle bundle, String str, String str2) {
        try {
            this.f1112a.E1(j, bundle, str, str2);
        } catch (RemoteException e4) {
            RemoteException remoteException = e4;
            C0088z0 z0Var = this.f1113b.f18647r;
            if (z0Var != null) {
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.f902A.g("Event listener threw exception", remoteException);
            }
        }
    }
}
