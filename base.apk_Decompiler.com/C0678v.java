package c3;

import com.google.crypto.tink.shaded.protobuf.C2165t;
import com.google.crypto.tink.shaded.protobuf.C2167v;
import com.google.crypto.tink.shaded.protobuf.T;
import com.google.crypto.tink.shaded.protobuf.W;
import v.C2717e;

/* renamed from: c3.v  reason: case insensitive filesystem */
public final class C0678v extends C2167v {
    private static final C0678v DEFAULT_INSTANCE;
    public static final int IV_SIZE_FIELD_NUMBER = 1;
    private static volatile T PARSER;
    private int ivSize_;

    /* JADX WARNING: type inference failed for: r0v0, types: [c3.v, com.google.crypto.tink.shaded.protobuf.v] */
    static {
        ? vVar = new C2167v();
        DEFAULT_INSTANCE = vVar;
        C2167v.w(C0678v.class, vVar);
    }

    public static C0678v A() {
        return DEFAULT_INSTANCE;
    }

    public static C0677u C() {
        return (C0677u) DEFAULT_INSTANCE.i();
    }

    public static void z(C0678v vVar, int i6) {
        vVar.ivSize_ = i6;
    }

    public final int B() {
        return this.ivSize_;
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [java.lang.Object, com.google.crypto.tink.shaded.protobuf.T] */
    public final Object j(int i6) {
        T t4;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new W(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"ivSize_"});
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
                synchronized (C0678v.class) {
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
