package com.google.android.gms.internal.ads;

import M5.c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.dy  reason: case insensitive filesystem */
public final class C1051dy implements Iw {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13962a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f13963b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f13964c;

    public C1051dy(int i6, byte[] bArr, byte[] bArr2) {
        this.f13962a = i6;
        switch (i6) {
            case 3:
                this.f13964c = new C1007cy(0, bArr);
                this.f13963b = bArr2;
                return;
            case 4:
                this.f13964c = new C1007cy(1, bArr);
                this.f13963b = bArr2;
                return;
            default:
                if (!I7.q(1)) {
                    throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
                } else if (((Cipher) Xx.f12774f.get()) == null) {
                    throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
                } else if (bArr.length == 32) {
                    this.f13963b = bArr;
                    this.f13964c = bArr2;
                    return;
                } else {
                    throw new InvalidKeyException("The key length in bytes must be 32.");
                }
        }
    }

    public final byte[] a(byte[] bArr, byte[] bArr2) {
        Object obj = this.f13964c;
        byte[] bArr3 = this.f13963b;
        switch (this.f13962a) {
            case 0:
                Iw iw = (Iw) obj;
                if (bArr3.length == 0) {
                    return iw.a(bArr, bArr2);
                }
                if (C0963bz.c(bArr3, bArr)) {
                    return iw.a(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("wrong prefix");
            case 1:
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr4 = (byte[]) obj;
                    if (length < bArr4.length + 40) {
                        throw new GeneralSecurityException("ciphertext too short");
                    } else if (C0963bz.c(bArr4, bArr)) {
                        byte[] bArr5 = new byte[24];
                        System.arraycopy(bArr, bArr4.length, bArr5, 0, 24);
                        int[] c2 = Zx.c(Zx.d(bArr3), Zx.d(bArr5));
                        ByteBuffer order = ByteBuffer.allocate(c2.length * 4).order(ByteOrder.LITTLE_ENDIAN);
                        order.asIntBuffer().put(c2);
                        SecretKeySpec secretKeySpec = new SecretKeySpec(order.array(), "ChaCha20");
                        byte[] bArr6 = new byte[12];
                        System.arraycopy(bArr5, 16, bArr6, 4, 8);
                        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr6);
                        Cipher cipher = (Cipher) Xx.f12774f.get();
                        cipher.init(2, secretKeySpec, ivParameterSpec);
                        if (!(bArr2 == null || bArr2.length == 0)) {
                            cipher.updateAAD(bArr2);
                        }
                        int length2 = bArr4.length;
                        return cipher.doFinal(bArr, 24 + length2, (length - length2) - 24);
                    } else {
                        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
                    }
                } else {
                    throw new NullPointerException("ciphertext is null");
                }
            case 2:
                if (bArr != null) {
                    int length3 = bArr.length;
                    if (length3 < bArr3.length + 28) {
                        throw new GeneralSecurityException("ciphertext too short");
                    } else if (C0963bz.c(bArr3, bArr)) {
                        int length4 = bArr3.length;
                        c cVar = Ux.f12317a;
                        Objects.equals(System.getProperty("java.vendor"), "The Android Project");
                        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, length4, 12);
                        Cipher cipher2 = (Cipher) Ux.f12317a.get();
                        cipher2.init(2, (SecretKeySpec) obj, gCMParameterSpec);
                        if (!(bArr2 == null || bArr2.length == 0)) {
                            cipher2.updateAAD(bArr2);
                        }
                        int length5 = bArr3.length;
                        return cipher2.doFinal(bArr, 12 + length5, (length3 - length5) - 12);
                    } else {
                        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
                    }
                } else {
                    throw new NullPointerException("ciphertext is null");
                }
            case 3:
                if (bArr3.length == 0) {
                    return b(bArr, bArr2);
                }
                if (C0963bz.c(bArr3, bArr)) {
                    return b(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
            default:
                if (bArr3.length == 0) {
                    return c(bArr, bArr2);
                }
                if (C0963bz.c(bArr3, bArr)) {
                    return c(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
    }

    public byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length >= 28) {
            byte[] copyOf = Arrays.copyOf(bArr, 12);
            return ((C1007cy) this.f13964c).h(ByteBuffer.wrap(bArr, 12, length - 12), copyOf, bArr2);
        }
        throw new GeneralSecurityException("ciphertext too short");
    }

    public byte[] c(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length >= 40) {
            byte[] copyOf = Arrays.copyOf(bArr, 24);
            return ((C1007cy) this.f13964c).h(ByteBuffer.wrap(bArr, 24, length - 24), copyOf, bArr2);
        }
        throw new GeneralSecurityException("ciphertext too short");
    }

    public C1051dy(Iw iw, byte[] bArr) {
        this.f13962a = 0;
        this.f13964c = iw;
        int length = bArr.length;
        if (length == 0 || length == 5) {
            this.f13963b = bArr;
            return;
        }
        throw new IllegalArgumentException("identifier has an invalid length");
    }

    public C1051dy(byte[] bArr, C0932bB bBVar) {
        this.f13962a = 2;
        if (I7.q(2)) {
            c cVar = Ux.f12317a;
            J7.o(bArr.length);
            this.f13964c = new SecretKeySpec(bArr, "AES");
            this.f13963b = bBVar.b();
            return;
        }
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }
}
