package com.google.android.gms.internal.ads;

import A.d;
import java.security.GeneralSecurityException;
import n.C2477s;

public final class Nx extends C0917ax {

    /* renamed from: c  reason: collision with root package name */
    public final Px f11169c;

    /* renamed from: d  reason: collision with root package name */
    public final C1701sr f11170d;

    /* renamed from: e  reason: collision with root package name */
    public final C0932bB f11171e;

    /* renamed from: f  reason: collision with root package name */
    public final Integer f11172f;

    public Nx(Px px, C1701sr srVar, C0932bB bBVar, Integer num) {
        this.f11169c = px;
        this.f11170d = srVar;
        this.f11171e = bBVar;
        this.f11172f = num;
    }

    public static Nx V(C1576px pxVar, C1701sr srVar, Integer num) {
        C0932bB bBVar;
        C1576px pxVar2 = C1576px.f16003A;
        String str = pxVar.f16012s;
        if (pxVar != pxVar2 && num == null) {
            throw new GeneralSecurityException(d.k("For given Variant ", str, " the value of idRequirement must be non-null"));
        } else if (pxVar != pxVar2 || num == null) {
            C0932bB bBVar2 = (C0932bB) srVar.f16645s;
            if (bBVar2.f13419a.length == 32) {
                Px px = new Px(pxVar);
                if (pxVar == pxVar2) {
                    bBVar = Ey.f9554a;
                } else if (pxVar == C1576px.f16010z) {
                    bBVar = Ey.a(num.intValue());
                } else if (pxVar == C1576px.f16009y) {
                    bBVar = Ey.b(num.intValue());
                } else {
                    throw new IllegalStateException("Unknown Variant: ".concat(str));
                }
                return new Nx(px, srVar, bBVar, num);
            }
            throw new GeneralSecurityException(C2477s.c(bBVar2.f13419a.length, "XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        } else {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
    }

    public final C0932bB U() {
        return this.f11171e;
    }

    public final /* synthetic */ Rw g() {
        return this.f11169c;
    }
}
