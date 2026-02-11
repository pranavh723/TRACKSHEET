package X2;

import A.d;
import O2.i;
import c3.C0657b0;
import c3.t0;
import java.util.Objects;

/* renamed from: X2.k  reason: case insensitive filesystem */
public final class C0453k extends i {

    /* renamed from: a  reason: collision with root package name */
    public final H f6670a;

    public C0453k(H h6) {
        this.f6670a = h6;
    }

    public final boolean a() {
        if (this.f6670a.f6638b.D() != t0.RAW) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0453k)) {
            return false;
        }
        H h6 = ((C0453k) obj).f6670a;
        H h7 = this.f6670a;
        if (h7.f6638b.D().equals(h6.f6638b.D())) {
            String E = h7.f6638b.E();
            C0657b0 b0Var = h6.f6638b;
            if (!E.equals(b0Var.E()) || !h7.f6638b.F().equals(b0Var.F())) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        H h6 = this.f6670a;
        return Objects.hash(new Object[]{h6.f6638b, h6.f6637a});
    }

    public final String toString() {
        String str;
        H h6 = this.f6670a;
        String E = h6.f6638b.E();
        int ordinal = h6.f6638b.D().ordinal();
        if (ordinal == 1) {
            str = "TINK";
        } else if (ordinal == 2) {
            str = "LEGACY";
        } else if (ordinal == 3) {
            str = "RAW";
        } else if (ordinal != 4) {
            str = "UNKNOWN";
        } else {
            str = "CRUNCHY";
        }
        return d.l("(typeUrl=", E, ", outputPrefixType=", str, ")");
    }
}
