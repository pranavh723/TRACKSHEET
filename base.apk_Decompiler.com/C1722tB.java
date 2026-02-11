package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.tB  reason: case insensitive filesystem */
public enum C1722tB {
    DOUBLE_LIST_PACKED(35, 3, r6),
    SINT64_LIST_PACKED(48, 3, r19);
    

    /* renamed from: u  reason: collision with root package name */
    public static final C1722tB[] f16703u = null;

    /* renamed from: r  reason: collision with root package name */
    public final int f16705r;

    static {
        f16703u = new C1722tB[r1];
        for (C1722tB tBVar : values()) {
            f16703u[tBVar.f16705r] = tBVar;
        }
    }

    /* access modifiers changed from: public */
    C1722tB(int i6, int i7, KB kb) {
        this.f16705r = i6;
        int i8 = i7 - 1;
        if (i8 == 1) {
            kb.getClass();
        } else if (i8 == 3) {
            kb.getClass();
        }
        if (i7 == 1) {
            KB kb2 = KB.f10525r;
            kb.ordinal();
        }
    }
}
