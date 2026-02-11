package com.stoopidideas.attendex;

import C.I;
import Y0.A;
import Y0.C0472o;
import Y0.E;
import Y0.K;
import Z0.v;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.widget.RemoteViews;
import g1.r;
import java.util.concurrent.TimeUnit;
import n5.h;

public final class AttendanceWidgetProvider extends AppWidgetProvider {
    public final void onEnabled(Context context) {
        h.e("context", context);
        v.z(context).m((E) new I(AttendanceUpdateWorker.class).d());
    }

    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        long j;
        h.e("context", context);
        h.e("appWidgetManager", appWidgetManager);
        h.e("appWidgetIds", iArr);
        TimeUnit timeUnit = TimeUnit.MINUTES;
        h.e("repeatIntervalTimeUnit", timeUnit);
        Class<AttendanceUpdateWorker> cls = AttendanceUpdateWorker.class;
        I i6 = new I(cls);
        r rVar = (r) i6.f1541c;
        long millis = timeUnit.toMillis(50);
        rVar.getClass();
        int i7 = (millis > 900000 ? 1 : (millis == 900000 ? 0 : -1));
        if (i7 < 0) {
            A.e().h(r.f19568z, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        if (i7 < 0) {
            j = 900000;
        } else {
            j = millis;
        }
        if (i7 < 0) {
            millis = 900000;
        }
        rVar.d(j, millis);
        v.z(context).y("attendance_widget_update", C0472o.f6842r, (K) i6.d());
        for (int updateAppWidget : iArr) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.attendance_widget);
            remoteViews.setProgressBar(R.id.widget_progress_bar, 100, 0, false);
            remoteViews.setTextViewText(R.id.widget_percentage, "...");
            remoteViews.setTextViewText(R.id.widget_lecture_count, "0\nlectures");
            remoteViews.setInt(R.id.widget_lecture_count, "setBackgroundResource", R.drawable.green_circle_bg);
            appWidgetManager.updateAppWidget(updateAppWidget, remoteViews);
            v.z(context).m((E) new I(cls).d());
        }
    }
}
