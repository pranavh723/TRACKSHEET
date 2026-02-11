package androidx.glance.appwidget;

import C5.d;
import E5.e;
import Y0.C0466i;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import c5.C0686c;
import com.google.android.gms.internal.measurement.G1;
import e0.C2238d;
import e0.C2239e;
import e0.l;
import x5.C2928s;
import x5.C2930u;
import x5.C2931v;
import x5.E;

public class MyPackageReplacedReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f8073a = 0;

    public final void onReceive(Context context, Intent intent) {
        if (context == null) {
            throw new IllegalStateException("onReceive context is null");
        } else if (intent == null) {
            throw new IllegalStateException("onReceive intent is null");
        } else if (!G1.q(context, new C0466i(2))) {
            l lVar = new l(context, (C0686c) null);
            e eVar = E.f22977a;
            if (!C2239e.f19292a.get()) {
                d b6 = C2931v.b(eVar);
                C2931v.p(b6, (C2928s) null, (C2930u) null, new C2238d(b6, goAsync(), lVar, (C0686c) null), 3);
                return;
            }
            throw new IllegalStateException("goAsync must never be called when the AsyncRequestWorker is meant to be used");
        }
    }
}
