package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.sz  reason: case insensitive filesystem */
public abstract class C1709sz {

    /* renamed from: a  reason: collision with root package name */
    public static final Iy f16666a = new Iy(C1096ez.class, new C1578pz(1));

    /* renamed from: b  reason: collision with root package name */
    public static final Fy f16667b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1489ny f16668c = new C1489ny(C1008cz.class, new C1578pz(3));

    /* renamed from: d  reason: collision with root package name */
    public static final C1401ly f16669d;

    static {
        C0932bB b6 = C0963bz.b("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f16667b = new Fy(b6, new C1578pz(2));
        f16669d = new C1401ly(b6, new C1578pz(4));
    }

    public static Mw a(HA ha) {
        int ordinal = ha.ordinal();
        if (ordinal == 1) {
            return Mw.f10881F;
        }
        if (ordinal == 2) {
            return Mw.f10883H;
        }
        if (ordinal == 3) {
            return Mw.I;
        }
        if (ordinal == 4) {
            return Mw.f10882G;
        }
        throw new GeneralSecurityException(C2477s.c(ha.a(), "Unable to parse OutputPrefixType: "));
    }

    public static HA b(Mw mw) {
        if (Mw.f10881F.equals(mw)) {
            return HA.TINK;
        }
        if (Mw.f10882G.equals(mw)) {
            return HA.CRUNCHY;
        }
        if (Mw.I.equals(mw)) {
            return HA.RAW;
        }
        if (Mw.f10883H.equals(mw)) {
            return HA.LEGACY;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(mw)));
    }
}
