package y4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import v.C2717e;

/* renamed from: y4.b  reason: case insensitive filesystem */
public final class C2948b extends D {
    private static final C2948b DEFAULT_INSTANCE;
    public static final int LATITUDE_FIELD_NUMBER = 1;
    public static final int LONGITUDE_FIELD_NUMBER = 2;
    private static volatile C2200k0 PARSER;
    private double latitude_;
    private double longitude_;

    /* JADX WARNING: type inference failed for: r0v0, types: [y4.b, com.google.protobuf.D] */
    static {
        ? d6 = new D();
        DEFAULT_INSTANCE = d6;
        D.r(C2948b.class, d6);
    }

    public static void t(C2948b bVar, double d6) {
        bVar.latitude_ = d6;
    }

    public static void u(C2948b bVar, double d6) {
        bVar.longitude_ = d6;
    }

    public static C2948b v() {
        return DEFAULT_INSTANCE;
    }

    public static C2947a y() {
        return (C2947a) DEFAULT_INSTANCE.g();
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\u0000", new Object[]{"latitude_", "longitude_"});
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
                synchronized (C2948b.class) {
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

    public final double w() {
        return this.latitude_;
    }

    public final double x() {
        return this.longitude_;
    }
}
