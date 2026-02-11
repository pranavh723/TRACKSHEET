package androidx.glance.appwidget.action;

import C5.d;
import E5.e;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import c5.C0686c;
import com.google.android.gms.internal.measurement.G1;
import d0.C2229b;
import e0.C2235a;
import e0.C2238d;
import e0.C2239e;
import f0.C2258b;
import f0.C2259c;
import f0.C2263g;
import java.util.concurrent.CancellationException;
import x5.C2928s;
import x5.C2930u;
import x5.C2931v;
import x5.E;

public class ActionCallbackBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f8076a = 0;

    public final void onReceive(Context context, Intent intent) {
        if (context == null) {
            throw new IllegalArgumentException("Context is null");
        } else if (intent != null) {
            try {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    C2229b a6 = C2263g.a(extras);
                    String string = extras.getString("ActionCallbackBroadcastReceiver:callbackClass");
                    if (string == null) {
                        throw new IllegalArgumentException("The intent must contain a work class name string using extra: ActionCallbackBroadcastReceiver:callbackClass");
                    } else if (intent.hasExtra("ActionCallbackBroadcastReceiver:appWidgetId")) {
                        C2235a aVar = new C2235a(extras.getInt("ActionCallbackBroadcastReceiver:appWidgetId"));
                        if (!G1.q(context, new C2258b(string, aVar, a6))) {
                            C2259c cVar = new C2259c(context, string, aVar, a6, (C0686c) null);
                            e eVar = E.f22977a;
                            if (!C2239e.f19292a.get()) {
                                d b6 = C2931v.b(eVar);
                                C2931v.p(b6, (C2928s) null, (C2930u) null, new C2238d(b6, goAsync(), cVar, (C0686c) null), 3);
                                return;
                            }
                            throw new IllegalStateException("goAsync must never be called when the AsyncRequestWorker is meant to be used");
                        }
                    } else {
                        throw new IllegalArgumentException("To update the widget, the intent must contain the AppWidgetId integer using extra: ActionCallbackBroadcastReceiver:appWidgetId");
                    }
                } else {
                    throw new IllegalArgumentException("The intent must have action parameters extras.");
                }
            } catch (CancellationException e4) {
                throw e4;
            } catch (Throwable th) {
                Log.e("GlanceAppWidget", "Error in Glance App Widget", th);
            }
        } else {
            throw new IllegalArgumentException("Intent is null");
        }
    }
}
