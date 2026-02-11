package com.google.android.gms.internal.ads;

import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.t2  reason: case insensitive filesystem */
public final class C1713t2 {

    /* renamed from: c  reason: collision with root package name */
    public static final Pattern f16691c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: d  reason: collision with root package name */
    public static final Pattern f16692d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* renamed from: a  reason: collision with root package name */
    public final C1128fn f16693a = new C1128fn();

    /* renamed from: b  reason: collision with root package name */
    public final StringBuilder f16694b = new StringBuilder();

    public static String a(C1128fn fnVar, StringBuilder sb) {
        b(fnVar);
        if (fnVar.o() == 0) {
            return null;
        }
        String c2 = c(fnVar, sb);
        if (!"".equals(c2)) {
            return c2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) fnVar.v());
        return sb2.toString();
    }

    public static void b(C1128fn fnVar) {
        while (true) {
            boolean z3 = true;
            while (fnVar.o() > 0 && z3) {
                int i6 = fnVar.f14190b;
                byte[] bArr = fnVar.f14189a;
                byte b6 = bArr[i6];
                char c2 = (char) b6;
                if (c2 == 9 || c2 == 10 || c2 == 12 || c2 == 13 || c2 == ' ') {
                    fnVar.k(1);
                } else {
                    int i7 = fnVar.f14191c;
                    if (i6 + 2 <= i7) {
                        int i8 = i6 + 1;
                        if (b6 == 47) {
                            int i9 = i6 + 2;
                            if (bArr[i8] == 42) {
                                while (true) {
                                    int i10 = i9 + 1;
                                    if (i10 >= i7) {
                                        break;
                                    } else if (((char) bArr[i9]) == '*' && ((char) bArr[i10]) == '/') {
                                        i7 = i9 + 2;
                                        i9 = i7;
                                    } else {
                                        i9 = i10;
                                    }
                                }
                                fnVar.k(i7 - fnVar.f14190b);
                            }
                        } else {
                            continue;
                        }
                    }
                    z3 = false;
                }
            }
            return;
        }
    }

    public static String c(C1128fn fnVar, StringBuilder sb) {
        sb.setLength(0);
        int i6 = fnVar.f14190b;
        int i7 = fnVar.f14191c;
        loop0:
        while (true) {
            boolean z3 = false;
            while (i6 < i7 && !z3) {
                char c2 = (char) fnVar.f14189a[i6];
                if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                    z3 = true;
                } else {
                    sb.append(c2);
                    i6++;
                }
            }
        }
        fnVar.k(i6 - fnVar.f14190b);
        return sb.toString();
    }
}
