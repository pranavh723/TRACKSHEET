package androidx.datastore.preferences.protobuf;

import A.d;
import n.C2477s;

/* renamed from: androidx.datastore.preferences.protobuf.f  reason: case insensitive filesystem */
public final class C0516f extends C0517g {

    /* renamed from: v  reason: collision with root package name */
    public final int f7697v;

    /* renamed from: w  reason: collision with root package name */
    public final int f7698w;

    public C0516f(byte[] bArr, int i6, int i7) {
        super(bArr);
        C0517g.c(i6, i6 + i7, bArr.length);
        this.f7697v = i6;
        this.f7698w = i7;
    }

    public final byte b(int i6) {
        int i7 = this.f7698w;
        if (((i7 - (i6 + 1)) | i6) >= 0) {
            return this.f7702s[this.f7697v + i6];
        } else if (i6 < 0) {
            throw new ArrayIndexOutOfBoundsException(C2477s.c(i6, "Index < 0: "));
        } else {
            throw new ArrayIndexOutOfBoundsException(d.g(i6, i7, "Index > length: ", ", "));
        }
    }

    public final void g(int i6, byte[] bArr) {
        System.arraycopy(this.f7702s, this.f7697v, bArr, 0, i6);
    }

    public final int h() {
        return this.f7697v;
    }

    public final byte j(int i6) {
        return this.f7702s[this.f7697v + i6];
    }

    public final int size() {
        return this.f7698w;
    }
}
