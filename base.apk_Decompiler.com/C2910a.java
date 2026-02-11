package x4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2187e;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2206n0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import com.google.protobuf.K;
import v.C2717e;

/* renamed from: x4.a  reason: case insensitive filesystem */
public final class C2910a extends D {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final C2910a DEFAULT_INSTANCE;
    public static final int DETAILS_FIELD_NUMBER = 3;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    private static volatile C2200k0 PARSER;
    private int code_;
    private K details_ = C2206n0.f19082u;
    private String message_ = "";

    static {
        C2910a aVar = new C2910a();
        DEFAULT_INSTANCE = aVar;
        D.r(C2910a.class, aVar);
    }

    public static C2910a u() {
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
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003\u001b", new Object[]{"code_", "message_", "details_", C2187e.class});
            case 3:
                return new C2910a();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2910a.class) {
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
        return this.code_;
    }

    public final String v() {
        return this.message_;
    }
}
