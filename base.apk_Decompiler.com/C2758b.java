package v4;

import com.google.protobuf.I;

/* renamed from: v4.b  reason: case insensitive filesystem */
public enum C2758b implements I {
    FIRST(0),
    LAST(1),
    UNRECOGNIZED(-1);
    

    /* renamed from: r  reason: collision with root package name */
    public final int f22121r;

    /* access modifiers changed from: public */
    C2758b(int i6) {
        this.f22121r = i6;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f22121r;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
