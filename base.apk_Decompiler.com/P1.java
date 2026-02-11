package B2;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.E;

public final class P1 extends U1 {

    /* renamed from: v  reason: collision with root package name */
    public final AlarmManager f819v = ((AlarmManager) ((C0088z0) this.f768s).f1409r.getSystemService("alarm"));

    /* renamed from: w  reason: collision with root package name */
    public I1 f820w;

    /* renamed from: x  reason: collision with root package name */
    public Integer f821x;

    public P1(Z1 z12) {
        super(z12);
    }

    public final void u() {
        AlarmManager alarmManager = this.f819v;
        if (alarmManager != null) {
            Context context = ((C0088z0) this.f768s).f1409r;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), E.f18129a));
        }
        x();
    }

    public final void v() {
        s();
        C0088z0 z0Var = (C0088z0) this.f768s;
        Z z3 = z0Var.f1414w;
        C0088z0.l(z3);
        z3.f906F.f("Unscheduling upload");
        AlarmManager alarmManager = this.f819v;
        if (alarmManager != null) {
            Context context = z0Var.f1409r;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), E.f18129a));
        }
        w().c();
        x();
    }

    public final C0061q w() {
        if (this.f820w == null) {
            this.f820w = new I1(this, (L0) this.f835t.f924C);
        }
        return this.f820w;
    }

    public final void x() {
        JobScheduler jobScheduler = (JobScheduler) ((C0088z0) this.f768s).f1409r.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(y());
        }
    }

    public final int y() {
        if (this.f821x == null) {
            this.f821x = Integer.valueOf("measurement".concat(String.valueOf(((C0088z0) this.f768s).f1409r.getPackageName())).hashCode());
        }
        return this.f821x.intValue();
    }
}
