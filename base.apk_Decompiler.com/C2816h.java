package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2201l;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import com.google.protobuf.z0;
import v.C2717e;

/* renamed from: w4.h  reason: case insensitive filesystem */
public final class C2816h extends D {
    private static final C2816h DEFAULT_INSTANCE;
    public static final int FOUND_FIELD_NUMBER = 1;
    public static final int MISSING_FIELD_NUMBER = 2;
    private static volatile C2200k0 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 4;
    public static final int TRANSACTION_FIELD_NUMBER = 3;
    private int bitField0_;
    private z0 readTime_;
    private int resultCase_ = 0;
    private Object result_;
    private C2201l transaction_ = C2201l.f19059s;

    static {
        C2816h hVar = new C2816h();
        DEFAULT_INSTANCE = hVar;
        D.r(C2816h.class, hVar);
    }

    public static C2816h t() {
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
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002Ȼ\u0000\u0003\n\u0004ဉ\u0000", new Object[]{"result_", "resultCase_", "bitField0_", r.class, "transaction_", "readTime_"});
            case 3:
                return new C2816h();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2816h.class) {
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

    public final r u() {
        if (this.resultCase_ == 1) {
            return (r) this.result_;
        }
        return r.w();
    }

    public final String v() {
        if (this.resultCase_ == 2) {
            return (String) this.result_;
        }
        return "";
    }

    public final z0 w() {
        z0 z0Var = this.readTime_;
        if (z0Var == null) {
            return z0.v();
        }
        return z0Var;
    }

    public final int x() {
        int i6 = this.resultCase_;
        if (i6 == 0) {
            return 3;
        }
        int i7 = 1;
        if (i6 != 1) {
            i7 = 2;
            if (i6 != 2) {
                return 0;
            }
        }
        return i7;
    }
}
