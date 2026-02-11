package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.cF  reason: case insensitive filesystem */
public final class C0980cF extends C1470nf {

    /* renamed from: i  reason: collision with root package name */
    public static final int f13659i = Float.floatToIntBits(Float.NaN);

    public static void n(int i6, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (((double) i6) * 4.656612875245797E-10d));
        if (floatToIntBits == f13659i) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    public final void b(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i6 = limit - position;
        int i7 = this.f15391b.f10285c;
        if (i7 == 21) {
            byteBuffer2 = i((i6 / 3) * 4);
            while (position < limit) {
                n(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), byteBuffer2);
                position += 3;
            }
        } else if (i7 == 22) {
            byteBuffer2 = i(i6);
            while (position < limit) {
                n((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), byteBuffer2);
                position += 4;
            }
        } else if (i7 == 1342177280) {
            byteBuffer2 = i((i6 / 3) * 4);
            while (position < limit) {
                n(((byteBuffer.get(position + 2) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), byteBuffer2);
                position += 3;
            }
        } else if (i7 == 1610612736) {
            byteBuffer2 = i(i6);
            while (position < limit) {
                n((byteBuffer.get(position + 3) & 255) | ((byteBuffer.get(position + 2) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), byteBuffer2);
                position += 4;
            }
        } else {
            throw new IllegalStateException();
        }
        byteBuffer.position(byteBuffer.limit());
        byteBuffer2.flip();
    }

    public final C0753Ie d(C0753Ie ie) {
        int i6 = So.f11890a;
        int i7 = ie.f10285c;
        if (i7 == 21 || i7 == 1342177280 || i7 == 22 || i7 == 1610612736) {
            return new C0753Ie(ie.f10283a, ie.f10284b, 4);
        }
        if (i7 == 4) {
            return C0753Ie.f10282e;
        }
        throw new C0830Te(ie);
    }
}
