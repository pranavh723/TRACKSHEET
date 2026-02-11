package com.google.protobuf;

/* renamed from: com.google.protobuf.j0  reason: case insensitive filesystem */
public enum C2198j0 implements I {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);
    

    /* renamed from: r  reason: collision with root package name */
    public final int f19057r;

    /* access modifiers changed from: public */
    C2198j0(int i6) {
        this.f19057r = i6;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f19057r;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
