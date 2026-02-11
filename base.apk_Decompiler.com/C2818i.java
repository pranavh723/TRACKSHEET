package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2201l;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import v.C2717e;

/* renamed from: w4.i  reason: case insensitive filesystem */
public final class C2818i extends D {
    public static final int BITMAP_FIELD_NUMBER = 1;
    private static final C2818i DEFAULT_INSTANCE;
    public static final int PADDING_FIELD_NUMBER = 2;
    private static volatile C2200k0 PARSER;
    private C2201l bitmap_ = C2201l.f19059s;
    private int padding_;

    static {
        C2818i iVar = new C2818i();
        DEFAULT_INSTANCE = iVar;
        D.r(C2818i.class, iVar);
    }

    public static C2818i u() {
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
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002\u0004", new Object[]{"bitmap_", "padding_"});
            case 3:
                return new C2818i();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2818i.class) {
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

    public final C2201l t() {
        return this.bitmap_;
    }

    public final int v() {
        return this.padding_;
    }
}
