package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class VA implements Iw {

    /* renamed from: a  reason: collision with root package name */
    public final SA f12369a;

    /* renamed from: b  reason: collision with root package name */
    public final C0887aB f12370b;

    /* renamed from: c  reason: collision with root package name */
    public final int f12371c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f12372d;

    public VA(SA sa, C0887aB aBVar, int i6, byte[] bArr) {
        this.f12369a = sa;
        this.f12370b = aBVar;
        this.f12371c = i6;
        this.f12372d = bArr;
    }

    public static VA b(C1182gx gxVar) {
        byte[] b6 = ((C0932bB) gxVar.f14339d.f16645s).b();
        C1444mx mxVar = gxVar.f14338c;
        SA sa = new SA(mxVar.f15315c, b6);
        String valueOf = String.valueOf(mxVar.f15318f);
        Xs xs = new Xs("HMAC".concat(valueOf), new SecretKeySpec(((C0932bB) gxVar.f14340e.f16645s).b(), "HMAC"));
        int i6 = mxVar.f15316d;
        return new VA(sa, new C0887aB(xs, i6), i6, gxVar.f14341f.b());
    }

    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        byte[] bArr4 = this.f12372d;
        int length = bArr4.length;
        int length2 = bArr.length;
        int i6 = this.f12371c;
        if (length2 < length + i6) {
            throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
        } else if (C0963bz.c(bArr4, bArr)) {
            int i7 = length2 - i6;
            byte[] copyOfRange = Arrays.copyOfRange(bArr, bArr4.length, i7);
            byte[] copyOfRange2 = Arrays.copyOfRange(bArr, i7, length2);
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            byte[] J6 = C7.J(bArr2, copyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8));
            C0887aB aBVar = this.f12370b;
            byte[] bArr5 = aBVar.f13203d;
            int length3 = bArr5.length;
            int i8 = aBVar.f13201b;
            C1797uz uzVar = aBVar.f13200a;
            byte[] bArr6 = aBVar.f13202c;
            if (length3 > 0) {
                bArr3 = C7.J(bArr6, uzVar.a(i8, C7.J(J6, bArr5)));
            } else {
                bArr3 = C7.J(bArr6, uzVar.a(i8, J6));
            }
            if (MessageDigest.isEqual(bArr3, copyOfRange2)) {
                SA sa = this.f12369a;
                int length4 = copyOfRange.length;
                int i9 = sa.f11770b;
                if (length4 >= i9) {
                    byte[] bArr7 = new byte[i9];
                    System.arraycopy(copyOfRange, 0, bArr7, 0, i9);
                    int i10 = sa.f11770b;
                    int i11 = length4 - i10;
                    byte[] bArr8 = new byte[i11];
                    Cipher cipher = (Cipher) SA.f11768d.get();
                    byte[] bArr9 = new byte[sa.f11771c];
                    System.arraycopy(bArr7, 0, bArr9, 0, i9);
                    cipher.init(2, sa.f11769a, new IvParameterSpec(bArr9));
                    if (cipher.doFinal(copyOfRange, i10, i11, bArr8, 0) == i11) {
                        return bArr8;
                    }
                    throw new GeneralSecurityException("stored output's length does not match input's length");
                }
                throw new GeneralSecurityException("ciphertext too short");
            }
            throw new GeneralSecurityException("invalid MAC");
        } else {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
    }
}
