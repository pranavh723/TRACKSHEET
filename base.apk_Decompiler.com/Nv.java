package com.google.android.gms.internal.ads;

public final class Nv extends C7 {
    public final Rv C(Sv sv) {
        Rv rv;
        Rv rv2 = Rv.f11686c;
        synchronized (sv) {
            rv = sv.f11917t;
            if (rv != rv2) {
                sv.f11917t = rv2;
            }
        }
        return rv;
    }

    public final void Q(Rv rv, Rv rv2) {
        rv.f11688b = rv2;
    }

    public final void U(Rv rv, Thread thread) {
        rv.f11687a = thread;
    }

    public final boolean e0(Sv sv, Lv lv, Lv lv2) {
        synchronized (sv) {
            try {
                if (sv.f11916s != lv) {
                    return false;
                }
                sv.f11916s = lv2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Lv j(Sv sv) {
        Lv lv;
        Lv lv2 = Lv.f10749d;
        synchronized (sv) {
            lv = sv.f11916s;
            if (lv != lv2) {
                sv.f11916s = lv2;
            }
        }
        return lv;
    }

    public final boolean l0(Sv sv, Object obj, Object obj2) {
        synchronized (sv) {
            try {
                if (sv.f11915r != obj) {
                    return false;
                }
                sv.f11915r = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean r0(Sv sv, Rv rv, Rv rv2) {
        synchronized (sv) {
            try {
                if (sv.f11917t != rv) {
                    return false;
                }
                sv.f11917t = rv2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
