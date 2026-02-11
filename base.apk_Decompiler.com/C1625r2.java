package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.r2  reason: case insensitive filesystem */
public final class C1625r2 implements R1 {

    /* renamed from: r  reason: collision with root package name */
    public final C1128fn f16204r = new C1128fn();

    /* renamed from: s  reason: collision with root package name */
    public final boolean f16205s;

    /* renamed from: t  reason: collision with root package name */
    public final int f16206t;

    /* renamed from: u  reason: collision with root package name */
    public final int f16207u;

    /* renamed from: v  reason: collision with root package name */
    public final String f16208v;

    /* renamed from: w  reason: collision with root package name */
    public final float f16209w;

    /* renamed from: x  reason: collision with root package name */
    public final int f16210x;

    public C1625r2(List list) {
        String str = "sans-serif";
        boolean z3 = false;
        if (list.size() == 1 && (((byte[]) list.get(0)).length == 48 || ((byte[]) list.get(0)).length == 53)) {
            byte[] bArr = (byte[]) list.get(0);
            this.f16206t = bArr[24];
            this.f16207u = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            this.f16208v = true == "Serif".equals(new String(bArr, 43, bArr.length + -43, StandardCharsets.UTF_8)) ? "serif" : str;
            int i6 = bArr[25] * 20;
            this.f16210x = i6;
            z3 = (bArr[0] & 32) != 0 ? true : z3;
            this.f16205s = z3;
            if (z3) {
                this.f16209w = Math.max(0.0f, Math.min(((float) ((bArr[11] & 255) | ((bArr[10] & 255) << 8))) / ((float) i6), 0.95f));
            } else {
                this.f16209w = 0.85f;
            }
        } else {
            this.f16206t = 0;
            this.f16207u = -1;
            this.f16208v = str;
            this.f16205s = false;
            this.f16209w = 0.85f;
            this.f16210x = -1;
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i6, int i7, int i8, int i9, int i10) {
        if (i6 != i7) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i6 >>> 8) | ((i6 & 255) << 24)), i8, i9, i10 | 33);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(android.text.SpannableStringBuilder r4, int r5, int r6, int r7, int r8, int r9) {
        /*
            if (r5 == r6) goto L_0x0046
            r6 = r9 | 33
            r9 = r5 & 1
            r0 = r5 & 2
            r1 = 1
            r2 = 0
            if (r9 == 0) goto L_0x0022
            if (r0 == 0) goto L_0x0018
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            r3 = 3
            r0.<init>(r3)
            r4.setSpan(r0, r7, r8, r6)
            goto L_0x002d
        L_0x0018:
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            r0.<init>(r1)
            r4.setSpan(r0, r7, r8, r6)
        L_0x0020:
            r1 = r2
            goto L_0x002d
        L_0x0022:
            if (r0 == 0) goto L_0x0020
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            r3 = 2
            r0.<init>(r3)
            r4.setSpan(r0, r7, r8, r6)
        L_0x002d:
            r5 = r5 & 4
            if (r5 != 0) goto L_0x003e
            if (r9 != 0) goto L_0x0046
            if (r1 != 0) goto L_0x0046
            android.text.style.StyleSpan r5 = new android.text.style.StyleSpan
            r5.<init>(r2)
            r4.setSpan(r5, r7, r8, r6)
            return
        L_0x003e:
            android.text.style.UnderlineSpan r5 = new android.text.style.UnderlineSpan
            r5.<init>()
            r4.setSpan(r5, r7, r8, r6)
        L_0x0046:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1625r2.b(android.text.SpannableStringBuilder, int, int, int, int, int):void");
    }

    public final void i(byte[] bArr, int i6, int i7, S1 s12) {
        boolean z3;
        String str;
        boolean z6;
        int i8;
        float f6;
        boolean z7;
        boolean z8;
        boolean z9;
        float f7;
        int i9;
        int i10 = i6;
        S1 s13 = s12;
        C1128fn fnVar = this.f16204r;
        fnVar.h(i10 + i7, bArr);
        fnVar.j(i10);
        boolean z10 = false;
        boolean z11 = true;
        int i11 = 2;
        if (fnVar.o() >= 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        int z12 = fnVar.z();
        if (z12 == 0) {
            str = "";
        } else {
            int i12 = fnVar.f14190b;
            Charset c2 = fnVar.c();
            int i13 = fnVar.f14190b - i12;
            if (c2 == null) {
                c2 = StandardCharsets.UTF_8;
            }
            str = fnVar.b(z12 - i13, c2);
        }
        if (str.isEmpty()) {
            Ku ku = Mu.f10874s;
            s13.k(new N1(C0960bv.f13573v, -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        b(spannableStringBuilder, this.f16206t, 0, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.f16207u, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str2 = this.f16208v;
        if (str2 != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str2), 0, length, 16711713);
        }
        float f8 = this.f16209w;
        while (fnVar.o() >= 8) {
            int i14 = fnVar.f14190b;
            int q6 = fnVar.q();
            int q7 = fnVar.q();
            if (q7 == 1937013100) {
                if (fnVar.o() >= i11) {
                    z8 = z11;
                } else {
                    z8 = z10;
                }
                C7.V(z8);
                int z13 = fnVar.z();
                int i15 = z10;
                while (i15 < z13) {
                    if (fnVar.o() >= 12) {
                        z9 = z11;
                    } else {
                        z9 = z10;
                    }
                    C7.V(z9);
                    int z14 = fnVar.z();
                    int z15 = fnVar.z();
                    fnVar.k(i11);
                    int i16 = i15;
                    int v6 = fnVar.v();
                    fnVar.k(z11 ? 1 : 0);
                    int q8 = fnVar.q();
                    boolean z16 = z11;
                    if (z15 > spannableStringBuilder.length()) {
                        f7 = f8;
                        Ih.M("Tx3gParser", "Truncating styl end (" + z15 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
                        z15 = spannableStringBuilder.length();
                    } else {
                        f7 = f8;
                    }
                    if (z14 >= z15) {
                        Ih.M("Tx3gParser", "Ignoring styl with start (" + z14 + ") >= end (" + z15 + ").");
                        i9 = i16;
                    } else {
                        i9 = i16;
                        int i17 = z15;
                        b(spannableStringBuilder, v6, this.f16206t, z14, i17, 0);
                        a(spannableStringBuilder, q8, this.f16207u, z14, i17, 0);
                    }
                    i15 = i9 + 1;
                    z11 = z16;
                    f8 = f7;
                    z10 = false;
                    i11 = 2;
                }
                f6 = f8;
                z6 = z11;
                i8 = i11;
            } else {
                f6 = f8;
                z6 = z11;
                if (q7 != 1952608120 || !this.f16205s) {
                    i8 = 2;
                } else {
                    i8 = 2;
                    if (fnVar.o() >= 2) {
                        z7 = z6;
                    } else {
                        z7 = false;
                    }
                    C7.V(z7);
                    int i18 = So.f11890a;
                    f8 = Math.max(0.0f, Math.min(((float) fnVar.z()) / ((float) this.f16210x), 0.95f));
                    fnVar.j(i14 + q6);
                    z11 = z6;
                    i11 = i8;
                    z10 = false;
                }
            }
            f8 = f6;
            fnVar.j(i14 + q6);
            z11 = z6;
            i11 = i8;
            z10 = false;
        }
        s13.k(new N1(Mu.r(new C1515og(spannableStringBuilder, (Layout.Alignment) null, (Layout.Alignment) null, (Bitmap) null, f8, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, 0.0f)), -9223372036854775807L, -9223372036854775807L));
    }
}
