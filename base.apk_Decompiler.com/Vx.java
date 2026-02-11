package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import n.C2477s;

public abstract class Vx {

    /* renamed from: a  reason: collision with root package name */
    public static final Iy f12486a = new Iy(C1795ux.class, new Sx(3));

    /* renamed from: b  reason: collision with root package name */
    public static final Fy f12487b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1489ny f12488c = new C1489ny(C1707sx.class, new Sx(5));

    /* renamed from: d  reason: collision with root package name */
    public static final C1401ly f12489d;

    static {
        C0932bB b6 = C0963bz.b("type.googleapis.com/google.crypto.tink.AesGcmKey");
        f12487b = new Fy(b6, new Sx(4));
        f12489d = new C1401ly(b6, new Sx(6));
    }

    public static Mw a(HA ha) {
        int ordinal = ha.ordinal();
        if (ordinal == 1) {
            return Mw.f10887w;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return Mw.f10889y;
            }
            if (ordinal != 4) {
                throw new GeneralSecurityException(C2477s.c(ha.a(), "Unable to parse OutputPrefixType: "));
            }
        }
        return Mw.f10888x;
    }

    public static HA b(Mw mw) {
        if (Mw.f10887w.equals(mw)) {
            return HA.TINK;
        }
        if (Mw.f10888x.equals(mw)) {
            return HA.CRUNCHY;
        }
        if (Mw.f10889y.equals(mw)) {
            return HA.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(mw)));
    }
}
