package u4;

import com.google.protobuf.I;

/* renamed from: u4.b  reason: case insensitive filesystem */
public enum C2704b implements I {
    CONTAINS(1),
    UNRECOGNIZED(-1);
    

    /* renamed from: r  reason: collision with root package name */
    public final int f21840r;

    /* access modifiers changed from: public */
    C2704b(int i6) {
        this.f21840r = i6;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f21840r;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
