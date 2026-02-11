package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.qF  reason: case insensitive filesystem */
public final class C1595qF extends C1856wD {
    public long j;

    /* renamed from: k  reason: collision with root package name */
    public int f16065k;

    /* renamed from: l  reason: collision with root package name */
    public int f16066l;

    public final void d() {
        super.d();
        this.f16065k = 0;
    }

    public final int i() {
        return this.f16065k;
    }

    public final boolean j(C1856wD wDVar) {
        ByteBuffer byteBuffer;
        C7.V(!wDVar.a(1073741824));
        C7.V(!wDVar.a(268435456));
        C7.V(!wDVar.a(4));
        if (k()) {
            if (this.f16065k >= this.f16066l) {
                return false;
            }
            ByteBuffer byteBuffer2 = wDVar.f17341e;
            if (!(byteBuffer2 == null || (byteBuffer = this.f17341e) == null)) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i6 = this.f16065k;
        this.f16065k = i6 + 1;
        if (i6 == 0) {
            this.f17343g = wDVar.f17343g;
            if (wDVar.a(1)) {
                this.f17652b = 1;
            }
        }
        ByteBuffer byteBuffer3 = wDVar.f17341e;
        if (byteBuffer3 != null) {
            e(byteBuffer3.remaining());
            this.f17341e.put(byteBuffer3);
        }
        this.j = wDVar.f17343g;
        return true;
    }

    public final boolean k() {
        return this.f16065k > 0;
    }
}
