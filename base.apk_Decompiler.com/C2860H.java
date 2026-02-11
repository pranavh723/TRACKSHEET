package x3;

import java.util.Arrays;

/* renamed from: x3.H  reason: case insensitive filesystem */
public final class C2860H extends s0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22670a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f22671b;

    public C2860H(String str, byte[] bArr) {
        this.f22670a = str;
        this.f22671b = bArr;
    }

    public final boolean equals(Object obj) {
        C2860H h6;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s0) {
            s0 s0Var = (s0) obj;
            if (this.f22670a.equals(((C2860H) s0Var).f22670a)) {
                if (s0Var instanceof C2860H) {
                    h6 = (C2860H) s0Var;
                } else {
                    h6 = (C2860H) s0Var;
                }
                if (Arrays.equals(this.f22671b, h6.f22671b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f22670a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f22671b);
    }

    public final String toString() {
        return "File{filename=" + this.f22670a + ", contents=" + Arrays.toString(this.f22671b) + "}";
    }
}
