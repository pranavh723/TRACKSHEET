package com.google.android.gms.internal.ads;

import A.d;
import java.security.GeneralSecurityException;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.yx  reason: case insensitive filesystem */
public final class C1971yx extends C0917ax {

    /* renamed from: c  reason: collision with root package name */
    public final Bx f17910c;

    /* renamed from: d  reason: collision with root package name */
    public final C1701sr f17911d;

    /* renamed from: e  reason: collision with root package name */
    public final C0932bB f17912e;

    /* renamed from: f  reason: collision with root package name */
    public final Integer f17913f;

    public C1971yx(Bx bx, C1701sr srVar, C0932bB bBVar, Integer num) {
        this.f17910c = bx;
        this.f17911d = srVar;
        this.f17912e = bBVar;
        this.f17913f = num;
    }

    public static C1971yx V(C1400lx lxVar, C1701sr srVar, Integer num) {
        C0932bB bBVar;
        C1400lx lxVar2 = C1400lx.f15143h;
        String str = lxVar.f15146b;
        if (lxVar != lxVar2 && num == null) {
            throw new GeneralSecurityException(d.k("For given Variant ", str, " the value of idRequirement must be non-null"));
        } else if (lxVar != lxVar2 || num == null) {
            C0932bB bBVar2 = (C0932bB) srVar.f16645s;
            if (bBVar2.f13419a.length == 32) {
                Bx bx = new Bx(lxVar);
                if (lxVar == lxVar2) {
                    bBVar = Ey.f9554a;
                } else if (lxVar == C1400lx.f15142g) {
                    bBVar = Ey.a(num.intValue());
                } else if (lxVar == C1400lx.f15141f) {
                    bBVar = Ey.b(num.intValue());
                } else {
                    throw new IllegalStateException("Unknown Variant: ".concat(str));
                }
                return new C1971yx(bx, srVar, bBVar, num);
            }
            throw new GeneralSecurityException(C2477s.c(bBVar2.f13419a.length, "ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        } else {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
    }

    public final C0932bB U() {
        return this.f17912e;
    }

    public final /* synthetic */ Rw g() {
        return this.f17910c;
    }
}
