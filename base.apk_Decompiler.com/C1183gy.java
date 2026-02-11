package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.gy  reason: case insensitive filesystem */
public abstract class C1183gy {

    /* renamed from: a  reason: collision with root package name */
    public static final Iy f14343a = new Iy(Px.class, new Sx(19));

    /* renamed from: b  reason: collision with root package name */
    public static final Fy f14344b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1489ny f14345c = new C1489ny(Nx.class, new Sx(21));

    /* renamed from: d  reason: collision with root package name */
    public static final C1401ly f14346d;

    static {
        C0932bB b6 = C0963bz.b("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        f14344b = new Fy(b6, new Sx(20));
        f14346d = new C1401ly(b6, new Sx(22));
    }

    public static C1576px a(HA ha) {
        int ordinal = ha.ordinal();
        if (ordinal == 1) {
            return C1576px.f16009y;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return C1576px.f16003A;
            }
            if (ordinal != 4) {
                throw new GeneralSecurityException(C2477s.c(ha.a(), "Unable to parse OutputPrefixType: "));
            }
        }
        return C1576px.f16010z;
    }

    public static HA b(C1576px pxVar) {
        if (C1576px.f16009y.equals(pxVar)) {
            return HA.TINK;
        }
        if (C1576px.f16010z.equals(pxVar)) {
            return HA.CRUNCHY;
        }
        if (C1576px.f16003A.equals(pxVar)) {
            return HA.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(pxVar.f16012s));
    }
}
