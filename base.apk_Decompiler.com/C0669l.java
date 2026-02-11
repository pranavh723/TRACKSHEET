package c3;

import com.google.crypto.tink.shaded.protobuf.C2153g;
import com.google.crypto.tink.shaded.protobuf.C2154h;
import com.google.crypto.tink.shaded.protobuf.C2165t;
import com.google.crypto.tink.shaded.protobuf.C2167v;
import com.google.crypto.tink.shaded.protobuf.T;
import com.google.crypto.tink.shaded.protobuf.W;
import v.C2717e;

/* renamed from: c3.l  reason: case insensitive filesystem */
public final class C0669l extends C2167v {
    private static final C0669l DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile T PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private C2154h keyValue_ = C2154h.f18727s;
    private C0673p params_;
    private int version_;

    static {
        C0669l lVar = new C0669l();
        DEFAULT_INSTANCE = lVar;
        C2167v.w(C0669l.class, lVar);
    }

    public static void A(C0669l lVar, C2153g gVar) {
        lVar.getClass();
        lVar.keyValue_ = gVar;
    }

    public static C0669l B() {
        return DEFAULT_INSTANCE;
    }

    public static C0668k F() {
        return (C0668k) DEFAULT_INSTANCE.i();
    }

    public static void z(C0669l lVar, C0673p pVar) {
        lVar.getClass();
        lVar.params_ = pVar;
        lVar.bitField0_ |= 1;
    }

    public final C2154h C() {
        return this.keyValue_;
    }

    public final C0673p D() {
        C0673p pVar = this.params_;
        if (pVar == null) {
            return C0673p.A();
        }
        return pVar;
    }

    public final int E() {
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
            return new C0669l();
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
                synchronized (C0669l.class) {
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
