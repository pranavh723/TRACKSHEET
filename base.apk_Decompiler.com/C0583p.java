package androidx.glance.appwidget.protobuf;

import v.C2717e;

/* renamed from: androidx.glance.appwidget.protobuf.p  reason: case insensitive filesystem */
public enum C0583p {
    DOUBLE_LIST_PACKED(35, 3, r6),
    SINT64_LIST_PACKED(48, 3, r24);
    

    /* renamed from: u  reason: collision with root package name */
    public static final C0583p[] f8171u = null;

    /* renamed from: r  reason: collision with root package name */
    public final int f8173r;

    static {
        C0583p[] values = values();
        f8171u = new C0583p[values.length];
        for (C0583p pVar : values) {
            f8171u[pVar.f8173r] = pVar;
        }
    }

    /* access modifiers changed from: public */
    C0583p(int i6, int i7, B b6) {
        this.f8173r = i6;
        int d6 = C2717e.d(i7);
        if (d6 == 1) {
            b6.getClass();
        } else if (d6 == 3) {
            b6.getClass();
        }
        if (i7 == 1) {
            b6.ordinal();
        }
    }
}
