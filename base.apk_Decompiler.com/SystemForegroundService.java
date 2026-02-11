package androidx.work.impl.foreground;

import N2.b;
import Y0.A;
import Y0.C;
import Z0.v;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.C0615x;
import c1.i;
import com.google.android.gms.internal.ads.C0986cd;
import com.google.android.gms.internal.measurement.M1;
import f1.C2265b;
import h1.k;
import i1.C2336a;
import java.util.UUID;
import n5.h;

public class SystemForegroundService extends C0615x {

    /* renamed from: v  reason: collision with root package name */
    public static final String f8407v = A.g("SystemFgService");

    /* renamed from: s  reason: collision with root package name */
    public boolean f8408s;

    /* renamed from: t  reason: collision with root package name */
    public C2265b f8409t;

    /* renamed from: u  reason: collision with root package name */
    public NotificationManager f8410u;

    public final void a() {
        this.f8410u = (NotificationManager) getApplicationContext().getSystemService("notification");
        C2265b bVar = new C2265b(getApplicationContext());
        this.f8409t = bVar;
        if (bVar.f19398z != null) {
            A.e().c(C2265b.f19389A, "A callback already exists.");
        } else {
            bVar.f19398z = this;
        }
    }

    public final void onCreate() {
        super.onCreate();
        a();
    }

    public final void onDestroy() {
        super.onDestroy();
        this.f8409t.d();
    }

    public final int onStartCommand(Intent intent, int i6, int i7) {
        super.onStartCommand(intent, i6, i7);
        boolean z3 = this.f8408s;
        String str = f8407v;
        if (z3) {
            A.e().f(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f8409t.d();
            a();
            this.f8408s = false;
        }
        if (intent == null) {
            return 3;
        }
        C2265b bVar = this.f8409t;
        bVar.getClass();
        String action = intent.getAction();
        boolean equals = "ACTION_START_FOREGROUND".equals(action);
        String str2 = C2265b.f19389A;
        if (equals) {
            A e4 = A.e();
            e4.f(str2, "Started foreground service " + intent);
            b bVar2 = new b(bVar, intent.getStringExtra("KEY_WORKSPEC_ID"), 11, false);
            C2336a aVar = bVar.f19391s;
            aVar.getClass();
            ((k) ((C0986cd) aVar).f13671s).execute(bVar2);
            bVar.b(intent);
            return 3;
        } else if ("ACTION_NOTIFY".equals(action)) {
            bVar.b(intent);
            return 3;
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            A e6 = A.e();
            e6.f(str2, "Stopping foreground work for " + intent);
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
                return 3;
            }
            UUID fromString = UUID.fromString(stringExtra);
            v vVar = bVar.f19390r;
            vVar.getClass();
            h.e("id", fromString);
            C c2 = vVar.f7093b.f6814m;
            k kVar = (k) ((C0986cd) vVar.f7095d).f13671s;
            h.d("getSerialTaskExecutor(...)", kVar);
            M1.m(c2, "CancelWorkById", kVar, new i(2, vVar, fromString));
            return 3;
        } else if (!"ACTION_STOP_FOREGROUND".equals(action)) {
            return 3;
        } else {
            A.e().f(str2, "Stopping foreground service");
            SystemForegroundService systemForegroundService = bVar.f19398z;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.f8408s = true;
            A.e().a(str, "Shutting down.");
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf(i7);
            return 3;
        }
    }

    public final void onTimeout(int i6) {
        if (Build.VERSION.SDK_INT < 35) {
            this.f8409t.f(i6, 2048);
        }
    }

    public final void onTimeout(int i6, int i7) {
        this.f8409t.f(i6, i7);
    }
}
