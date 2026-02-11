package w4;

import com.google.protobuf.I;

/* renamed from: w4.f0  reason: case insensitive filesystem */
public enum C2813f0 implements I {
    DIRECTION_UNSPECIFIED(0),
    ASCENDING(1),
    DESCENDING(2),
    UNRECOGNIZED(-1);
    

    /* renamed from: r  reason: collision with root package name */
    public final int f22334r;

    /* access modifiers changed from: public */
    C2813f0(int i6) {
        this.f22334r = i6;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f22334r;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
