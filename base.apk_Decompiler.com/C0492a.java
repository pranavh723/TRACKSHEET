package a0;

import android.media.MediaDataSource;
import java.io.IOException;

/* renamed from: a0.a  reason: case insensitive filesystem */
public final class C0492a extends MediaDataSource {

    /* renamed from: r  reason: collision with root package name */
    public long f7155r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ g f7156s;

    public C0492a(g gVar) {
        this.f7156s = gVar;
    }

    public final long getSize() {
        return -1;
    }

    public final int readAt(long j, byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j5 = this.f7155r;
            int i8 = (j5 > j ? 1 : (j5 == j ? 0 : -1));
            g gVar = this.f7156s;
            if (i8 != 0) {
                if (j5 >= 0) {
                    if (j >= j5 + ((long) gVar.f7157r.available())) {
                        return -1;
                    }
                }
                gVar.b(j);
                this.f7155r = j;
            }
            if (i7 > gVar.f7157r.available()) {
                i7 = gVar.f7157r.available();
            }
            int read = gVar.read(bArr, i6, i7);
            if (read >= 0) {
                this.f7155r += (long) read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.f7155r = -1;
        return -1;
    }

    public final void close() {
    }
}
