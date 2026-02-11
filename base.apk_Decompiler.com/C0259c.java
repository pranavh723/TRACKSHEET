package O4;

import java.io.Closeable;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* renamed from: O4.c  reason: case insensitive filesystem */
public abstract class C0259c implements Closeable {
    public abstract int B();

    public abstract void D(int i6);

    public final void a(int i6) {
        if (B() < i6) {
            throw new IndexOutOfBoundsException();
        }
    }

    public boolean f() {
        return this instanceof C0314u1;
    }

    public abstract C0259c p(int i6);

    public abstract void r(OutputStream outputStream, int i6);

    public void reset() {
        throw new UnsupportedOperationException();
    }

    public abstract void t(ByteBuffer byteBuffer);

    public abstract void u(byte[] bArr, int i6, int i7);

    public abstract int y();

    public void b() {
    }

    public void close() {
    }
}
