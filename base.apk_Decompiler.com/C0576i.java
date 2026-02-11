package androidx.glance.appwidget.protobuf;

import A.d;
import a.C0491a;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
import n.C2477s;

/* renamed from: androidx.glance.appwidget.protobuf.i  reason: case insensitive filesystem */
public abstract class C0576i implements Iterable, Serializable {

    /* renamed from: s  reason: collision with root package name */
    public static final C0575h f8155s = new C0575h(C0591y.f8182b);

    /* renamed from: t  reason: collision with root package name */
    public static final C0573f f8156t;

    /* renamed from: r  reason: collision with root package name */
    public int f8157r;

    static {
        C0573f fVar;
        if (C0570c.a()) {
            fVar = new C0573f(1);
        } else {
            fVar = new C0573f(0);
        }
        f8156t = fVar;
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

    public static C0575h f(byte[] bArr, int i6, int i7) {
        byte[] bArr2;
        c(i6, i6 + i7, bArr.length);
        switch (f8156t.f8150a) {
            case 0:
                bArr2 = Arrays.copyOfRange(bArr, i6, i7 + i6);
                break;
            default:
                bArr2 = new byte[i7];
                System.arraycopy(bArr, i6, bArr2, 0, i7);
                break;
        }
        return new C0575h(bArr2);
    }

    public abstract byte b(int i6);

    public abstract void g(int i6, byte[] bArr);

    public final int hashCode() {
        int i6 = this.f8157r;
        if (i6 != 0) {
            return i6;
        }
        int size = size();
        C0575h hVar = (C0575h) this;
        int h6 = hVar.h();
        int i7 = size;
        for (int i8 = h6; i8 < h6 + size; i8++) {
            i7 = (i7 * 31) + hVar.f8154u[i8];
        }
        if (i7 == 0) {
            i7 = 1;
        }
        this.f8157r = i7;
        return i7;
    }

    public abstract int size();

    public final String toString() {
        String str;
        C0575h hVar;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            str = C0491a.k(this);
        } else {
            StringBuilder sb = new StringBuilder();
            C0575h hVar2 = (C0575h) this;
            int c2 = c(0, 47, hVar2.size());
            if (c2 == 0) {
                hVar = f8155s;
            } else {
                hVar = new C0574g(hVar2.f8154u, hVar2.h(), c2);
            }
            sb.append(C0491a.k(hVar));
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
