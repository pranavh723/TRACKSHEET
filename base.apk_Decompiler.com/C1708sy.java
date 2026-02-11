package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.sy  reason: case insensitive filesystem */
public final class C1708sy extends I7 {

    /* renamed from: c  reason: collision with root package name */
    public final Ty f16664c;

    /* renamed from: d  reason: collision with root package name */
    public final C0932bB f16665d;

    public C1708sy(Ty ty) {
        C0932bB bBVar;
        int i6 = C1621qy.f16189b[C2717e.d(ty.f12059d)];
        this.f16664c = ty;
        HA ha = HA.RAW;
        HA ha2 = ty.f12060e;
        if (ha2.equals(ha)) {
            bBVar = C0932bB.a(new byte[0]);
        } else {
            boolean equals = ha2.equals(HA.TINK);
            Integer num = ty.f12061f;
            if (equals) {
                bBVar = Ey.b(num.intValue());
            } else if (ha2.equals(HA.LEGACY) || ha2.equals(HA.CRUNCHY)) {
                bBVar = Ey.a(num.intValue());
            } else {
                throw new GeneralSecurityException("Unknown output prefix type");
            }
        }
        this.f16665d = bBVar;
    }

    public final Rw g() {
        Ty ty = this.f16664c;
        return new C1664ry(ty.f12056a, ty.f12060e);
    }
}
