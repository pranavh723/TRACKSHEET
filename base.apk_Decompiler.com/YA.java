package com.google.android.gms.internal.ads;

import M5.c;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public final class YA implements C1797uz {

    /* renamed from: u  reason: collision with root package name */
    public static final c f12801u = new c(13);

    /* renamed from: r  reason: collision with root package name */
    public final SecretKeySpec f12802r;

    /* renamed from: s  reason: collision with root package name */
    public final byte[] f12803s;

    /* renamed from: t  reason: collision with root package name */
    public final byte[] f12804t;

    public YA(byte[] bArr) {
        J7.o(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f12802r = secretKeySpec;
        if (I7.q(1)) {
            Cipher cipher = (Cipher) f12801u.get();
            cipher.init(1, secretKeySpec);
            byte[] s6 = J7.s(cipher.doFinal(new byte[16]));
            this.f12803s = s6;
            this.f12804t = J7.s(s6);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    public final byte[] a(int i6, byte[] bArr) {
        byte[] bArr2;
        if (i6 <= 16) {
            SecretKeySpec secretKeySpec = this.f12802r;
            int i7 = 1;
            if (I7.q(1)) {
                Cipher cipher = (Cipher) f12801u.get();
                cipher.init(1, secretKeySpec);
                int length = bArr.length;
                if (length != 0) {
                    i7 = 1 + ((length - 1) >> 4);
                }
                int i8 = i7 - 1;
                int i9 = i8 * 16;
                if (i7 * 16 == length) {
                    bArr2 = C7.R(i9, bArr, this.f12803s);
                } else {
                    byte[] copyOfRange = Arrays.copyOfRange(bArr, i9, length);
                    int length2 = copyOfRange.length;
                    if (length2 < 16) {
                        byte[] copyOf = Arrays.copyOf(copyOfRange, 16);
                        copyOf[length2] = Byte.MIN_VALUE;
                        if (copyOf.length == 16) {
                            bArr2 = C7.R(0, copyOf, this.f12804t);
                        } else {
                            throw new IllegalArgumentException("The lengths of x and y should match.");
                        }
                    } else {
                        throw new IllegalArgumentException("x must be smaller than a block.");
                    }
                }
                byte[] bArr3 = new byte[16];
                byte[] bArr4 = new byte[16];
                int i10 = 0;
                while (i10 < i8) {
                    int i11 = i10 * 16;
                    for (int i12 = 0; i12 < 16; i12++) {
                        bArr4[i12] = (byte) (bArr3[i12] ^ bArr[i12 + i11]);
                    }
                    if (cipher.doFinal(bArr4, 0, 16, bArr3) == 16) {
                        i10++;
                    } else {
                        throw new IllegalStateException("Cipher didn't write full block");
                    }
                }
                for (int i13 = 0; i13 < 16; i13++) {
                    bArr4[i13] = (byte) (bArr3[i13] ^ bArr2[i13]);
                }
                if (cipher.doFinal(bArr4, 0, 16, bArr3) != 16) {
                    throw new IllegalStateException("Cipher didn't write full block");
                } else if (i6 == 16) {
                    return bArr3;
                } else {
                    return Arrays.copyOf(bArr3, i6);
                }
            } else {
                throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
            }
        } else {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
    }
}
