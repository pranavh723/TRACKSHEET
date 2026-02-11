package com.google.android.gms.internal.ads;

import G1.f;
import M1.A;
import M1.C0127a;
import M1.C0156o0;
import M1.C0171w0;
import M1.C0172x;
import M1.Q;
import M1.W;
import M1.f1;
import M1.r;
import Q1.j;
import android.os.RemoteException;
import android.util.Pair;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.ho  reason: case insensitive filesystem */
public final class C1217ho implements f, Yh, Lh, C1911xh, Dh, C0127a, C1779uh, Th, Bh, Ci {

    /* renamed from: A  reason: collision with root package name */
    public final ArrayBlockingQueue f14440A = new ArrayBlockingQueue(((Integer) r.f3035d.f3038c.a(H7.D8)).intValue());

    /* renamed from: r  reason: collision with root package name */
    public final AtomicReference f14441r = new AtomicReference();

    /* renamed from: s  reason: collision with root package name */
    public final AtomicReference f14442s = new AtomicReference();

    /* renamed from: t  reason: collision with root package name */
    public final AtomicReference f14443t = new AtomicReference();

    /* renamed from: u  reason: collision with root package name */
    public final AtomicReference f14444u = new AtomicReference();

    /* renamed from: v  reason: collision with root package name */
    public final AtomicReference f14445v = new AtomicReference();

    /* renamed from: w  reason: collision with root package name */
    public final AtomicBoolean f14446w = new AtomicBoolean(true);

    /* renamed from: x  reason: collision with root package name */
    public final AtomicBoolean f14447x = new AtomicBoolean(false);

    /* renamed from: y  reason: collision with root package name */
    public final AtomicBoolean f14448y = new AtomicBoolean(false);

    /* renamed from: z  reason: collision with root package name */
    public final Yk f14449z;

    public C1217ho(Yk yk) {
        this.f14449z = yk;
    }

    public final void A() {
        Object obj;
        if (((Boolean) r.f3035d.f3038c.a(H7.wa)).booleanValue() && (obj = this.f14441r.get()) != null) {
            try {
                ((C0172x) obj).p();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj2 = this.f14445v.get();
        if (obj2 != null) {
            try {
                ((W) obj2).r();
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
    }

    public final void E(C1964yq yqVar) {
        this.f14446w.set(true);
        this.f14448y.set(false);
    }

    public final void E0(C1423mc mcVar) {
    }

    public final void O(C0171w0 w0Var) {
        AtomicReference atomicReference = this.f14441r;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((C0172x) obj).q(w0Var);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((C0172x) obj2).y(w0Var.f3040r);
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
        Object obj3 = this.f14444u.get();
        if (obj3 != null) {
            try {
                ((A) obj3).X1(w0Var);
            } catch (RemoteException e9) {
                j.k("#007 Could not call remote method.", e9);
            } catch (NullPointerException e10) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e10);
            }
        }
        this.f14446w.set(false);
        this.f14440A.clear();
    }

    public final void a() {
        Object obj = this.f14441r.get();
        if (obj != null) {
            try {
                ((C0172x) obj).h();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj2 = this.f14445v.get();
        if (obj2 != null) {
            try {
                ((W) obj2).p();
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
    }

    public final void b() {
    }

    public final void c() {
    }

    public final void e(f1 f1Var) {
        Object obj = this.f14443t.get();
        if (obj != null) {
            try {
                ((C0156o0) obj).o1(f1Var);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    public final void h(C0171w0 w0Var) {
        Object obj = this.f14445v.get();
        if (obj != null) {
            try {
                ((W) obj).J(w0Var);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    public final synchronized C0172x j() {
        return (C0172x) this.f14441r.get();
    }

    public final synchronized void j0() {
        Object obj = this.f14441r.get();
        if (obj != null) {
            try {
                ((C0172x) obj).d();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj2 = this.f14444u.get();
        if (obj2 != null) {
            try {
                ((A) obj2).p();
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
        this.f14448y.set(true);
        t();
    }

    public final void k(Q q6) {
        this.f14442s.set(q6);
        this.f14447x.set(true);
        t();
    }

    public final void onAdClicked() {
        Object obj;
        if (!((Boolean) r.f3035d.f3038c.a(H7.wa)).booleanValue() && (obj = this.f14441r.get()) != null) {
            try {
                ((C0172x) obj).p();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void onAppEvent(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f14446w     // Catch:{ all -> 0x0039 }
            boolean r0 = r0.get()     // Catch:{ all -> 0x0039 }
            if (r0 == 0) goto L_0x003d
            java.util.concurrent.ArrayBlockingQueue r0 = r3.f14440A     // Catch:{ all -> 0x0039 }
            android.util.Pair r1 = new android.util.Pair     // Catch:{ all -> 0x0039 }
            r1.<init>(r4, r5)     // Catch:{ all -> 0x0039 }
            boolean r0 = r0.offer(r1)     // Catch:{ all -> 0x0039 }
            if (r0 != 0) goto L_0x003b
            java.lang.String r0 = "The queue for app events is full, dropping the new event."
            Q1.j.d(r0)     // Catch:{ all -> 0x0039 }
            com.google.android.gms.internal.ads.Yk r0 = r3.f14449z     // Catch:{ all -> 0x0039 }
            if (r0 == 0) goto L_0x003b
            com.google.android.gms.internal.ads.Vb r0 = r0.a()     // Catch:{ all -> 0x0039 }
            java.lang.String r1 = "action"
            java.lang.String r2 = "dae_action"
            r0.l(r1, r2)     // Catch:{ all -> 0x0039 }
            java.lang.String r1 = "dae_name"
            r0.l(r1, r4)     // Catch:{ all -> 0x0039 }
            java.lang.String r4 = "dae_data"
            r0.l(r4, r5)     // Catch:{ all -> 0x0039 }
            r0.s()     // Catch:{ all -> 0x0039 }
            monitor-exit(r3)
            return
        L_0x0039:
            r4 = move-exception
            goto L_0x005b
        L_0x003b:
            monitor-exit(r3)
            return
        L_0x003d:
            java.util.concurrent.atomic.AtomicReference r0 = r3.f14442s     // Catch:{ all -> 0x0039 }
            java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x0039 }
            if (r0 != 0) goto L_0x0046
            goto L_0x0059
        L_0x0046:
            M1.Q r0 = (M1.Q) r0     // Catch:{ RemoteException -> 0x0053, NullPointerException -> 0x004c }
            r0.r2(r4, r5)     // Catch:{ RemoteException -> 0x0053, NullPointerException -> 0x004c }
            goto L_0x0059
        L_0x004c:
            r4 = move-exception
            java.lang.String r5 = "NullPointerException occurs when invoking a method from a delegating listener."
            Q1.j.j(r5, r4)     // Catch:{ all -> 0x0039 }
            goto L_0x0059
        L_0x0053:
            r4 = move-exception
            java.lang.String r5 = "#007 Could not call remote method."
            Q1.j.k(r5, r4)     // Catch:{ all -> 0x0039 }
        L_0x0059:
            monitor-exit(r3)
            return
        L_0x005b:
            monitor-exit(r3)     // Catch:{ all -> 0x0039 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1217ho.onAppEvent(java.lang.String, java.lang.String):void");
    }

    public final void p() {
        Object obj = this.f14441r.get();
        if (obj != null) {
            try {
                ((C0172x) obj).i();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        AtomicReference atomicReference = this.f14445v;
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((W) obj2).c();
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
        Object obj3 = atomicReference.get();
        if (obj3 != null) {
            try {
                ((W) obj3).b();
            } catch (RemoteException e9) {
                j.k("#007 Could not call remote method.", e9);
            } catch (NullPointerException e10) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e10);
            }
        }
    }

    public final void r() {
        Object obj = this.f14441r.get();
        if (obj != null) {
            try {
                ((C0172x) obj).g();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    public final void t() {
        if (this.f14447x.get() && this.f14448y.get()) {
            ArrayBlockingQueue arrayBlockingQueue = this.f14440A;
            Iterator it = arrayBlockingQueue.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object obj = this.f14442s.get();
                if (obj != null) {
                    try {
                        ((Q) obj).r2((String) pair.first, (String) pair.second);
                    } catch (RemoteException e4) {
                        j.k("#007 Could not call remote method.", e4);
                    } catch (NullPointerException e6) {
                        j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
                    }
                }
            }
            arrayBlockingQueue.clear();
            this.f14446w.set(false);
        }
    }

    public final void u() {
        Object obj = this.f14441r.get();
        if (obj != null) {
            try {
                ((C0172x) obj).k();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    public final void v() {
        C7.t(this.f14441r, new Fi(16, (byte) 0));
    }

    public final void B(C1642rc rcVar, String str, String str2) {
    }
}
