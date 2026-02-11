package androidx.glance.appwidget.protobuf;

import A.d;
import n.C2477s;

/* renamed from: androidx.glance.appwidget.protobuf.g  reason: case insensitive filesystem */
public final class C0574g extends C0575h {

    /* renamed from: v  reason: collision with root package name */
    public final int f8151v;

    /* renamed from: w  reason: collision with root package name */
    public final int f8152w;

    public C0574g(byte[] bArr, int i6, int i7) {
        super(bArr);
        C0576i.c(i6, i6 + i7, bArr.length);
        this.f8151v = i6;
        this.f8152w = i7;
    }

    public final byte b(int i6) {
        int i7 = this.f8152w;
        if (((i7 - (i6 + 1)) | i6) >= 0) {
            return this.f8154u[this.f8151v + i6];
        } else if (i6 < 0) {
            throw new ArrayIndexOutOfBoundsException(C2477s.c(i6, "Index < 0: "));
        } else {
            throw new ArrayIndexOutOfBoundsException(d.g(i6, i7, "Index > length: ", ", "));
        }
    }

    public final void g(int i6, byte[] bArr) {
        System.arraycopy(this.f8154u, this.f8151v, bArr, 0, i6);
    }

    public final int h() {
        return this.f8151v;
    }

    public final byte j(int i6) {
        return this.f8154u[this.f8151v + i6];
    }

    public final int size() {
        return this.f8152w;
    }
}
