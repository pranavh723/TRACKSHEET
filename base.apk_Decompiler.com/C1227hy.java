package com.google.android.gms.internal.ads;

import M5.c;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.hy  reason: case insensitive filesystem */
public final class C1227hy implements Iw {

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f14473c = I7.s("7a806c");

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f14474d = I7.s("46bb91c3c5");

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f14475e = I7.s("36864200e0eaf5284d884a0e77d31646");

    /* renamed from: f  reason: collision with root package name */
    public static final byte[] f14476f = I7.s("bae8e37fc83441b16034566b");

    /* renamed from: g  reason: collision with root package name */
    public static final byte[] f14477g = I7.s("af60eb711bd85bc1e4d3e0a462e074eea428a8");

    /* renamed from: h  reason: collision with root package name */
    public static final c f14478h = new c(8);

    /* renamed from: a  reason: collision with root package name */
    public final SecretKeySpec f14479a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f14480b;

    public C1227hy(byte[] bArr, byte[] bArr2) {
        this.f14480b = bArr2;
        J7.o(bArr.length);
        this.f14479a = new SecretKeySpec(bArr, "AES");
    }

    public static boolean b(Cipher cipher) {
        try {
            byte[] bArr = f14476f;
            cipher.init(2, new SecretKeySpec(f14475e, "AES"), new GCMParameterSpec(128, bArr, 0, bArr.length));
            cipher.updateAAD(f14474d);
            byte[] bArr2 = f14477g;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), f14473c);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.f14480b;
        if (bArr3.length == 0) {
            return c(bArr, bArr2);
        }
        if (C0963bz.c(bArr3, bArr)) {
            return c(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }

    public final byte[] c(byte[] bArr, byte[] bArr2) {
        Cipher cipher = (Cipher) f14478h.get();
        if (cipher != null) {
            int length = bArr.length;
            if (length >= 28) {
                cipher.init(2, this.f14479a, new GCMParameterSpec(128, bArr, 0, 12));
                if (!(bArr2 == null || bArr2.length == 0)) {
                    cipher.updateAAD(bArr2);
                }
                return cipher.doFinal(bArr, 12, length - 12);
            }
            throw new GeneralSecurityException("ciphertext too short");
        }
        throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.");
    }
}
