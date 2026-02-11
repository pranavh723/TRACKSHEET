package com.google.protobuf;

import v.C2717e;

/* renamed from: com.google.protobuf.y  reason: case insensitive filesystem */
public enum C2222y {
    DOUBLE_LIST_PACKED(35, 3, r6),
    SINT64_LIST_PACKED(48, 3, r24);
    

    /* renamed from: u  reason: collision with root package name */
    public static final C2222y[] f19140u = null;

    /* renamed from: r  reason: collision with root package name */
    public final int f19142r;

    static {
        C2222y[] values = values();
        f19140u = new C2222y[values.length];
        for (C2222y yVar : values) {
            f19140u[yVar.f19142r] = yVar;
        }
    }

    /* access modifiers changed from: public */
    C2222y(int i6, int i7, O o6) {
        this.f19142r = i6;
        int d6 = C2717e.d(i7);
        if (d6 == 1) {
            o6.getClass();
        } else if (d6 == 3) {
            o6.getClass();
        }
        if (i7 == 1) {
            o6.ordinal();
        }
    }
}
