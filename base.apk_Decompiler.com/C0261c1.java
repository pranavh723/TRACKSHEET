package O4;

import java.io.FileOutputStream;
import java.io.OutputStream;
import n5.h;

/* renamed from: O4.c1  reason: case insensitive filesystem */
public final class C0261c1 extends OutputStream {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f4077r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final Object f4078s;

    public C0261c1(FileOutputStream fileOutputStream) {
        this.f4078s = fileOutputStream;
    }

    public void close() {
        switch (this.f4077r) {
            case 1:
                return;
            default:
                super.close();
                return;
        }
    }

    public void flush() {
        switch (this.f4077r) {
            case 1:
                ((FileOutputStream) this.f4078s).flush();
                return;
            default:
                super.flush();
                return;
        }
    }

    public final void write(int i6) {
        switch (this.f4077r) {
            case 0:
                write(new byte[]{(byte) i6}, 0, 1);
                return;
            default:
                ((FileOutputStream) this.f4078s).write(i6);
                return;
        }
    }

    public C0261c1(C0264d1 d1Var) {
        this.f4078s = d1Var;
    }

    public void write(byte[] bArr) {
        switch (this.f4077r) {
            case 1:
                h.e("b", bArr);
                ((FileOutputStream) this.f4078s).write(bArr);
                return;
            default:
                super.write(bArr);
                return;
        }
    }

    public final void write(byte[] bArr, int i6, int i7) {
        switch (this.f4077r) {
            case 0:
                ((C0264d1) this.f4078s).h(bArr, i6, i7);
                return;
            default:
                h.e("bytes", bArr);
                ((FileOutputStream) this.f4078s).write(bArr, i6, i7);
                return;
        }
    }

    private final void a() {
    }
}
