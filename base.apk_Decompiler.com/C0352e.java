package P2;

import A.d;
import O2.a;
import Q2.c;
import Q2.l;
import W5.b;
import X2.A;
import X2.I;
import X2.O;
import d3.m;
import e3.C2247a;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: P2.e  reason: case insensitive filesystem */
public final class C0352e implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4653a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4654b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4655c;

    public C0352e(int i6, byte[] bArr, byte[] bArr2) {
        this.f4653a = i6;
        switch (i6) {
            case 4:
                this.f4654b = new l(1, bArr);
                this.f4655c = bArr2;
                return;
            default:
                this.f4654b = new l(0, bArr);
                this.f4655c = bArr2;
                return;
        }
    }

    public final byte[] a(byte[] bArr, byte[] bArr2) {
        switch (this.f4653a) {
            case 0:
                byte[] bArr3 = bArr;
                byte[] a6 = ((C0351d) this.f4654b).f4652a.a(bArr3, bArr2);
                int length = bArr3.length;
                return a6;
            case 1:
                byte[] bArr4 = bArr;
                byte[] bArr5 = (byte[]) this.f4655c;
                int length2 = bArr5.length;
                a aVar = (a) this.f4654b;
                if (length2 == 0) {
                    return aVar.a(bArr4, bArr2);
                }
                return b.k(bArr5, aVar.a(bArr4, bArr2));
            case 2:
                if (bArr != null) {
                    byte[] a7 = I.a(12);
                    AlgorithmParameterSpec a8 = c.a(a7, 0, a7.length);
                    Cipher cipher = (Cipher) c.f5056a.get();
                    cipher.init(1, (SecretKeySpec) this.f4654b, a8);
                    if (!(bArr2 == null || bArr2.length == 0)) {
                        cipher.updateAAD(bArr2);
                    }
                    int outputSize = cipher.getOutputSize(bArr.length);
                    byte[] bArr6 = (byte[]) this.f4655c;
                    if (outputSize <= 2147483635 - bArr6.length) {
                        byte[] copyOf = Arrays.copyOf(bArr6, bArr6.length + 12 + outputSize);
                        System.arraycopy(a7, 0, copyOf, bArr6.length, 12);
                        if (cipher.doFinal(bArr, 0, bArr.length, copyOf, bArr6.length + 12) == outputSize) {
                            return copyOf;
                        }
                        throw new GeneralSecurityException("not enough data written");
                    }
                    throw new GeneralSecurityException("plaintext too long");
                }
                throw new NullPointerException("plaintext is null");
            case 3:
                ByteBuffer allocate = ByteBuffer.allocate(bArr.length + 28);
                byte[] a9 = I.a(12);
                allocate.put(a9);
                ((l) this.f4654b).b(allocate, a9, bArr, bArr2);
                byte[] array = allocate.array();
                byte[] bArr7 = (byte[]) this.f4655c;
                if (bArr7.length == 0) {
                    return array;
                }
                return b.k(bArr7, array);
            default:
                ByteBuffer allocate2 = ByteBuffer.allocate(bArr.length + 40);
                byte[] a10 = I.a(24);
                allocate2.put(a10);
                ((l) this.f4654b).b(allocate2, a10, bArr, bArr2);
                byte[] array2 = allocate2.array();
                byte[] bArr8 = (byte[]) this.f4655c;
                if (bArr8.length == 0) {
                    return array2;
                }
                return b.k(bArr8, array2);
        }
    }

    public final byte[] b(byte[] bArr, byte[] bArr2) {
        switch (this.f4653a) {
            case 0:
                for (C0351d dVar : ((A) this.f4655c).a(bArr)) {
                    try {
                        return dVar.f4652a.b(bArr, bArr2);
                    } catch (GeneralSecurityException unused) {
                    }
                }
                throw new GeneralSecurityException("decryption failed");
            case 1:
                byte[] bArr3 = (byte[]) this.f4655c;
                int length = bArr3.length;
                a aVar = (a) this.f4654b;
                if (length == 0) {
                    return aVar.b(bArr, bArr2);
                }
                if (O.b(bArr3, bArr)) {
                    return aVar.b(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("wrong prefix");
            case 2:
                if (bArr != null) {
                    int length2 = bArr.length;
                    byte[] bArr4 = (byte[]) this.f4655c;
                    if (length2 < bArr4.length + 28) {
                        throw new GeneralSecurityException("ciphertext too short");
                    } else if (O.b(bArr4, bArr)) {
                        AlgorithmParameterSpec a6 = c.a(bArr, bArr4.length, 12);
                        Cipher cipher = (Cipher) c.f5056a.get();
                        cipher.init(2, (SecretKeySpec) this.f4654b, a6);
                        if (!(bArr2 == null || bArr2.length == 0)) {
                            cipher.updateAAD(bArr2);
                        }
                        return cipher.doFinal(bArr, bArr4.length + 12, (bArr.length - bArr4.length) - 12);
                    } else {
                        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
                    }
                } else {
                    throw new NullPointerException("ciphertext is null");
                }
            case 3:
                byte[] bArr5 = (byte[]) this.f4655c;
                if (bArr5.length == 0) {
                    return c(bArr, bArr2);
                }
                if (O.b(bArr5, bArr)) {
                    return c(Arrays.copyOfRange(bArr, bArr5.length, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
            default:
                byte[] bArr6 = (byte[]) this.f4655c;
                if (bArr6.length == 0) {
                    return d(bArr, bArr2);
                }
                if (O.b(bArr6, bArr)) {
                    return d(Arrays.copyOfRange(bArr, bArr6.length, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
    }

    public byte[] c(byte[] bArr, byte[] bArr2) {
        if (bArr.length >= 28) {
            byte[] copyOf = Arrays.copyOf(bArr, 12);
            return ((l) this.f4654b).a(ByteBuffer.wrap(bArr, 12, bArr.length - 12), copyOf, bArr2);
        }
        throw new GeneralSecurityException("ciphertext too short");
    }

    public byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr.length >= 40) {
            byte[] copyOf = Arrays.copyOf(bArr, 24);
            return ((l) this.f4654b).a(ByteBuffer.wrap(bArr, 24, bArr.length - 24), copyOf, bArr2);
        }
        throw new GeneralSecurityException("ciphertext too short");
    }

    public C0352e(byte[] bArr, C2247a aVar) {
        this.f4653a = 2;
        if (d.c(2)) {
            M5.c cVar = c.f5056a;
            m.a(bArr.length);
            this.f4654b = new SecretKeySpec(bArr, "AES");
            this.f4655c = aVar.b();
            return;
        }
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }

    public C0352e(a aVar, byte[] bArr) {
        this.f4653a = 1;
        this.f4654b = aVar;
        if (bArr.length == 0 || bArr.length == 5) {
            this.f4655c = bArr;
            return;
        }
        throw new IllegalArgumentException("identifier has an invalid length");
    }

    public C0352e(C0351d dVar, A a6) {
        this.f4653a = 0;
        this.f4654b = dVar;
        this.f4655c = a6;
    }
}
