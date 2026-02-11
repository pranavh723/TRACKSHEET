package e2;

import A.h;
import G2.r;
import P4.f;
import Y0.V;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import s.j;
import u2.C2685a;

/* renamed from: e2.b  reason: case insensitive filesystem */
public final class C2242b {

    /* renamed from: h  reason: collision with root package name */
    public static int f19335h;

    /* renamed from: i  reason: collision with root package name */
    public static PendingIntent f19336i;
    public static final Pattern j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* renamed from: a  reason: collision with root package name */
    public final j f19337a = new j(0);

    /* renamed from: b  reason: collision with root package name */
    public final Context f19338b;

    /* renamed from: c  reason: collision with root package name */
    public final h f19339c;

    /* renamed from: d  reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f19340d;

    /* renamed from: e  reason: collision with root package name */
    public final Messenger f19341e;

    /* renamed from: f  reason: collision with root package name */
    public Messenger f19342f;

    /* renamed from: g  reason: collision with root package name */
    public g f19343g;

    public C2242b(Context context) {
        this.f19338b = context;
        this.f19339c = new h(context);
        this.f19341e = new Messenger(new C2245e(this, Looper.getMainLooper()));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f19340d = scheduledThreadPoolExecutor;
    }

    public final r a(Bundle bundle) {
        String num;
        synchronized (C2242b.class) {
            int i6 = f19335h;
            f19335h = i6 + 1;
            num = Integer.toString(i6);
        }
        G2.j jVar = new G2.j();
        synchronized (this.f19337a) {
            this.f19337a.put(num, jVar);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f19339c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context = this.f19338b;
        synchronized (C2242b.class) {
            try {
                if (f19336i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f19336i = PendingIntent.getBroadcast(context, 0, intent2, C2685a.f21719a);
                }
                intent.putExtra("app", f19336i);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        intent.putExtra("kid", "|ID|" + num + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f19341e);
        if (!(this.f19342f == null && this.f19343g == null)) {
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                Messenger messenger = this.f19342f;
                if (messenger != null) {
                    messenger.send(obtain);
                } else {
                    Messenger messenger2 = this.f19343g.f19350r;
                    messenger2.getClass();
                    messenger2.send(obtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
            }
            jVar.f2110a.c(h.f19352t, new V(this, num, this.f19340d.schedule(new f(4, (Object) jVar), 30, TimeUnit.SECONDS), 8));
            return jVar.f2110a;
        }
        if (this.f19339c.b() == 2) {
            this.f19338b.sendBroadcast(intent);
        } else {
            this.f19338b.startService(intent);
        }
        jVar.f2110a.c(h.f19352t, new V(this, num, this.f19340d.schedule(new f(4, (Object) jVar), 30, TimeUnit.SECONDS), 8));
        return jVar.f2110a;
    }

    public final void b(Bundle bundle, String str) {
        synchronized (this.f19337a) {
            try {
                G2.j jVar = (G2.j) this.f19337a.remove(str);
                if (jVar == null) {
                    Log.w("Rpc", "Missing callback for " + str);
                    return;
                }
                jVar.b(bundle);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
