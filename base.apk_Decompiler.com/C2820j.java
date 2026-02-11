package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import v.C2717e;

/* renamed from: w4.j  reason: case insensitive filesystem */
public final class C2820j extends D {
    public static final int BITS_FIELD_NUMBER = 1;
    private static final C2820j DEFAULT_INSTANCE;
    public static final int HASH_COUNT_FIELD_NUMBER = 2;
    private static volatile C2200k0 PARSER;
    private int bitField0_;
    private C2818i bits_;
    private int hashCount_;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.protobuf.D, w4.j] */
    static {
        ? d6 = new D();
        DEFAULT_INSTANCE = d6;
        D.r(C2820j.class, d6);
    }

    public static C2820j u() {
        return DEFAULT_INSTANCE;
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"bitField0_", "bits_", "hashCount_"});
            case 3:
                return new D();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2820j.class) {
                    try {
                        k0Var = PARSER;
                        if (k0Var == null) {
                            k0Var = new C(DEFAULT_INSTANCE);
                            PARSER = k0Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return k0Var;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final C2818i t() {
        C2818i iVar = this.bits_;
        if (iVar == null) {
            return C2818i.u();
        }
        return iVar;
    }

    public final int v() {
        return this.hashCount_;
    }

    public final boolean w() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }
}
