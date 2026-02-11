package f1;

import C.C0093c;
import Y0.A;
import Y0.C0474q;
import Z0.C0480b;
import Z0.C0482d;
import Z0.C0487i;
import Z0.v;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import c1.C0644b;
import c1.C0645c;
import c1.h;
import c1.m;
import com.google.android.gms.internal.ads.C0986cd;
import com.google.android.gms.internal.ads.C1298jj;
import g1.k;
import g1.r;
import i1.C2336a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import n.C2477s;
import w4.C2801C;
import x5.W;

/* renamed from: f1.b  reason: case insensitive filesystem */
public final class C2265b implements h, C0480b {

    /* renamed from: A  reason: collision with root package name */
    public static final String f19389A = A.g("SystemFgDispatcher");

    /* renamed from: r  reason: collision with root package name */
    public final v f19390r;

    /* renamed from: s  reason: collision with root package name */
    public final C2336a f19391s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f19392t = new Object();

    /* renamed from: u  reason: collision with root package name */
    public k f19393u;

    /* renamed from: v  reason: collision with root package name */
    public final LinkedHashMap f19394v;

    /* renamed from: w  reason: collision with root package name */
    public final HashMap f19395w;

    /* renamed from: x  reason: collision with root package name */
    public final HashMap f19396x;

    /* renamed from: y  reason: collision with root package name */
    public final m f19397y;

    /* renamed from: z  reason: collision with root package name */
    public SystemForegroundService f19398z;

    public C2265b(Context context) {
        v z3 = v.z(context);
        this.f19390r = z3;
        this.f19391s = z3.f7095d;
        this.f19393u = null;
        this.f19394v = new LinkedHashMap();
        this.f19396x = new HashMap();
        this.f19395w = new HashMap();
        this.f19397y = new m(z3.j);
        z3.f7097f.a(this);
    }

    public static Intent a(Context context, k kVar, C0474q qVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", kVar.f19539a);
        intent.putExtra("KEY_GENERATION", kVar.f19540b);
        intent.putExtra("KEY_NOTIFICATION_ID", qVar.f6850a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", qVar.f6851b);
        intent.putExtra("KEY_NOTIFICATION", qVar.f6852c);
        return intent;
    }

    public final void b(Intent intent) {
        if (this.f19398z != null) {
            int i6 = 0;
            int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
            int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            k kVar = new k(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
            Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
            A e4 = A.e();
            StringBuilder sb = new StringBuilder("Notifying with (id:");
            sb.append(intExtra);
            sb.append(", workSpecId: ");
            sb.append(stringExtra);
            sb.append(", notificationType :");
            e4.a(f19389A, C2477s.g(sb, intExtra2, ")"));
            if (notification != null) {
                C0474q qVar = new C0474q(intExtra, notification, intExtra2);
                LinkedHashMap linkedHashMap = this.f19394v;
                linkedHashMap.put(kVar, qVar);
                C0474q qVar2 = (C0474q) linkedHashMap.get(this.f19393u);
                if (qVar2 == null) {
                    this.f19393u = kVar;
                } else {
                    this.f19398z.f8410u.notify(intExtra, notification);
                    if (Build.VERSION.SDK_INT >= 29) {
                        for (Map.Entry value : linkedHashMap.entrySet()) {
                            i6 |= ((C0474q) value.getValue()).f6851b;
                        }
                        qVar = new C0474q(qVar2.f6850a, qVar2.f6852c, i6);
                    } else {
                        qVar = qVar2;
                    }
                }
                SystemForegroundService systemForegroundService = this.f19398z;
                Notification notification2 = qVar.f6852c;
                systemForegroundService.getClass();
                int i7 = Build.VERSION.SDK_INT;
                int i8 = qVar.f6850a;
                int i9 = qVar.f6851b;
                if (i7 >= 31) {
                    C0093c.h(systemForegroundService, i8, notification2, i9);
                } else if (i7 >= 29) {
                    C0093c.g(systemForegroundService, i8, notification2, i9);
                } else {
                    systemForegroundService.startForeground(i8, notification2);
                }
            } else {
                throw new IllegalArgumentException("Notification passed in the intent was null.");
            }
        } else {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
    }

    public final void c(k kVar, boolean z3) {
        W w6;
        Map.Entry entry;
        synchronized (this.f19392t) {
            try {
                if (((r) this.f19395w.remove(kVar)) != null) {
                    w6 = (W) this.f19396x.remove(kVar);
                } else {
                    w6 = null;
                }
                if (w6 != null) {
                    w6.f((CancellationException) null);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        C0474q qVar = (C0474q) this.f19394v.remove(kVar);
        if (kVar.equals(this.f19393u)) {
            if (this.f19394v.size() > 0) {
                Iterator it = this.f19394v.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                }
                this.f19393u = (k) entry.getKey();
                if (this.f19398z != null) {
                    C0474q qVar2 = (C0474q) entry.getValue();
                    SystemForegroundService systemForegroundService = this.f19398z;
                    int i6 = qVar2.f6850a;
                    int i7 = qVar2.f6851b;
                    Notification notification = qVar2.f6852c;
                    systemForegroundService.getClass();
                    int i8 = Build.VERSION.SDK_INT;
                    if (i8 >= 31) {
                        C0093c.h(systemForegroundService, i6, notification, i7);
                    } else if (i8 >= 29) {
                        C0093c.g(systemForegroundService, i6, notification, i7);
                    } else {
                        systemForegroundService.startForeground(i6, notification);
                    }
                    this.f19398z.f8410u.cancel(qVar2.f6850a);
                }
            } else {
                this.f19393u = null;
            }
        }
        SystemForegroundService systemForegroundService2 = this.f19398z;
        if (qVar != null && systemForegroundService2 != null) {
            A.e().a(f19389A, "Removing Notification (id: " + qVar.f6850a + ", workSpecId: " + kVar + ", notificationType: " + qVar.f6851b);
            systemForegroundService2.f8410u.cancel(qVar.f6850a);
        }
    }

    public final void d() {
        this.f19398z = null;
        synchronized (this.f19392t) {
            try {
                for (W f6 : this.f19396x.values()) {
                    f6.f((CancellationException) null);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        C0482d dVar = this.f19390r.f7097f;
        synchronized (dVar.f7051k) {
            dVar.j.remove(this);
        }
    }

    public final void e(r rVar, C0645c cVar) {
        if (cVar instanceof C0644b) {
            A e4 = A.e();
            e4.a(f19389A, "Constraints unmet for WorkSpec " + rVar.f19569a);
            k u6 = C2801C.u(rVar);
            int i6 = ((C0644b) cVar).f8487a;
            v vVar = this.f19390r;
            vVar.getClass();
            C1298jj jjVar = new C1298jj(vVar.f7097f, new C0487i(u6), true, i6);
            C2336a aVar = vVar.f7095d;
            aVar.getClass();
            ((h1.k) ((C0986cd) aVar).f13671s).execute(jjVar);
        }
    }

    public final void f(int i6, int i7) {
        A.e().f(f19389A, C2477s.c(i7, "Foreground service timed out, FGS type: "));
        for (Map.Entry entry : this.f19394v.entrySet()) {
            if (((C0474q) entry.getValue()).f6851b == i7) {
                v vVar = this.f19390r;
                vVar.getClass();
                C1298jj jjVar = new C1298jj(vVar.f7097f, new C0487i((k) entry.getKey()), true, -128);
                C2336a aVar = vVar.f7095d;
                aVar.getClass();
                ((h1.k) ((C0986cd) aVar).f13671s).execute(jjVar);
            }
        }
        SystemForegroundService systemForegroundService = this.f19398z;
        if (systemForegroundService != null) {
            systemForegroundService.f8408s = true;
            A.e().a(SystemForegroundService.f8407v, "Shutting down.");
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf(i6);
        }
    }
}
