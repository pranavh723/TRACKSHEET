package com.google.android.gms.internal.ads;

import A.d;
import java.security.GeneralSecurityException;
import n.C2477s;

public final class Lx extends C0917ax {

    /* renamed from: c  reason: collision with root package name */
    public final Mx f10753c;

    /* renamed from: d  reason: collision with root package name */
    public final C1701sr f10754d;

    /* renamed from: e  reason: collision with root package name */
    public final C0932bB f10755e;

    /* renamed from: f  reason: collision with root package name */
    public final Integer f10756f;

    public Lx(Mx mx, C1701sr srVar, C0932bB bBVar, Integer num) {
        this.f10753c = mx;
        this.f10754d = srVar;
        this.f10755e = bBVar;
        this.f10756f = num;
    }

    public static Lx V(Mx mx, C1701sr srVar, Integer num) {
        C0932bB bBVar;
        C1400lx lxVar = mx.f10893a;
        C1400lx lxVar2 = C1400lx.j;
        String str = lxVar.f15146b;
        if (lxVar != lxVar2 && num == null) {
            throw new GeneralSecurityException(d.k("For given Variant ", str, " the value of idRequirement must be non-null"));
        } else if (lxVar != lxVar2 || num == null) {
            C0932bB bBVar2 = (C0932bB) srVar.f16645s;
            if (bBVar2.f13419a.length == 32) {
                if (lxVar == lxVar2) {
                    bBVar = Ey.f9554a;
                } else if (lxVar == C1400lx.f15144i) {
                    bBVar = Ey.b(num.intValue());
                } else {
                    throw new IllegalStateException("Unknown Variant: ".concat(str));
                }
                return new Lx(mx, srVar, bBVar, num);
            }
            throw new GeneralSecurityException(C2477s.c(bBVar2.f13419a.length, "XAesGcmKey key must be constructed with key of length 32 bytes, not "));
        } else {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
    }

    public final C0932bB U() {
        return this.f10755e;
    }

    public final /* synthetic */ Rw g() {
        return this.f10753c;
    }
}
