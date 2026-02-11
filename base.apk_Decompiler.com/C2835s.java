package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import com.google.protobuf.H;
import com.google.protobuf.J;
import v.C2717e;

/* renamed from: w4.s  reason: case insensitive filesystem */
public final class C2835s extends D {
    private static final C2835s DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    private static volatile C2200k0 PARSER = null;
    public static final int REMOVED_TARGET_IDS_FIELD_NUMBER = 6;
    public static final int TARGET_IDS_FIELD_NUMBER = 5;
    private int bitField0_;
    private r document_;
    private int removedTargetIdsMemoizedSerializedSize = -1;
    private J removedTargetIds_;
    private int targetIdsMemoizedSerializedSize = -1;
    private J targetIds_;

    static {
        C2835s sVar = new C2835s();
        DEFAULT_INSTANCE = sVar;
        D.r(C2835s.class, sVar);
    }

    public C2835s() {
        H h6 = H.f18963u;
        this.targetIds_ = h6;
        this.removedTargetIds_ = h6;
    }

    public static C2835s t() {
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
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0002\u0000\u0001ဉ\u0000\u0005'\u0006'", new Object[]{"bitField0_", "document_", "targetIds_", "removedTargetIds_"});
            case 3:
                return new C2835s();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2835s.class) {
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
        r rVar = this.document_;
        if (rVar == null) {
            return r.w();
        }
        return rVar;
    }

    public final J v() {
        return this.removedTargetIds_;
    }

    public final J w() {
        return this.targetIds_;
    }
}
