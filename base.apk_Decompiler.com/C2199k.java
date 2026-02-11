package com.google.protobuf;

import B5.b;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import n.C2477s;

/* renamed from: com.google.protobuf.k  reason: case insensitive filesystem */
public class C2199k extends C2201l {

    /* renamed from: u  reason: collision with root package name */
    public final byte[] f19058u;

    public C2199k(byte[] bArr) {
        bArr.getClass();
        this.f19058u = bArr;
    }

    public int A() {
        return 0;
    }

    public final ByteBuffer b() {
        return ByteBuffer.wrap(this.f19058u, A(), size()).asReadOnlyBuffer();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C2201l) && size() == ((C2201l) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof C2199k)) {
                return obj.equals(this);
            }
            C2199k kVar = (C2199k) obj;
            int i6 = this.f19061r;
            int i7 = kVar.f19061r;
            if (i6 == 0 || i7 == 0 || i6 == i7) {
                return z(kVar, 0, size());
            }
        }
        return false;
    }

    public byte f(int i6) {
        return this.f19058u[i6];
    }

    public final Iterator iterator() {
        return new C2191g(this);
    }

    public void k(int i6, int i7, int i8, byte[] bArr) {
        System.arraycopy(this.f19058u, i6, bArr, i7, i8);
    }

    public final int l() {
        return 0;
    }

    public byte n(int i6) {
        return this.f19058u[i6];
    }

    public final boolean p() {
        return true;
    }

    public final boolean q() {
        int A2 = A();
        return N0.f18981a.s(this.f19058u, A2, size() + A2);
    }

    public final b r() {
        return b.k(this.f19058u, A(), size(), true);
    }

    public final int s(int i6, int i7, int i8) {
        int A2 = A() + i7;
        Charset charset = L.f18976a;
        for (int i9 = A2; i9 < A2 + i8; i9++) {
            i6 = (i6 * 31) + this.f19058u[i9];
        }
        return i6;
    }

    public int size() {
        return this.f19058u.length;
    }

    public final int t(int i6, int i7, int i8) {
        int A2 = A() + i7;
        return N0.f18981a.v(i6, A2, i8 + A2, this.f19058u);
    }

    public final C2201l u(int i6, int i7) {
        int h6 = C2201l.h(i6, i7, size());
        if (h6 == 0) {
            return C2201l.f19059s;
        }
        return new C2197j(this.f19058u, A() + i6, h6);
    }

    public final String x(Charset charset) {
        return new String(this.f19058u, A(), size(), charset);
    }

    public final void y(r rVar) {
        rVar.x(this.f19058u, A(), size());
    }

    public final boolean z(C2199k kVar, int i6, int i7) {
        if (i7 <= kVar.size()) {
            int i8 = i6 + i7;
            if (i8 > kVar.size()) {
                StringBuilder k5 = C2477s.k("Ran off end of other: ", i6, ", ", i7, ", ");
                k5.append(kVar.size());
                throw new IllegalArgumentException(k5.toString());
            } else if (!(kVar instanceof C2199k)) {
                return kVar.u(i6, i8).equals(u(0, i7));
            } else {
                int A2 = A() + i7;
                int A6 = A();
                int A7 = kVar.A() + i6;
                while (A6 < A2) {
                    if (this.f19058u[A6] != kVar.f19058u[A7]) {
                        return false;
                    }
                    A6++;
                    A7++;
                }
                return true;
            }
        } else {
            throw new IllegalArgumentException("Length too large: " + i7 + size());
        }
    }
}
