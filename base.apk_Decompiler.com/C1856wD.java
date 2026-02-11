package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.wD  reason: case insensitive filesystem */
public class C1856wD extends C1919xp {

    /* renamed from: c  reason: collision with root package name */
    public WG f17339c;

    /* renamed from: d  reason: collision with root package name */
    public final XC f17340d = new XC();

    /* renamed from: e  reason: collision with root package name */
    public ByteBuffer f17341e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f17342f;

    /* renamed from: g  reason: collision with root package name */
    public long f17343g;

    /* renamed from: h  reason: collision with root package name */
    public ByteBuffer f17344h;

    /* renamed from: i  reason: collision with root package name */
    public final int f17345i;

    static {
        O3.a("media3.decoder");
    }

    public C1856wD(int i6) {
        this.f17345i = i6;
    }

    public void d() {
        this.f17652b = 0;
        ByteBuffer byteBuffer = this.f17341e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f17344h;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f17342f = false;
    }

    public final void e(int i6) {
        ByteBuffer byteBuffer = this.f17341e;
        if (byteBuffer == null) {
            this.f17341e = h(i6);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i7 = i6 + position;
        if (capacity >= i7) {
            this.f17341e = byteBuffer;
            return;
        }
        ByteBuffer h6 = h(i7);
        h6.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            h6.put(byteBuffer);
        }
        this.f17341e = h6;
    }

    public final void f() {
        ByteBuffer byteBuffer = this.f17341e;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f17344h;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean g() {
        return a(1073741824);
    }

    public final ByteBuffer h(int i6) {
        int i7;
        int i8 = this.f17345i;
        if (i8 == 1) {
            return ByteBuffer.allocate(i6);
        }
        if (i8 == 2) {
            return ByteBuffer.allocateDirect(i6);
        }
        ByteBuffer byteBuffer = this.f17341e;
        if (byteBuffer == null) {
            i7 = 0;
        } else {
            i7 = byteBuffer.capacity();
        }
        throw new IllegalStateException("Buffer too small (" + i7 + " < " + i6 + ")");
    }
}
