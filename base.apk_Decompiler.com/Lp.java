package com.google.android.gms.internal.ads;

import M1.C0156o0;
import M1.C0171w0;
import M1.f1;
import O1.m;
import Q1.j;
import android.os.RemoteException;
import androidx.fragment.app.C0564w;
import java.util.concurrent.atomic.AtomicReference;

public final class Lp implements C1911xh, Qh, Wp, m, Th, Bh, Ci {

    /* renamed from: r  reason: collision with root package name */
    public final Oq f10732r;

    /* renamed from: s  reason: collision with root package name */
    public final AtomicReference f10733s = new AtomicReference();

    /* renamed from: t  reason: collision with root package name */
    public final AtomicReference f10734t = new AtomicReference();

    /* renamed from: u  reason: collision with root package name */
    public final AtomicReference f10735u = new AtomicReference();

    /* renamed from: v  reason: collision with root package name */
    public final AtomicReference f10736v = new AtomicReference();

    /* renamed from: w  reason: collision with root package name */
    public final AtomicReference f10737w = new AtomicReference();

    /* renamed from: x  reason: collision with root package name */
    public final AtomicReference f10738x = new AtomicReference();

    /* renamed from: y  reason: collision with root package name */
    public Lp f10739y = null;

    public Lp(Oq oq) {
        this.f10732r = oq;
    }

    public final void A() {
        Lp lp = this.f10739y;
        if (lp != null) {
            lp.A();
            return;
        }
        Object obj = this.f10735u.get();
        if (obj != null) {
            try {
                ((C1366l6) obj).r();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    public final void F3() {
    }

    public final void L1() {
    }

    public final void O(C0171w0 w0Var) {
        Lp lp = this.f10739y;
        if (lp != null) {
            lp.O(w0Var);
            return;
        }
        AtomicReference atomicReference = this.f10733s;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((C1278j6) obj).U0(w0Var);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((C1278j6) obj2).A(w0Var.f3040r);
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
    }

    public final void R(int i6) {
        Lp lp = this.f10739y;
        if (lp != null) {
            lp.R(i6);
            return;
        }
        Object obj = this.f10737w.get();
        if (obj != null) {
            try {
                ((m) obj).R(i6);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    public final void a() {
        Lp lp = this.f10739y;
        if (lp != null) {
            lp.a();
            return;
        }
        Sn sn = this.f10732r.f11255a;
        if (sn != null) {
            PG pg = (PG) sn.f11889s;
            synchronized (pg) {
                pg.f11366r = 1;
                pg.e();
            }
        }
        Object obj = this.f10734t.get();
        if (obj != null) {
            try {
                C0564w.s(obj);
                throw null;
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj2 = this.f10735u.get();
        if (obj2 != null) {
            try {
                ((C1366l6) obj2).p();
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
    }

    public final void b(C1646rg rgVar) {
        Lp lp = this.f10739y;
        if (lp != null) {
            lp.b(rgVar);
            return;
        }
        Object obj = this.f10733s.get();
        if (obj != null) {
            try {
                ((C1278j6) obj).l2(rgVar);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    public final void e(f1 f1Var) {
        Lp lp = this.f10739y;
        if (lp != null) {
            lp.e(f1Var);
            return;
        }
        Object obj = this.f10738x.get();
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

    public final void f() {
        Lp lp = this.f10739y;
        if (lp != null) {
            lp.f();
        } else {
            C7.t(this.f10736v, new Fi(18, (byte) 0));
        }
    }

    public final void h(C0171w0 w0Var) {
        Lp lp = this.f10739y;
        if (lp != null) {
            lp.h(w0Var);
            return;
        }
        Object obj = this.f10735u.get();
        if (obj != null) {
            try {
                ((C1366l6) obj).J(w0Var);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    public final void j2() {
        Lp lp = this.f10739y;
        if (lp != null) {
            lp.j2();
        } else {
            C7.t(this.f10737w, new Fi(17, (byte) 0));
        }
    }

    public final void p3() {
        Lp lp = this.f10739y;
        if (lp != null) {
            lp.p3();
            return;
        }
        Object obj = this.f10737w.get();
        if (obj != null) {
            try {
                ((m) obj).p3();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        AtomicReference atomicReference = this.f10735u;
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((C1366l6) obj2).c();
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
        Object obj3 = atomicReference.get();
        if (obj3 != null) {
            try {
                ((C1366l6) obj3).b();
            } catch (RemoteException e9) {
                j.k("#007 Could not call remote method.", e9);
            } catch (NullPointerException e10) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e10);
            }
        }
    }

    public final void q1() {
        Lp lp = this.f10739y;
        if (lp != null) {
            lp.q1();
        } else {
            C7.t(this.f10737w, new Fi(19, (byte) 0));
        }
    }

    public final void u() {
    }
}
