package androidx.work.impl.utils;

import Y0.A;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import h1.e;

public class ForceStopRunnable$BroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final String f8411a = A.g("ForceStopRunnable$Rcvr");

    public final void onReceive(Context context, Intent intent) {
        if (intent != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
            if (A.e().f6748a <= 2) {
                Log.v(f8411a, "Rescheduling alarm that keeps track of force-stops.");
            }
            e.c(context);
        }
    }
}
