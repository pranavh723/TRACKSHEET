package c3;

import com.google.crypto.tink.shaded.protobuf.C2154h;
import com.google.crypto.tink.shaded.protobuf.C2160n;
import com.google.crypto.tink.shaded.protobuf.C2165t;
import com.google.crypto.tink.shaded.protobuf.C2167v;
import com.google.crypto.tink.shaded.protobuf.T;
import com.google.crypto.tink.shaded.protobuf.W;
import v.C2717e;

/* renamed from: c3.b0  reason: case insensitive filesystem */
public final class C0657b0 extends C2167v {
    private static final C0657b0 DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    private static volatile T PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int outputPrefixType_;
    private String typeUrl_ = "";
    private C2154h value_ = C2154h.f18727s;

    static {
        C0657b0 b0Var = new C0657b0();
        DEFAULT_INSTANCE = b0Var;
        C2167v.w(C0657b0.class, b0Var);
    }

    public static void A(C0657b0 b0Var, C2154h hVar) {
        b0Var.getClass();
        hVar.getClass();
        b0Var.value_ = hVar;
    }

    public static void B(C0657b0 b0Var, t0 t0Var) {
        b0Var.getClass();
        b0Var.outputPrefixType_ = t0Var.b();
    }

    public static C0657b0 C() {
        return DEFAULT_INSTANCE;
    }

    public static C0655a0 G() {
        return (C0655a0) DEFAULT_INSTANCE.i();
    }

    public static C0655a0 H(C0657b0 b0Var) {
        C2165t i6 = DEFAULT_INSTANCE.i();
        i6.f(b0Var);
        return (C0655a0) i6;
    }

    public static C0657b0 I(byte[] bArr, C2160n nVar) {
        return (C0657b0) C2167v.u(DEFAULT_INSTANCE, bArr, nVar);
    }

    public static void z(C0657b0 b0Var, String str) {
        b0Var.getClass();
        str.getClass();
        b0Var.typeUrl_ = str;
    }

    public final t0 D() {
        t0 a6 = t0.a(this.outputPrefixType_);
        if (a6 == null) {
            return t0.UNRECOGNIZED;
        }
        return a6;
    }

    public final String E() {
        return this.typeUrl_;
    }

    public final C2154h F() {
        return this.value_;
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [java.lang.Object, com.google.crypto.tink.shaded.protobuf.T] */
    public final Object j(int i6) {
        T t4;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new W(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "outputPrefixType_"});
        } else if (d6 == 3) {
            return new C0657b0();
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
                synchronized (C0657b0.class) {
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
