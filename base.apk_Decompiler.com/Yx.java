package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import n.C2477s;

public abstract class Yx {

    /* renamed from: a  reason: collision with root package name */
    public static final Iy f12983a = new Iy(Bx.class, new Sx(11));

    /* renamed from: b  reason: collision with root package name */
    public static final Fy f12984b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1489ny f12985c = new C1489ny(C1971yx.class, new Sx(13));

    /* renamed from: d  reason: collision with root package name */
    public static final C1401ly f12986d;

    static {
        C0932bB b6 = C0963bz.b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        f12984b = new Fy(b6, new Sx(12));
        f12986d = new C1401ly(b6, new Sx(14));
    }

    public static C1400lx a(HA ha) {
        int ordinal = ha.ordinal();
        if (ordinal == 1) {
            return C1400lx.f15141f;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return C1400lx.f15143h;
            }
            if (ordinal != 4) {
                throw new GeneralSecurityException(C2477s.c(ha.a(), "Unable to parse OutputPrefixType: "));
            }
        }
        return C1400lx.f15142g;
    }

    public static HA b(C1400lx lxVar) {
        if (C1400lx.f15141f.equals(lxVar)) {
            return HA.TINK;
        }
        if (C1400lx.f15142g.equals(lxVar)) {
            return HA.CRUNCHY;
        }
        if (C1400lx.f15143h.equals(lxVar)) {
            return HA.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(lxVar.f15146b));
    }
}
