package com.google.android.gms.internal.ads;

import M1.r;
import Q1.j;
import android.os.RemoteException;
import f2.C2267b;

/* renamed from: com.google.android.gms.internal.ads.am  reason: case insensitive filesystem */
public final class C0906am extends Yl {

    /* renamed from: x  reason: collision with root package name */
    public String f13297x;

    /* renamed from: y  reason: collision with root package name */
    public int f13298y;

    public final void N(C2267b bVar) {
        j.d("Cannot connect to remote service, fallback to local instance.");
        this.f12932r.c(new Ll(1));
    }

    public final void R() {
        C1291jc jcVar;
        C1291jc jcVar2;
        synchronized (this.f12933s) {
            try {
                if (!this.f12935u) {
                    this.f12935u = true;
                    int i6 = this.f13298y;
                    if (i6 == 2) {
                        C1161gc gcVar = (C1161gc) this.f12937w.t();
                        C1423mc mcVar = this.f12936v;
                        if (((Boolean) r.f3035d.f3038c.a(H7.Cc)).booleanValue()) {
                            jcVar2 = new Xl(this.f12932r, this.f12936v);
                        } else {
                            jcVar2 = new Wl(this);
                        }
                        gcVar.x2(mcVar, jcVar2);
                    } else if (i6 == 3) {
                        C1161gc gcVar2 = (C1161gc) this.f12937w.t();
                        String str = this.f13297x;
                        if (((Boolean) r.f3035d.f3038c.a(H7.Cc)).booleanValue()) {
                            jcVar = new Xl(this.f12932r, this.f12936v);
                        } else {
                            jcVar = new Wl(this);
                        }
                        gcVar2.f1(str, jcVar);
                    } else {
                        this.f12932r.c(new Ll(1));
                    }
                }
            } catch (RemoteException | IllegalArgumentException unused) {
                this.f12932r.c(new Ll(1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
