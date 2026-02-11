package com.google.android.gms.internal.ads;

import A.d;
import androidx.datastore.preferences.protobuf.C0520j;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.jB  reason: case insensitive filesystem */
public abstract class C1283jB implements Iterable, Serializable {

    /* renamed from: s  reason: collision with root package name */
    public static final C1197hB f14671s = new C1197hB(GB.f9723b);

    /* renamed from: r  reason: collision with root package name */
    public int f14672r = 0;

    static {
        int i6 = C1065eB.f13997a;
    }

    public static C1283jB g(Iterator it, int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException(d.h(i6, "length (", ") must be >= 1"));
        } else if (i6 == 1) {
            return (C1283jB) it.next();
        } else {
            int i7 = i6 >>> 1;
            C1283jB g6 = g(it, i7);
            C1283jB g7 = g(it, i6 - i7);
            if (Integer.MAX_VALUE - g6.h() < g7.h()) {
                throw new IllegalArgumentException(d.g(g6.h(), g7.h(), "ByteString would be too long: ", "+"));
            } else if (g7.h() == 0) {
                return g6;
            } else {
                if (g6.h() == 0) {
                    return g7;
                }
                int h6 = g7.h() + g6.h();
                if (h6 < 128) {
                    int h7 = g6.h();
                    int h8 = g7.h();
                    int i8 = h7 + h8;
                    byte[] bArr = new byte[i8];
                    s(0, h7, g6.h());
                    s(0, h7, i8);
                    if (h7 > 0) {
                        g6.j(0, 0, h7, bArr);
                    }
                    s(0, h8, g7.h());
                    s(h7, i8, i8);
                    if (h8 > 0) {
                        g7.j(0, h7, h8, bArr);
                    }
                    return new C1197hB(bArr);
                }
                if (g6 instanceof C1022dC) {
                    C1022dC dCVar = (C1022dC) g6;
                    C1283jB jBVar = dCVar.f13860v;
                    int h9 = g7.h() + jBVar.h();
                    C1283jB jBVar2 = dCVar.f13859u;
                    if (h9 < 128) {
                        int h10 = jBVar.h();
                        int h11 = g7.h();
                        int i9 = h10 + h11;
                        byte[] bArr2 = new byte[i9];
                        s(0, h10, jBVar.h());
                        s(0, h10, i9);
                        if (h10 > 0) {
                            jBVar.j(0, 0, h10, bArr2);
                        }
                        s(0, h11, g7.h());
                        s(h10, i9, i9);
                        if (h11 > 0) {
                            g7.j(0, h10, h11, bArr2);
                        }
                        return new C1022dC(jBVar2, new C1197hB(bArr2));
                    } else if (jBVar2.k() > jBVar.k() && dCVar.f13862x > g7.k()) {
                        return new C1022dC(jBVar2, new C1022dC(jBVar, g7));
                    }
                }
                if (h6 >= C1022dC.y(Math.max(g6.k(), g7.k()) + 1)) {
                    return new C1022dC(g6, g7);
                }
                C1437mq mqVar = new C1437mq();
                mqVar.c(g6);
                mqVar.c(g7);
                ArrayDeque arrayDeque = (ArrayDeque) mqVar.f15305s;
                C1283jB jBVar3 = (C1283jB) arrayDeque.pop();
                while (!arrayDeque.isEmpty()) {
                    jBVar3 = new C1022dC((C1283jB) arrayDeque.pop(), jBVar3);
                }
                return jBVar3;
            }
        }
    }

    public static int s(int i6, int i7, int i8) {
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

    public static C1283jB u(ArrayList arrayList) {
        int i6;
        if (arrayList == null) {
            Iterator it = arrayList.iterator();
            i6 = 0;
            while (it.hasNext()) {
                it.next();
                i6++;
            }
        } else {
            i6 = arrayList.size();
        }
        if (i6 == 0) {
            return f14671s;
        }
        return g(arrayList.iterator(), i6);
    }

    public static C1197hB v(byte[] bArr, int i6, int i7) {
        s(i6, i6 + i7, bArr.length);
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, i6, bArr2, 0, i7);
        return new C1197hB(bArr2);
    }

    public static void x(int i6, int i7) {
        if (((i7 - (i6 + 1)) | i6) >= 0) {
            return;
        }
        if (i6 < 0) {
            throw new ArrayIndexOutOfBoundsException(C2477s.c(i6, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(d.g(i6, i7, "Index > length: ", ", "));
    }

    public final byte[] b() {
        int h6 = h();
        if (h6 == 0) {
            return GB.f9723b;
        }
        byte[] bArr = new byte[h6];
        j(0, 0, h6, bArr);
        return bArr;
    }

    public abstract byte c(int i6);

    public abstract boolean equals(Object obj);

    public abstract byte f(int i6);

    public abstract int h();

    public final int hashCode() {
        int i6 = this.f14672r;
        if (i6 == 0) {
            int h6 = h();
            i6 = n(h6, 0, h6);
            if (i6 == 0) {
                i6 = 1;
            }
            this.f14672r = i6;
        }
        return i6;
    }

    public abstract void j(int i6, int i7, int i8, byte[] bArr);

    public abstract int k();

    public abstract boolean l();

    public abstract int n(int i6, int i7, int i8);

    public abstract C1283jB p(int i6, int i7);

    public abstract C0520j q();

    public abstract void r(C1591qB qBVar);

    /* renamed from: t */
    public C1618qv iterator() {
        return new C1109fB(this);
    }

    public final String toString() {
        String str;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int h6 = h();
        if (h() <= 50) {
            str = J7.k(this);
        } else {
            str = J7.k(p(0, 47)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h6);
        sb.append(" contents=\"");
        return C2477s.h(sb, str, "\">");
    }
}
