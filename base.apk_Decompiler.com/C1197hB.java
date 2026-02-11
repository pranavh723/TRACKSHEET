package com.google.android.gms.internal.ads;

import androidx.datastore.preferences.protobuf.C0520j;
import java.nio.charset.Charset;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.hB  reason: case insensitive filesystem */
public class C1197hB extends C1283jB {

    /* renamed from: t  reason: collision with root package name */
    public final byte[] f14392t;

    public C1197hB(byte[] bArr) {
        bArr.getClass();
        this.f14392t = bArr;
    }

    public byte c(int i6) {
        return this.f14392t[i6];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C1283jB) && h() == ((C1283jB) obj).h()) {
            if (h() == 0) {
                return true;
            }
            if (!(obj instanceof C1197hB)) {
                return obj.equals(this);
            }
            C1197hB hBVar = (C1197hB) obj;
            int i6 = this.f14672r;
            int i7 = hBVar.f14672r;
            if (i6 == 0 || i7 == 0 || i6 == i7) {
                return z(hBVar, 0, h());
            }
        }
        return false;
    }

    public byte f(int i6) {
        return this.f14392t[i6];
    }

    public int h() {
        return this.f14392t.length;
    }

    public void j(int i6, int i7, int i8, byte[] bArr) {
        System.arraycopy(this.f14392t, i6, bArr, i7, i8);
    }

    public final int k() {
        return 0;
    }

    public final boolean l() {
        return true;
    }

    public final int n(int i6, int i7, int i8) {
        int y2 = y() + i7;
        Charset charset = GB.f9722a;
        for (int i9 = y2; i9 < y2 + i8; i9++) {
            i6 = (i6 * 31) + this.f14392t[i9];
        }
        return i6;
    }

    public final C1283jB p(int i6, int i7) {
        int s6 = C1283jB.s(i6, i7, h());
        if (s6 == 0) {
            return C1283jB.f14671s;
        }
        return new C1153gB(this.f14392t, y() + i6, s6);
    }

    public final C0520j q() {
        return C0520j.H(this.f14392t, y(), h());
    }

    public final void r(C1591qB qBVar) {
        qBVar.p(this.f14392t, y(), h());
    }

    public int y() {
        return 0;
    }

    public final boolean z(C1197hB hBVar, int i6, int i7) {
        if (i7 > hBVar.h()) {
            int h6 = h();
            throw new IllegalArgumentException("Length too large: " + i7 + h6);
        } else if (i6 + i7 <= hBVar.h()) {
            int y2 = y() + i7;
            int y6 = y();
            int y7 = hBVar.y() + i6;
            while (y6 < y2) {
                if (this.f14392t[y6] != hBVar.f14392t[y7]) {
                    return false;
                }
                y6++;
                y7++;
            }
            return true;
        } else {
            int h7 = hBVar.h();
            StringBuilder k5 = C2477s.k("Ran off end of other: ", i6, ", ", i7, ", ");
            k5.append(h7);
            throw new IllegalArgumentException(k5.toString());
        }
    }
}
