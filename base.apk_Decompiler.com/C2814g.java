package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2181b;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2206n0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import com.google.protobuf.K;
import com.google.protobuf.z0;
import v.C2717e;

/* renamed from: w4.g  reason: case insensitive filesystem */
public final class C2814g extends D {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final C2814g DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 2;
    public static final int MASK_FIELD_NUMBER = 3;
    public static final int NEW_TRANSACTION_FIELD_NUMBER = 5;
    private static volatile C2200k0 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 7;
    public static final int TRANSACTION_FIELD_NUMBER = 4;
    private int bitField0_;
    private int consistencySelectorCase_ = 0;
    private Object consistencySelector_;
    private String database_ = "";
    private K documents_ = C2206n0.f19082u;
    private C2838v mask_;

    static {
        C2814g gVar = new C2814g();
        DEFAULT_INSTANCE = gVar;
        D.r(C2814g.class, gVar);
    }

    public static void t(C2814g gVar, String str) {
        gVar.getClass();
        str.getClass();
        gVar.database_ = str;
    }

    public static void u(C2814g gVar, String str) {
        gVar.getClass();
        str.getClass();
        K k5 = gVar.documents_;
        if (!((C2181b) k5).f19023r) {
            gVar.documents_ = D.n(k5);
        }
        gVar.documents_.add(str);
    }

    public static C2814g v() {
        return DEFAULT_INSTANCE;
    }

    public static C2812f w() {
        return (C2812f) DEFAULT_INSTANCE.g();
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ț\u0003ဉ\u0000\u0004=\u0000\u0005<\u0000\u0007<\u0000", new Object[]{"consistencySelector_", "consistencySelectorCase_", "bitField0_", "database_", "documents_", "mask_", F0.class, z0.class});
            case 3:
                return new C2814g();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2814g.class) {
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
