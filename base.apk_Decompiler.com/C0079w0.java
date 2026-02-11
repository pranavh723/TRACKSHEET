package B2;

import com.google.android.gms.internal.measurement.L;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* renamed from: B2.w0  reason: case insensitive filesystem */
public final class C0079w0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1369r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ L f1370s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f1371t;

    public C0079w0(AppMeasurementDynamiteService appMeasurementDynamiteService, L l5, int i6) {
        this.f1369r = i6;
        switch (i6) {
            case 1:
                this.f1370s = l5;
                Objects.requireNonNull(appMeasurementDynamiteService);
                this.f1371t = appMeasurementDynamiteService;
                return;
            default:
                this.f1370s = l5;
                this.f1371t = appMeasurementDynamiteService;
                return;
        }
    }

    public final void run() {
        boolean z3;
        switch (this.f1369r) {
            case 0:
                C1 o6 = this.f1371t.f18647r.o();
                o6.r();
                o6.s();
                o6.F(new D0((Object) o6, o6.H(false), (Object) this.f1370s, 6));
                return;
            default:
                AppMeasurementDynamiteService appMeasurementDynamiteService = this.f1371t;
                f2 f2Var = appMeasurementDynamiteService.f18647r.f1417z;
                C0088z0.j(f2Var);
                C0088z0 z0Var = appMeasurementDynamiteService.f18647r;
                if (z0Var.f1404P == null || !z0Var.f1404P.booleanValue()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                f2Var.c0(this.f1370s, z3);
                return;
        }
    }
}
