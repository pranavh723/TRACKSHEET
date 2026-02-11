package b3;

import A.d;
import M5.c;
import W5.b;
import a3.C0499c;
import d3.m;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: b3.a  reason: case insensitive filesystem */
public final class C0627a implements C0499c {

    /* renamed from: u  reason: collision with root package name */
    public static final c f8436u = new c(4);

    /* renamed from: r  reason: collision with root package name */
    public final SecretKeySpec f8437r;

    /* renamed from: s  reason: collision with root package name */
    public final byte[] f8438s;

    /* renamed from: t  reason: collision with root package name */
    public final byte[] f8439t;

    public C0627a(byte[] bArr) {
        m.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f8437r = secretKeySpec;
        if (d.b(1)) {
            Cipher cipher = (Cipher) f8436u.get();
            cipher.init(1, secretKeySpec);
            byte[] l5 = b.l(cipher.doFinal(new byte[16]));
            this.f8438s = l5;
            this.f8439t = b.l(l5);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    public final byte[] a(int i6, byte[] bArr) {
        int i7;
        byte[] bArr2;
        int i8 = i6;
        byte[] bArr3 = bArr;
        if (i8 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        } else if (d.b(1)) {
            Cipher cipher = (Cipher) f8436u.get();
            cipher.init(1, this.f8437r);
            int length = bArr3.length;
            if (length == 0) {
                i7 = 1;
            } else {
                i7 = ((length - 1) / 16) + 1;
            }
            if (i7 * 16 == bArr3.length) {
                bArr2 = b.K(bArr3, (i7 - 1) * 16, this.f8438s, 16);
            } else {
                byte[] copyOfRange = Arrays.copyOfRange(bArr3, (i7 - 1) * 16, bArr3.length);
                if (copyOfRange.length < 16) {
                    byte[] copyOf = Arrays.copyOf(copyOfRange, 16);
                    copyOf[copyOfRange.length] = Byte.MIN_VALUE;
                    bArr2 = b.L(copyOf, this.f8439t);
                } else {
                    throw new IllegalArgumentException("x must be smaller than a block.");
                }
            }
            byte[] bArr4 = new byte[16];
            byte[] bArr5 = new byte[16];
            int i9 = 0;
            while (i9 < i7 - 1) {
                int i10 = i9 * 16;
                for (int i11 = 0; i11 < 16; i11++) {
                    bArr5[i11] = (byte) (bArr4[i11] ^ bArr3[i11 + i10]);
                }
                if (cipher.doFinal(bArr5, 0, 16, bArr4) == 16) {
                    i9++;
                } else {
                    throw new IllegalStateException("Cipher didn't write full block");
                }
            }
            for (int i12 = 0; i12 < 16; i12++) {
                bArr5[i12] = (byte) (bArr4[i12] ^ bArr2[i12]);
            }
            if (cipher.doFinal(bArr5, 0, 16, bArr4) != 16) {
                throw new IllegalStateException("Cipher didn't write full block");
            } else if (16 == i8) {
                return bArr4;
            } else {
                return Arrays.copyOf(bArr4, i8);
            }
        } else {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
    }
}
