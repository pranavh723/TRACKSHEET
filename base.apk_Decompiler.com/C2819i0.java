package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import v.C2717e;

/* renamed from: w4.i0  reason: case insensitive filesystem */
public final class C2819i0 extends D {
    private static final C2819i0 DEFAULT_INSTANCE;
    public static final int FIELD_FIELD_NUMBER = 1;
    public static final int OP_FIELD_NUMBER = 2;
    private static volatile C2200k0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 3;
    private int bitField0_;
    private C2823k0 field_;
    private int op_;
    private H0 value_;

    /* JADX WARNING: type inference failed for: r0v0, types: [w4.i0, com.google.protobuf.D] */
    static {
        ? d6 = new D();
        DEFAULT_INSTANCE = d6;
        D.r(C2819i0.class, d6);
    }

    public static C2815g0 A() {
        return (C2815g0) DEFAULT_INSTANCE.g();
    }

    public static void t(C2819i0 i0Var, C2823k0 k0Var) {
        i0Var.getClass();
        i0Var.field_ = k0Var;
        i0Var.bitField0_ |= 1;
    }

    public static void u(C2819i0 i0Var, C2817h0 h0Var) {
        i0Var.getClass();
        i0Var.op_ = h0Var.a();
    }

    public static void v(C2819i0 i0Var, H0 h02) {
        i0Var.getClass();
        h02.getClass();
        i0Var.value_ = h02;
        i0Var.bitField0_ |= 2;
    }

    public static C2819i0 w() {
        return DEFAULT_INSTANCE;
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001", new Object[]{"bitField0_", "field_", "op_", "value_"});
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
                synchronized (C2819i0.class) {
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

    public final C2823k0 x() {
        C2823k0 k0Var = this.field_;
        if (k0Var == null) {
            return C2823k0.u();
        }
        return k0Var;
    }

    public final C2817h0 y() {
        C2817h0 h0Var;
        switch (this.op_) {
            case 0:
                h0Var = C2817h0.OPERATOR_UNSPECIFIED;
                break;
            case 1:
                h0Var = C2817h0.LESS_THAN;
                break;
            case 2:
                h0Var = C2817h0.LESS_THAN_OR_EQUAL;
                break;
            case 3:
                h0Var = C2817h0.GREATER_THAN;
                break;
            case 4:
                h0Var = C2817h0.GREATER_THAN_OR_EQUAL;
                break;
            case 5:
                h0Var = C2817h0.EQUAL;
                break;
            case 6:
                h0Var = C2817h0.NOT_EQUAL;
                break;
            case 7:
                h0Var = C2817h0.ARRAY_CONTAINS;
                break;
            case 8:
                h0Var = C2817h0.IN;
                break;
            case 9:
                h0Var = C2817h0.ARRAY_CONTAINS_ANY;
                break;
            case 10:
                h0Var = C2817h0.NOT_IN;
                break;
            default:
                h0Var = null;
                break;
        }
        if (h0Var == null) {
            return C2817h0.UNRECOGNIZED;
        }
        return h0Var;
    }

    public final H0 z() {
        H0 h02 = this.value_;
        if (h02 == null) {
            return H0.H();
        }
        return h02;
    }
}
