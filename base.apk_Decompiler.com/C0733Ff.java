package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* renamed from: com.google.android.gms.internal.ads.Ff  reason: case insensitive filesystem */
public final class C0733Ff implements C1120ff {

    /* renamed from: b  reason: collision with root package name */
    public int f9633b;

    /* renamed from: c  reason: collision with root package name */
    public float f9634c;

    /* renamed from: d  reason: collision with root package name */
    public float f9635d;

    /* renamed from: e  reason: collision with root package name */
    public C0753Ie f9636e;

    /* renamed from: f  reason: collision with root package name */
    public C0753Ie f9637f;

    /* renamed from: g  reason: collision with root package name */
    public C0753Ie f9638g;

    /* renamed from: h  reason: collision with root package name */
    public C0753Ie f9639h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f9640i;
    public C1821vf j;

    /* renamed from: k  reason: collision with root package name */
    public ByteBuffer f9641k;

    /* renamed from: l  reason: collision with root package name */
    public ShortBuffer f9642l;

    /* renamed from: m  reason: collision with root package name */
    public ByteBuffer f9643m;

    /* renamed from: n  reason: collision with root package name */
    public long f9644n;

    /* renamed from: o  reason: collision with root package name */
    public long f9645o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f9646p;

    public final C0753Ie a(C0753Ie ie) {
        if (ie.f10285c == 2) {
            int i6 = this.f9633b;
            if (i6 == -1) {
                i6 = ie.f10283a;
            }
            this.f9636e = ie;
            C0753Ie ie2 = new C0753Ie(i6, ie.f10284b, 2);
            this.f9637f = ie2;
            this.f9640i = true;
            return ie2;
        }
        throw new C0830Te(ie);
    }

    public final void b(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C1821vf vfVar = this.j;
            vfVar.getClass();
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.f9644n += (long) remaining;
            int remaining2 = asShortBuffer.remaining();
            int i6 = vfVar.f17227b;
            int i7 = remaining2 / i6;
            int i8 = i7 * i6;
            short[] f6 = vfVar.f(vfVar.j, vfVar.f17235k, i7);
            vfVar.j = f6;
            asShortBuffer.get(f6, vfVar.f17235k * i6, (i8 + i8) / 2);
            vfVar.f17235k += i7;
            vfVar.e();
            byteBuffer.position(byteBuffer.position() + remaining);
        }
    }

    public final void c() {
        this.f9634c = 1.0f;
        this.f9635d = 1.0f;
        C0753Ie ie = C0753Ie.f10282e;
        this.f9636e = ie;
        this.f9637f = ie;
        this.f9638g = ie;
        this.f9639h = ie;
        ByteBuffer byteBuffer = C1120ff.f14163a;
        this.f9641k = byteBuffer;
        this.f9642l = byteBuffer.asShortBuffer();
        this.f9643m = byteBuffer;
        this.f9633b = -1;
        this.f9640i = false;
        this.j = null;
        this.f9644n = 0;
        this.f9645o = 0;
        this.f9646p = false;
    }

    public final ByteBuffer e() {
        boolean z3;
        C1821vf vfVar = this.j;
        if (vfVar != null) {
            boolean z6 = true;
            if (vfVar.f17237m >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            C7.k0(z3);
            int i6 = vfVar.f17237m;
            int i7 = vfVar.f17227b;
            int i8 = i6 * i7;
            int i9 = i8 + i8;
            if (i9 > 0) {
                if (this.f9641k.capacity() < i9) {
                    ByteBuffer order = ByteBuffer.allocateDirect(i9).order(ByteOrder.nativeOrder());
                    this.f9641k = order;
                    this.f9642l = order.asShortBuffer();
                } else {
                    this.f9641k.clear();
                    this.f9642l.clear();
                }
                ShortBuffer shortBuffer = this.f9642l;
                if (vfVar.f17237m < 0) {
                    z6 = false;
                }
                C7.k0(z6);
                int min = Math.min(shortBuffer.remaining() / i7, vfVar.f17237m);
                int i10 = min * i7;
                shortBuffer.put(vfVar.f17236l, 0, i10);
                int i11 = vfVar.f17237m - min;
                vfVar.f17237m = i11;
                short[] sArr = vfVar.f17236l;
                System.arraycopy(sArr, i10, sArr, 0, i11 * i7);
                this.f9645o += (long) i9;
                this.f9641k.limit(i9);
                this.f9643m = this.f9641k;
            }
        }
        ByteBuffer byteBuffer = this.f9643m;
        this.f9643m = C1120ff.f14163a;
        return byteBuffer;
    }

    public final boolean f() {
        if (this.f9637f.f10283a == -1) {
            return false;
        }
        if (Math.abs(this.f9634c - 4.0f) >= 1.0E-4f || Math.abs(this.f9635d - 4.0f) >= 1.0E-4f || this.f9637f.f10283a != this.f9636e.f10283a) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        boolean z3;
        if (this.f9646p) {
            C1821vf vfVar = this.j;
            if (vfVar != null) {
                if (vfVar.f17237m >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                C7.k0(z3);
                int i6 = vfVar.f17237m * vfVar.f17227b;
                if (i6 + i6 != 0) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final void h() {
        C1821vf vfVar = this.j;
        if (vfVar != null) {
            int i6 = vfVar.f17235k;
            int i7 = vfVar.f17242r;
            int i8 = vfVar.f17237m;
            float f6 = vfVar.f17228c;
            float f7 = vfVar.f17229d;
            int i9 = i8 + ((int) ((((((((double) (i6 - i7)) / ((double) (f6 / f7))) + ((double) i7)) + vfVar.f17247w) + ((double) vfVar.f17239o)) / ((double) (vfVar.f17230e * f7))) + 0.5d));
            vfVar.f17247w = 0.0d;
            int i10 = vfVar.f17233h;
            int i11 = i10 + i10;
            vfVar.j = vfVar.f(vfVar.j, i6, i11 + i6);
            int i12 = 0;
            while (true) {
                int i13 = vfVar.f17227b;
                if (i12 >= i11 * i13) {
                    break;
                }
                vfVar.j[(i13 * i6) + i12] = 0;
                i12++;
            }
            vfVar.f17235k += i11;
            vfVar.e();
            if (vfVar.f17237m > i9) {
                vfVar.f17237m = Math.max(i9, 0);
            }
            vfVar.f17235k = 0;
            vfVar.f17242r = 0;
            vfVar.f17239o = 0;
        }
        this.f9646p = true;
    }

    public final void j() {
        if (f()) {
            C0753Ie ie = this.f9636e;
            this.f9638g = ie;
            C0753Ie ie2 = this.f9637f;
            this.f9639h = ie2;
            if (this.f9640i) {
                this.j = new C1821vf(ie.f10283a, ie.f10284b, this.f9634c, this.f9635d, ie2.f10283a);
            } else {
                C1821vf vfVar = this.j;
                if (vfVar != null) {
                    vfVar.f17235k = 0;
                    vfVar.f17237m = 0;
                    vfVar.f17239o = 0;
                    vfVar.f17240p = 0;
                    vfVar.f17241q = 0;
                    vfVar.f17242r = 0;
                    vfVar.f17243s = 0;
                    vfVar.f17244t = 0;
                    vfVar.f17245u = 0;
                    vfVar.f17246v = 0;
                    vfVar.f17247w = 0.0d;
                }
            }
        }
        this.f9643m = C1120ff.f14163a;
        this.f9644n = 0;
        this.f9645o = 0;
        this.f9646p = false;
    }
}
