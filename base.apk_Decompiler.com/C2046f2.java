package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.f2  reason: case insensitive filesystem */
public enum C2046f2 {
    DOUBLE_LIST_PACKED(35, 3, r6),
    SINT64_LIST_PACKED(48, 3, r19);
    

    /* renamed from: u  reason: collision with root package name */
    public static final C2046f2[] f18431u = null;

    /* renamed from: r  reason: collision with root package name */
    public final int f18433r;

    static {
        f18431u = new C2046f2[r1];
        for (C2046f2 f2Var : values()) {
            f18431u[f2Var.f18433r] = f2Var;
        }
    }

    /* access modifiers changed from: public */
    C2046f2(int i6, int i7, C2115t2 t2Var) {
        this.f18433r = i6;
        int i8 = i7 - 1;
        if (i8 == 1) {
            t2Var.getClass();
        } else if (i8 == 3) {
            t2Var.getClass();
        }
        if (i7 == 1) {
            C2115t2 t2Var2 = C2115t2.f18532r;
            t2Var.ordinal();
        }
    }
}
