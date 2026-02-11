package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import v.C2717e;

/* renamed from: w4.n0  reason: case insensitive filesystem */
public final class C2829n0 extends D {
    public static final int COMPOSITE_FILTER_FIELD_NUMBER = 1;
    private static final C2829n0 DEFAULT_INSTANCE;
    public static final int FIELD_FILTER_FIELD_NUMBER = 2;
    private static volatile C2200k0 PARSER = null;
    public static final int UNARY_FILTER_FIELD_NUMBER = 3;
    private int filterTypeCase_ = 0;
    private Object filterType_;

    static {
        C2829n0 n0Var = new C2829n0();
        DEFAULT_INSTANCE = n0Var;
        D.r(C2829n0.class, n0Var);
    }

    public static C2825l0 B() {
        return (C2825l0) DEFAULT_INSTANCE.g();
    }

    public static void t(C2829n0 n0Var, C2819i0 i0Var) {
        n0Var.getClass();
        n0Var.filterType_ = i0Var;
        n0Var.filterTypeCase_ = 2;
    }

    public static void u(C2829n0 n0Var, t0 t0Var) {
        n0Var.getClass();
        n0Var.filterType_ = t0Var;
        n0Var.filterTypeCase_ = 3;
    }

    public static void v(C2829n0 n0Var, C2811e0 e0Var) {
        n0Var.getClass();
        n0Var.filterType_ = e0Var;
        n0Var.filterTypeCase_ = 1;
    }

    public static C2829n0 x() {
        return DEFAULT_INSTANCE;
    }

    public final t0 A() {
        if (this.filterTypeCase_ == 3) {
            return (t0) this.filterType_;
        }
        return t0.v();
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"filterType_", "filterTypeCase_", C2811e0.class, C2819i0.class, t0.class});
            case 3:
                return new C2829n0();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2829n0.class) {
                    try {
                        k0Var = PARSER;
                        if (k0Var == null) {
                            k0Var = new C(DEFAULT_INSTANCE);
                            PARSER = k0Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return k0Var;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final C2811e0 w() {
        if (this.filterTypeCase_ == 1) {
            return (C2811e0) this.filterType_;
        }
        return C2811e0.v();
    }

    public final C2819i0 y() {
        if (this.filterTypeCase_ == 2) {
            return (C2819i0) this.filterType_;
        }
        return C2819i0.w();
    }

    public final C2827m0 z() {
        int i6 = this.filterTypeCase_;
        if (i6 == 0) {
            return C2827m0.f22351u;
        }
        if (i6 == 1) {
            return C2827m0.f22348r;
        }
        if (i6 == 2) {
            return C2827m0.f22349s;
        }
        if (i6 != 3) {
            return null;
        }
        return C2827m0.f22350t;
    }
}
