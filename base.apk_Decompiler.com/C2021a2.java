package com.google.android.gms.internal.measurement;

import a.C0491a;
import androidx.datastore.preferences.protobuf.C0514d;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.measurement.a2  reason: case insensitive filesystem */
public class C2021a2 implements Iterable, Serializable {

    /* renamed from: t  reason: collision with root package name */
    public static final C2021a2 f18313t = new C2021a2(C2101q2.f18519b);

    /* renamed from: r  reason: collision with root package name */
    public int f18314r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final byte[] f18315s;

    static {
        int i6 = X1.f18282a;
    }

    public C2021a2(byte[] bArr) {
        bArr.getClass();
        this.f18315s = bArr;
    }

    public static C2021a2 g(byte[] bArr, int i6, int i7) {
        h(i6, i6 + i7, bArr.length);
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, i6, bArr2, 0, i7);
        return new C2021a2(bArr2);
    }

    public static int h(int i6, int i7, int i8) {
        int i9 = i7 - i6;
        if ((i6 | i7 | i9 | (i8 - i7)) >= 0) {
            return i9;
        }
        if (i6 < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i6);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        } else if (i7 < i6) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 44 + String.valueOf(i7).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i6);
            sb2.append(", ");
            sb2.append(i7);
            throw new IndexOutOfBoundsException(sb2.toString());
        } else {
            StringBuilder sb3 = new StringBuilder(String.valueOf(i7).length() + 15 + String.valueOf(i8).length());
            sb3.append("End index: ");
            sb3.append(i7);
            sb3.append(" >= ");
            sb3.append(i8);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
    }

    public byte b(int i6) {
        return this.f18315s[i6];
    }

    public byte c(int i6) {
        return this.f18315s[i6];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C2021a2) && f() == ((C2021a2) obj).f()) {
            if (f() == 0) {
                return true;
            }
            if (!(obj instanceof C2021a2)) {
                return obj.equals(this);
            }
            C2021a2 a2Var = (C2021a2) obj;
            int i6 = this.f18314r;
            int i7 = a2Var.f18314r;
            if (i6 == 0 || i7 == 0 || i6 == i7) {
                int f6 = f();
                if (f6 > a2Var.f()) {
                    int f7 = f();
                    StringBuilder sb = new StringBuilder(String.valueOf(f6).length() + 18 + String.valueOf(f7).length());
                    sb.append("Length too large: ");
                    sb.append(f6);
                    sb.append(f7);
                    throw new IllegalArgumentException(sb.toString());
                } else if (f6 <= a2Var.f()) {
                    int i8 = 0;
                    int i9 = 0;
                    while (i8 < f6) {
                        if (this.f18315s[i8] == a2Var.f18315s[i9]) {
                            i8++;
                            i9++;
                        }
                    }
                    return true;
                } else {
                    int f8 = a2Var.f();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(f6).length() + 27 + String.valueOf(f8).length());
                    sb2.append("Ran off end of other: 0, ");
                    sb2.append(f6);
                    sb2.append(", ");
                    sb2.append(f8);
                    throw new IllegalArgumentException(sb2.toString());
                }
            }
        }
        return false;
    }

    public int f() {
        return this.f18315s.length;
    }

    public final int hashCode() {
        int i6 = this.f18314r;
        if (i6 != 0) {
            return i6;
        }
        int f6 = f();
        int i7 = f6;
        for (int i8 = 0; i8 < f6; i8++) {
            i7 = (i7 * 31) + this.f18315s[i8];
        }
        if (i7 == 0) {
            i7 = 1;
        }
        this.f18314r = i7;
        return i7;
    }

    public final /* synthetic */ Iterator iterator() {
        return new C0514d(this);
    }

    public final String toString() {
        String str;
        C2021a2 a2Var;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int f6 = f();
        if (f() <= 50) {
            str = C0491a.w(this);
        } else {
            int h6 = h(0, 47, f());
            if (h6 == 0) {
                a2Var = f18313t;
            } else {
                a2Var = new Z1(h6, this.f18315s);
            }
            str = C0491a.w(a2Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(f6);
        sb.append(" contents=\"");
        return C2477s.h(sb, str, "\">");
    }
}
