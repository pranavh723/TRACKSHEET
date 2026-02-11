package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import n.C2477s;

public abstract class Tx {

    /* renamed from: a  reason: collision with root package name */
    public static final Iy f12052a = new Iy(C1620qx.class, new Yw(29));

    /* renamed from: b  reason: collision with root package name */
    public static final Fy f12053b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1489ny f12054c = new C1489ny(C1488nx.class, new Sx(1));

    /* renamed from: d  reason: collision with root package name */
    public static final C1401ly f12055d;

    static {
        C0932bB b6 = C0963bz.b("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f12053b = new Fy(b6, new Sx(0));
        f12055d = new C1401ly(b6, new Sx(2));
    }

    public static C1576px a(HA ha) {
        int ordinal = ha.ordinal();
        if (ordinal == 1) {
            return C1576px.f16004t;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return C1576px.f16006v;
            }
            if (ordinal != 4) {
                throw new GeneralSecurityException(C2477s.c(ha.a(), "Unable to parse OutputPrefixType: "));
            }
        }
        return C1576px.f16005u;
    }

    public static HA b(C1576px pxVar) {
        if (C1576px.f16004t.equals(pxVar)) {
            return HA.TINK;
        }
        if (C1576px.f16005u.equals(pxVar)) {
            return HA.CRUNCHY;
        }
        if (C1576px.f16006v.equals(pxVar)) {
            return HA.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(pxVar)));
    }
}
