package androidx.glance.appwidget.protobuf;

import androidx.datastore.preferences.protobuf.C0514d;
import java.util.Iterator;
import n.C2477s;

/* renamed from: androidx.glance.appwidget.protobuf.h  reason: case insensitive filesystem */
public class C0575h extends C0576i {

    /* renamed from: u  reason: collision with root package name */
    public final byte[] f8154u;

    public C0575h(byte[] bArr) {
        this.f8157r = 0;
        bArr.getClass();
        this.f8154u = bArr;
    }

    public byte b(int i6) {
        return this.f8154u[i6];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0576i) || size() != ((C0576i) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0575h)) {
            return obj.equals(this);
        }
        C0575h hVar = (C0575h) obj;
        int i6 = this.f8157r;
        int i7 = hVar.f8157r;
        if (i6 != 0 && i7 != 0 && i6 != i7) {
            return false;
        }
        int size = size();
        if (size > hVar.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        } else if (size <= hVar.size()) {
            int h6 = h() + size;
            int h7 = h();
            int h8 = hVar.h();
            while (h7 < h6) {
                if (this.f8154u[h7] != hVar.f8154u[h8]) {
                    return false;
                }
                h7++;
                h8++;
            }
            return true;
        } else {
            StringBuilder i8 = C2477s.i(size, "Ran off end of other: 0, ", ", ");
            i8.append(hVar.size());
            throw new IllegalArgumentException(i8.toString());
        }
    }

    public void g(int i6, byte[] bArr) {
        System.arraycopy(this.f8154u, 0, bArr, 0, i6);
    }

    public int h() {
        return 0;
    }

    public final Iterator iterator() {
        return new C0514d(this);
    }

    public byte j(int i6) {
        return this.f8154u[i6];
    }

    public int size() {
        return this.f8154u.length;
    }
}
