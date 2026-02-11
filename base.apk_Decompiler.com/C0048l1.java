package B2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;
import androidx.fragment.app.C0564w;
import i2.y;

/* renamed from: B2.l1  reason: case insensitive filesystem */
public final class C0048l1 extends J {

    /* renamed from: u  reason: collision with root package name */
    public JobScheduler f1227u;

    public final boolean u() {
        return true;
    }

    public final void v(long j) {
        String str;
        s();
        r();
        JobScheduler jobScheduler = this.f1227u;
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (jobScheduler == null || jobScheduler.getPendingJob("measurement-client".concat(String.valueOf(z0Var.f1409r.getPackageName())).hashCode()) == null) {
            int w6 = w();
            if (w6 == 2) {
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.f906F.g("[sgtm] Scheduling Scion upload, millis", Long.valueOf(j));
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
                JobInfo build = new JobInfo.Builder("measurement-client".concat(String.valueOf(z0Var.f1409r.getPackageName())).hashCode(), new ComponentName(z0Var.f1409r, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build();
                JobScheduler jobScheduler2 = this.f1227u;
                y.h(jobScheduler2);
                int schedule = jobScheduler2.schedule(build);
                Z z6 = z0Var.f1414w;
                C0088z0.l(z6);
                if (schedule == 1) {
                    str = "SUCCESS";
                } else {
                    str = "FAILURE";
                }
                z6.f906F.g("[sgtm] Scion upload job scheduled with result", str);
                return;
            }
            Z z7 = z0Var.f1414w;
            C0088z0.l(z7);
            z7.f906F.g("[sgtm] Not eligible for Scion upload", C0564w.w(w6));
            return;
        }
        Z z8 = z0Var.f1414w;
        C0088z0.l(z8);
        z8.f906F.f("[sgtm] There's an existing pending job, skip this schedule.");
    }

    public final int w() {
        boolean z3;
        s();
        r();
        if (this.f1227u == null) {
            return 7;
        }
        C0088z0 z0Var = (C0088z0) this.f768s;
        Boolean D5 = z0Var.f1412u.D("google_analytics_sgtm_upload_enabled");
        if (D5 == null) {
            z3 = false;
        } else {
            z3 = D5.booleanValue();
        }
        if (!z3) {
            return 8;
        }
        if (z0Var.q().f804B < 119000) {
            return 6;
        }
        if (!f2.K(z0Var.f1409r)) {
            return 3;
        }
        if (!z0Var.o().y()) {
            return 5;
        }
        return 2;
    }
}
