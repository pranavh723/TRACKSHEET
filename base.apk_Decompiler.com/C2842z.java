package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import v.C2717e;

/* renamed from: w4.z  reason: case insensitive filesystem */
public final class C2842z extends D {
    public static final int APPEND_MISSING_ELEMENTS_FIELD_NUMBER = 6;
    private static final C2842z DEFAULT_INSTANCE;
    public static final int FIELD_PATH_FIELD_NUMBER = 1;
    public static final int INCREMENT_FIELD_NUMBER = 3;
    public static final int MAXIMUM_FIELD_NUMBER = 4;
    public static final int MINIMUM_FIELD_NUMBER = 5;
    private static volatile C2200k0 PARSER = null;
    public static final int REMOVE_ALL_FROM_ARRAY_FIELD_NUMBER = 7;
    public static final int SET_TO_SERVER_VALUE_FIELD_NUMBER = 2;
    private String fieldPath_ = "";
    private int transformTypeCase_ = 0;
    private Object transformType_;

    static {
        C2842z zVar = new C2842z();
        DEFAULT_INSTANCE = zVar;
        D.r(C2842z.class, zVar);
    }

    public static C2840x E() {
        return (C2840x) DEFAULT_INSTANCE.g();
    }

    public static void t(C2842z zVar, C2808d dVar) {
        zVar.getClass();
        zVar.transformType_ = dVar;
        zVar.transformTypeCase_ = 6;
    }

    public static void u(C2842z zVar, String str) {
        zVar.getClass();
        str.getClass();
        zVar.fieldPath_ = str;
    }

    public static void v(C2842z zVar, C2808d dVar) {
        zVar.getClass();
        zVar.transformType_ = dVar;
        zVar.transformTypeCase_ = 7;
    }

    public static void w(C2842z zVar) {
        C2841y yVar = C2841y.REQUEST_TIME;
        zVar.getClass();
        zVar.transformType_ = Integer.valueOf(yVar.a());
        zVar.transformTypeCase_ = 2;
    }

    public static void x(C2842z zVar, H0 h02) {
        zVar.getClass();
        h02.getClass();
        zVar.transformType_ = h02;
        zVar.transformTypeCase_ = 3;
    }

    public final H0 A() {
        if (this.transformTypeCase_ == 3) {
            return (H0) this.transformType_;
        }
        return H0.H();
    }

    public final C2808d B() {
        if (this.transformTypeCase_ == 7) {
            return (C2808d) this.transformType_;
        }
        return C2808d.w();
    }

    public final C2841y C() {
        int i6 = this.transformTypeCase_;
        C2841y yVar = C2841y.SERVER_VALUE_UNSPECIFIED;
        if (i6 == 2) {
            int intValue = ((Integer) this.transformType_).intValue();
            if (intValue != 0) {
                if (intValue != 1) {
                    yVar = null;
                } else {
                    yVar = C2841y.REQUEST_TIME;
                }
            }
            if (yVar == null) {
                return C2841y.UNRECOGNIZED;
            }
        }
        return yVar;
    }

    public final int D() {
        int i6 = this.transformTypeCase_;
        if (i6 == 0) {
            return 7;
        }
        switch (i6) {
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            default:
                return 0;
        }
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"transformType_", "transformTypeCase_", "fieldPath_", H0.class, H0.class, H0.class, C2808d.class, C2808d.class});
            case 3:
                return new C2842z();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2842z.class) {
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

    public final C2808d y() {
        if (this.transformTypeCase_ == 6) {
            return (C2808d) this.transformType_;
        }
        return C2808d.w();
    }

    public final String z() {
        return this.fieldPath_;
    }
}
