package com.google.android.gms.measurement;

import B2.C0058p;
import B2.D0;
import B2.F1;
import B2.Z;
import B2.Z1;
import N3.W;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.measurement.C2024b0;
import com.google.android.gms.internal.measurement.C2089o0;
import i2.y;
import i4.c;
import java.util.Objects;

public final class AppMeasurementJobService extends JobService implements F1 {

    /* renamed from: r  reason: collision with root package name */
    public c f18644r;

    public final boolean a(int i6) {
        throw new UnsupportedOperationException();
    }

    public final void b(Intent intent) {
    }

    public final void c(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final c d() {
        if (this.f18644r == null) {
            this.f18644r = new c(3, (Object) this);
        }
        return this.f18644r;
    }

    public final void onCreate() {
        super.onCreate();
        Log.v("FA", ((Service) d().f19947s).getClass().getSimpleName().concat(" is starting up."));
    }

    public final void onDestroy() {
        Log.v("FA", ((Service) d().f19947s).getClass().getSimpleName().concat(" is shutting down."));
        super.onDestroy();
    }

    public final void onRebind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        c d6 = d();
        d6.getClass();
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(string)));
        boolean equals = Objects.equals(string, "com.google.android.gms.measurement.UPLOAD");
        Service service = (Service) d6.f19947s;
        if (equals) {
            y.h(string);
            Z1 B6 = Z1.B(service);
            Z a6 = B6.a();
            W w6 = B6.f924C.f1411t;
            a6.f906F.g("Local AppMeasurementJobService called. action", string);
            B6.c().A(new C0058p(d6, B6, (Runnable) new D0((Object) d6, (Object) a6, (Object) jobParameters, 8)));
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        y.h(string);
        C2089o0 e4 = C2089o0.e(service, (Bundle) null);
        C0058p pVar = new C0058p(14, (Object) d6, (Object) jobParameters);
        e4.getClass();
        e4.c(new C2024b0(e4, pVar));
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    public final boolean onUnbind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }
}
