package O4;

import M4.C0180c;
import M4.Z;
import M4.b0;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import q2.C2600e;
import w4.C2801C;

/* renamed from: O4.r1  reason: case insensitive filesystem */
public final class C0305r1 {

    /* renamed from: a  reason: collision with root package name */
    public final C0180c f4242a;

    /* renamed from: b  reason: collision with root package name */
    public final Z f4243b;

    /* renamed from: c  reason: collision with root package name */
    public final b0 f4244c;

    public C0305r1(b0 b0Var, Z z3, C0180c cVar) {
        C2801C.i(Constants.METHOD, b0Var);
        this.f4244c = b0Var;
        C2801C.i("headers", z3);
        this.f4243b = z3;
        C2801C.i("callOptions", cVar);
        this.f4242a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0305r1.class == obj.getClass()) {
            C0305r1 r1Var = (C0305r1) obj;
            if (!C2600e.e(this.f4242a, r1Var.f4242a) || !C2600e.e(this.f4243b, r1Var.f4243b) || !C2600e.e(this.f4244c, r1Var.f4244c)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4242a, this.f4243b, this.f4244c});
    }

    public final String toString() {
        return "[method=" + this.f4244c + " headers=" + this.f4243b + " callOptions=" + this.f4242a + "]";
    }
}
