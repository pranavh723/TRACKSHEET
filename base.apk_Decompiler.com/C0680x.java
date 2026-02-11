package c3;

import com.google.crypto.tink.shaded.protobuf.C2153g;
import com.google.crypto.tink.shaded.protobuf.C2154h;
import com.google.crypto.tink.shaded.protobuf.C2160n;
import com.google.crypto.tink.shaded.protobuf.C2165t;
import com.google.crypto.tink.shaded.protobuf.C2167v;
import com.google.crypto.tink.shaded.protobuf.T;
import com.google.crypto.tink.shaded.protobuf.W;
import v.C2717e;

/* renamed from: c3.x  reason: case insensitive filesystem */
public final class C0680x extends C2167v {
    private static final C0680x DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile T PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C2154h keyValue_ = C2154h.f18727s;
    private int version_;

    static {
        C0680x xVar = new C0680x();
        DEFAULT_INSTANCE = xVar;
        C2167v.w(C0680x.class, xVar);
    }

    public static C0679w C() {
        return (C0679w) DEFAULT_INSTANCE.i();
    }

    public static C0680x D(C2154h hVar, C2160n nVar) {
        return (C0680x) C2167v.t(DEFAULT_INSTANCE, hVar, nVar);
    }

    public static T E() {
        return DEFAULT_INSTANCE.m();
    }

    public static void z(C0680x xVar, C2153g gVar) {
        xVar.getClass();
        xVar.keyValue_ = gVar;
    }

    public final C2154h A() {
        return this.keyValue_;
    }

    public final int B() {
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
            return new W(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
        } else if (d6 == 3) {
            return new C0680x();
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
                synchronized (C0680x.class) {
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
