package O4;

import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import w4.C2801C;

/* renamed from: O4.u1  reason: case insensitive filesystem */
public final class C0314u1 extends C0259c {

    /* renamed from: r  reason: collision with root package name */
    public int f4276r;

    /* renamed from: s  reason: collision with root package name */
    public final int f4277s;

    /* renamed from: t  reason: collision with root package name */
    public final byte[] f4278t;

    /* renamed from: u  reason: collision with root package name */
    public int f4279u = -1;

    public C0314u1(byte[] bArr, int i6, int i7) {
        boolean z3;
        boolean z6;
        boolean z7 = false;
        if (i6 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2801C.f("offset must be >= 0", z3);
        if (i7 >= 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        C2801C.f("length must be >= 0", z6);
        int i8 = i7 + i6;
        C2801C.f("offset + length exceeds array boundary", i8 <= bArr.length ? true : z7);
        this.f4278t = bArr;
        this.f4276r = i6;
        this.f4277s = i8;
    }

    public final int B() {
        return this.f4277s - this.f4276r;
    }

    public final void D(int i6) {
        a(i6);
        this.f4276r += i6;
    }

    public final void b() {
        this.f4279u = this.f4276r;
    }

    public final C0259c p(int i6) {
        a(i6);
        int i7 = this.f4276r;
        this.f4276r = i7 + i6;
        return new C0314u1(this.f4278t, i7, i6);
    }

    public final void r(OutputStream outputStream, int i6) {
        a(i6);
        outputStream.write(this.f4278t, this.f4276r, i6);
        this.f4276r += i6;
    }

    public final void reset() {
        int i6 = this.f4279u;
        if (i6 != -1) {
            this.f4276r = i6;
            return;
        }
        throw new InvalidMarkException();
    }

    public final void t(ByteBuffer byteBuffer) {
        C2801C.i("dest", byteBuffer);
        int remaining = byteBuffer.remaining();
        a(remaining);
        byteBuffer.put(this.f4278t, this.f4276r, remaining);
        this.f4276r += remaining;
    }

    public final void u(byte[] bArr, int i6, int i7) {
        System.arraycopy(this.f4278t, this.f4276r, bArr, i6, i7);
        this.f4276r += i7;
    }

    public final int y() {
        a(1);
        int i6 = this.f4276r;
        this.f4276r = i6 + 1;
        return this.f4278t[i6] & 255;
    }
}
