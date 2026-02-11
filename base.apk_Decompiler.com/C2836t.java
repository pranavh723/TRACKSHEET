package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import com.google.protobuf.H;
import com.google.protobuf.J;
import com.google.protobuf.z0;
import v.C2717e;

/* renamed from: w4.t  reason: case insensitive filesystem */
public final class C2836t extends D {
    private static final C2836t DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    private static volatile C2200k0 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 4;
    public static final int REMOVED_TARGET_IDS_FIELD_NUMBER = 6;
    private int bitField0_;
    private String document_ = "";
    private z0 readTime_;
    private int removedTargetIdsMemoizedSerializedSize = -1;
    private J removedTargetIds_ = H.f18963u;

    static {
        C2836t tVar = new C2836t();
        DEFAULT_INSTANCE = tVar;
        D.r(C2836t.class, tVar);
    }

    public static C2836t t() {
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
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0001\u0000\u0001Ȉ\u0004ဉ\u0000\u0006'", new Object[]{"bitField0_", "document_", "readTime_", "removedTargetIds_"});
            case 3:
                return new C2836t();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2836t.class) {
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

    public final String u() {
        return this.document_;
    }

    public final z0 v() {
        z0 z0Var = this.readTime_;
        if (z0Var == null) {
            return z0.v();
        }
        return z0Var;
    }

    public final J w() {
        return this.removedTargetIds_;
    }
}
