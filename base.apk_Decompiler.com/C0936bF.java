package com.google.android.gms.internal.ads;

import A.d;
import java.nio.ByteBuffer;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.bF  reason: case insensitive filesystem */
public final class C0936bF extends C1470nf {

    /* renamed from: i  reason: collision with root package name */
    public int f13430i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public int f13431k;

    /* renamed from: l  reason: collision with root package name */
    public long f13432l;

    /* renamed from: m  reason: collision with root package name */
    public int f13433m;

    /* renamed from: n  reason: collision with root package name */
    public byte[] f13434n;

    /* renamed from: o  reason: collision with root package name */
    public int f13435o;

    /* renamed from: p  reason: collision with root package name */
    public int f13436p;

    /* renamed from: q  reason: collision with root package name */
    public byte[] f13437q;

    public final void b(ByteBuffer byteBuffer) {
        int position;
        boolean z3;
        int limit;
        int i6;
        boolean z6;
        while (byteBuffer.hasRemaining() && !this.f15396g.hasRemaining()) {
            boolean z7 = true;
            if (this.f13431k != 0) {
                if (this.f13435o < this.f13434n.length) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                C7.k0(z3);
                int limit2 = byteBuffer.limit();
                int position2 = byteBuffer.position() + 1;
                while (true) {
                    if (position2 >= byteBuffer.limit()) {
                        limit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(position2) << 8) | (byteBuffer.get(position2 - 1) & 255)) > 1024) {
                        int i7 = this.f13430i;
                        limit = (position2 / i7) * i7;
                        break;
                    }
                    position2 += 2;
                }
                int position3 = limit - byteBuffer.position();
                int i8 = this.f13435o;
                int i9 = this.f13436p;
                int i10 = i8 + i9;
                int length = this.f13434n.length;
                if (i10 < length) {
                    i6 = length - i10;
                } else {
                    i10 = i9 - (length - i8);
                    i6 = i8 - i10;
                }
                int min = Math.min(position3, i6);
                byteBuffer.limit(byteBuffer.position() + min);
                byteBuffer.get(this.f13434n, i10, min);
                int i11 = this.f13436p + min;
                this.f13436p = i11;
                if (i11 <= this.f13434n.length) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                C7.k0(z6);
                if (limit >= limit2 || position3 >= i6) {
                    z7 = false;
                }
                o(z7);
                if (z7) {
                    this.f13431k = 0;
                    this.f13433m = 0;
                }
                byteBuffer.limit(limit2);
            } else {
                int limit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit3, byteBuffer.position() + this.f13434n.length));
                int limit4 = byteBuffer.limit() - 1;
                while (true) {
                    if (limit4 < byteBuffer.position()) {
                        position = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(limit4) << 8) | (byteBuffer.get(limit4 - 1) & 255)) > 1024) {
                        int i12 = this.f13430i;
                        position = d.e(limit4, i12, i12, i12);
                        break;
                    }
                    limit4 -= 2;
                }
                if (position == byteBuffer.position()) {
                    this.f13431k = 1;
                } else {
                    byteBuffer.limit(Math.min(position, byteBuffer.capacity()));
                    i(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(limit3);
            }
        }
    }

    public final C0753Ie d(C0753Ie ie) {
        if (ie.f10285c != 2) {
            throw new C0830Te(ie);
        } else if (ie.f10283a == -1) {
            return C0753Ie.f10282e;
        } else {
            return ie;
        }
    }

    public final boolean f() {
        if (!super.f() || !this.j) {
            return false;
        }
        return true;
    }

    public final void k() {
        if (f()) {
            C0753Ie ie = this.f15391b;
            int i6 = ie.f10284b;
            int i7 = i6 + i6;
            this.f13430i = i7;
            int i8 = ((((int) ((100000 * ((long) ie.f10283a)) / 1000000)) / 2) / i7) * i7;
            int i9 = i8 + i8;
            if (this.f13434n.length != i9) {
                this.f13434n = new byte[i9];
                this.f13437q = new byte[i9];
            }
        }
        this.f13431k = 0;
        this.f13432l = 0;
        this.f13433m = 0;
        this.f13435o = 0;
        this.f13436p = 0;
    }

    public final void l() {
        if (this.f13436p > 0) {
            o(true);
            this.f13433m = 0;
        }
    }

    public final void m() {
        this.j = false;
        byte[] bArr = So.f11892c;
        this.f13434n = bArr;
        this.f13437q = bArr;
    }

    public final int n(int i6) {
        boolean z3 = true;
        int length = ((((int) ((2000000 * ((long) this.f15391b.f10283a)) / 1000000)) - this.f13433m) * this.f13430i) - (this.f13434n.length >> 1);
        if (length < 0) {
            z3 = false;
        }
        C7.k0(z3);
        int i7 = this.f13430i;
        return (((int) Math.min((((float) i6) * 0.2f) + 0.5f, (float) length)) / i7) * i7;
    }

    public final void o(boolean z3) {
        int i6;
        int i7;
        boolean z6;
        boolean z7;
        int i8 = this.f13436p;
        int length = this.f13434n.length;
        boolean z8 = true;
        if (i8 != length) {
            if (z3) {
                z3 = true;
            } else {
                return;
            }
        }
        if (this.f13433m == 0) {
            if (z3) {
                p(i8, 3);
                i6 = i8;
            } else {
                if (i8 >= (length >> 1)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                C7.k0(z7);
                i6 = this.f13434n.length >> 1;
                p(i6, 0);
            }
            i7 = i6;
        } else {
            int i9 = length >> 1;
            int i10 = i8 - i9;
            if (z3) {
                int n6 = n(i10) + (this.f13434n.length >> 1);
                p(n6, 2);
                int i11 = i9 + i10;
                i7 = n6;
                i6 = i11;
            } else {
                int n7 = n(i10);
                p(n7, 1);
                i7 = n7;
                i6 = i10;
            }
        }
        if (i6 % this.f13430i == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        String c2 = C2477s.c(i6, "bytesConsumed is not aligned to frame size: %s");
        if (z6) {
            if (i8 < i7) {
                z8 = false;
            }
            C7.k0(z8);
            this.f13436p -= i6;
            int i12 = this.f13435o + i6;
            this.f13435o = i12;
            this.f13435o = i12 % this.f13434n.length;
            int i13 = this.f13433m;
            int i14 = this.f13430i;
            this.f13433m = (i7 / i14) + i13;
            this.f13432l += (long) ((i6 - i7) / i14);
            return;
        }
        throw new IllegalStateException(String.valueOf(c2));
    }

    public final void p(int i6, int i7) {
        boolean z3;
        boolean z6;
        boolean z7;
        int i8;
        if (i6 != 0) {
            boolean z8 = true;
            if (this.f13436p >= i6) {
                z3 = true;
            } else {
                z3 = false;
            }
            C7.V(z3);
            if (i7 == 2) {
                int i9 = this.f13435o;
                int i10 = this.f13436p;
                int i11 = i9 + i10;
                byte[] bArr = this.f13434n;
                int length = bArr.length;
                if (i11 <= length) {
                    System.arraycopy(bArr, i11 - i6, this.f13437q, 0, i6);
                } else {
                    int i12 = i10 - (length - i9);
                    if (i12 >= i6) {
                        System.arraycopy(bArr, i12 - i6, this.f13437q, 0, i6);
                    } else {
                        int i13 = i6 - i12;
                        System.arraycopy(bArr, length - i13, this.f13437q, 0, i13);
                        System.arraycopy(this.f13434n, 0, this.f13437q, i13, i12);
                    }
                }
            } else {
                int i14 = this.f13435o;
                int i15 = i14 + i6;
                byte[] bArr2 = this.f13434n;
                int length2 = bArr2.length;
                if (i15 <= length2) {
                    System.arraycopy(bArr2, i14, this.f13437q, 0, i6);
                } else {
                    int i16 = length2 - i14;
                    System.arraycopy(bArr2, i14, this.f13437q, 0, i16);
                    System.arraycopy(this.f13434n, 0, this.f13437q, i16, i6 - i16);
                }
            }
            if (i6 % this.f13430i == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            C7.c0("sizeToOutput is not aligned to frame size: " + i6, z6);
            if (this.f13435o < this.f13434n.length) {
                z7 = true;
            } else {
                z7 = false;
            }
            C7.k0(z7);
            byte[] bArr3 = this.f13437q;
            int i17 = i6 % this.f13430i;
            String c2 = C2477s.c(i6, "byteOutput size is not aligned to frame size ");
            if (i17 != 0) {
                z8 = false;
            }
            C7.c0(c2, z8);
            if (i7 != 3) {
                for (int i18 = 0; i18 < i6; i18 += 2) {
                    int i19 = i18 + 1;
                    byte b6 = (bArr3[i19] << 8) | (bArr3[i18] & 255);
                    if (i7 == 0) {
                        i8 = ((((i18 * 1000) / (i6 - 1)) * -90) / 1000) + 100;
                    } else {
                        i8 = 10;
                        if (i7 == 2) {
                            i8 = 10 + (((90000 * i18) / (i6 - 1)) / 1000);
                        }
                    }
                    int i20 = (b6 * i8) / 100;
                    if (i20 >= 32767) {
                        bArr3[i18] = -1;
                        bArr3[i19] = Byte.MAX_VALUE;
                    } else if (i20 <= -32768) {
                        bArr3[i18] = 0;
                        bArr3[i19] = Byte.MIN_VALUE;
                    } else {
                        bArr3[i18] = (byte) (i20 & 255);
                        bArr3[i19] = (byte) (i20 >> 8);
                    }
                }
            }
            i(i6).put(bArr3, 0, i6).flip();
        }
    }
}
