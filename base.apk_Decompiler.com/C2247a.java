package e3;

import Y0.P;
import java.util.Arrays;

/* renamed from: e3.a  reason: case insensitive filesystem */
public final class C2247a {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f19373a;

    public C2247a(int i6, byte[] bArr) {
        byte[] bArr2 = new byte[i6];
        this.f19373a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i6);
    }

    public static C2247a a(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if (length > bArr.length) {
                length = bArr.length;
            }
            return new C2247a(length, bArr);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final byte[] b() {
        byte[] bArr = this.f19373a;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2247a)) {
            return false;
        }
        return Arrays.equals(((C2247a) obj).f19373a, this.f19373a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f19373a);
    }

    public final String toString() {
        return "Bytes(" + P.l(this.f19373a) + ")";
    }
}
