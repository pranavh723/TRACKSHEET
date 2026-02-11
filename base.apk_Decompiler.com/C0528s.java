package androidx.datastore.preferences.protobuf;

import v.C2717e;

/* renamed from: androidx.datastore.preferences.protobuf.s  reason: case insensitive filesystem */
public enum C0528s {
    DOUBLE_LIST_PACKED(35, 3, r6),
    SINT64_LIST_PACKED(48, 3, r24);
    

    /* renamed from: u  reason: collision with root package name */
    public static final C0528s[] f7758u = null;

    /* renamed from: r  reason: collision with root package name */
    public final int f7760r;

    static {
        C0528s[] values = values();
        f7758u = new C0528s[values.length];
        for (C0528s sVar : values) {
            f7758u[sVar.f7760r] = sVar;
        }
    }

    /* access modifiers changed from: public */
    C0528s(int i6, int i7, B b6) {
        this.f7760r = i6;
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
