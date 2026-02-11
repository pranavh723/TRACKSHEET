package com.google.android.gms.internal.ads;

import P1.F;
import Q2.m;
import i2.y;

/* renamed from: com.google.android.gms.internal.ads.ra  reason: case insensitive filesystem */
public final class C1640ra extends m {

    /* renamed from: c  reason: collision with root package name */
    public final Object f16234c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public boolean f16235d = false;

    /* renamed from: e  reason: collision with root package name */
    public int f16236e = 0;

    public final C1553pa l() {
        boolean z3;
        C1553pa paVar = new C1553pa(this);
        F.m("createNewReference: Trying to acquire lock");
        synchronized (this.f16234c) {
            F.m("createNewReference: Lock acquired");
            k(new C1528ot(8, (Object) paVar), new C1747tt(7, paVar));
            if (this.f16236e >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            y.k(z3);
            this.f16236e++;
        }
        F.m("createNewReference: Lock released");
        return paVar;
    }

    public final void m() {
        boolean z3;
        F.m("markAsDestroyable: Trying to acquire lock");
        synchronized (this.f16234c) {
            F.m("markAsDestroyable: Lock acquired");
            if (this.f16236e >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            y.k(z3);
            F.m("Releasing root reference. JS Engine will be destroyed once other references are released.");
            this.f16235d = true;
            n();
        }
        F.m("markAsDestroyable: Lock released");
    }

    public final void n() {
        boolean z3;
        F.m("maybeDestroy: Trying to acquire lock");
        synchronized (this.f16234c) {
            try {
                F.m("maybeDestroy: Lock acquired");
                if (this.f16236e >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                y.k(z3);
                if (!this.f16235d || this.f16236e != 0) {
                    F.m("There are still references to the engine. Not destroying.");
                } else {
                    F.m("No reference is left (including root). Cleaning up engine.");
                    k(new C1509oa(1), new C1509oa(15));
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        F.m("maybeDestroy: Lock released");
    }

    public final void o() {
        boolean z3;
        F.m("releaseOneReference: Trying to acquire lock");
        synchronized (this.f16234c) {
            F.m("releaseOneReference: Lock acquired");
            if (this.f16236e > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            y.k(z3);
            F.m("Releasing 1 reference for JS Engine");
            this.f16236e--;
            n();
        }
        F.m("releaseOneReference: Lock released");
    }
}
