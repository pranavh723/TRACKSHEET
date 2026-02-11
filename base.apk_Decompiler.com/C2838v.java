package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2181b;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2206n0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import com.google.protobuf.K;
import v.C2717e;

/* renamed from: w4.v  reason: case insensitive filesystem */
public final class C2838v extends D {
    private static final C2838v DEFAULT_INSTANCE;
    public static final int FIELD_PATHS_FIELD_NUMBER = 1;
    private static volatile C2200k0 PARSER;
    private K fieldPaths_ = C2206n0.f19082u;

    static {
        C2838v vVar = new C2838v();
        DEFAULT_INSTANCE = vVar;
        D.r(C2838v.class, vVar);
    }

    public static void t(C2838v vVar, String str) {
        vVar.getClass();
        str.getClass();
        K k5 = vVar.fieldPaths_;
        if (!((C2181b) k5).f19023r) {
            vVar.fieldPaths_ = D.n(k5);
        }
        vVar.fieldPaths_.add(str);
    }

    public static C2838v u() {
        return DEFAULT_INSTANCE;
    }

    public static C2837u x() {
        return (C2837u) DEFAULT_INSTANCE.g();
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"fieldPaths_"});
            case 3:
                return new C2838v();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2838v.class) {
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

    public final String v(int i6) {
        return (String) this.fieldPaths_.get(i6);
    }

    public final int w() {
        return this.fieldPaths_.size();
    }
}
