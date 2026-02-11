package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0514d;
import java.util.Iterator;
import n.C2477s;

/* renamed from: com.google.crypto.tink.shaded.protobuf.g  reason: case insensitive filesystem */
public class C2153g extends C2154h {

    /* renamed from: u  reason: collision with root package name */
    public final byte[] f18719u;

    public C2153g(byte[] bArr) {
        this.f18729r = 0;
        bArr.getClass();
        this.f18719u = bArr;
    }

    public byte b(int i6) {
        return this.f18719u[i6];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2154h) || size() != ((C2154h) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C2153g)) {
            return obj.equals(this);
        }
        C2153g gVar = (C2153g) obj;
        int i6 = this.f18729r;
        int i7 = gVar.f18729r;
        if (i6 != 0 && i7 != 0 && i6 != i7) {
            return false;
        }
        int size = size();
        if (size > gVar.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        } else if (size <= gVar.size()) {
            int j = j() + size;
            int j5 = j();
            int j6 = gVar.j();
            while (j5 < j) {
                if (this.f18719u[j5] != gVar.f18719u[j6]) {
                    return false;
                }
                j5++;
                j6++;
            }
            return true;
        } else {
            StringBuilder i8 = C2477s.i(size, "Ran off end of other: 0, ", ", ");
            i8.append(gVar.size());
            throw new IllegalArgumentException(i8.toString());
        }
    }

    public void g(int i6, byte[] bArr) {
        System.arraycopy(this.f18719u, 0, bArr, 0, i6);
    }

    public final Iterator iterator() {
        return new C0514d(this);
    }

    public int j() {
        return 0;
    }

    public byte k(int i6) {
        return this.f18719u[i6];
    }

    public int size() {
        return this.f18719u.length;
    }
}
