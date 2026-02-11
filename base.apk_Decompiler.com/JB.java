package com.google.android.gms.internal.ads;

import com.google.protobuf.K0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

public final class JB extends InputStream {

    /* renamed from: A  reason: collision with root package name */
    public long f10416A;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f10417r;

    /* renamed from: s  reason: collision with root package name */
    public Iterator f10418s;

    /* renamed from: t  reason: collision with root package name */
    public ByteBuffer f10419t;

    /* renamed from: u  reason: collision with root package name */
    public int f10420u;

    /* renamed from: v  reason: collision with root package name */
    public int f10421v;

    /* renamed from: w  reason: collision with root package name */
    public int f10422w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f10423x;

    /* renamed from: y  reason: collision with root package name */
    public byte[] f10424y;

    /* renamed from: z  reason: collision with root package name */
    public int f10425z;

    public /* synthetic */ JB(int i6) {
        this.f10417r = i6;
    }

    public boolean a() {
        this.f10421v++;
        Iterator it = this.f10418s;
        if (!it.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) it.next();
        this.f10419t = byteBuffer;
        this.f10422w = byteBuffer.position();
        if (this.f10419t.hasArray()) {
            this.f10423x = true;
            this.f10424y = this.f10419t.array();
            this.f10425z = this.f10419t.arrayOffset();
            return true;
        }
        this.f10423x = false;
        this.f10416A = K0.f18970c.j(this.f10419t, K0.f18974g);
        this.f10424y = null;
        return true;
    }

    public void b(int i6) {
        int i7 = this.f10422w + i6;
        this.f10422w = i7;
        if (i7 == this.f10419t.limit()) {
            a();
        }
    }

    public void f(int i6) {
        int i7 = this.f10422w + i6;
        this.f10422w = i7;
        if (i7 == this.f10419t.limit()) {
            p();
        }
    }

    public boolean p() {
        this.f10421v++;
        Iterator it = this.f10418s;
        if (!it.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) it.next();
        this.f10419t = byteBuffer;
        this.f10422w = byteBuffer.position();
        if (this.f10419t.hasArray()) {
            this.f10423x = true;
            this.f10424y = this.f10419t.array();
            this.f10425z = this.f10419t.arrayOffset();
        } else {
            this.f10423x = false;
            this.f10416A = C1460nC.f(this.f10419t);
            this.f10424y = null;
        }
        return true;
    }

    public final int read() {
        switch (this.f10417r) {
            case 0:
                if (this.f10421v == this.f10420u) {
                    return -1;
                }
                if (this.f10423x) {
                    byte b6 = this.f10424y[this.f10422w + this.f10425z] & 255;
                    f(1);
                    return b6;
                }
                byte W02 = C1460nC.f15353c.W0(((long) this.f10422w) + this.f10416A) & 255;
                f(1);
                return W02;
            default:
                if (this.f10421v == this.f10420u) {
                    return -1;
                }
                if (this.f10423x) {
                    byte b7 = this.f10424y[this.f10422w + this.f10425z] & 255;
                    b(1);
                    return b7;
                }
                byte e4 = K0.f18970c.e(((long) this.f10422w) + this.f10416A) & 255;
                b(1);
                return e4;
        }
    }

    public final int read(byte[] bArr, int i6, int i7) {
        switch (this.f10417r) {
            case 0:
                if (this.f10421v == this.f10420u) {
                    return -1;
                }
                int limit = this.f10419t.limit();
                int i8 = this.f10422w;
                int i9 = limit - i8;
                if (i7 > i9) {
                    i7 = i9;
                }
                if (this.f10423x) {
                    System.arraycopy(this.f10424y, i8 + this.f10425z, bArr, i6, i7);
                    f(i7);
                } else {
                    int position = this.f10419t.position();
                    this.f10419t.position(this.f10422w);
                    this.f10419t.get(bArr, i6, i7);
                    this.f10419t.position(position);
                    f(i7);
                }
                return i7;
            default:
                if (this.f10421v == this.f10420u) {
                    return -1;
                }
                int limit2 = this.f10419t.limit();
                int i10 = this.f10422w;
                int i11 = limit2 - i10;
                if (i7 > i11) {
                    i7 = i11;
                }
                if (this.f10423x) {
                    System.arraycopy(this.f10424y, i10 + this.f10425z, bArr, i6, i7);
                    b(i7);
                } else {
                    int position2 = this.f10419t.position();
                    this.f10419t.position(this.f10422w);
                    this.f10419t.get(bArr, i6, i7);
                    this.f10419t.position(position2);
                    b(i7);
                }
                return i7;
        }
    }
}
