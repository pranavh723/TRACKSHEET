package com.google.protobuf;

import A.d;
import B5.b;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import n.C2477s;

/* renamed from: com.google.protobuf.l  reason: case insensitive filesystem */
public abstract class C2201l implements Iterable, Serializable {

    /* renamed from: s  reason: collision with root package name */
    public static final C2199k f19059s = new C2199k(L.f18977b);

    /* renamed from: t  reason: collision with root package name */
    public static final C2195i f19060t;

    /* renamed from: r  reason: collision with root package name */
    public int f19061r = 0;

    static {
        C2195i iVar;
        if (C2183c.a()) {
            iVar = new C2195i(1);
        } else {
            iVar = new C2195i(0);
        }
        f19060t = iVar;
    }

    public static C2201l c(Iterator it, int i6) {
        if (i6 < 1) {
            throw new IllegalArgumentException(d.h(i6, "length (", ") must be >= 1"));
        } else if (i6 == 1) {
            return (C2201l) it.next();
        } else {
            int i7 = i6 >>> 1;
            C2201l c2 = c(it, i7);
            C2201l c6 = c(it, i6 - i7);
            if (Integer.MAX_VALUE - c2.size() < c6.size()) {
                throw new IllegalArgumentException("ByteString would be too long: " + c2.size() + "+" + c6.size());
            } else if (c6.size() == 0) {
                return c2;
            } else {
                if (c2.size() == 0) {
                    return c6;
                }
                int size = c6.size() + c2.size();
                if (size < 128) {
                    int size2 = c2.size();
                    int size3 = c6.size();
                    int i8 = size2 + size3;
                    byte[] bArr = new byte[i8];
                    h(0, size2, c2.size());
                    h(0, size2, i8);
                    if (size2 > 0) {
                        c2.k(0, 0, size2, bArr);
                    }
                    h(0, size3, c6.size());
                    h(size2, i8, i8);
                    if (size3 > 0) {
                        c6.k(0, size2, size3, bArr);
                    }
                    return new C2199k(bArr);
                }
                if (c2 instanceof C2212q0) {
                    C2212q0 q0Var = (C2212q0) c2;
                    C2201l lVar = q0Var.f19109w;
                    int size4 = c6.size() + lVar.size();
                    C2201l lVar2 = q0Var.f19108v;
                    if (size4 < 128) {
                        int size5 = lVar.size();
                        int size6 = c6.size();
                        int i9 = size5 + size6;
                        byte[] bArr2 = new byte[i9];
                        h(0, size5, lVar.size());
                        h(0, size5, i9);
                        if (size5 > 0) {
                            lVar.k(0, 0, size5, bArr2);
                        }
                        h(0, size6, c6.size());
                        h(size5, i9, i9);
                        if (size6 > 0) {
                            c6.k(0, size5, size6, bArr2);
                        }
                        return new C2212q0(lVar2, new C2199k(bArr2));
                    } else if (lVar2.l() > lVar.l() && q0Var.f19111y > c6.l()) {
                        return new C2212q0(lVar2, new C2212q0(lVar, c6));
                    }
                }
                if (size >= C2212q0.z(Math.max(c2.l(), c6.l()) + 1)) {
                    return new C2212q0(c2, c6);
                }
                X x6 = new X(2);
                x6.a(c2);
                x6.a(c6);
                ArrayDeque arrayDeque = (ArrayDeque) x6.f19015a;
                C2201l lVar3 = (C2201l) arrayDeque.pop();
                while (!arrayDeque.isEmpty()) {
                    lVar3 = new C2212q0((C2201l) arrayDeque.pop(), lVar3);
                }
                return lVar3;
            }
        }
    }

    public static void g(int i6, int i7) {
        if (((i7 - (i6 + 1)) | i6) >= 0) {
            return;
        }
        if (i6 < 0) {
            throw new ArrayIndexOutOfBoundsException(C2477s.c(i6, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(d.g(i6, i7, "Index > length: ", ", "));
    }

    public static int h(int i6, int i7, int i8) {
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

    public static C2199k j(byte[] bArr, int i6, int i7) {
        byte[] bArr2;
        h(i6, i6 + i7, bArr.length);
        switch (f19060t.f19049a) {
            case 0:
                bArr2 = Arrays.copyOfRange(bArr, i6, i7 + i6);
                break;
            default:
                bArr2 = new byte[i7];
                System.arraycopy(bArr, i6, bArr2, 0, i7);
                break;
        }
        return new C2199k(bArr2);
    }

    public abstract ByteBuffer b();

    public abstract boolean equals(Object obj);

    public abstract byte f(int i6);

    public final int hashCode() {
        int i6 = this.f19061r;
        if (i6 == 0) {
            int size = size();
            i6 = s(size, 0, size);
            if (i6 == 0) {
                i6 = 1;
            }
            this.f19061r = i6;
        }
        return i6;
    }

    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public abstract void k(int i6, int i7, int i8, byte[] bArr);

    public abstract int l();

    public abstract byte n(int i6);

    public abstract boolean p();

    public abstract boolean q();

    public abstract b r();

    public abstract int s(int i6, int i7, int i8);

    public abstract int size();

    public abstract int t(int i6, int i7, int i8);

    public final String toString() {
        String str;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            str = w0.q(this);
        } else {
            str = w0.q(u(0, 47)) + "...";
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return C2477s.h(sb, str, "\">");
    }

    public abstract C2201l u(int i6, int i7);

    public final byte[] v() {
        int size = size();
        if (size == 0) {
            return L.f18977b;
        }
        byte[] bArr = new byte[size];
        k(0, 0, size, bArr);
        return bArr;
    }

    public abstract String x(Charset charset);

    public abstract void y(r rVar);
}
