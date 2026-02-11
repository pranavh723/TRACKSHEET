package com.google.android.gms.internal.ads;

import A.d;
import X2.K;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

public final class Dy {

    /* renamed from: b  reason: collision with root package name */
    public static final Dy f9403b;

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f9404a = new AtomicReference(new C0919az(new K(1)));

    static {
        try {
            Dy dy = new Dy();
            dy.f(new C1489ny(C1708sy.class, new Sx(24)));
            f9403b = dy;
        } catch (Exception e4) {
            throw new RuntimeException(e4);
        }
    }

    public final I7 a(Ty ty) {
        C0919az azVar = (C0919az) this.f9404a.get();
        azVar.getClass();
        Yy yy = new Yy(Ty.class, ty.f12057b);
        HashMap hashMap = azVar.f13330b;
        if (hashMap.containsKey(yy)) {
            return ((C1401ly) hashMap.get(yy)).f15148b.h(ty);
        }
        throw new GeneralSecurityException(d.k("No Key Parser for requested key type ", yy.toString(), " available"));
    }

    public final Rw b(Uy uy) {
        C0919az azVar = (C0919az) this.f9404a.get();
        azVar.getClass();
        Yy yy = new Yy(Uy.class, uy.f12318a);
        HashMap hashMap = azVar.f13332d;
        if (hashMap.containsKey(yy)) {
            return ((Fy) hashMap.get(yy)).f9688b.g(uy);
        }
        throw new GeneralSecurityException(d.k("No Parameters Parser for requested key type ", yy.toString(), " available"));
    }

    public final Xy c(I7 i7) {
        C0919az azVar = (C0919az) this.f9404a.get();
        azVar.getClass();
        Zy zy = new Zy(i7.getClass(), Ty.class);
        HashMap hashMap = azVar.f13329a;
        if (hashMap.containsKey(zy)) {
            return ((C1489ny) hashMap.get(zy)).f15471b.b(i7);
        }
        throw new GeneralSecurityException(d.k("No Key serializer for ", zy.toString(), " available"));
    }

    public final Xy d(Rw rw) {
        C0919az azVar = (C0919az) this.f9404a.get();
        azVar.getClass();
        Zy zy = new Zy(rw.getClass(), Uy.class);
        HashMap hashMap = azVar.f13331c;
        if (hashMap.containsKey(zy)) {
            return ((Iy) hashMap.get(zy)).f10381b.d(rw);
        }
        throw new GeneralSecurityException(d.k("No Key Format serializer for ", zy.toString(), " available"));
    }

    public final synchronized void e(C1401ly lyVar) {
        K k5 = new K((C0919az) this.f9404a.get());
        k5.e(lyVar);
        this.f9404a.set(new C0919az(k5));
    }

    public final synchronized void f(C1489ny nyVar) {
        K k5 = new K((C0919az) this.f9404a.get());
        k5.f(nyVar);
        this.f9404a.set(new C0919az(k5));
    }

    public final synchronized void g(Fy fy) {
        K k5 = new K((C0919az) this.f9404a.get());
        k5.g(fy);
        this.f9404a.set(new C0919az(k5));
    }

    public final synchronized void h(Iy iy) {
        K k5 = new K((C0919az) this.f9404a.get());
        k5.h(iy);
        this.f9404a.set(new C0919az(k5));
    }
}
