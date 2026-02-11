package c3;

import com.google.crypto.tink.shaded.protobuf.C2154h;
import com.google.crypto.tink.shaded.protobuf.C2160n;
import com.google.crypto.tink.shaded.protobuf.C2165t;
import com.google.crypto.tink.shaded.protobuf.C2167v;
import com.google.crypto.tink.shaded.protobuf.T;
import com.google.crypto.tink.shaded.protobuf.W;
import v.C2717e;

/* renamed from: c3.z  reason: case insensitive filesystem */
public final class C0682z extends C2167v {
    private static final C0682z DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    private static volatile T PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int keySize_;
    private int version_;

    /* JADX WARNING: type inference failed for: r0v0, types: [c3.z, com.google.crypto.tink.shaded.protobuf.v] */
    static {
        ? vVar = new C2167v();
        DEFAULT_INSTANCE = vVar;
        C2167v.w(C0682z.class, vVar);
    }

    public static C0681y C() {
        return (C0681y) DEFAULT_INSTANCE.i();
    }

    public static C0682z D(C2154h hVar, C2160n nVar) {
        return (C0682z) C2167v.t(DEFAULT_INSTANCE, hVar, nVar);
    }

    public static void z(C0682z zVar, int i6) {
        zVar.keySize_ = i6;
    }

    public final int A() {
        return this.keySize_;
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
            return new W(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"keySize_", "version_"});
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
                synchronized (C0682z.class) {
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
