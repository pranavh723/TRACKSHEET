package a3;

import O2.i;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import n.C2477s;

/* renamed from: a3.b  reason: case insensitive filesystem */
public final class C0498b extends i {

    /* renamed from: a  reason: collision with root package name */
    public final int f7250a;

    public C0498b(int i6) {
        this.f7250a = i6;
    }

    public static C0498b b(int i6) {
        if (i6 == 16 || i6 == 32) {
            return new C0498b(i6);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", new Object[]{Integer.valueOf(i6 * 8)}));
    }

    public final boolean a() {
        return false;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C0498b) && ((C0498b) obj).f7250a == this.f7250a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{C0498b.class, Integer.valueOf(this.f7250a)});
    }

    public final String toString() {
        return C2477s.g(new StringBuilder("AesCmac PRF Parameters ("), this.f7250a, "-byte key)");
    }
}
