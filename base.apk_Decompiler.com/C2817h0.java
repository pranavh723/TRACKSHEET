package w4;

import com.google.protobuf.I;

/* renamed from: w4.h0  reason: case insensitive filesystem */
public enum C2817h0 implements I {
    OPERATOR_UNSPECIFIED(0),
    LESS_THAN(1),
    LESS_THAN_OR_EQUAL(2),
    GREATER_THAN(3),
    GREATER_THAN_OR_EQUAL(4),
    EQUAL(5),
    NOT_EQUAL(6),
    ARRAY_CONTAINS(7),
    IN(8),
    ARRAY_CONTAINS_ANY(9),
    NOT_IN(10),
    UNRECOGNIZED(-1);
    

    /* renamed from: r  reason: collision with root package name */
    public final int f22347r;

    /* access modifiers changed from: public */
    C2817h0(int i6) {
        this.f22347r = i6;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f22347r;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
