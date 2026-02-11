package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

public final class TE extends C1470nf {

    /* renamed from: i  reason: collision with root package name */
    public int[] f11958i;
    public int[] j;

    public final void b(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer i6 = i(((limit - position) / this.f15391b.f10286d) * this.f15392c.f10286d);
        while (position < limit) {
            for (int i7 : iArr) {
                i6.putShort(byteBuffer.getShort(i7 + i7 + position));
            }
            position += this.f15391b.f10286d;
        }
        byteBuffer.position(limit);
        i6.flip();
    }

    public final C0753Ie d(C0753Ie ie) {
        boolean z3;
        boolean z6;
        int[] iArr = this.f11958i;
        if (iArr == null) {
            return C0753Ie.f10282e;
        }
        if (ie.f10285c == 2) {
            int length = iArr.length;
            int i6 = ie.f10284b;
            if (i6 != length) {
                z3 = true;
            } else {
                z3 = false;
            }
            int i7 = 0;
            while (true) {
                int length2 = iArr.length;
                if (i7 < length2) {
                    int i8 = iArr[i7];
                    if (i8 < i6) {
                        if (i8 != i7) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z3 |= z6;
                        i7++;
                    } else {
                        throw new C0830Te(ie);
                    }
                } else if (z3) {
                    return new C0753Ie(ie.f10283a, length2, 2);
                } else {
                    return C0753Ie.f10282e;
                }
            }
        } else {
            throw new C0830Te(ie);
        }
    }

    public final void k() {
        this.j = this.f11958i;
    }

    public final void m() {
        this.j = null;
        this.f11958i = null;
    }
}
