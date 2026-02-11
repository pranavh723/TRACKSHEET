package w4;

import com.google.protobuf.I;

/* renamed from: w4.d0  reason: case insensitive filesystem */
public enum C2809d0 implements I {
    OPERATOR_UNSPECIFIED(0),
    AND(1),
    OR(2),
    UNRECOGNIZED(-1);
    

    /* renamed from: r  reason: collision with root package name */
    public final int f22328r;

    /* access modifiers changed from: public */
    C2809d0(int i6) {
        this.f22328r = i6;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f22328r;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
