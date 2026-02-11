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
import java.util.List;
import v.C2717e;

/* renamed from: w4.o  reason: case insensitive filesystem */
public final class C2830o extends D {
    public static final int BEFORE_FIELD_NUMBER = 2;
    private static final C2830o DEFAULT_INSTANCE;
    private static volatile C2200k0 PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private boolean before_;
    private K values_ = C2206n0.f19082u;

    static {
        C2830o oVar = new C2830o();
        DEFAULT_INSTANCE = oVar;
        D.r(C2830o.class, oVar);
    }

    public static void t(C2830o oVar, Iterable iterable) {
        K k5 = oVar.values_;
        if (!((C2181b) k5).f19023r) {
            oVar.values_ = D.n(k5);
        }
        C2179a.b((List) iterable, oVar.values_);
    }

    public static void u(C2830o oVar, boolean z3) {
        oVar.before_ = z3;
    }

    public static C2830o w() {
        return DEFAULT_INSTANCE;
    }

    public static C2828n x() {
        return (C2828n) DEFAULT_INSTANCE.g();
    }

    public final List a() {
        return this.values_;
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0007", new Object[]{"values_", H0.class, "before_"});
            case 3:
                return new C2830o();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2830o.class) {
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

    public final boolean v() {
        return this.before_;
    }
}
