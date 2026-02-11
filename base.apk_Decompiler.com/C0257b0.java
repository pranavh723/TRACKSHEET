package O4;

import M4.k0;
import n.C2477s;

/* renamed from: O4.b0  reason: case insensitive filesystem */
public enum C0257b0 {
    INTERNAL_ERROR(2, r3);
    

    /* renamed from: u  reason: collision with root package name */
    public static final C0257b0[] f4051u = null;

    /* renamed from: r  reason: collision with root package name */
    public final int f4053r;

    /* renamed from: s  reason: collision with root package name */
    public final k0 f4054s;

    static {
        C0257b0[] values = values();
        C0257b0[] b0VarArr = new C0257b0[(((int) ((long) values[values.length - 1].f4053r)) + 1)];
        for (C0257b0 b0Var : values) {
            b0VarArr[(int) ((long) b0Var.f4053r)] = b0Var;
        }
        f4051u = b0VarArr;
    }

    /* access modifiers changed from: public */
    C0257b0(int i6, k0 k0Var) {
        this.f4053r = i6;
        String str = "HTTP/2 error code: " + name();
        if (k0Var.f3183b != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" (");
            str = C2477s.h(sb, k0Var.f3183b, ")");
        }
        this.f4054s = k0Var.g(str);
    }
}
