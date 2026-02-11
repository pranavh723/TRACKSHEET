package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import v.C2717e;

/* renamed from: w4.p0  reason: case insensitive filesystem */
public final class C2833p0 extends D {
    private static final C2833p0 DEFAULT_INSTANCE;
    public static final int DIRECTION_FIELD_NUMBER = 2;
    public static final int FIELD_FIELD_NUMBER = 1;
    private static volatile C2200k0 PARSER;
    private int bitField0_;
    private int direction_;
    private C2823k0 field_;

    /* JADX WARNING: type inference failed for: r0v0, types: [w4.p0, com.google.protobuf.D] */
    static {
        ? d6 = new D();
        DEFAULT_INSTANCE = d6;
        D.r(C2833p0.class, d6);
    }

    public static void t(C2833p0 p0Var, C2823k0 k0Var) {
        p0Var.getClass();
        p0Var.field_ = k0Var;
        p0Var.bitField0_ |= 1;
    }

    public static void u(C2833p0 p0Var, C2813f0 f0Var) {
        p0Var.getClass();
        p0Var.direction_ = f0Var.a();
    }

    public static C2831o0 x() {
        return (C2831o0) DEFAULT_INSTANCE.g();
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f", new Object[]{"bitField0_", "field_", "direction_"});
            case 3:
                return new D();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2833p0.class) {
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

    public final C2813f0 v() {
        C2813f0 f0Var;
        int i6 = this.direction_;
        if (i6 == 0) {
            f0Var = C2813f0.DIRECTION_UNSPECIFIED;
        } else if (i6 == 1) {
            f0Var = C2813f0.ASCENDING;
        } else if (i6 != 2) {
            f0Var = null;
        } else {
            f0Var = C2813f0.DESCENDING;
        }
        if (f0Var == null) {
            return C2813f0.UNRECOGNIZED;
        }
        return f0Var;
    }

    public final C2823k0 w() {
        C2823k0 k0Var = this.field_;
        if (k0Var == null) {
            return C2823k0.u();
        }
        return k0Var;
    }
}
