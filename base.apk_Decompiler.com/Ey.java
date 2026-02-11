package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

public abstract class Ey {

    /* renamed from: a  reason: collision with root package name */
    public static final C0932bB f9554a = C0932bB.a(new byte[0]);

    public static final C0932bB a(int i6) {
        return C0932bB.a(ByteBuffer.allocate(5).put((byte) 0).putInt(i6).array());
    }

    public static final C0932bB b(int i6) {
        return C0932bB.a(ByteBuffer.allocate(5).put((byte) 1).putInt(i6).array());
    }
}
