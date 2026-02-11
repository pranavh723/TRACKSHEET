package w4;

import com.google.protobuf.I;

/* renamed from: w4.y  reason: case insensitive filesystem */
public enum C2841y implements I {
    SERVER_VALUE_UNSPECIFIED(0),
    REQUEST_TIME(1),
    UNRECOGNIZED(-1);
    

    /* renamed from: r  reason: collision with root package name */
    public final int f22366r;

    /* access modifiers changed from: public */
    C2841y(int i6) {
        this.f22366r = i6;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f22366r;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
