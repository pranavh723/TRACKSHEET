package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import n.C2477s;

public abstract class Wx {

    /* renamed from: a  reason: collision with root package name */
    public static final Iy f12655a = new Iy(C1927xx.class, new Sx(7));

    /* renamed from: b  reason: collision with root package name */
    public static final Fy f12656b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1489ny f12657c = new C1489ny(C1839vx.class, new Sx(9));

    /* renamed from: d  reason: collision with root package name */
    public static final C1401ly f12658d;

    static {
        C0932bB b6 = C0963bz.b("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        f12656b = new Fy(b6, new Sx(8));
        f12658d = new C1401ly(b6, new Sx(10));
    }

    public static C1356kx a(HA ha) {
        int ordinal = ha.ordinal();
        if (ordinal == 1) {
            return C1356kx.f14920y;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return C1356kx.f14912A;
            }
            if (ordinal != 4) {
                throw new GeneralSecurityException(C2477s.c(ha.a(), "Unable to parse OutputPrefixType: "));
            }
        }
        return C1356kx.f14921z;
    }

    public static HA b(C1356kx kxVar) {
        if (C1356kx.f14920y.equals(kxVar)) {
            return HA.TINK;
        }
        if (C1356kx.f14921z.equals(kxVar)) {
            return HA.CRUNCHY;
        }
        if (C1356kx.f14912A.equals(kxVar)) {
            return HA.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(kxVar)));
    }
}
