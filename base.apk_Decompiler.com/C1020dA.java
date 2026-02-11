package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.dA  reason: case insensitive filesystem */
public enum C1020dA implements AB {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    SHA224(5),
    UNRECOGNIZED(-1);
    

    /* renamed from: r  reason: collision with root package name */
    public final int f13855r;

    /* access modifiers changed from: public */
    C1020dA(int i6) {
        this.f13855r = i6;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f13855r;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public final String toString() {
        return Integer.toString(a());
    }
}
