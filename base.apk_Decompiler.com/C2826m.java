package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2206n0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import com.google.protobuf.K;
import com.google.protobuf.z0;
import v.C2717e;

/* renamed from: w4.m  reason: case insensitive filesystem */
public final class C2826m extends D {
    public static final int COMMIT_TIME_FIELD_NUMBER = 2;
    private static final C2826m DEFAULT_INSTANCE;
    private static volatile C2200k0 PARSER = null;
    public static final int WRITE_RESULTS_FIELD_NUMBER = 1;
    private int bitField0_;
    private z0 commitTime_;
    private K writeResults_ = C2206n0.f19082u;

    static {
        C2826m mVar = new C2826m();
        DEFAULT_INSTANCE = mVar;
        D.r(C2826m.class, mVar);
    }

    public static C2826m u() {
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
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"bitField0_", "writeResults_", P0.class, "commitTime_"});
            case 3:
                return new C2826m();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2826m.class) {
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

    public final z0 t() {
        z0 z0Var = this.commitTime_;
        if (z0Var == null) {
            return z0.v();
        }
        return z0Var;
    }

    public final P0 v(int i6) {
        return (P0) this.writeResults_.get(i6);
    }

    public final int w() {
        return this.writeResults_.size();
    }
}
