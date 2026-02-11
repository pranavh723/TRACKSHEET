package a0;

import A.d;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* renamed from: a0.b  reason: case insensitive filesystem */
public class C0493b extends InputStream implements DataInput {

    /* renamed from: r  reason: collision with root package name */
    public final DataInputStream f7157r;

    /* renamed from: s  reason: collision with root package name */
    public int f7158s;

    /* renamed from: t  reason: collision with root package name */
    public ByteOrder f7159t;

    /* renamed from: u  reason: collision with root package name */
    public byte[] f7160u;

    /* renamed from: v  reason: collision with root package name */
    public final int f7161v;

    public C0493b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        this.f7161v = bArr.length;
    }

    public final void a(int i6) {
        int i7 = 0;
        while (i7 < i6) {
            DataInputStream dataInputStream = this.f7157r;
            int i8 = i6 - i7;
            int skip = (int) dataInputStream.skip((long) i8);
            if (skip <= 0) {
                if (this.f7160u == null) {
                    this.f7160u = new byte[8192];
                }
                skip = dataInputStream.read(this.f7160u, 0, Math.min(8192, i8));
                if (skip == -1) {
                    throw new EOFException(d.h(i6, "Reached EOF while skipping ", " bytes."));
                }
            }
            i7 += skip;
        }
        this.f7158s += i7;
    }

    public final int available() {
        return this.f7157r.available();
    }

    public final void mark(int i6) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    public final int read() {
        this.f7158s++;
        return this.f7157r.read();
    }

    public final boolean readBoolean() {
        this.f7158s++;
        return this.f7157r.readBoolean();
    }

    public final byte readByte() {
        this.f7158s++;
        int read = this.f7157r.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final char readChar() {
        this.f7158s += 2;
        return this.f7157r.readChar();
    }

    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public final void readFully(byte[] bArr, int i6, int i7) {
        this.f7158s += i7;
        this.f7157r.readFully(bArr, i6, i7);
    }

    public final int readInt() {
        this.f7158s += 4;
        DataInputStream dataInputStream = this.f7157r;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) >= 0) {
            ByteOrder byteOrder = this.f7159t;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
            }
            throw new IOException("Invalid byte order: " + this.f7159t);
        }
        throw new EOFException();
    }

    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    public final long readLong() {
        long j;
        long j5;
        this.f7158s += 8;
        DataInputStream dataInputStream = this.f7157r;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        int read5 = dataInputStream.read();
        int read6 = dataInputStream.read();
        int read7 = dataInputStream.read();
        int read8 = dataInputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
            ByteOrder byteOrder = this.f7159t;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                j = (((long) read8) << 56) + (((long) read7) << 48) + (((long) read6) << 40) + (((long) read5) << 32) + (((long) read4) << 24) + (((long) read3) << 16) + (((long) read2) << 8);
                j5 = (long) read;
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                j = (((long) read) << 56) + (((long) read2) << 48) + (((long) read3) << 40) + (((long) read4) << 32) + (((long) read5) << 24) + (((long) read6) << 16) + (((long) read7) << 8);
                j5 = (long) read8;
            } else {
                throw new IOException("Invalid byte order: " + this.f7159t);
            }
            return j + j5;
        }
        throw new EOFException();
    }

    public final short readShort() {
        this.f7158s += 2;
        DataInputStream dataInputStream = this.f7157r;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) >= 0) {
            ByteOrder byteOrder = this.f7159t;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((read2 << 8) + read);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((read << 8) + read2);
            }
            throw new IOException("Invalid byte order: " + this.f7159t);
        }
        throw new EOFException();
    }

    public final String readUTF() {
        this.f7158s += 2;
        return this.f7157r.readUTF();
    }

    public final int readUnsignedByte() {
        this.f7158s++;
        return this.f7157r.readUnsignedByte();
    }

    public final int readUnsignedShort() {
        this.f7158s += 2;
        DataInputStream dataInputStream = this.f7157r;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) >= 0) {
            ByteOrder byteOrder = this.f7159t;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (read2 << 8) + read;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (read << 8) + read2;
            }
            throw new IOException("Invalid byte order: " + this.f7159t);
        }
        throw new EOFException();
    }

    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    public final int skipBytes(int i6) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public C0493b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    public final int read(byte[] bArr, int i6, int i7) {
        int read = this.f7157r.read(bArr, i6, i7);
        this.f7158s += read;
        return read;
    }

    public final void readFully(byte[] bArr) {
        this.f7158s += bArr.length;
        this.f7157r.readFully(bArr);
    }

    public C0493b(InputStream inputStream, ByteOrder byteOrder) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f7157r = dataInputStream;
        dataInputStream.mark(0);
        this.f7158s = 0;
        this.f7159t = byteOrder;
        this.f7161v = inputStream instanceof C0493b ? ((C0493b) inputStream).f7161v : -1;
    }
}
