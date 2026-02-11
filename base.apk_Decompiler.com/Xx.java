package com.google.android.gms.internal.ads;

import M5.c;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class Xx implements Iw {

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f12771c = I7.s("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f12772d = I7.s("070000004041424344454647");

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f12773e = I7.s("a0784d7a4716f3feb4f64e7f4b39bf04");

    /* renamed from: f  reason: collision with root package name */
    public static final c f12774f = new c(7);

    /* renamed from: a  reason: collision with root package name */
    public final SecretKeySpec f12775a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f12776b;

    public Xx(byte[] bArr, byte[] bArr2) {
        if (!I7.q(1)) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        } else if (f12774f.get() == null) {
            throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
        } else if (bArr.length == 32) {
            this.f12775a = new SecretKeySpec(bArr, "ChaCha20");
            this.f12776b = bArr2;
        } else {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
    }

    public static boolean b(Cipher cipher) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f12772d);
            byte[] bArr = f12771c;
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            byte[] bArr2 = f12773e;
            if (cipher.doFinal(bArr2).length != 0) {
                return false;
            }
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            if (cipher.doFinal(bArr2).length != 0) {
                return false;
            }
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public final byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            int length = bArr.length;
            byte[] bArr3 = this.f12776b;
            if (length < bArr3.length + 28) {
                throw new GeneralSecurityException("ciphertext too short");
            } else if (C0963bz.c(bArr3, bArr)) {
                byte[] bArr4 = new byte[12];
                System.arraycopy(bArr, bArr3.length, bArr4, 0, 12);
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
                Cipher cipher = (Cipher) f12774f.get();
                cipher.init(2, this.f12775a, ivParameterSpec);
                if (!(bArr2 == null || bArr2.length == 0)) {
                    cipher.updateAAD(bArr2);
                }
                int length2 = bArr3.length;
                return cipher.doFinal(bArr, length2 + 12, (length - length2) - 12);
            } else {
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
            }
        } else {
            throw new NullPointerException("ciphertext is null");
        }
    }
}
