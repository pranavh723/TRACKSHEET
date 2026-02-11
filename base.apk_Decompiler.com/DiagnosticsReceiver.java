package androidx.work.impl.diagnostics;

import C.I;
import Y0.A;
import Y0.E;
import Z0.v;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import n5.h;

public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final String f8406a = A.g("DiagnosticsRcvr");

    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            A e4 = A.e();
            String str = f8406a;
            e4.a(str, "Requesting diagnostics");
            try {
                h.e("context", context);
                v.z(context).m((E) new I(DiagnosticsWorker.class).d());
            } catch (IllegalStateException e6) {
                A.e().d(str, "WorkManager is not initialized", e6);
            }
        }
    }
}
