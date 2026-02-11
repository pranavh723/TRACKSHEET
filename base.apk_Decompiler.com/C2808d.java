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

/* renamed from: w4.d  reason: case insensitive filesystem */
public final class C2808d extends D implements C2810e {
    private static final C2808d DEFAULT_INSTANCE;
    private static volatile C2200k0 PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private K values_ = C2206n0.f19082u;

    static {
        C2808d dVar = new C2808d();
        DEFAULT_INSTANCE = dVar;
        D.r(C2808d.class, dVar);
    }

    public static void t(C2808d dVar, H0 h02) {
        dVar.getClass();
        h02.getClass();
        K k5 = dVar.values_;
        if (!((C2181b) k5).f19023r) {
            dVar.values_ = D.n(k5);
        }
        dVar.values_.add(h02);
    }

    public static void u(C2808d dVar, List list) {
        K k5 = dVar.values_;
        if (!((C2181b) k5).f19023r) {
            dVar.values_ = D.n(k5);
        }
        C2179a.b(list, dVar.values_);
    }

    public static void v(C2808d dVar, int i6) {
        K k5 = dVar.values_;
        if (!((C2181b) k5).f19023r) {
            dVar.values_ = D.n(k5);
        }
        dVar.values_.remove(i6);
    }

    public static C2808d w() {
        return DEFAULT_INSTANCE;
    }

    public static C2806c z() {
        return (C2806c) DEFAULT_INSTANCE.g();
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
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", H0.class});
            case 3:
                return new C2808d();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2808d.class) {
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

    public final H0 x(int i6) {
        return (H0) this.values_.get(i6);
    }

    public final int y() {
        return this.values_.size();
    }
}
