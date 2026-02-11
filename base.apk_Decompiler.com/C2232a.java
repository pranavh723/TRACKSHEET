package d3;

import A.d;
import M5.c;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: d3.a  reason: case insensitive filesystem */
public final class C2232a {

    /* renamed from: d  reason: collision with root package name */
    public static final c f19167d = new c(14);

    /* renamed from: a  reason: collision with root package name */
    public final SecretKeySpec f19168a;

    /* renamed from: b  reason: collision with root package name */
    public final int f19169b;

    /* renamed from: c  reason: collision with root package name */
    public final int f19170c;

    public C2232a(int i6, byte[] bArr) {
        if (d.c(2)) {
            m.a(bArr.length);
            this.f19168a = new SecretKeySpec(bArr, "AES");
            int blockSize = ((Cipher) f19167d.get()).getBlockSize();
            this.f19170c = blockSize;
            if (i6 < 12 || i6 > blockSize) {
                throw new GeneralSecurityException("invalid IV size");
            }
            this.f19169b = i6;
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
    }

    public final void a(byte[] bArr, int i6, int i7, byte[] bArr2, int i8, byte[] bArr3, boolean z3) {
        Cipher cipher = (Cipher) f19167d.get();
        byte[] bArr4 = new byte[this.f19170c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f19169b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        SecretKeySpec secretKeySpec = this.f19168a;
        if (z3) {
            cipher.init(1, secretKeySpec, ivParameterSpec);
        } else {
            cipher.init(2, secretKeySpec, ivParameterSpec);
        }
        int i9 = i8;
        byte[] bArr5 = bArr2;
        int i10 = i7;
        int i11 = i6;
        if (cipher.doFinal(bArr, i11, i10, bArr5, i9) != i10) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }
}
