package c3;

import com.google.crypto.tink.shaded.protobuf.C2153g;
import com.google.crypto.tink.shaded.protobuf.C2154h;
import com.google.crypto.tink.shaded.protobuf.C2160n;
import com.google.crypto.tink.shaded.protobuf.C2165t;
import com.google.crypto.tink.shaded.protobuf.C2167v;
import com.google.crypto.tink.shaded.protobuf.T;
import com.google.crypto.tink.shaded.protobuf.W;
import v.C2717e;

/* renamed from: c3.b  reason: case insensitive filesystem */
public final class C0656b extends C2167v {
    private static final C0656b DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile T PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private C2154h keyValue_ = C2154h.f18727s;
    private C0663f params_;
    private int version_;

    static {
        C0656b bVar = new C0656b();
        DEFAULT_INSTANCE = bVar;
        C2167v.w(C0656b.class, bVar);
    }

    public static void A(C0656b bVar, C0663f fVar) {
        bVar.getClass();
        bVar.params_ = fVar;
        bVar.bitField0_ |= 1;
    }

    public static C0654a E() {
        return (C0654a) DEFAULT_INSTANCE.i();
    }

    public static C0656b F(C2154h hVar, C2160n nVar) {
        return (C0656b) C2167v.t(DEFAULT_INSTANCE, hVar, nVar);
    }

    public static T G() {
        return DEFAULT_INSTANCE.m();
    }

    public static void z(C0656b bVar, C2153g gVar) {
        bVar.getClass();
        bVar.keyValue_ = gVar;
    }

    public final C2154h B() {
        return this.keyValue_;
    }

    public final C0663f C() {
        C0663f fVar = this.params_;
        if (fVar == null) {
            return C0663f.A();
        }
        return fVar;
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
            return new W(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"bitField0_", "version_", "keyValue_", "params_"});
        } else if (d6 == 3) {
            return new C0656b();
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
                synchronized (C0656b.class) {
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
