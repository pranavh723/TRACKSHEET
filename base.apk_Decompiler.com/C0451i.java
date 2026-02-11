package X2;

import O2.i;
import c3.t0;

/* renamed from: X2.i  reason: case insensitive filesystem */
public final class C0451i extends i {

    /* renamed from: a  reason: collision with root package name */
    public final String f6667a;

    /* renamed from: b  reason: collision with root package name */
    public final t0 f6668b;

    public C0451i(String str, t0 t0Var) {
        this.f6667a = str;
        this.f6668b = t0Var;
    }

    public final boolean a() {
        if (this.f6668b != t0.RAW) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String str;
        int ordinal = this.f6668b.ordinal();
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
        return "(typeUrl=" + this.f6667a + ", outputPrefixType=" + str + ")";
    }
}
