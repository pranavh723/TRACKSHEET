package com.google.android.gms.internal.ads;

import M5.c;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.ey  reason: case insensitive filesystem */
public final class C1095ey implements Iw {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f14066a;

    /* renamed from: b  reason: collision with root package name */
    public final int f14067b;

    /* renamed from: c  reason: collision with root package name */
    public final YA f14068c;

    public C1095ey(byte[] bArr, C0932bB bBVar, int i6) {
        this.f14068c = new YA(bArr);
        this.f14066a = bBVar.b();
        this.f14067b = i6;
    }

    public final byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            int length = bArr.length;
            byte[] bArr3 = this.f14066a;
            int length2 = bArr3.length;
            int i6 = this.f14067b;
            if (length < length2 + i6 + 28) {
                throw new GeneralSecurityException("ciphertext too short");
            } else if (C0963bz.c(bArr3, bArr)) {
                int length3 = bArr3.length;
                int i7 = i6 + length3;
                byte[] copyOfRange = Arrays.copyOfRange(bArr, length3, i7);
                byte[] bArr4 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
                byte[] bArr5 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
                int length4 = copyOfRange.length;
                if (length4 > 12 || length4 < 8) {
                    throw new GeneralSecurityException("invalid salt size");
                }
                System.arraycopy(copyOfRange, 0, bArr4, 4, length4);
                System.arraycopy(copyOfRange, 0, bArr5, 4, length4);
                byte[] bArr6 = new byte[32];
                YA ya = this.f14068c;
                System.arraycopy(ya.a(16, bArr4), 0, bArr6, 0, 16);
                System.arraycopy(ya.a(16, bArr5), 0, bArr6, 16, 16);
                if (I7.q(2)) {
                    c cVar = Ux.f12317a;
                    J7.o(32);
                    SecretKeySpec secretKeySpec = new SecretKeySpec(bArr6, "AES");
                    int i8 = i7 + 12;
                    byte[] copyOfRange2 = Arrays.copyOfRange(bArr, i7, i8);
                    if (copyOfRange2.length != 12) {
                        throw new GeneralSecurityException("iv is wrong size");
                    } else if (length >= i7 + 28) {
                        Objects.equals(System.getProperty("java.vendor"), "The Android Project");
                        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, copyOfRange2, 0, 12);
                        Cipher cipher = (Cipher) Ux.f12317a.get();
                        cipher.init(2, secretKeySpec, gCMParameterSpec);
                        if (!(bArr2 == null || bArr2.length == 0)) {
                            cipher.updateAAD(bArr2);
                        }
                        return cipher.doFinal(bArr, i8, length - i8);
                    } else {
                        throw new GeneralSecurityException("ciphertext too short");
                    }
                } else {
                    throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
                }
            } else {
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
            }
        } else {
            throw new NullPointerException("ciphertext is null");
        }
    }
}
