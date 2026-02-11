package c3;

import com.google.crypto.tink.shaded.protobuf.C2154h;
import com.google.crypto.tink.shaded.protobuf.C2160n;
import com.google.crypto.tink.shaded.protobuf.C2165t;
import com.google.crypto.tink.shaded.protobuf.C2167v;
import com.google.crypto.tink.shaded.protobuf.T;
import com.google.crypto.tink.shaded.protobuf.W;
import v.C2717e;

/* renamed from: c3.j  reason: case insensitive filesystem */
public final class C0667j extends C2167v {
    public static final int AES_CTR_KEY_FORMAT_FIELD_NUMBER = 1;
    private static final C0667j DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FORMAT_FIELD_NUMBER = 2;
    private static volatile T PARSER;
    private C0671n aesCtrKeyFormat_;
    private int bitField0_;
    private T hmacKeyFormat_;

    /* JADX WARNING: type inference failed for: r0v0, types: [c3.j, com.google.crypto.tink.shaded.protobuf.v] */
    static {
        ? vVar = new C2167v();
        DEFAULT_INSTANCE = vVar;
        C2167v.w(C0667j.class, vVar);
    }

    public static void A(C0667j jVar, T t4) {
        jVar.getClass();
        jVar.hmacKeyFormat_ = t4;
        jVar.bitField0_ |= 2;
    }

    public static C0666i D() {
        return (C0666i) DEFAULT_INSTANCE.i();
    }

    public static C0667j E(C2154h hVar, C2160n nVar) {
        return (C0667j) C2167v.t(DEFAULT_INSTANCE, hVar, nVar);
    }

    public static void z(C0667j jVar, C0671n nVar) {
        jVar.getClass();
        jVar.aesCtrKeyFormat_ = nVar;
        jVar.bitField0_ |= 1;
    }

    public final C0671n B() {
        C0671n nVar = this.aesCtrKeyFormat_;
        if (nVar == null) {
            return C0671n.B();
        }
        return nVar;
    }

    public final T C() {
        T t4 = this.hmacKeyFormat_;
        if (t4 == null) {
            return T.B();
        }
        return t4;
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [java.lang.Object, com.google.crypto.tink.shaded.protobuf.T] */
    public final Object j(int i6) {
        T t4;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new W(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "aesCtrKeyFormat_", "hmacKeyFormat_"});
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
                synchronized (C0667j.class) {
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
