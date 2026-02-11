package c3;

import com.google.crypto.tink.shaded.protobuf.C2154h;
import com.google.crypto.tink.shaded.protobuf.C2160n;
import com.google.crypto.tink.shaded.protobuf.C2165t;
import com.google.crypto.tink.shaded.protobuf.C2167v;
import com.google.crypto.tink.shaded.protobuf.T;
import com.google.crypto.tink.shaded.protobuf.W;
import v.C2717e;

/* renamed from: c3.h  reason: case insensitive filesystem */
public final class C0665h extends C2167v {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final C0665h DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile T PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C0669l aesCtrKey_;
    private int bitField0_;
    private Q hmacKey_;
    private int version_;

    /* JADX WARNING: type inference failed for: r0v0, types: [c3.h, com.google.crypto.tink.shaded.protobuf.v] */
    static {
        ? vVar = new C2167v();
        DEFAULT_INSTANCE = vVar;
        C2167v.w(C0665h.class, vVar);
    }

    public static void A(C0665h hVar, Q q6) {
        hVar.getClass();
        hVar.hmacKey_ = q6;
        hVar.bitField0_ |= 2;
    }

    public static C0664g E() {
        return (C0664g) DEFAULT_INSTANCE.i();
    }

    public static C0665h F(C2154h hVar, C2160n nVar) {
        return (C0665h) C2167v.t(DEFAULT_INSTANCE, hVar, nVar);
    }

    public static T G() {
        return DEFAULT_INSTANCE.m();
    }

    public static void z(C0665h hVar, C0669l lVar) {
        hVar.getClass();
        hVar.aesCtrKey_ = lVar;
        hVar.bitField0_ |= 1;
    }

    public final C0669l B() {
        C0669l lVar = this.aesCtrKey_;
        if (lVar == null) {
            return C0669l.B();
        }
        return lVar;
    }

    public final Q C() {
        Q q6 = this.hmacKey_;
        if (q6 == null) {
            return Q.B();
        }
        return q6;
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
            return new W(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"bitField0_", "version_", "aesCtrKey_", "hmacKey_"});
        } else if (d6 == 3) {
            return new C2167v();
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
                synchronized (C0665h.class) {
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
