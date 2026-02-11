package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import v.C2717e;

/* renamed from: w4.B  reason: case insensitive filesystem */
public final class C2800B extends D {
    public static final int COUNT_FIELD_NUMBER = 2;
    private static final C2800B DEFAULT_INSTANCE;
    private static volatile C2200k0 PARSER = null;
    public static final int TARGET_ID_FIELD_NUMBER = 1;
    public static final int UNCHANGED_NAMES_FIELD_NUMBER = 3;
    private int bitField0_;
    private int count_;
    private int targetId_;
    private C2820j unchangedNames_;

    /* JADX WARNING: type inference failed for: r0v0, types: [w4.B, com.google.protobuf.D] */
    static {
        ? d6 = new D();
        DEFAULT_INSTANCE = d6;
        D.r(C2800B.class, d6);
    }

    public static C2800B u() {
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
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003ဉ\u0000", new Object[]{"bitField0_", "targetId_", "count_", "unchangedNames_"});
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
                synchronized (C2800B.class) {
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

    public final int t() {
        return this.count_;
    }

    public final int v() {
        return this.targetId_;
    }

    public final C2820j w() {
        C2820j jVar = this.unchangedNames_;
        if (jVar == null) {
            return C2820j.u();
        }
        return jVar;
    }
}
