package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import N2.c;
import Q1.j;
import android.content.Context;
import android.os.RemoteException;
import f2.C2267b;

public final class Vl extends Yl {

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ int f12465x;

    /* renamed from: y  reason: collision with root package name */
    public final Context f12466y;

    /* renamed from: z  reason: collision with root package name */
    public final C1838vw f12467z;

    public Vl(Context context, C1838vw vwVar, int i6) {
        this.f12465x = i6;
        switch (i6) {
            case 1:
                this.f12466y = context;
                this.f12467z = vwVar;
                this.f12937w = new C1629r6(context, m.f2706B.f2725s.f(), (Yl) this, (Yl) this);
                return;
            default:
                this.f12466y = context;
                this.f12467z = vwVar;
                this.f12937w = new C1629r6(context, m.f2706B.f2725s.f(), (Yl) this, (Yl) this);
                return;
        }
    }

    public void N(C2267b bVar) {
        switch (this.f12465x) {
            case 0:
                j.d("Cannot connect to remote service, fallback to local instance.");
                this.f12932r.c(new Ll(1));
                return;
            default:
                super.N(bVar);
                return;
        }
    }

    public final void R() {
        C1291jc jcVar;
        C1291jc jcVar2;
        switch (this.f12465x) {
            case 0:
                synchronized (this.f12933s) {
                    try {
                        if (!this.f12935u) {
                            this.f12935u = true;
                            C1161gc gcVar = (C1161gc) this.f12937w.t();
                            C1423mc mcVar = this.f12936v;
                            if (((Boolean) r.f3035d.f3038c.a(H7.Cc)).booleanValue()) {
                                jcVar = new Xl(this.f12932r, this.f12936v);
                            } else {
                                jcVar = new Wl(this);
                            }
                            gcVar.Y1(mcVar, jcVar);
                        }
                    } catch (RemoteException | IllegalArgumentException unused) {
                        this.f12932r.c(new Ll(1));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                synchronized (this.f12933s) {
                    try {
                        if (!this.f12935u) {
                            this.f12935u = true;
                            C1161gc gcVar2 = (C1161gc) this.f12937w.t();
                            C1423mc mcVar2 = this.f12936v;
                            if (((Boolean) r.f3035d.f3038c.a(H7.Cc)).booleanValue()) {
                                jcVar2 = new Xl(this.f12932r, this.f12936v);
                            } else {
                                jcVar2 = new Wl(this);
                            }
                            gcVar2.k1(mcVar2, jcVar2);
                        }
                    } catch (RemoteException | IllegalArgumentException unused2) {
                        this.f12932r.c(new Ll(1));
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }

    public c c(C1423mc mcVar) {
        synchronized (this.f12933s) {
            try {
                if (this.f12934t) {
                    C0731Fd fd = this.f12932r;
                    return fd;
                }
                this.f12934t = true;
                this.f12936v = mcVar;
                this.f12937w.n();
                C0731Fd fd2 = this.f12932r;
                fd2.f9630r.a(new Tl(2, (Object) this), C0724Ed.f9487g);
                Yl.b(this.f12466y, this.f12932r, this.f12467z);
                C0731Fd fd3 = this.f12932r;
                return fd3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
