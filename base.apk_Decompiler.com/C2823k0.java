package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import v.C2717e;

/* renamed from: w4.k0  reason: case insensitive filesystem */
public final class C2823k0 extends D {
    private static final C2823k0 DEFAULT_INSTANCE;
    public static final int FIELD_PATH_FIELD_NUMBER = 2;
    private static volatile C2200k0 PARSER;
    private String fieldPath_ = "";

    static {
        C2823k0 k0Var = new C2823k0();
        DEFAULT_INSTANCE = k0Var;
        D.r(C2823k0.class, k0Var);
    }

    public static void t(C2823k0 k0Var, String str) {
        k0Var.getClass();
        str.getClass();
        k0Var.fieldPath_ = str;
    }

    public static C2823k0 u() {
        return DEFAULT_INSTANCE;
    }

    public static C2821j0 w() {
        return (C2821j0) DEFAULT_INSTANCE.g();
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002Ȉ", new Object[]{"fieldPath_"});
            case 3:
                return new C2823k0();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2823k0.class) {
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

    public final String v() {
        return this.fieldPath_;
    }
}
