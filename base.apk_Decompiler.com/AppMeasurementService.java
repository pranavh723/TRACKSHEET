package com.google.android.gms.measurement;

import B2.C0042j1;
import B2.C0058p;
import B2.C0088z0;
import B2.F1;
import B2.I0;
import B2.Z;
import B2.Z1;
import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.internal.measurement.U;
import h0.C2318a;
import i4.c;

public final class AppMeasurementService extends Service implements F1 {

    /* renamed from: r  reason: collision with root package name */
    public c f18646r;

    public final boolean a(int i6) {
        return stopSelfResult(i6);
    }

    public final void b(Intent intent) {
        SparseArray sparseArray = C2318a.f19643a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra != 0) {
            SparseArray sparseArray2 = C2318a.f19643a;
            synchronized (sparseArray2) {
                try {
                    PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) sparseArray2.get(intExtra);
                    if (wakeLock != null) {
                        wakeLock.release();
                        sparseArray2.remove(intExtra);
                        return;
                    }
                    Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void c(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    public final c d() {
        if (this.f18646r == null) {
            this.f18646r = new c(3, (Object) this);
        }
        return this.f18646r;
    }

    public final IBinder onBind(Intent intent) {
        c d6 = d();
        d6.getClass();
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new I0(Z1.B((Service) d6.f19947s));
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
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

    public final int onStartCommand(Intent intent, int i6, int i7) {
        c d6 = d();
        if (intent == null) {
            d6.getClass();
            Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        Service service = (Service) d6.f19947s;
        Z z3 = C0088z0.r(service, (U) null, (Long) null).f1414w;
        C0088z0.l(z3);
        String action = intent.getAction();
        z3.f906F.h(Integer.valueOf(i7), action, "Local AppMeasurementService called. startId, action");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        C0042j1 j1Var = new C0042j1(d6, i7, z3, intent);
        Z1 B6 = Z1.B(service);
        B6.c().A(new C0058p(d6, B6, (Runnable) j1Var));
        return 2;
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
