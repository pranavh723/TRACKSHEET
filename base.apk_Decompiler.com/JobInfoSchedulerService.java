package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import A1.e;
import A1.g;
import A1.n;
import E1.a;
import Y0.V;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import u1.j;
import u1.p;

public class JobInfoSchedulerService extends JobService {

    /* renamed from: r  reason: collision with root package name */
    public static final /* synthetic */ int f8628r = 0;

    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i6 = jobParameters.getExtras().getInt("priority");
        int i7 = jobParameters.getExtras().getInt("attemptNumber");
        p.b(getApplicationContext());
        V a6 = j.a();
        a6.B(string);
        a6.f6799u = a.b(i6);
        if (string2 != null) {
            a6.f6798t = Base64.decode(string2, 0);
        }
        n nVar = p.a().f21718d;
        j j = a6.j();
        e eVar = new e(0, this, jobParameters);
        nVar.getClass();
        nVar.f266e.execute(new g(nVar, j, i7, eVar, 0));
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
