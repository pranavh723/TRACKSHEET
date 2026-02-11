package androidx.glance.appwidget;

import Z0.C0488j;
import android.content.Intent;
import android.widget.RemoteViewsService;
import e0.k;

public class GlanceRemoteViewsService extends RemoteViewsService {

    /* renamed from: r  reason: collision with root package name */
    public static final C0488j f8072r = new C0488j(1);

    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("appWidgetId", -1);
            if (intExtra != -1) {
                int intExtra2 = intent.getIntExtra("androidx.glance.widget.extra.view_id", -1);
                if (intExtra2 != -1) {
                    String stringExtra = intent.getStringExtra("androidx.glance.widget.extra.size_info");
                    if (stringExtra != null && stringExtra.length() != 0) {
                        return new k(this, intExtra, intExtra2, stringExtra);
                    }
                    throw new IllegalStateException("No size info was present in the intent");
                }
                throw new IllegalStateException("No view id was present in the intent");
            }
            throw new IllegalStateException("No app widget id was present in the intent");
        }
        throw new IllegalArgumentException("Intent is null");
    }
}
