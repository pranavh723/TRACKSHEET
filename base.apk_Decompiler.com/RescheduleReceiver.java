package androidx.work.impl.background.systemalarm;

import Y0.A;
import Z0.v;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class RescheduleReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final String f8400a = A.g("RescheduleReceiver");

    public final void onReceive(Context context, Intent intent) {
        A e4 = A.e();
        String str = f8400a;
        e4.a(str, "Received intent " + intent);
        try {
            v z3 = v.z(context);
            BroadcastReceiver.PendingResult goAsync = goAsync();
            synchronized (v.f7091m) {
                BroadcastReceiver.PendingResult pendingResult = z3.f7100i;
                if (pendingResult != null) {
                    pendingResult.finish();
                }
                z3.f7100i = goAsync;
                if (z3.f7099h) {
                    goAsync.finish();
                    z3.f7100i = null;
                }
            }
        } catch (IllegalStateException e6) {
            A.e().d(f8400a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e6);
        } catch (Throwable th) {
            throw th;
        }
    }
}
