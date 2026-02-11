package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class Hx extends C0917ax {

    /* renamed from: c  reason: collision with root package name */
    public final Ix f10233c;

    /* renamed from: d  reason: collision with root package name */
    public final C0932bB f10234d;

    /* renamed from: e  reason: collision with root package name */
    public final Integer f10235e;

    public Hx(Ix ix, C0932bB bBVar, Integer num) {
        this.f10233c = ix;
        this.f10234d = bBVar;
        this.f10235e = num;
    }

    public static Hx V(Ix ix, Integer num) {
        C0932bB bBVar;
        C1356kx kxVar = ix.f10376a;
        if (kxVar == C1356kx.f14914C) {
            if (num == null) {
                bBVar = Ey.f9554a;
            } else {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
        } else if (kxVar != C1356kx.f14913B) {
            throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(kxVar)));
        } else if (num != null) {
            bBVar = Ey.b(num.intValue());
        } else {
            throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
        }
        return new Hx(ix, bBVar, num);
    }

    public final C0932bB U() {
        return this.f10234d;
    }

    public final /* synthetic */ Rw g() {
        return this.f10233c;
    }
}
