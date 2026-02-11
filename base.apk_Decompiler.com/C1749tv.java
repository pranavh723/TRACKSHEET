package com.google.android.gms.internal.ads;

import java.io.IOException;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.tv  reason: case insensitive filesystem */
public final class C1749tv extends C1837vv {
    public C1749tv(C1661rv rvVar, Character ch) {
        super(rvVar, ch);
        I7.N(rvVar.f16331b.length == 64);
    }

    public final int a(byte[] bArr, CharSequence charSequence) {
        CharSequence e4 = e(charSequence);
        int length = e4.length();
        C1661rv rvVar = this.f17313a;
        if (rvVar.f16337h[length % rvVar.f16334e]) {
            int i6 = 0;
            int i7 = 0;
            while (i6 < e4.length()) {
                int i8 = i7 + 1;
                int a6 = (rvVar.a(e4.charAt(i6 + 1)) << 12) | (rvVar.a(e4.charAt(i6)) << 18);
                bArr[i7] = (byte) (a6 >>> 16);
                int i9 = i6 + 2;
                if (i9 < e4.length()) {
                    int i10 = i6 + 3;
                    int a7 = a6 | (rvVar.a(e4.charAt(i9)) << 6);
                    int i11 = i7 + 2;
                    bArr[i8] = (byte) ((a7 >>> 8) & 255);
                    if (i10 < e4.length()) {
                        i6 += 4;
                        i7 += 3;
                        bArr[i11] = (byte) ((a7 | rvVar.a(e4.charAt(i10))) & 255);
                    } else {
                        i7 = i11;
                        i6 = i10;
                    }
                } else {
                    i6 = i9;
                    i7 = i8;
                }
            }
            return i7;
        }
        throw new IOException(C2477s.c(e4.length(), "Invalid input length "));
    }

    public final C1837vv b(C1661rv rvVar, Character ch) {
        return new C1749tv(rvVar, ch);
    }

    public final void c(StringBuilder sb, byte[] bArr, int i6) {
        int i7 = 0;
        I7.Q(0, i6, bArr.length);
        for (int i8 = i6; i8 >= 3; i8 -= 3) {
            byte b6 = ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7] & 255) << 16) | (bArr[i7 + 2] & 255);
            C1661rv rvVar = this.f17313a;
            sb.append(rvVar.f16331b[b6 >>> 18]);
            char[] cArr = rvVar.f16331b;
            sb.append(cArr[(b6 >>> 12) & 63]);
            sb.append(cArr[(b6 >>> 6) & 63]);
            sb.append(cArr[b6 & 63]);
            i7 += 3;
        }
        if (i7 < i6) {
            f(sb, bArr, i7, i6 - i7);
        }
    }

    public C1749tv(String str, String str2) {
        this(new C1661rv(str, str2.toCharArray()), (Character) '=');
    }
}
