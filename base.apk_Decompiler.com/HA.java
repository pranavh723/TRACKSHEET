package com.google.android.gms.internal.ads;

public enum HA implements AB {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    WITH_ID_REQUIREMENT(5),
    UNRECOGNIZED(-1);
    

    /* renamed from: r  reason: collision with root package name */
    public final int f10166r;

    /* access modifiers changed from: public */
    HA(int i6) {
        this.f10166r = i6;
    }

    public static HA b(int i6) {
        if (i6 == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i6 == 1) {
            return TINK;
        }
        if (i6 == 2) {
            return LEGACY;
        }
        if (i6 == 3) {
            return RAW;
        }
        if (i6 == 4) {
            return CRUNCHY;
        }
        if (i6 != 5) {
            return null;
        }
        return WITH_ID_REQUIREMENT;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f10166r;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public final String toString() {
        return Integer.toString(a());
    }
}
