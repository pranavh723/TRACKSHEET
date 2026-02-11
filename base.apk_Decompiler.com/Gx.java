package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import n.C2477s;

public abstract class Gx {

    /* renamed from: a  reason: collision with root package name */
    public static final Iy f9809a = new Iy(Fx.class, new Yw(15));

    /* renamed from: b  reason: collision with root package name */
    public static final Fy f9810b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1489ny f9811c = new C1489ny(Ex.class, new Yw(17));

    /* renamed from: d  reason: collision with root package name */
    public static final C1401ly f9812d;

    static {
        C0932bB b6 = C0963bz.b("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        f9810b = new Fy(b6, new Yw(16));
        f9812d = new C1401ly(b6, new Yw(18));
    }

    public static C1576px a(HA ha) {
        int ordinal = ha.ordinal();
        if (ordinal == 1) {
            return C1576px.f16007w;
        }
        if (ordinal == 3) {
            return C1576px.f16008x;
        }
        throw new GeneralSecurityException(C2477s.c(ha.a(), "Unable to parse OutputPrefixType: "));
    }

    public static HA b(C1576px pxVar) {
        if (C1576px.f16007w.equals(pxVar)) {
            return HA.TINK;
        }
        if (C1576px.f16008x.equals(pxVar)) {
            return HA.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(pxVar.f16012s));
    }
}
