package com.google.android.gms.internal.ads;

import M5.c;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public final class SA {

    /* renamed from: d  reason: collision with root package name */
    public static final c f11768d = new c(10);

    /* renamed from: a  reason: collision with root package name */
    public final SecretKeySpec f11769a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11770b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11771c;

    public SA(int i6, byte[] bArr) {
        if (I7.q(2)) {
            J7.o(bArr.length);
            this.f11769a = new SecretKeySpec(bArr, "AES");
            int blockSize = ((Cipher) f11768d.get()).getBlockSize();
            this.f11771c = blockSize;
            if (i6 <= blockSize) {
                this.f11770b = i6;
                return;
            }
            throw new GeneralSecurityException("invalid IV size");
        }
        throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
    }
}
