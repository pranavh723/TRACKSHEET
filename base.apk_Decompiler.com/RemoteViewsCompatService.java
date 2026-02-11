package androidx.core.widget;

import Q.i;
import android.content.Intent;
import android.widget.RemoteViewsService;
import n5.h;

public final class RemoteViewsCompatService extends RemoteViewsService {
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        h.e("intent", intent);
        int intExtra = intent.getIntExtra("appWidgetId", -1);
        if (intExtra != -1) {
            int intExtra2 = intent.getIntExtra("androidx.core.widget.extra.view_id", -1);
            if (intExtra2 != -1) {
                return new i(this, intExtra, intExtra2);
            }
            throw new IllegalStateException("No view id was present in the intent");
        }
        throw new IllegalStateException("No app widget id was present in the intent");
    }
}
