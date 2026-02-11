package s0;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;

/* renamed from: s0.g  reason: case insensitive filesystem */
public final class C2638g {

    /* renamed from: a  reason: collision with root package name */
    public final int f21332a;

    /* renamed from: b  reason: collision with root package name */
    public final int f21333b;

    /* renamed from: c  reason: collision with root package name */
    public final long f21334c;

    /* renamed from: d  reason: collision with root package name */
    public final long f21335d;

    public C2638g(int i6, int i7, long j, long j5) {
        this.f21332a = i6;
        this.f21333b = i7;
        this.f21334c = j;
        this.f21335d = j5;
    }

    public static C2638g a(File file) {
        Throwable th;
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            C2638g gVar = new C2638g(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return gVar;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    public final void b(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f21332a);
            dataOutputStream.writeInt(this.f21333b);
            dataOutputStream.writeLong(this.f21334c);
            dataOutputStream.writeLong(this.f21335d);
            dataOutputStream.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C2638g)) {
            C2638g gVar = (C2638g) obj;
            if (this.f21333b == gVar.f21333b && this.f21334c == gVar.f21334c && this.f21332a == gVar.f21332a && this.f21335d == gVar.f21335d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.f21333b), Long.valueOf(this.f21334c), Integer.valueOf(this.f21332a), Long.valueOf(this.f21335d)});
    }
}
