package com.google.crypto.tink.shaded.protobuf;

import A.d;
import com.google.android.gms.internal.measurement.M1;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
import n.C2477s;

/* renamed from: com.google.crypto.tink.shaded.protobuf.h  reason: case insensitive filesystem */
public abstract class C2154h implements Iterable, Serializable {

    /* renamed from: s  reason: collision with root package name */
    public static final C2153g f18727s = new C2153g(C2171z.f18770b);

    /* renamed from: t  reason: collision with root package name */
    public static final C2151e f18728t;

    /* renamed from: r  reason: collision with root package name */
    public int f18729r;

    static {
        C2151e eVar;
        if (C2149c.a()) {
            eVar = new C2151e(1);
        } else {
            eVar = new C2151e(0);
        }
        f18728t = eVar;
    }

    public static int c(int i6, int i7, int i8) {
        int i9 = i7 - i6;
        if ((i6 | i7 | i9 | (i8 - i7)) >= 0) {
            return i9;
        }
        if (i6 < 0) {
            throw new IndexOutOfBoundsException(d.h(i6, "Beginning index: ", " < 0"));
        } else if (i7 < i6) {
            throw new IndexOutOfBoundsException(d.g(i6, i7, "Beginning index larger than ending index: ", ", "));
        } else {
            throw new IndexOutOfBoundsException(d.g(i7, i8, "End index: ", " >= "));
        }
    }

    public static C2153g f(byte[] bArr, int i6, int i7) {
        byte[] bArr2;
        c(i6, i6 + i7, bArr.length);
        switch (f18728t.f18715a) {
            case 0:
                bArr2 = Arrays.copyOfRange(bArr, i6, i7 + i6);
                break;
            default:
                bArr2 = new byte[i7];
                System.arraycopy(bArr, i6, bArr2, 0, i7);
                break;
        }
        return new C2153g(bArr2);
    }

    public abstract byte b(int i6);

    public abstract boolean equals(Object obj);

    public abstract void g(int i6, byte[] bArr);

    public final byte[] h() {
        int size = size();
        if (size == 0) {
            return C2171z.f18770b;
        }
        byte[] bArr = new byte[size];
        g(size, bArr);
        return bArr;
    }

    public final int hashCode() {
        int i6 = this.f18729r;
        if (i6 != 0) {
            return i6;
        }
        int size = size();
        C2153g gVar = (C2153g) this;
        int j = gVar.j();
        int i7 = size;
        for (int i8 = j; i8 < j + size; i8++) {
            i7 = (i7 * 31) + gVar.f18719u[i8];
        }
        if (i7 == 0) {
            i7 = 1;
        }
        this.f18729r = i7;
        return i7;
    }

    public abstract int size();

    public final String toString() {
        String str;
        C2153g gVar;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            str = M1.j(this);
        } else {
            StringBuilder sb = new StringBuilder();
            C2153g gVar2 = (C2153g) this;
            int c2 = c(0, 47, gVar2.size());
            if (c2 == 0) {
                gVar = f18727s;
            } else {
                gVar = new C2152f(gVar2.f18719u, gVar2.j(), c2);
            }
            sb.append(M1.j(gVar));
            sb.append("...");
            str = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(size);
        sb2.append(" contents=\"");
        return C2477s.h(sb2, str, "\">");
    }
}
