package androidx.work.impl.workers;

import P5.d;
import Y0.A;
import Y0.C0466i;
import Y0.x;
import Y0.y;
import Z0.v;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import g1.j;
import g1.m;
import g1.s;
import g1.w;
import io.flutter.plugins.firebase.analytics.Constants;
import j1.l;
import java.util.List;
import java.util.concurrent.TimeUnit;
import n5.h;

public final class DiagnosticsWorker extends Worker {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        h.e("context", context);
        h.e(Constants.PARAMETERS, workerParameters);
    }

    public final y doWork() {
        v z3 = v.z(getApplicationContext());
        WorkDatabase workDatabase = z3.f7094c;
        h.d("getWorkDatabase(...)", workDatabase);
        w w6 = workDatabase.w();
        m u6 = workDatabase.u();
        g1.y x6 = workDatabase.x();
        j t4 = workDatabase.t();
        z3.f7093b.f6806d.getClass();
        w6.getClass();
        List list = (List) d.x(w6.f19602a, true, false, new s(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1), 0));
        List list2 = (List) d.x(w6.f19602a, true, false, new C0466i(6));
        List list3 = (List) d.x(w6.f19602a, true, false, new C0466i(11));
        if (!list.isEmpty()) {
            A e4 = A.e();
            String str = l.f20213a;
            e4.f(str, "Recently completed work:\n\n");
            A.e().f(str, l.a(u6, x6, t4, list));
        }
        if (!list2.isEmpty()) {
            A e6 = A.e();
            String str2 = l.f20213a;
            e6.f(str2, "Running work:\n\n");
            A.e().f(str2, l.a(u6, x6, t4, list2));
        }
        if (!list3.isEmpty()) {
            A e7 = A.e();
            String str3 = l.f20213a;
            e7.f(str3, "Enqueued work:\n\n");
            A.e().f(str3, l.a(u6, x6, t4, list3));
        }
        return new x();
    }
}
