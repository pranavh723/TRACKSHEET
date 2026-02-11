package v4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import v.C2717e;
import w4.u0;

/* renamed from: v4.c  reason: case insensitive filesystem */
public final class C2759c extends D {
    private static final C2759c DEFAULT_INSTANCE;
    public static final int LIMIT_TYPE_FIELD_NUMBER = 3;
    public static final int PARENT_FIELD_NUMBER = 1;
    private static volatile C2200k0 PARSER = null;
    public static final int STRUCTURED_QUERY_FIELD_NUMBER = 2;
    private int limitType_;
    private String parent_ = "";
    private int queryTypeCase_ = 0;
    private Object queryType_;

    static {
        C2759c cVar = new C2759c();
        DEFAULT_INSTANCE = cVar;
        D.r(C2759c.class, cVar);
    }

    public static C2759c A(byte[] bArr) {
        return (C2759c) D.p(DEFAULT_INSTANCE, bArr);
    }

    public static void t(C2759c cVar, String str) {
        cVar.getClass();
        str.getClass();
        cVar.parent_ = str;
    }

    public static void u(C2759c cVar, u0 u0Var) {
        cVar.getClass();
        u0Var.getClass();
        cVar.queryType_ = u0Var;
        cVar.queryTypeCase_ = 2;
    }

    public static void v(C2759c cVar, C2758b bVar) {
        cVar.getClass();
        cVar.limitType_ = bVar.a();
    }

    public static C2757a z() {
        return (C2757a) DEFAULT_INSTANCE.g();
    }

    public final Object h(int i6) {
        C2200k0 k0Var;
        switch (C2717e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000\u0003\f", new Object[]{"queryType_", "queryTypeCase_", "parent_", u0.class, "limitType_"});
            case 3:
                return new C2759c();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2759c.class) {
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

    public final C2758b w() {
        C2758b bVar;
        int i6 = this.limitType_;
        if (i6 == 0) {
            bVar = C2758b.FIRST;
        } else if (i6 != 1) {
            bVar = null;
        } else {
            bVar = C2758b.LAST;
        }
        if (bVar == null) {
            return C2758b.UNRECOGNIZED;
        }
        return bVar;
    }

    public final String x() {
        return this.parent_;
    }

    public final u0 y() {
        if (this.queryTypeCase_ == 2) {
            return (u0) this.queryType_;
        }
        return u0.z();
    }
}
