package w3;

import java.io.InputStream;

/* renamed from: w3.j  reason: case insensitive filesystem */
public final class C2794j extends InputStream {

    /* renamed from: r  reason: collision with root package name */
    public int f22286r;

    /* renamed from: s  reason: collision with root package name */
    public int f22287s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C2796l f22288t;

    public C2794j(C2796l lVar, C2793i iVar) {
        this.f22288t = lVar;
        this.f22286r = lVar.F(iVar.f22284a + 4);
        this.f22287s = iVar.f22285b;
    }

    public final int read(byte[] bArr, int i6, int i7) {
        if (bArr == null) {
            throw new NullPointerException("buffer");
        } else if ((i6 | i7) < 0 || i7 > bArr.length - i6) {
            throw new ArrayIndexOutOfBoundsException();
        } else {
            int i8 = this.f22287s;
            if (i8 <= 0) {
                return -1;
            }
            if (i7 > i8) {
                i7 = i8;
            }
            int i9 = this.f22286r;
            C2796l lVar = this.f22288t;
            lVar.y(i9, i6, i7, bArr);
            this.f22286r = lVar.F(this.f22286r + i7);
            this.f22287s -= i7;
            return i7;
        }
    }

    public final int read() {
        if (this.f22287s == 0) {
            return -1;
        }
        C2796l lVar = this.f22288t;
        lVar.f22290r.seek((long) this.f22286r);
        int read = lVar.f22290r.read();
        this.f22286r = lVar.F(this.f22286r + 1);
        this.f22287s--;
        return read;
    }
}
