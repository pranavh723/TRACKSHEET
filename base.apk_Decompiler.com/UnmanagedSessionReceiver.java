package androidx.glance.appwidget;

import B2.D;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.LinkedHashMap;
import n5.h;

public class UnmanagedSessionReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final D f8074a = new D(26);

    /* renamed from: b  reason: collision with root package name */
    public static final LinkedHashMap f8075b = new LinkedHashMap();

    public final void onReceive(Context context, Intent intent) {
        if (intent != null && h.a(intent.getAction(), "ACTION_TRIGGER_LAMBDA")) {
            if (intent.getStringExtra("EXTRA_ACTION_KEY") != null) {
                int intExtra = intent.getIntExtra("EXTRA_APPWIDGET_ID", -1);
                if (intExtra != -1) {
                    D.o(intExtra);
                    Log.e("GlanceAppWidget", "A lambda created by an unmanaged glance session cannot be servicedbecause that session is no longer running.");
                    return;
                }
                throw new IllegalStateException("Intent is missing AppWidgetId extra");
            }
            throw new IllegalStateException("Intent is missing ActionKey extra");
        }
    }
}
