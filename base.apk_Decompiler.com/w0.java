package c3;

import com.google.crypto.tink.shaded.protobuf.C2153g;
import com.google.crypto.tink.shaded.protobuf.C2154h;
import com.google.crypto.tink.shaded.protobuf.C2160n;
import com.google.crypto.tink.shaded.protobuf.C2165t;
import com.google.crypto.tink.shaded.protobuf.C2167v;
import com.google.crypto.tink.shaded.protobuf.T;
import com.google.crypto.tink.shaded.protobuf.W;
import v.C2717e;

public final class w0 extends C2167v {
    private static final w0 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile T PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private C2154h keyValue_ = C2154h.f18727s;
    private A0 params_;
    private int version_;

    static {
        w0 w0Var = new w0();
        DEFAULT_INSTANCE = w0Var;
        C2167v.w(w0.class, w0Var);
    }

    public static void A(w0 w0Var, C2153g gVar) {
        w0Var.getClass();
        w0Var.keyValue_ = gVar;
    }

    public static v0 E() {
        return (v0) DEFAULT_INSTANCE.i();
    }

    public static w0 F(C2154h hVar, C2160n nVar) {
        return (w0) C2167v.t(DEFAULT_INSTANCE, hVar, nVar);
    }

    public static void z(w0 w0Var, A0 a02) {
        w0Var.getClass();
        w0Var.params_ = a02;
        w0Var.bitField0_ |= 1;
    }

    public final C2154h B() {
        return this.keyValue_;
    }

    public final A0 C() {
        A0 a02 = this.params_;
        if (a02 == null) {
            return A0.A();
        }
        return a02;
    }

    public final int D() {
        return this.version_;
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [java.lang.Object, com.google.crypto.tink.shaded.protobuf.T] */
    public final Object j(int i6) {
        T t4;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new W(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"bitField0_", "version_", "params_", "keyValue_"});
        } else if (d6 == 3) {
            return new w0();
        } else {
            if (d6 == 4) {
                return new C2165t(DEFAULT_INSTANCE);
            }
            if (d6 == 5) {
                return DEFAULT_INSTANCE;
            }
            if (d6 == 6) {
                T t6 = PARSER;
                if (t6 != null) {
                    return t6;
                }
                synchronized (w0.class) {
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
