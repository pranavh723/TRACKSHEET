package c3;

import com.google.crypto.tink.shaded.protobuf.C2154h;
import com.google.crypto.tink.shaded.protobuf.C2160n;
import com.google.crypto.tink.shaded.protobuf.C2165t;
import com.google.crypto.tink.shaded.protobuf.C2167v;
import com.google.crypto.tink.shaded.protobuf.T;
import com.google.crypto.tink.shaded.protobuf.W;
import v.C2717e;

/* renamed from: c3.t  reason: case insensitive filesystem */
public final class C0676t extends C2167v {
    private static final C0676t DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile T PARSER;
    private int bitField0_;
    private int keySize_;
    private C0678v params_;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.crypto.tink.shaded.protobuf.v, c3.t] */
    static {
        ? vVar = new C2167v();
        DEFAULT_INSTANCE = vVar;
        C2167v.w(C0676t.class, vVar);
    }

    public static void A(C0676t tVar, int i6) {
        tVar.keySize_ = i6;
    }

    public static C0675s D() {
        return (C0675s) DEFAULT_INSTANCE.i();
    }

    public static C0676t E(C2154h hVar, C2160n nVar) {
        return (C0676t) C2167v.t(DEFAULT_INSTANCE, hVar, nVar);
    }

    public static void z(C0676t tVar, C0678v vVar) {
        tVar.getClass();
        tVar.params_ = vVar;
        tVar.bitField0_ |= 1;
    }

    public final int B() {
        return this.keySize_;
    }

    public final C0678v C() {
        C0678v vVar = this.params_;
        if (vVar == null) {
            return C0678v.A();
        }
        return vVar;
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [java.lang.Object, com.google.crypto.tink.shaded.protobuf.T] */
    public final Object j(int i6) {
        T t4;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new W(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"bitField0_", "params_", "keySize_"});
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
                synchronized (C0676t.class) {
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
