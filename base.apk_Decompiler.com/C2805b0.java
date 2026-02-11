package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import v.C2717e;

/* renamed from: w4.b0  reason: case insensitive filesystem */
public final class C2805b0 extends D {
    public static final int ALL_DESCENDANTS_FIELD_NUMBER = 3;
    public static final int COLLECTION_ID_FIELD_NUMBER = 2;
    private static final C2805b0 DEFAULT_INSTANCE;
    private static volatile C2200k0 PARSER;
    private boolean allDescendants_;
    private String collectionId_ = "";

    static {
        C2805b0 b0Var = new C2805b0();
        DEFAULT_INSTANCE = b0Var;
        D.r(C2805b0.class, b0Var);
    }

    public static void t(C2805b0 b0Var, String str) {
        b0Var.getClass();
        str.getClass();
        b0Var.collectionId_ = str;
    }

    public static void u(C2805b0 b0Var) {
        b0Var.allDescendants_ = true;
    }

    public static C2803a0 x() {
        return (C2803a0) DEFAULT_INSTANCE.g();
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002Ȉ\u0003\u0007", new Object[]{"collectionId_", "allDescendants_"});
            case 3:
                return new C2805b0();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2805b0.class) {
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
        return this.allDescendants_;
    }

    public final String w() {
        return this.collectionId_;
    }
}
