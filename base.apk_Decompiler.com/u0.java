package c3;

import com.google.crypto.tink.shaded.protobuf.C2167v;
import com.google.crypto.tink.shaded.protobuf.C2170y;
import com.google.crypto.tink.shaded.protobuf.T;
import com.google.crypto.tink.shaded.protobuf.V;
import com.google.crypto.tink.shaded.protobuf.W;
import v.C2717e;

public final class u0 extends C2167v {
    public static final int CONFIG_NAME_FIELD_NUMBER = 1;
    private static final u0 DEFAULT_INSTANCE;
    public static final int ENTRY_FIELD_NUMBER = 2;
    private static volatile T PARSER;
    private String configName_ = "";
    private C2170y entry_ = V.f18695v;

    static {
        u0 u0Var = new u0();
        DEFAULT_INSTANCE = u0Var;
        C2167v.w(u0.class, u0Var);
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [java.lang.Object, com.google.crypto.tink.shaded.protobuf.T] */
    public final Object j(int i6) {
        T t4;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new W(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"configName_", "entry_", C0659c0.class});
        } else if (d6 == 3) {
            return new u0();
        } else {
            if (d6 == 4) {
                return new K(DEFAULT_INSTANCE, 2);
            }
            if (d6 == 5) {
                return DEFAULT_INSTANCE;
            }
            if (d6 == 6) {
                T t6 = PARSER;
                if (t6 != null) {
                    return t6;
                }
                synchronized (u0.class) {
                    try {
                        T t7 = PARSER;
                        t4 = t7;
                        if (t7 == null) {
                            ? obj = new Object();
                            PARSER = obj;
                            t4 = obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return t4;
            }
            throw null;
        }
    }
}
