package Z0;

import A1.e;
import B2.V0;
import Y0.A;
import Y0.C0459b;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.gms.internal.ads.C0986cd;
import f1.C2264a;
import f1.C2265b;
import g1.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: Z0.d  reason: case insensitive filesystem */
public final class C0482d implements C2264a {

    /* renamed from: l  reason: collision with root package name */
    public static final String f7041l = A.g("Processor");

    /* renamed from: a  reason: collision with root package name */
    public PowerManager.WakeLock f7042a = null;

    /* renamed from: b  reason: collision with root package name */
    public final Context f7043b;

    /* renamed from: c  reason: collision with root package name */
    public final C0459b f7044c;

    /* renamed from: d  reason: collision with root package name */
    public final C0986cd f7045d;

    /* renamed from: e  reason: collision with root package name */
    public final WorkDatabase f7046e;

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f7047f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f7048g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    public final HashMap f7049h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    public final HashSet f7050i = new HashSet();
    public final ArrayList j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    public final Object f7051k = new Object();

    public C0482d(Context context, C0459b bVar, C0986cd cdVar, WorkDatabase workDatabase) {
        this.f7043b = context;
        this.f7044c = bVar;
        this.f7045d = cdVar;
        this.f7046e = workDatabase;
    }

    public static boolean d(String str, J j5, int i6) {
        String str2 = f7041l;
        if (j5 != null) {
            j5.f7025n.o(new w(i6));
            A e4 = A.e();
            e4.a(str2, "WorkerWrapper interrupted for " + str);
            return true;
        }
        A e6 = A.e();
        e6.a(str2, "WorkerWrapper could not be found for " + str);
        return false;
    }

    public final void a(C0480b bVar) {
        synchronized (this.f7051k) {
            this.j.add(bVar);
        }
    }

    public final J b(String str) {
        boolean z3;
        J j5 = (J) this.f7047f.remove(str);
        if (j5 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            j5 = (J) this.f7048g.remove(str);
        }
        this.f7049h.remove(str);
        if (z3) {
            synchronized (this.f7051k) {
                try {
                    if (this.f7047f.isEmpty()) {
                        Context context = this.f7043b;
                        String str2 = C2265b.f19389A;
                        Intent intent = new Intent(context, SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        this.f7043b.startService(intent);
                        PowerManager.WakeLock wakeLock = this.f7042a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.f7042a = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j5;
    }

    public final J c(String str) {
        J j5 = (J) this.f7047f.get(str);
        if (j5 == null) {
            return (J) this.f7048g.get(str);
        }
        return j5;
    }

    public final void e(k kVar) {
        C0986cd cdVar = this.f7045d;
        ((V0) cdVar.f13674v).execute(new e(20, this, kVar));
    }
}
