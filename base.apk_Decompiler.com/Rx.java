package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import n.C2477s;

public abstract class Rx {

    /* renamed from: a  reason: collision with root package name */
    public static final Iy f11689a = new Iy(C1444mx.class, new Yw(25));

    /* renamed from: b  reason: collision with root package name */
    public static final Fy f11690b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1489ny f11691c = new C1489ny(C1182gx.class, new Yw(27));

    /* renamed from: d  reason: collision with root package name */
    public static final C1401ly f11692d;

    static {
        C0932bB b6 = C0963bz.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        f11690b = new Fy(b6, new Yw(26));
        f11692d = new C1401ly(b6, new Yw(28));
    }

    public static C1356kx a(C1020dA dAVar) {
        int ordinal = dAVar.ordinal();
        if (ordinal == 1) {
            return C1356kx.f14915t;
        }
        if (ordinal == 2) {
            return C1356kx.f14918w;
        }
        if (ordinal == 3) {
            return C1356kx.f14917v;
        }
        if (ordinal == 4) {
            return C1356kx.f14919x;
        }
        if (ordinal == 5) {
            return C1356kx.f14916u;
        }
        throw new GeneralSecurityException(C2477s.c(dAVar.a(), "Unable to parse HashType: "));
    }

    public static C1400lx b(HA ha) {
        int ordinal = ha.ordinal();
        if (ordinal == 1) {
            return C1400lx.f15138c;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return C1400lx.f15140e;
            }
            if (ordinal != 4) {
                throw new GeneralSecurityException(C2477s.c(ha.a(), "Unable to parse OutputPrefixType: "));
            }
        }
        return C1400lx.f15139d;
    }

    public static C1282jA c(C1444mx mxVar) {
        C1020dA dAVar;
        C1240iA y2 = C1282jA.y();
        int i6 = mxVar.f15316d;
        y2.d();
        ((C1282jA) y2.f17338s).zzd = i6;
        C1356kx kxVar = C1356kx.f14915t;
        C1356kx kxVar2 = mxVar.f15318f;
        if (kxVar.equals(kxVar2)) {
            dAVar = C1020dA.SHA1;
        } else if (C1356kx.f14916u.equals(kxVar2)) {
            dAVar = C1020dA.SHA224;
        } else if (C1356kx.f14917v.equals(kxVar2)) {
            dAVar = C1020dA.SHA256;
        } else if (C1356kx.f14918w.equals(kxVar2)) {
            dAVar = C1020dA.SHA384;
        } else if (C1356kx.f14919x.equals(kxVar2)) {
            dAVar = C1020dA.SHA512;
        } else {
            throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(kxVar2)));
        }
        y2.d();
        ((C1282jA) y2.f17338s).zzc = dAVar.a();
        return (C1282jA) y2.b();
    }

    public static HA d(C1400lx lxVar) {
        if (C1400lx.f15138c.equals(lxVar)) {
            return HA.TINK;
        }
        if (C1400lx.f15139d.equals(lxVar)) {
            return HA.CRUNCHY;
        }
        if (C1400lx.f15140e.equals(lxVar)) {
            return HA.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(lxVar)));
    }
}
