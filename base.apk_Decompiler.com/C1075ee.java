package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.ee  reason: case insensitive filesystem */
public final class C1075ee implements Closeable {

    /* renamed from: r  reason: collision with root package name */
    public final ByteBuffer f14020r;

    public C1075ee(ByteBuffer byteBuffer) {
        this.f14020r = byteBuffer.duplicate();
    }

    public final int a(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.f14020r;
        if (byteBuffer2.remaining() == 0 && byteBuffer.remaining() > 0) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), byteBuffer2.remaining());
        byte[] bArr = new byte[min];
        byteBuffer2.get(bArr);
        byteBuffer.put(bArr);
        return min;
    }

    public final long b() {
        return (long) this.f14020r.position();
    }

    public final void close() {
    }
}
