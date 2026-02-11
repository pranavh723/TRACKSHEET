package com.google.android.gms.internal.ads;

import M1.C0156o0;
import M1.C0171w0;
import M1.f1;
import Q1.j;
import Z1.a;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.gq  reason: case insensitive filesystem */
public final class C1175gq implements a, Lh, C1911xh, C1779uh, Bh, Th, Wp, Ci {

    /* renamed from: r  reason: collision with root package name */
    public final Oq f14312r;

    /* renamed from: s  reason: collision with root package name */
    public final AtomicReference f14313s = new AtomicReference();

    /* renamed from: t  reason: collision with root package name */
    public final AtomicReference f14314t = new AtomicReference();

    /* renamed from: u  reason: collision with root package name */
    public final AtomicReference f14315u = new AtomicReference();

    /* renamed from: v  reason: collision with root package name */
    public final AtomicReference f14316v = new AtomicReference();

    /* renamed from: w  reason: collision with root package name */
    public final AtomicReference f14317w = new AtomicReference();

    /* renamed from: x  reason: collision with root package name */
    public final AtomicReference f14318x = new AtomicReference();

    /* renamed from: y  reason: collision with root package name */
    public final AtomicReference f14319y = new AtomicReference();

    /* renamed from: z  reason: collision with root package name */
    public final C1175gq f14320z = null;

    public C1175gq(Oq oq) {
        this.f14312r = oq;
    }

    public final void A() {
        C1175gq gqVar = this.f14320z;
        if (gqVar != null) {
            gqVar.A();
        } else {
            C7.t(this.f14315u, new Fi(22, (byte) 0));
        }
    }

    public final void B(C1642rc rcVar, String str, String str2) {
        C1175gq gqVar = this.f14320z;
        if (gqVar != null) {
            gqVar.B(rcVar, str, str2);
            return;
        }
        Object obj = this.f14315u.get();
        String str3 = rcVar.f16239r;
        int i6 = rcVar.f16240s;
        if (obj != null) {
            try {
                ((C0751Ic) obj).E2(new C0814Rc(str3, i6));
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj2 = this.f14317w.get();
        if (obj2 != null) {
            try {
                C0786Nc nc = (C0786Nc) obj2;
                C0814Rc rc = new C0814Rc(str3, i6);
                Parcel R6 = nc.R();
                F5.e(R6, rc);
                R6.writeString(str);
                R6.writeString(str2);
                nc.U2(R6, 2);
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
        Object obj3 = this.f14316v.get();
        if (obj3 != null) {
            try {
                C1818vc vcVar = (C1818vc) obj3;
                Parcel R7 = vcVar.R();
                F5.e(R7, rcVar);
                vcVar.U2(R7, 5);
            } catch (RemoteException e9) {
                j.k("#007 Could not call remote method.", e9);
            } catch (NullPointerException e10) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e10);
            }
        }
        Object obj4 = this.f14318x.get();
        if (obj4 != null) {
            try {
                C1774uc ucVar = (C1774uc) obj4;
                Parcel R8 = ucVar.R();
                F5.e(R8, rcVar);
                R8.writeString(str);
                R8.writeString(str2);
                ucVar.U2(R8, 2);
            } catch (RemoteException e11) {
                j.k("#007 Could not call remote method.", e11);
            } catch (NullPointerException e12) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e12);
            }
        }
    }

    public final void O(C0171w0 w0Var) {
        C1175gq gqVar = this.f14320z;
        if (gqVar != null) {
            gqVar.O(w0Var);
            return;
        }
        AtomicReference atomicReference = this.f14314t;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((C0779Mc) obj).q(w0Var);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj2 = atomicReference.get();
        int i6 = w0Var.f3040r;
        if (obj2 != null) {
            try {
                ((C0779Mc) obj2).y(i6);
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
        Object obj3 = this.f14316v.get();
        if (obj3 != null) {
            try {
                C1818vc vcVar = (C1818vc) obj3;
                Parcel R6 = vcVar.R();
                R6.writeInt(i6);
                vcVar.U2(R6, 7);
            } catch (RemoteException e9) {
                j.k("#007 Could not call remote method.", e9);
            } catch (NullPointerException e10) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e10);
            }
        }
    }

    public final void a() {
        C1175gq gqVar = this.f14320z;
        if (gqVar != null) {
            gqVar.a();
            return;
        }
        Sn sn = this.f14312r.f11255a;
        if (sn != null) {
            PG pg = (PG) sn.f11889s;
            synchronized (pg) {
                pg.f11366r = 1;
                pg.e();
            }
        }
        Object obj = this.f14315u.get();
        if (obj != null) {
            try {
                ((C0751Ic) obj).f();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj2 = this.f14316v.get();
        if (obj2 != null) {
            try {
                C1818vc vcVar = (C1818vc) obj2;
                vcVar.U2(vcVar.R(), 4);
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
    }

    public final void b() {
        C1175gq gqVar = this.f14320z;
        if (gqVar != null) {
            gqVar.b();
            return;
        }
        Object obj = this.f14316v.get();
        if (obj != null) {
            try {
                C1818vc vcVar = (C1818vc) obj;
                vcVar.U2(vcVar.R(), 8);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    public final void c() {
        C1175gq gqVar = this.f14320z;
        if (gqVar != null) {
            gqVar.c();
            return;
        }
        Object obj = this.f14316v.get();
        if (obj != null) {
            try {
                C1818vc vcVar = (C1818vc) obj;
                vcVar.U2(vcVar.R(), 3);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    public final void e(f1 f1Var) {
        C1175gq gqVar = this.f14320z;
        if (gqVar != null) {
            gqVar.e(f1Var);
            return;
        }
        Object obj = this.f14319y.get();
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
        C1175gq gqVar = this.f14320z;
        if (gqVar != null) {
            gqVar.h(w0Var);
            return;
        }
        AtomicReference atomicReference = this.f14315u;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((C0751Ic) obj).D3(w0Var);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((C0751Ic) obj2).k0(w0Var.f3040r);
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
    }

    public final void j0() {
        C1175gq gqVar = this.f14320z;
        if (gqVar != null) {
            gqVar.j0();
            return;
        }
        Object obj = this.f14314t.get();
        if (obj != null) {
            try {
                ((C0779Mc) obj).f();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj2 = this.f14316v.get();
        if (obj2 != null) {
            try {
                C1818vc vcVar = (C1818vc) obj2;
                vcVar.U2(vcVar.R(), 1);
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
    }

    public final void onAdMetadataChanged() {
        C1175gq gqVar = this.f14320z;
        if (gqVar != null) {
            gqVar.onAdMetadataChanged();
        } else {
            C7.t(this.f14313s, new Fi(21, (byte) 0));
        }
    }

    public final void p() {
        C1175gq gqVar = this.f14320z;
        if (gqVar != null) {
            gqVar.p();
            return;
        }
        AtomicReference atomicReference = this.f14315u;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((C0751Ic) obj).i();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj2 = this.f14316v.get();
        if (obj2 != null) {
            try {
                C1818vc vcVar = (C1818vc) obj2;
                vcVar.U2(vcVar.R(), 2);
            } catch (RemoteException e7) {
                j.k("#007 Could not call remote method.", e7);
            } catch (NullPointerException e8) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e8);
            }
        }
        Object obj3 = atomicReference.get();
        if (obj3 != null) {
            try {
                ((C0751Ic) obj3).c();
            } catch (RemoteException e9) {
                j.k("#007 Could not call remote method.", e9);
            } catch (NullPointerException e10) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e10);
            }
        }
    }

    public final void r() {
        C1175gq gqVar = this.f14320z;
        if (gqVar != null) {
            gqVar.r();
            return;
        }
        Object obj = this.f14316v.get();
        if (obj != null) {
            try {
                C1818vc vcVar = (C1818vc) obj;
                vcVar.U2(vcVar.R(), 6);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    public final void u() {
    }
}
