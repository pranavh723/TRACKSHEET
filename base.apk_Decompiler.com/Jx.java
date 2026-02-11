package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import n.C2477s;

public abstract class Jx {

    /* renamed from: a  reason: collision with root package name */
    public static final Iy f10470a = new Iy(Ix.class, new Yw(19));

    /* renamed from: b  reason: collision with root package name */
    public static final Fy f10471b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1489ny f10472c = new C1489ny(Hx.class, new Yw(21));

    /* renamed from: d  reason: collision with root package name */
    public static final C1401ly f10473d;

    static {
        C0932bB b6 = C0963bz.b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        f10471b = new Fy(b6, new Yw(20));
        f10473d = new C1401ly(b6, new Yw(22));
    }

    public static Ix a(GA ga, HA ha) {
        Mw mw;
        C1458nA w6 = C1502oA.w();
        w6.g(ga.w().B());
        w6.h(ga.w().A());
        w6.f(HA.RAW);
        Rw f6 = J7.f(((C1502oA) w6.b()).d());
        boolean z3 = f6 instanceof C1795ux;
        Mw mw2 = Mw.E;
        Mw mw3 = Mw.f10880D;
        Mw mw4 = Mw.f10879C;
        Mw mw5 = Mw.f10877A;
        Mw mw6 = Mw.f10878B;
        Mw mw7 = Mw.f10890z;
        if (z3) {
            mw = mw7;
        } else if (f6 instanceof Bx) {
            mw = mw6;
        } else if (f6 instanceof Px) {
            mw = mw5;
        } else if (f6 instanceof C1444mx) {
            mw = mw4;
        } else if (f6 instanceof C1620qx) {
            mw = mw3;
        } else if (f6 instanceof C1927xx) {
            mw = mw2;
        } else {
            throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(f6.toString()));
        }
        int ordinal = ha.ordinal();
        C1356kx kxVar = C1356kx.f14914C;
        if (ordinal == 1) {
            kxVar = C1356kx.f14913B;
        } else if (ordinal != 3) {
            throw new GeneralSecurityException(C2477s.c(ha.a(), "Unable to parse OutputPrefixType: "));
        }
        String A2 = ga.A();
        C0962bx bxVar = (C0962bx) f6;
        if (A2 == null) {
            throw new GeneralSecurityException("kekUri must be set");
        } else if (bxVar == null) {
            throw new GeneralSecurityException("dekParametersForNewKeys must be set");
        } else if (bxVar.a()) {
            throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
        } else if ((mw.equals(mw7) && (bxVar instanceof C1795ux)) || ((mw.equals(mw6) && (bxVar instanceof Bx)) || ((mw.equals(mw5) && (bxVar instanceof Px)) || ((mw.equals(mw4) && (bxVar instanceof C1444mx)) || ((mw.equals(mw3) && (bxVar instanceof C1620qx)) || (mw.equals(mw2) && (bxVar instanceof C1927xx))))))) {
            return new Ix(kxVar, A2, mw, bxVar);
        } else {
            String valueOf = String.valueOf(bxVar);
            throw new GeneralSecurityException("Cannot use parsing strategy " + mw.f10892s + " when new keys are picked according to " + valueOf + ".");
        }
    }

    public static GA b(Ix ix) {
        byte[] d6 = ((Uy) Dy.f9403b.d(ix.f10379d)).f12319b.d();
        try {
            C1634rB rBVar = C1634rB.f16231a;
            YB yb = YB.f12805c;
            C1502oA y2 = C1502oA.y(d6, C1634rB.f16232b);
            FA x6 = GA.x();
            String str = ix.f10377b;
            x6.d();
            GA.C((GA) x6.f17338s, str);
            x6.d();
            GA.B((GA) x6.f17338s, y2);
            return (GA) x6.b();
        } catch (IB e4) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e4);
        }
    }

    public static HA c(C1356kx kxVar) {
        if (C1356kx.f14913B.equals(kxVar)) {
            return HA.TINK;
        }
        if (C1356kx.f14914C.equals(kxVar)) {
            return HA.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(kxVar)));
    }
}
