package com.google.android.gms.internal.ads;

import java.io.IOException;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.sv  reason: case insensitive filesystem */
public final class C1705sv extends C1837vv {

    /* renamed from: e  reason: collision with root package name */
    public final char[] f16658e = new char[512];

    public C1705sv(C1661rv rvVar) {
        super(rvVar, (Character) null);
        boolean z3;
        char[] cArr = rvVar.f16331b;
        if (cArr.length == 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        I7.N(z3);
        for (int i6 = 0; i6 < 256; i6++) {
            char[] cArr2 = this.f16658e;
            cArr2[i6] = cArr[i6 >>> 4];
            cArr2[i6 | 256] = cArr[i6 & 15];
        }
    }

    public final int a(byte[] bArr, CharSequence charSequence) {
        if (charSequence.length() % 2 != 1) {
            int i6 = 0;
            int i7 = 0;
            while (i6 < charSequence.length()) {
                char charAt = charSequence.charAt(i6);
                C1661rv rvVar = this.f17313a;
                bArr[i7] = (byte) ((rvVar.a(charAt) << 4) | rvVar.a(charSequence.charAt(i6 + 1)));
                i6 += 2;
                i7++;
            }
            return i7;
        }
        throw new IOException(C2477s.c(charSequence.length(), "Invalid input length "));
    }

    public final C1837vv b(C1661rv rvVar, Character ch) {
        return new C1705sv(rvVar);
    }

    public final void c(StringBuilder sb, byte[] bArr, int i6) {
        I7.Q(0, i6, bArr.length);
        for (int i7 = 0; i7 < i6; i7++) {
            byte b6 = bArr[i7] & 255;
            char[] cArr = this.f16658e;
            sb.append(cArr[b6]);
            sb.append(cArr[b6 | 256]);
        }
    }
}
