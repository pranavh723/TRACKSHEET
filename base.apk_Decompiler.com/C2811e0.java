package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2179a;
import com.google.protobuf.C2181b;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2206n0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import com.google.protobuf.K;
import java.util.ArrayList;
import v.C2717e;

/* renamed from: w4.e0  reason: case insensitive filesystem */
public final class C2811e0 extends D {
    private static final C2811e0 DEFAULT_INSTANCE;
    public static final int FILTERS_FIELD_NUMBER = 2;
    public static final int OP_FIELD_NUMBER = 1;
    private static volatile C2200k0 PARSER;
    private K filters_ = C2206n0.f19082u;
    private int op_;

    static {
        C2811e0 e0Var = new C2811e0();
        DEFAULT_INSTANCE = e0Var;
        D.r(C2811e0.class, e0Var);
    }

    public static void t(C2811e0 e0Var, C2809d0 d0Var) {
        e0Var.getClass();
        e0Var.op_ = d0Var.a();
    }

    public static void u(C2811e0 e0Var, ArrayList arrayList) {
        K k5 = e0Var.filters_;
        if (!((C2181b) k5).f19023r) {
            e0Var.filters_ = D.n(k5);
        }
        C2179a.b(arrayList, e0Var.filters_);
    }

    public static C2811e0 v() {
        return DEFAULT_INSTANCE;
    }

    public static C2807c0 y() {
        return (C2807c0) DEFAULT_INSTANCE.g();
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"op_", "filters_", C2829n0.class});
            case 3:
                return new C2811e0();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2811e0.class) {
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

    public final K w() {
        return this.filters_;
    }

    public final C2809d0 x() {
        C2809d0 d0Var;
        int i6 = this.op_;
        if (i6 == 0) {
            d0Var = C2809d0.OPERATOR_UNSPECIFIED;
        } else if (i6 == 1) {
            d0Var = C2809d0.AND;
        } else if (i6 != 2) {
            d0Var = null;
        } else {
            d0Var = C2809d0.OR;
        }
        if (d0Var == null) {
            return C2809d0.UNRECOGNIZED;
        }
        return d0Var;
    }
}
