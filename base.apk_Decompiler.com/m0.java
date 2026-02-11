package N3;

import java.util.Arrays;

public final class m0 {

    /* renamed from: a  reason: collision with root package name */
    public final double[] f3515a;

    public m0(double[] dArr) {
        this.f3515a = (double[]) dArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m0.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f3515a, ((m0) obj).f3515a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3515a);
    }
}
