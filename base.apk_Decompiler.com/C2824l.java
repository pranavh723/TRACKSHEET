package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2181b;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2201l;
import com.google.protobuf.C2206n0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import com.google.protobuf.K;
import v.C2717e;

/* renamed from: w4.l  reason: case insensitive filesystem */
public final class C2824l extends D {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final C2824l DEFAULT_INSTANCE;
    private static volatile C2200k0 PARSER = null;
    public static final int TRANSACTION_FIELD_NUMBER = 3;
    public static final int WRITES_FIELD_NUMBER = 2;
    private String database_ = "";
    private C2201l transaction_ = C2201l.f19059s;
    private K writes_ = C2206n0.f19082u;

    static {
        C2824l lVar = new C2824l();
        DEFAULT_INSTANCE = lVar;
        D.r(C2824l.class, lVar);
    }

    public static void t(C2824l lVar, String str) {
        lVar.getClass();
        str.getClass();
        lVar.database_ = str;
    }

    public static void u(C2824l lVar, K0 k0) {
        lVar.getClass();
        K k5 = lVar.writes_;
        if (!((C2181b) k5).f19023r) {
            lVar.writes_ = D.n(k5);
        }
        lVar.writes_.add(k0);
    }

    public static C2824l v() {
        return DEFAULT_INSTANCE;
    }

    public static C2822k w() {
        return (C2822k) DEFAULT_INSTANCE.g();
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003\n", new Object[]{"database_", "writes_", K0.class, "transaction_"});
            case 3:
                return new C2824l();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2824l.class) {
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
}
