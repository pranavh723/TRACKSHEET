package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.sF  reason: case insensitive filesystem */
public interface C1682sF {
    int a();

    void b(int i6);

    void c(long j, int i6);

    void d();

    ByteBuffer e(int i6);

    void f(int i6, XC xc, long j);

    int g(MediaCodec.BufferInfo bufferInfo);

    void h(int i6);

    void i();

    MediaFormat j();

    boolean l(C1701sr srVar);

    void m();

    void n(Surface surface);

    void o(Bundle bundle);

    void q(int i6, int i7, long j, int i8);

    ByteBuffer w(int i6);
}
