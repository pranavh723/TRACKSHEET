package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

public final class Ex extends C0917ax {

    /* renamed from: c  reason: collision with root package name */
    public final Fx f9551c;

    /* renamed from: d  reason: collision with root package name */
    public final C0932bB f9552d;

    /* renamed from: e  reason: collision with root package name */
    public final Integer f9553e;

    public Ex(Fx fx, C0932bB bBVar, Integer num) {
        this.f9551c = fx;
        this.f9552d = bBVar;
        this.f9553e = num;
    }

    public static Ex V(Fx fx, Integer num) {
        C0932bB bBVar;
        C1576px pxVar = fx.f9686b;
        if (pxVar == C1576px.f16007w) {
            if (num != null) {
                bBVar = C0932bB.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
            } else {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
        } else if (pxVar != C1576px.f16008x) {
            throw new GeneralSecurityException("Unknown Variant: ".concat(pxVar.f16012s));
        } else if (num == null) {
            bBVar = C0932bB.a(new byte[0]);
        } else {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        return new Ex(fx, bBVar, num);
    }

    public final C0932bB U() {
        return this.f9552d;
    }

    public final /* synthetic */ Rw g() {
        return this.f9551c;
    }
}
