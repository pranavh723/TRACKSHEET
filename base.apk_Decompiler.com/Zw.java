package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public abstract class Zw {

    /* renamed from: a  reason: collision with root package name */
    public static final C1701sr f13123a;

    static {
        Class<Iw> cls = Iw.class;
        try {
            Xr xr = new Xr(4);
            xr.d(C1138fx.f14220b);
            xr.b(new Ny(C1182gx.class, cls, new Yw(0)));
            xr.b(new Ny(C1707sx.class, cls, new Yw(1)));
            xr.b(new Ny(C1839vx.class, cls, new Yw(2)));
            xr.b(new Ny(C1488nx.class, cls, new Yw(3)));
            xr.b(new Ny(C1971yx.class, cls, new Yw(4)));
            xr.b(new Ny(Nx.class, cls, new Yw(5)));
            xr.b(new Ny(Lx.class, cls, new Yw(6)));
            f13123a = new C1701sr(4, (Object) new Qy(xr));
        } catch (GeneralSecurityException e4) {
            throw new IllegalStateException(e4);
        }
    }

    public static C1701sr a() {
        if (!C1269iy.a()) {
            return f13123a;
        }
        throw new GeneralSecurityException("Cannot use non-FIPS-compliant AeadConfigurationV0 in FIPS mode");
    }
}
