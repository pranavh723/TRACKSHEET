package com.google.android.gms.internal.ads;

import M5.c;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class UA implements Iw {

    /* renamed from: f  reason: collision with root package name */
    public static final c f12108f = new c(11);

    /* renamed from: g  reason: collision with root package name */
    public static final c f12109g = new c(12);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f12110a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f12111b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f12112c;

    /* renamed from: d  reason: collision with root package name */
    public final SecretKeySpec f12113d;

    /* renamed from: e  reason: collision with root package name */
    public final int f12114e;

    public UA(int i6, byte[] bArr, byte[] bArr2) {
        if (!I7.q(1)) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        } else if (i6 == 12 || i6 == 16) {
            this.f12114e = i6;
            J7.o(bArr.length);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            this.f12113d = secretKeySpec;
            Cipher cipher = (Cipher) f12108f.get();
            cipher.init(1, secretKeySpec);
            byte[] d6 = d(cipher.doFinal(new byte[16]));
            this.f12110a = d6;
            this.f12111b = d(d6);
            this.f12112c = bArr2;
        } else {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
    }

    public static UA b(C1488nx nxVar) {
        if (I7.q(1)) {
            return new UA(nxVar.f15466c.f16186b, ((C0932bB) nxVar.f15467d.f16645s).b(), nxVar.f15468e.b());
        }
        throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
    }

    public static void c(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            bArr[i6] = (byte) (bArr[i6] ^ bArr2[i6]);
        }
    }

    public static byte[] d(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i6 = 0;
        while (i6 < 15) {
            byte b6 = bArr[i6];
            int i7 = i6 + 1;
            bArr2[i6] = (byte) (((b6 + b6) ^ ((bArr[i7] & 255) >>> 7)) & 255);
            i6 = i7;
        }
        byte b7 = bArr[15];
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (b7 + b7));
        return bArr2;
    }

    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        byte[] bArr4 = bArr;
        int length = bArr4.length;
        byte[] bArr5 = this.f12112c;
        int i6 = this.f12114e;
        int length2 = ((length - bArr5.length) - i6) - 16;
        if (length2 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        } else if (C0963bz.c(bArr5, bArr4)) {
            Cipher cipher = (Cipher) f12108f.get();
            SecretKeySpec secretKeySpec = this.f12113d;
            cipher.init(1, secretKeySpec);
            byte[] e4 = e(cipher, 0, bArr4, bArr5.length, this.f12114e);
            if (bArr2 == null) {
                bArr3 = new byte[0];
            } else {
                bArr3 = bArr2;
            }
            byte[] e6 = e(cipher, 1, bArr3, 0, bArr3.length);
            byte[] bArr6 = bArr;
            int i7 = length2;
            byte[] e7 = e(cipher, 2, bArr6, bArr5.length + i6, i7);
            int i8 = length - 16;
            byte b6 = 0;
            for (int i9 = 0; i9 < 16; i9++) {
                b6 = (byte) (b6 | (((bArr6[i8 + i9] ^ e6[i9]) ^ e4[i9]) ^ e7[i9]));
            }
            if (b6 == 0) {
                Cipher cipher2 = (Cipher) f12109g.get();
                cipher2.init(1, secretKeySpec, new IvParameterSpec(e4));
                return cipher2.doFinal(bArr6, bArr5.length + i6, i7);
            }
            throw new AEADBadTagException("tag mismatch");
        } else {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
    }

    public final byte[] e(Cipher cipher, int i6, byte[] bArr, int i7, int i8) {
        int length;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i6;
        byte[] bArr3 = this.f12110a;
        if (i8 == 0) {
            c(bArr2, bArr3);
            return cipher.doFinal(bArr2);
        }
        byte[] bArr4 = new byte[16];
        cipher.doFinal(bArr2, 0, 16, bArr4);
        byte[] bArr5 = bArr4;
        byte[] bArr6 = bArr2;
        byte[] bArr7 = bArr5;
        int i9 = 0;
        while (i8 - i9 > 16) {
            for (int i10 = 0; i10 < 16; i10++) {
                bArr7[i10] = (byte) (bArr[(i7 + i9) + i10] ^ bArr7[i10]);
            }
            cipher.doFinal(bArr7, 0, 16, bArr6);
            i9 += 16;
            byte[] bArr8 = bArr6;
            bArr6 = bArr7;
            bArr7 = bArr8;
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i9 + i7, i7 + i8);
        if (copyOfRange.length == 16) {
            c(copyOfRange, bArr3);
        } else {
            byte[] copyOf = Arrays.copyOf(this.f12111b, 16);
            int i11 = 0;
            while (true) {
                length = copyOfRange.length;
                if (i11 >= length) {
                    break;
                }
                copyOf[i11] = (byte) (copyOf[i11] ^ copyOfRange[i11]);
                i11++;
            }
            copyOf[length] = (byte) (copyOf[length] ^ 128);
            copyOfRange = copyOf;
        }
        c(bArr7, copyOfRange);
        cipher.doFinal(bArr7, 0, 16, bArr6);
        return bArr6;
    }
}
