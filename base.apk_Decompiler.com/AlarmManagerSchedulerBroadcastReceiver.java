package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import A1.g;
import A1.n;
import E1.a;
import Y0.V;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import u1.j;
import u1.p;

public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f8627a = 0;

    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i6 = intent.getExtras().getInt("attemptNumber");
        p.b(context);
        V a6 = j.a();
        a6.B(queryParameter);
        a6.f6799u = a.b(intValue);
        if (queryParameter2 != null) {
            a6.f6798t = Base64.decode(queryParameter2, 0);
        }
        n nVar = p.a().f21718d;
        j j = a6.j();
        A1.a aVar = new A1.a(0);
        nVar.getClass();
        nVar.f266e.execute(new g(nVar, j, i6, aVar, 0));
    }
}
