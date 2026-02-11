package androidx.datastore.preferences.protobuf;

import A.d;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import n.C2477s;
import q2.C2600e;

/* renamed from: androidx.datastore.preferences.protobuf.g  reason: case insensitive filesystem */
public class C0517g implements Iterable, Serializable {

    /* renamed from: t  reason: collision with root package name */
    public static final C0517g f7699t = new C0517g(C0534y.f7776b);

    /* renamed from: u  reason: collision with root package name */
    public static final C0515e f7700u;

    /* renamed from: r  reason: collision with root package name */
    public int f7701r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final byte[] f7702s;

    static {
        C0515e eVar;
        if (C0513c.a()) {
            eVar = new C0515e(1);
        } else {
            eVar = new C0515e(0);
        }
        f7700u = eVar;
    }

    public C0517g(byte[] bArr) {
        bArr.getClass();
        this.f7702s = bArr;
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

    public static C0517g f(byte[] bArr, int i6, int i7) {
        byte[] bArr2;
        c(i6, i6 + i7, bArr.length);
        switch (f7700u.f7696a) {
            case 0:
                bArr2 = Arrays.copyOfRange(bArr, i6, i7 + i6);
                break;
            default:
                bArr2 = new byte[i7];
                System.arraycopy(bArr, i6, bArr2, 0, i7);
                break;
        }
        return new C0517g(bArr2);
    }

    public byte b(int i6) {
        return this.f7702s[i6];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0517g) || size() != ((C0517g) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0517g)) {
            return obj.equals(this);
        }
        C0517g gVar = (C0517g) obj;
        int i6 = this.f7701r;
        int i7 = gVar.f7701r;
        if (i6 != 0 && i7 != 0 && i6 != i7) {
            return false;
        }
        int size = size();
        if (size > gVar.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        } else if (size <= gVar.size()) {
            int h6 = h() + size;
            int h7 = h();
            int h8 = gVar.h();
            while (h7 < h6) {
                if (this.f7702s[h7] != gVar.f7702s[h8]) {
                    return false;
                }
                h7++;
                h8++;
            }
            return true;
        } else {
            StringBuilder i8 = C2477s.i(size, "Ran off end of other: 0, ", ", ");
            i8.append(gVar.size());
            throw new IllegalArgumentException(i8.toString());
        }
    }

    public void g(int i6, byte[] bArr) {
        System.arraycopy(this.f7702s, 0, bArr, 0, i6);
    }

    public int h() {
        return 0;
    }

    public final int hashCode() {
        int i6 = this.f7701r;
        if (i6 != 0) {
            return i6;
        }
        int size = size();
        int h6 = h();
        int i7 = size;
        for (int i8 = h6; i8 < h6 + size; i8++) {
            i7 = (i7 * 31) + this.f7702s[i8];
        }
        if (i7 == 0) {
            i7 = 1;
        }
        this.f7701r = i7;
        return i7;
    }

    public final Iterator iterator() {
        return new C0514d(this);
    }

    public byte j(int i6) {
        return this.f7702s[i6];
    }

    public int size() {
        return this.f7702s.length;
    }

    public final String toString() {
        String str;
        C0517g gVar;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            str = C2600e.f(this);
        } else {
            StringBuilder sb = new StringBuilder();
            int c2 = c(0, 47, size());
            if (c2 == 0) {
                gVar = f7699t;
            } else {
                gVar = new C0516f(this.f7702s, h(), c2);
            }
            sb.append(C2600e.f(gVar));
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
