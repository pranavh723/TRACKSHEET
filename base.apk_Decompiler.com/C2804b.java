package w4;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.C2180a0;
import com.google.protobuf.C2200k0;
import com.google.protobuf.C2208o0;
import com.google.protobuf.D;
import java.util.Collections;
import java.util.Map;
import v.C2717e;

/* renamed from: w4.b  reason: case insensitive filesystem */
public final class C2804b extends D {
    public static final int AGGREGATE_FIELDS_FIELD_NUMBER = 2;
    private static final C2804b DEFAULT_INSTANCE;
    private static volatile C2200k0 PARSER;
    private C2180a0 aggregateFields_ = C2180a0.f19021s;

    static {
        C2804b bVar = new C2804b();
        DEFAULT_INSTANCE = bVar;
        D.r(C2804b.class, bVar);
    }

    public static C2804b u() {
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
                return new C2208o0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0001\u0000\u0000\u00022", new Object[]{"aggregateFields_", C2802a.f22322a});
            case 3:
                return new C2804b();
            case 4:
                return new B(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                C2200k0 k0Var2 = PARSER;
                if (k0Var2 != null) {
                    return k0Var2;
                }
                synchronized (C2804b.class) {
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

    public final Map t() {
        return Collections.unmodifiableMap(this.aggregateFields_);
    }
}
