package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Locale;
import n.C2477s;

public final class SD {

    /* renamed from: h  reason: collision with root package name */
    public static final SD f11783h = new SD(1, 2, 3, -1, -1, (byte[]) null);

    /* renamed from: a  reason: collision with root package name */
    public final int f11784a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11785b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11786c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f11787d;

    /* renamed from: e  reason: collision with root package name */
    public final int f11788e;

    /* renamed from: f  reason: collision with root package name */
    public final int f11789f;

    /* renamed from: g  reason: collision with root package name */
    public int f11790g;

    static {
        int i6 = So.f11890a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ SD(int i6, int i7, int i8, int i9, int i10, byte[] bArr) {
        this.f11784a = i6;
        this.f11785b = i7;
        this.f11786c = i8;
        this.f11787d = bArr;
        this.f11788e = i9;
        this.f11789f = i10;
    }

    public static int a(int i6) {
        if (i6 == 1) {
            return 1;
        }
        if (i6 != 9) {
            return (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int b(int i6) {
        if (i6 == 1) {
            return 3;
        }
        if (i6 == 4) {
            return 10;
        }
        if (i6 == 13) {
            return 2;
        }
        if (i6 == 16) {
            return 6;
        }
        if (i6 != 18) {
            return (i6 == 6 || i6 == 7) ? 3 : -1;
        }
        return 7;
    }

    public static boolean e(SD sd) {
        if (sd == null) {
            return true;
        }
        int i6 = sd.f11784a;
        if (i6 != -1 && i6 != 1 && i6 != 2) {
            return false;
        }
        int i7 = sd.f11785b;
        if (i7 != -1 && i7 != 2) {
            return false;
        }
        int i8 = sd.f11786c;
        if ((i8 != -1 && i8 != 3) || sd.f11787d != null) {
            return false;
        }
        int i9 = sd.f11789f;
        if (i9 != -1 && i9 != 8) {
            return false;
        }
        int i10 = sd.f11788e;
        return i10 == -1 || i10 == 8;
    }

    public static String f(int i6) {
        if (i6 == -1) {
            return "Unset color range";
        }
        if (i6 == 1) {
            return "Full range";
        }
        if (i6 != 2) {
            return C2477s.c(i6, "Undefined color range ");
        }
        return "Limited range";
    }

    public static String g(int i6) {
        if (i6 == -1) {
            return "Unset color space";
        }
        if (i6 == 6) {
            return "BT2020";
        }
        if (i6 == 1) {
            return "BT709";
        }
        if (i6 != 2) {
            return C2477s.c(i6, "Undefined color space ");
        }
        return "BT601";
    }

    public static String h(int i6) {
        if (i6 == -1) {
            return "Unset color transfer";
        }
        if (i6 == 10) {
            return "Gamma 2.2";
        }
        if (i6 == 1) {
            return "Linear";
        }
        if (i6 == 2) {
            return "sRGB";
        }
        if (i6 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i6 == 6) {
            return "ST2084 PQ";
        }
        if (i6 != 7) {
            return C2477s.c(i6, "Undefined color transfer ");
        }
        return "HLG";
    }

    public final String c() {
        String str;
        String str2;
        int i6;
        if (d()) {
            String g6 = g(this.f11784a);
            String f6 = f(this.f11785b);
            String h6 = h(this.f11786c);
            int i7 = So.f11890a;
            Locale locale = Locale.US;
            str = g6 + "/" + f6 + "/" + h6;
        } else {
            str = "NA/NA/NA";
        }
        int i8 = this.f11788e;
        if (i8 == -1 || (i6 = this.f11789f) == -1) {
            str2 = "NA/NA";
        } else {
            str2 = i8 + "/" + i6;
        }
        return C2477s.e(str, "/", str2);
    }

    public final boolean d() {
        return (this.f11784a == -1 || this.f11785b == -1 || this.f11786c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SD.class == obj.getClass()) {
            SD sd = (SD) obj;
            if (this.f11784a == sd.f11784a && this.f11785b == sd.f11785b && this.f11786c == sd.f11786c && Arrays.equals(this.f11787d, sd.f11787d) && this.f11788e == sd.f11788e && this.f11789f == sd.f11789f) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.f11790g;
        if (i6 != 0) {
            return i6;
        }
        int hashCode = ((((Arrays.hashCode(this.f11787d) + ((((((this.f11784a + 527) * 31) + this.f11785b) * 31) + this.f11786c) * 31)) * 31) + this.f11788e) * 31) + this.f11789f;
        this.f11790g = hashCode;
        return hashCode;
    }

    public final String toString() {
        String str;
        boolean z3;
        String g6 = g(this.f11784a);
        String f6 = f(this.f11785b);
        String h6 = h(this.f11786c);
        String str2 = "NA";
        int i6 = this.f11788e;
        if (i6 != -1) {
            str = i6 + "bit Luma";
        } else {
            str = str2;
        }
        int i7 = this.f11789f;
        if (i7 != -1) {
            str2 = i7 + "bit Chroma";
        }
        if (this.f11787d != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        return "ColorInfo(" + g6 + ", " + f6 + ", " + h6 + ", " + z3 + ", " + str + ", " + str2 + ")";
    }
}
