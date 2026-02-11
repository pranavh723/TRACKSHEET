package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.vv  reason: case insensitive filesystem */
public class C1837vv {

    /* renamed from: d  reason: collision with root package name */
    public static final C1705sv f17312d = new C1705sv(new C1661rv("base16()", "0123456789ABCDEF".toCharArray()));

    /* renamed from: a  reason: collision with root package name */
    public final C1661rv f17313a;

    /* renamed from: b  reason: collision with root package name */
    public final Character f17314b;

    /* renamed from: c  reason: collision with root package name */
    public volatile C1837vv f17315c;

    static {
        new C1749tv("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new C1749tv("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new C1837vv("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new C1837vv("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
    }

    public C1837vv(C1661rv rvVar, Character ch) {
        this.f17313a = rvVar;
        boolean z3 = true;
        if (ch != null) {
            byte[] bArr = rvVar.f16336g;
            if (bArr.length > 61 && bArr[61] != -1) {
                z3 = false;
            }
        }
        if (z3) {
            this.f17314b = ch;
            return;
        }
        throw new IllegalArgumentException(J7.A("Padding character %s was already in alphabet", ch));
    }

    public int a(byte[] bArr, CharSequence charSequence) {
        int i6;
        CharSequence e4 = e(charSequence);
        int length = e4.length();
        C1661rv rvVar = this.f17313a;
        boolean[] zArr = rvVar.f16337h;
        int i7 = rvVar.f16334e;
        if (zArr[length % i7]) {
            int i8 = 0;
            for (int i9 = 0; i9 < e4.length(); i9 += i7) {
                long j = 0;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    i6 = rvVar.f16333d;
                    if (i10 >= i7) {
                        break;
                    }
                    j <<= i6;
                    if (i9 + i10 < e4.length()) {
                        j |= (long) rvVar.a(e4.charAt(i11 + i9));
                        i11++;
                    }
                    i10++;
                }
                int i12 = i11 * i6;
                int i13 = rvVar.f16335f;
                int i14 = (i13 - 1) * 8;
                while (i14 >= (i13 * 8) - i12) {
                    bArr[i8] = (byte) ((int) ((j >>> i14) & 255));
                    i14 -= 8;
                    i8++;
                }
            }
            return i8;
        }
        throw new IOException(C2477s.c(e4.length(), "Invalid input length "));
    }

    public C1837vv b(C1661rv rvVar, Character ch) {
        return new C1837vv(rvVar, ch);
    }

    public void c(StringBuilder sb, byte[] bArr, int i6) {
        int i7 = 0;
        I7.Q(0, i6, bArr.length);
        while (i7 < i6) {
            C1661rv rvVar = this.f17313a;
            f(sb, bArr, i7, Math.min(rvVar.f16335f, i6 - i7));
            i7 += rvVar.f16335f;
        }
    }

    public final C1837vv d() {
        C1661rv rvVar;
        boolean z3;
        C1837vv vvVar = this.f17315c;
        if (vvVar == null) {
            C1661rv rvVar2 = this.f17313a;
            int i6 = 0;
            while (true) {
                char[] cArr = rvVar2.f16331b;
                if (i6 >= cArr.length) {
                    rvVar = rvVar2;
                    break;
                } else if (J7.W(cArr[i6])) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= cArr.length) {
                            z3 = false;
                            break;
                        }
                        char c2 = cArr[i7];
                        if (c2 >= 'a' && c2 <= 'z') {
                            z3 = true;
                            break;
                        }
                        i7++;
                    }
                    I7.S("Cannot call lowerCase() on a mixed-case alphabet", !z3);
                    char[] cArr2 = new char[cArr.length];
                    for (int i8 = 0; i8 < cArr.length; i8++) {
                        char c6 = cArr[i8];
                        if (J7.W(c6)) {
                            c6 ^= ' ';
                        }
                        cArr2[i8] = (char) c6;
                    }
                    rvVar = new C1661rv(rvVar2.f16330a.concat(".lowerCase()"), cArr2);
                    if (rvVar2.f16338i && !rvVar.f16338i) {
                        byte[] bArr = rvVar.f16336g;
                        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                        for (int i9 = 65; i9 <= 90; i9++) {
                            int i10 = i9 | 32;
                            byte b6 = bArr[i9];
                            byte b7 = bArr[i10];
                            if (b6 == -1) {
                                copyOf[i9] = b7;
                            } else {
                                char c7 = (char) i9;
                                char c8 = (char) i10;
                                if (b7 == -1) {
                                    copyOf[i10] = b6;
                                } else {
                                    throw new IllegalStateException(J7.A("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c7), Character.valueOf(c8)));
                                }
                            }
                        }
                        rvVar = new C1661rv(rvVar.f16330a.concat(".ignoreCase()"), rvVar.f16331b, copyOf, true);
                    }
                } else {
                    i6++;
                }
            }
            if (rvVar == rvVar2) {
                vvVar = this;
            } else {
                vvVar = b(rvVar, this.f17314b);
            }
            this.f17315c = vvVar;
        }
        return vvVar;
    }

    public final CharSequence e(CharSequence charSequence) {
        if (this.f17314b == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0 || charSequence.charAt(length) != '=') {
            }
            length--;
            break;
        } while (charSequence.charAt(length) != '=');
        return charSequence.subSequence(0, length + 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1837vv) {
            C1837vv vvVar = (C1837vv) obj;
            if (!this.f17313a.equals(vvVar.f17313a) || !Objects.equals(this.f17314b, vvVar.f17314b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void f(StringBuilder sb, byte[] bArr, int i6, int i7) {
        boolean z3;
        int i8;
        I7.Q(i6, i6 + i7, bArr.length);
        C1661rv rvVar = this.f17313a;
        int i9 = 0;
        if (i7 <= rvVar.f16335f) {
            z3 = true;
        } else {
            z3 = false;
        }
        I7.N(z3);
        long j = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            j = (j | ((long) (bArr[i6 + i10] & 255))) << 8;
        }
        int i11 = (i7 + 1) * 8;
        while (true) {
            int i12 = i7 * 8;
            i8 = rvVar.f16333d;
            if (i9 >= i12) {
                break;
            }
            sb.append(rvVar.f16331b[((int) (j >>> ((i11 - i8) - i9))) & rvVar.f16332c]);
            i9 += i8;
        }
        if (this.f17314b != null) {
            while (i9 < rvVar.f16335f * 8) {
                sb.append('=');
                i9 += i8;
            }
        }
    }

    public final String g(int i6, byte[] bArr) {
        I7.Q(0, i6, bArr.length);
        C1661rv rvVar = this.f17313a;
        int i7 = rvVar.f16335f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(rvVar.f16334e * J7.t(i6, i7));
        try {
            c(sb, bArr, i6);
            return sb.toString();
        } catch (IOException e4) {
            throw new AssertionError(e4);
        }
    }

    public final byte[] h(String str) {
        try {
            CharSequence e4 = e(str);
            int length = (int) (((((long) this.f17313a.f16333d) * ((long) e4.length())) + 7) / 8);
            byte[] bArr = new byte[length];
            int a6 = a(bArr, e4);
            if (a6 == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[a6];
            System.arraycopy(bArr, 0, bArr2, 0, a6);
            return bArr2;
        } catch (C1793uv e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    public final int hashCode() {
        return this.f17313a.hashCode() ^ Objects.hashCode(this.f17314b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        C1661rv rvVar = this.f17313a;
        sb.append(rvVar);
        if (8 % rvVar.f16333d != 0) {
            Character ch = this.f17314b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public C1837vv(String str, String str2) {
        this(new C1661rv(str, str2.toCharArray()), (Character) '=');
    }
}
