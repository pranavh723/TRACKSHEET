package i2;

import W1.l;
import android.accounts.Account;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.ads.D5;
import f2.C2267b;
import f2.d;
import f2.f;
import h2.C2331k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import s2.b;

/* renamed from: i2.e  reason: case insensitive filesystem */
public abstract class C2341e {

    /* renamed from: O  reason: collision with root package name */
    public static final d[] f19839O = new d[0];

    /* renamed from: A  reason: collision with root package name */
    public C2340d f19840A;

    /* renamed from: B  reason: collision with root package name */
    public IInterface f19841B;

    /* renamed from: C  reason: collision with root package name */
    public final ArrayList f19842C;

    /* renamed from: D  reason: collision with root package name */
    public C f19843D;
    public int E;

    /* renamed from: F  reason: collision with root package name */
    public final C2338b f19844F;

    /* renamed from: G  reason: collision with root package name */
    public final C2339c f19845G;

    /* renamed from: H  reason: collision with root package name */
    public final int f19846H;
    public final String I;

    /* renamed from: J  reason: collision with root package name */
    public volatile String f19847J;

    /* renamed from: K  reason: collision with root package name */
    public C2267b f19848K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f19849L;

    /* renamed from: M  reason: collision with root package name */
    public volatile F f19850M;

    /* renamed from: N  reason: collision with root package name */
    public final AtomicInteger f19851N;

    /* renamed from: r  reason: collision with root package name */
    public volatile String f19852r;

    /* renamed from: s  reason: collision with root package name */
    public L f19853s;

    /* renamed from: t  reason: collision with root package name */
    public final Context f19854t;

    /* renamed from: u  reason: collision with root package name */
    public final J f19855u;

    /* renamed from: v  reason: collision with root package name */
    public final f f19856v;

    /* renamed from: w  reason: collision with root package name */
    public final A f19857w;

    /* renamed from: x  reason: collision with root package name */
    public final Object f19858x;

    /* renamed from: y  reason: collision with root package name */
    public final Object f19859y;

    /* renamed from: z  reason: collision with root package name */
    public u f19860z;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C2341e(int r10, android.content.Context r11, android.os.Looper r12, i2.C2338b r13, i2.C2339c r14) {
        /*
            r9 = this;
            i2.J r3 = i2.J.a(r11)
            f2.f r4 = f2.f.f19415b
            i2.y.h(r13)
            i2.y.h(r14)
            r8 = 0
            r0 = r9
            r5 = r10
            r1 = r11
            r2 = r12
            r6 = r13
            r7 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.C2341e.<init>(int, android.content.Context, android.os.Looper, i2.b, i2.c):void");
    }

    public static /* bridge */ /* synthetic */ boolean x(C2341e eVar, int i6, int i7, IInterface iInterface) {
        synchronized (eVar.f19858x) {
            try {
                if (eVar.E != i6) {
                    return false;
                }
                eVar.y(i7, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean a() {
        boolean z3;
        synchronized (this.f19858x) {
            if (this.E == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        return z3;
    }

    public final void c(String str) {
        this.f19852r = str;
        l();
    }

    public final void d(l lVar) {
        ((C2331k) lVar.f6343s).f19718D.f19704D.post(new P4.f(6, (Object) lVar));
    }

    public final void e(C2340d dVar) {
        this.f19840A = dVar;
        y(2, (IInterface) null);
    }

    public int f() {
        return f.f19414a;
    }

    public final boolean g() {
        boolean z3;
        synchronized (this.f19858x) {
            int i6 = this.E;
            z3 = true;
            if (i6 != 2) {
                if (i6 != 3) {
                    z3 = false;
                }
            }
        }
        return z3;
    }

    public final d[] h() {
        F f6 = this.f19850M;
        if (f6 == null) {
            return null;
        }
        return f6.f19811s;
    }

    public final void i() {
        if (!a() || this.f19853s == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    public final void j(C2345i iVar, Set set) {
        String str;
        Set set2 = set;
        Bundle r6 = r();
        if (Build.VERSION.SDK_INT < 31) {
            str = this.f19847J;
        } else {
            str = this.f19847J;
        }
        String str2 = str;
        int i6 = this.f19846H;
        int i7 = f.f19414a;
        Scope[] scopeArr = C2343g.f19867F;
        Bundle bundle = new Bundle();
        d[] dVarArr = C2343g.f19868G;
        C2343g gVar = new C2343g(6, i6, i7, (String) null, (IBinder) null, scopeArr, bundle, (Account) null, dVarArr, dVarArr, true, 0, false, str2);
        gVar.f19876u = this.f19854t.getPackageName();
        gVar.f19879x = r6;
        if (set2 != null) {
            gVar.f19878w = (Scope[]) set2.toArray(new Scope[0]);
        }
        if (m()) {
            Account p6 = p();
            if (p6 == null) {
                p6 = new Account("<<default account>>", "com.google");
            }
            gVar.f19880y = p6;
            if (iVar != null) {
                gVar.f19877v = ((D5) iVar).f9294s;
            }
        }
        gVar.f19881z = f19839O;
        gVar.f19869A = q();
        if (this instanceof b) {
            gVar.f19872D = true;
        }
        try {
            synchronized (this.f19859y) {
                u uVar = this.f19860z;
                if (uVar != null) {
                    uVar.N(new B(this, this.f19851N.get()), gVar);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e4) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e4);
            int i8 = this.f19851N.get();
            A a6 = this.f19857w;
            a6.sendMessage(a6.obtainMessage(6, i8, 3));
        } catch (SecurityException e6) {
            throw e6;
        } catch (RemoteException | RuntimeException e7) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e7);
            int i9 = this.f19851N.get();
            D d6 = new D(this, 8, (IBinder) null, (Bundle) null);
            A a7 = this.f19857w;
            a7.sendMessage(a7.obtainMessage(1, i9, -1, d6));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String k() {
        return this.f19852r;
    }

    public final void l() {
        this.f19851N.incrementAndGet();
        synchronized (this.f19842C) {
            try {
                int size = this.f19842C.size();
                for (int i6 = 0; i6 < size; i6++) {
                    s sVar = (s) this.f19842C.get(i6);
                    synchronized (sVar) {
                        sVar.f19918a = null;
                    }
                }
                this.f19842C.clear();
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        synchronized (this.f19859y) {
            this.f19860z = null;
        }
        y(1, (IInterface) null);
    }

    public boolean m() {
        return false;
    }

    public final void n() {
        int c2 = this.f19856v.c(this.f19854t, f());
        if (c2 != 0) {
            y(1, (IInterface) null);
            this.f19840A = new C2347k(this);
            int i6 = this.f19851N.get();
            A a6 = this.f19857w;
            a6.sendMessage(a6.obtainMessage(3, i6, c2, (Object) null));
            return;
        }
        e(new C2347k(this));
    }

    public abstract IInterface o(IBinder iBinder);

    public Account p() {
        return null;
    }

    public d[] q() {
        return f19839O;
    }

    public Bundle r() {
        return new Bundle();
    }

    public Set s() {
        return Collections.EMPTY_SET;
    }

    public final IInterface t() {
        IInterface iInterface;
        synchronized (this.f19858x) {
            try {
                if (this.E == 5) {
                    throw new DeadObjectException();
                } else if (a()) {
                    iInterface = this.f19841B;
                    y.i("Client is connected but service is null", iInterface);
                } else {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String u();

    public abstract String v();

    public boolean w() {
        if (f() >= 211700000) {
            return true;
        }
        return false;
    }

    public final void y(int i6, IInterface iInterface) {
        boolean z3;
        boolean z6;
        boolean z7;
        L l5;
        boolean z8 = false;
        if (i6 != 4) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (iInterface == null) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z3 == z6) {
            z7 = true;
        } else {
            z7 = false;
        }
        y.b(z7);
        synchronized (this.f19858x) {
            try {
                this.E = i6;
                this.f19841B = iInterface;
                Bundle bundle = null;
                if (i6 == 1) {
                    C c2 = this.f19843D;
                    if (c2 != null) {
                        J j = this.f19855u;
                        String str = this.f19853s.f19837b;
                        y.h(str);
                        this.f19853s.getClass();
                        if (this.I == null) {
                            this.f19854t.getClass();
                        }
                        j.c(str, c2, this.f19853s.f19836a);
                        this.f19843D = null;
                    }
                } else if (i6 == 2 || i6 == 3) {
                    C c6 = this.f19843D;
                    if (!(c6 == null || (l5 = this.f19853s) == null)) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + l5.f19837b + " on com.google.android.gms");
                        J j5 = this.f19855u;
                        String str2 = this.f19853s.f19837b;
                        y.h(str2);
                        this.f19853s.getClass();
                        if (this.I == null) {
                            this.f19854t.getClass();
                        }
                        j5.c(str2, c6, this.f19853s.f19836a);
                        this.f19851N.incrementAndGet();
                    }
                    C c7 = new C(this, this.f19851N.get());
                    this.f19843D = c7;
                    String v6 = v();
                    boolean w6 = w();
                    this.f19853s = new L(v6, w6);
                    if (w6) {
                        if (f() < 17895000) {
                            throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f19853s.f19837b)));
                        }
                    }
                    J j6 = this.f19855u;
                    String str3 = this.f19853s.f19837b;
                    y.h(str3);
                    this.f19853s.getClass();
                    String str4 = this.I;
                    if (str4 == null) {
                        str4 = this.f19854t.getClass().getName();
                    }
                    C2267b b6 = j6.b(new G(str3, this.f19853s.f19836a), c7, str4, (Executor) null);
                    if (b6.f19403s == 0) {
                        z8 = true;
                    }
                    if (!z8) {
                        Log.w("GmsClient", "unable to connect to service: " + this.f19853s.f19837b + " on com.google.android.gms");
                        int i7 = b6.f19403s;
                        if (i7 == -1) {
                            i7 = 16;
                        }
                        if (b6.f19404t != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", b6.f19404t);
                        }
                        int i8 = this.f19851N.get();
                        E e4 = new E(this, i7, bundle);
                        A a6 = this.f19857w;
                        a6.sendMessage(a6.obtainMessage(7, i8, -1, e4));
                    }
                } else if (i6 == 4) {
                    y.h(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C2341e(Context context, Looper looper, J j, f fVar, int i6, C2338b bVar, C2339c cVar, String str) {
        this.f19852r = null;
        this.f19858x = new Object();
        this.f19859y = new Object();
        this.f19842C = new ArrayList();
        this.E = 1;
        this.f19848K = null;
        this.f19849L = false;
        this.f19850M = null;
        this.f19851N = new AtomicInteger(0);
        y.i("Context must not be null", context);
        this.f19854t = context;
        y.i("Looper must not be null", looper);
        y.i("Supervisor must not be null", j);
        this.f19855u = j;
        y.i("API availability must not be null", fVar);
        this.f19856v = fVar;
        this.f19857w = new A(this, looper);
        this.f19846H = i6;
        this.f19844F = bVar;
        this.f19845G = cVar;
        this.I = str;
    }
}
