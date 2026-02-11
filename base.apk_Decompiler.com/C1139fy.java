package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.fy  reason: case insensitive filesystem */
public abstract class C1139fy {

    /* renamed from: a  reason: collision with root package name */
    public static final Iy f14226a = new Iy(Mx.class, new Sx(15));

    /* renamed from: b  reason: collision with root package name */
    public static final Fy f14227b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1489ny f14228c = new C1489ny(Lx.class, new Sx(17));

    /* renamed from: d  reason: collision with root package name */
    public static final C1401ly f14229d;

    static {
        C0932bB b6 = C0963bz.b("type.googleapis.com/google.crypto.tink.XAesGcmKey");
        f14227b = new Fy(b6, new Sx(16));
        f14229d = new C1401ly(b6, new Sx(18));
    }

    public static C1400lx a(HA ha) {
        int ordinal = ha.ordinal();
        if (ordinal == 1) {
            return C1400lx.f15144i;
        }
        if (ordinal == 3) {
            return C1400lx.j;
        }
        throw new GeneralSecurityException(C2477s.c(ha.a(), "Unable to parse OutputPrefixType: "));
    }

    public static HA b(C1400lx lxVar) {
        if (lxVar.equals(C1400lx.f15144i)) {
            return HA.TINK;
        }
        if (lxVar.equals(C1400lx.j)) {
            return HA.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(lxVar.f15146b));
    }
}
