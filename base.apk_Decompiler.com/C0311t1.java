package O4;

import M4.G;
import java.io.InputStream;

/* renamed from: O4.t1  reason: case insensitive filesystem */
public final class C0311t1 extends InputStream implements G {

    /* renamed from: r  reason: collision with root package name */
    public C0259c f4269r;

    public final int available() {
        return this.f4269r.B();
    }

    public final void close() {
        this.f4269r.close();
    }

    public final void mark(int i6) {
        this.f4269r.b();
    }

    public final boolean markSupported() {
        return this.f4269r.f();
    }

    public final int read() {
        C0259c cVar = this.f4269r;
        if (cVar.B() == 0) {
            return -1;
        }
        return cVar.y();
    }

    public final void reset() {
        this.f4269r.reset();
    }

    public final long skip(long j) {
        C0259c cVar = this.f4269r;
        int min = (int) Math.min((long) cVar.B(), j);
        cVar.D(min);
        return (long) min;
    }

    public final int read(byte[] bArr, int i6, int i7) {
        C0259c cVar = this.f4269r;
        if (cVar.B() == 0) {
            return -1;
        }
        int min = Math.min(cVar.B(), i7);
        cVar.u(bArr, i6, min);
        return min;
    }
}
