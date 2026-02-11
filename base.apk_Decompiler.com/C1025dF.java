package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.dF  reason: case insensitive filesystem */
public final class C1025dF extends C1470nf {

    /* renamed from: i  reason: collision with root package name */
    public int f13863i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f13864k;

    /* renamed from: l  reason: collision with root package name */
    public int f13865l;

    /* renamed from: m  reason: collision with root package name */
    public byte[] f13866m;

    /* renamed from: n  reason: collision with root package name */
    public int f13867n;

    /* renamed from: o  reason: collision with root package name */
    public long f13868o;

    public final void b(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i6 = limit - position;
        if (i6 != 0) {
            int min = Math.min(i6, this.f13865l);
            this.f13868o += (long) (min / this.f15391b.f10286d);
            this.f13865l -= min;
            byteBuffer.position(position + min);
            if (this.f13865l <= 0) {
                int i7 = i6 - min;
                int length = (this.f13867n + i7) - this.f13866m.length;
                ByteBuffer i8 = i(length);
                int i9 = this.f13867n;
                int i10 = So.f11890a;
                int max = Math.max(0, Math.min(length, i9));
                i8.put(this.f13866m, 0, max);
                int max2 = Math.max(0, Math.min(length - max, i7));
                byteBuffer.limit(byteBuffer.position() + max2);
                i8.put(byteBuffer);
                byteBuffer.limit(limit);
                int i11 = i7 - max2;
                int i12 = this.f13867n - max;
                this.f13867n = i12;
                byte[] bArr = this.f13866m;
                System.arraycopy(bArr, max, bArr, 0, i12);
                byteBuffer.get(this.f13866m, this.f13867n, i11);
                this.f13867n += i11;
                i8.flip();
            }
        }
    }

    public final C0753Ie d(C0753Ie ie) {
        if (ie.f10285c == 2) {
            this.f13864k = true;
            if (this.f13863i == 0 && this.j == 0) {
                return C0753Ie.f10282e;
            }
            return ie;
        }
        throw new C0830Te(ie);
    }

    public final ByteBuffer e() {
        int i6;
        if (super.g() && (i6 = this.f13867n) > 0) {
            i(i6).put(this.f13866m, 0, this.f13867n).flip();
            this.f13867n = 0;
        }
        return super.e();
    }

    public final boolean g() {
        return super.g() && this.f13867n == 0;
    }

    public final void k() {
        if (this.f13864k) {
            this.f13864k = false;
            int i6 = this.j;
            int i7 = this.f15391b.f10286d;
            this.f13866m = new byte[(i6 * i7)];
            this.f13865l = this.f13863i * i7;
        }
        this.f13867n = 0;
    }

    public final void l() {
        if (this.f13864k) {
            int i6 = this.f13867n;
            if (i6 > 0) {
                this.f13868o += (long) (i6 / this.f15391b.f10286d);
            }
            this.f13867n = 0;
        }
    }

    public final void m() {
        this.f13866m = So.f11892c;
    }
}
