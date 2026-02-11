package com.google.android.gms.internal.ads;

public enum J6 implements AB {
    UNSPECIFIED(0),
    CONNECTING(1),
    CONNECTED(2),
    DISCONNECTING(3),
    DISCONNECTED(4),
    SUSPENDED(5);
    

    /* renamed from: r  reason: collision with root package name */
    public final int f10405r;

    /* access modifiers changed from: public */
    J6(int i6) {
        this.f10405r = i6;
    }

    public final String toString() {
        return Integer.toString(this.f10405r);
    }
}
