package com.google.android.gms.internal.ads;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.flutter.Build;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public abstract class So {

    /* renamed from: a  reason: collision with root package name */
    public static final int f11890a;

    /* renamed from: b  reason: collision with root package name */
    public static final String f11891b;

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f11892c = new byte[0];

    /* renamed from: d  reason: collision with root package name */
    public static final Pattern f11893d = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);

    /* renamed from: e  reason: collision with root package name */
    public static HashMap f11894e;

    /* renamed from: f  reason: collision with root package name */
    public static final String[] f11895f = {"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f11896g = {"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};

    /* renamed from: h  reason: collision with root package name */
    public static final int[] f11897h = {0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f11898i = {0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
    public static final int[] j = {0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, ModuleDescriptor.MODULE_VERSION, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};

    static {
        int i6 = Build.VERSION.SDK_INT;
        f11890a = i6;
        String str = Build.DEVICE;
        String str2 = Build.MODEL;
        String str3 = Build.MANUFACTURER;
        f11891b = str + ", " + str2 + ", " + str3 + ", " + i6;
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        String replace = str.replace('_', '-');
        if (!replace.isEmpty() && !replace.equals("und")) {
            str = replace;
        }
        String l5 = J7.l(str);
        int i6 = 0;
        String str2 = l5.split("-", 2)[0];
        if (f11894e == null) {
            String[] strArr = f11895f;
            int length = strArr.length;
            HashMap hashMap = new HashMap(r4 + 88);
            for (String str3 : Locale.getISOLanguages()) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        hashMap.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            for (int i7 = 0; i7 < 88; i7 += 2) {
                hashMap.put(strArr[i7], strArr[i7 + 1]);
            }
            f11894e = hashMap;
        }
        String str4 = (String) f11894e.get(str2);
        if (str4 != null) {
            l5 = str4.concat(String.valueOf(l5.substring(str2.length())));
            str2 = str4;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return l5;
        }
        while (true) {
            String[] strArr2 = f11896g;
            int length2 = strArr2.length;
            if (i6 >= 18) {
                return l5;
            }
            if (l5.startsWith(strArr2[i6])) {
                return String.valueOf(strArr2[i6 + 1]).concat(String.valueOf(l5.substring(strArr2[i6].length())));
            }
            i6 += 2;
        }
    }

    public static void b(long[] jArr, long j5) {
        long j6;
        int i6 = (j5 > 1000000 ? 1 : (j5 == 1000000 ? 0 : -1));
        RoundingMode roundingMode = RoundingMode.DOWN;
        int i7 = 0;
        if (i6 >= 0 && j5 % 1000000 == 0) {
            long A2 = C7.A(j5, 1000000, RoundingMode.UNNECESSARY);
            while (i7 < jArr.length) {
                jArr[i7] = C7.A(jArr[i7], A2, roundingMode);
                i7++;
            }
        } else if (i6 >= 0 || 1000000 % j5 != 0) {
            int i8 = 0;
            while (i8 < jArr.length) {
                long j7 = jArr[i8];
                if (j7 != 0) {
                    int i9 = (j5 > j7 ? 1 : (j5 == j7 ? 0 : -1));
                    if (i9 >= 0 && j5 % j7 == 0) {
                        jArr[i8] = C7.A(1000000, C7.A(j5, j7, RoundingMode.UNNECESSARY), roundingMode);
                    } else if (i9 >= 0 || j7 % j5 != 0) {
                        j6 = j5;
                        jArr[i8] = h(j7, 1000000, j6, roundingMode);
                        i8++;
                        j5 = j6;
                    } else {
                        jArr[i8] = C7.S(1000000, C7.A(j7, j5, RoundingMode.UNNECESSARY));
                    }
                }
                j6 = j5;
                i8++;
                j5 = j6;
            }
        } else {
            long A6 = C7.A(1000000, j5, RoundingMode.UNNECESSARY);
            while (i7 < jArr.length) {
                jArr[i7] = C7.S(jArr[i7], A6);
                i7++;
            }
        }
    }

    public static boolean c(int i6) {
        return i6 == 3 || i6 == 2 || i6 == 268435456 || i6 == 21 || i6 == 1342177280 || i6 == 22 || i6 == 1610612736 || i6 == 4;
    }

    public static boolean d(Context context) {
        int i6 = f11890a;
        if (i6 < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i6 == 30) {
            String str = Build.MODEL;
            if (J7.L("moto g(20)", str) || J7.L("rmx3231", str)) {
                return true;
            }
        }
        if (i6 != 34 || !J7.L("sm-x200", Build.MODEL)) {
            return false;
        }
        return true;
    }

    public static boolean e(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        if (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) {
            return false;
        }
        return true;
    }

    public static boolean f(C1128fn fnVar, C1128fn fnVar2, Inflater inflater) {
        boolean z3;
        if (fnVar.o() > 0 && (fnVar.f14189a[fnVar.f14190b] & 255) == 120) {
            if (fnVar.o() <= 0) {
                z3 = false;
            } else {
                if (fnVar2.f14189a.length < fnVar.o()) {
                    int o6 = fnVar.o();
                    fnVar2.e(o6 + o6);
                }
                if (inflater == null) {
                    inflater = new Inflater();
                }
                inflater.setInput(fnVar.f14189a, fnVar.f14190b, fnVar.o());
                int i6 = 0;
                while (true) {
                    try {
                        byte[] bArr = fnVar2.f14189a;
                        i6 += inflater.inflate(bArr, i6, bArr.length - i6);
                        if (!inflater.finished()) {
                            if (inflater.needsDictionary() || inflater.needsInput()) {
                                break;
                            }
                            byte[] bArr2 = fnVar2.f14189a;
                            if (i6 == bArr2.length) {
                                int length = bArr2.length;
                                fnVar2.e(length + length);
                            }
                        } else {
                            fnVar2.i(i6);
                            z3 = true;
                            break;
                        }
                    } catch (DataFormatException unused) {
                    } catch (Throwable th) {
                        inflater.reset();
                        throw th;
                    }
                }
                z3 = false;
                inflater.reset();
            }
            if (z3) {
                return true;
            }
        }
        return false;
    }

    public static Object[] g(int i6, Object[] objArr) {
        boolean z3;
        if (i6 <= objArr.length) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        return Arrays.copyOf(objArr, i6);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0092, code lost:
        if (java.lang.Math.abs(r11 - r2) == 0.5d) goto L_0x00e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00cf, code lost:
        r2 = (double) (r2 + r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00ef, code lost:
        if ((-9.223372036854776E18d - r2) >= 1.0d) goto L_0x00f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00f1, code lost:
        r13 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00f3, code lost:
        r13 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00f6, code lost:
        if (r2 >= 9.223372036854776E18d) goto L_0x00f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00f9, code lost:
        r1 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00fc, code lost:
        if ((r13 & r1) == false) goto L_0x0100;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00ff, code lost:
        return (long) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x011f, code lost:
        throw new java.lang.ArithmeticException("rounded value is out of range for input " + r11 + " and rounding mode " + java.lang.String.valueOf(r15));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long h(long r9, long r11, long r13, java.math.RoundingMode r15) {
        /*
            long r0 = com.google.android.gms.internal.ads.C7.S(r9, r11)
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = -9223372036854775808
            if (r4 == 0) goto L_0x0019
            int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r4 != 0) goto L_0x0014
            goto L_0x0019
        L_0x0014:
            long r9 = com.google.android.gms.internal.ads.C7.A(r0, r13, r15)
            return r9
        L_0x0019:
            long r0 = java.lang.Math.abs(r11)
            long r7 = java.lang.Math.abs(r13)
            long r0 = com.google.android.gms.internal.ads.C7.L(r0, r7)
            java.math.RoundingMode r4 = java.math.RoundingMode.UNNECESSARY
            long r11 = com.google.android.gms.internal.ads.C7.A(r11, r0, r4)
            long r13 = com.google.android.gms.internal.ads.C7.A(r13, r0, r4)
            long r0 = java.lang.Math.abs(r9)
            long r7 = java.lang.Math.abs(r13)
            long r0 = com.google.android.gms.internal.ads.C7.L(r0, r7)
            long r9 = com.google.android.gms.internal.ads.C7.A(r9, r0, r4)
            long r13 = com.google.android.gms.internal.ads.C7.A(r13, r0, r4)
            long r0 = com.google.android.gms.internal.ads.C7.S(r9, r11)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x0055
            int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r4 != 0) goto L_0x0050
            goto L_0x0055
        L_0x0050:
            long r9 = com.google.android.gms.internal.ads.C7.A(r0, r13, r15)
            return r9
        L_0x0055:
            double r11 = (double) r11
            double r13 = (double) r13
            double r9 = (double) r9
            double r11 = r11 / r13
            double r11 = r11 * r9
            r9 = 4890909195324358656(0x43e0000000000000, double:9.223372036854776E18)
            int r13 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r13 <= 0) goto L_0x0061
            return r2
        L_0x0061:
            r13 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r0 >= 0) goto L_0x0068
            return r5
        L_0x0068:
            int r0 = com.google.android.gms.internal.ads.C2013zv.f18091a
            boolean r0 = com.google.android.gms.internal.ads.I7.D(r11)
            if (r0 == 0) goto L_0x0120
            int[] r0 = com.google.android.gms.internal.ads.C1969yv.f17907a
            int r1 = r15.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 0
            r4 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            switch(r0) {
                case 1: goto L_0x00e1;
                case 2: goto L_0x00d2;
                case 3: goto L_0x00c1;
                case 4: goto L_0x00e8;
                case 5: goto L_0x00ae;
                case 6: goto L_0x00a9;
                case 7: goto L_0x0095;
                case 8: goto L_0x0086;
                default: goto L_0x0080;
            }
        L_0x0080:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            throw r9
        L_0x0086:
            double r2 = java.lang.Math.rint(r11)
            double r6 = r11 - r2
            double r6 = java.lang.Math.abs(r6)
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x00e9
            goto L_0x00e8
        L_0x0095:
            double r2 = java.lang.Math.rint(r11)
            double r6 = r11 - r2
            double r6 = java.lang.Math.abs(r6)
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x00e9
            double r2 = java.lang.Math.copySign(r4, r11)
            double r2 = r2 + r11
            goto L_0x00e9
        L_0x00a9:
            double r2 = java.lang.Math.rint(r11)
            goto L_0x00e9
        L_0x00ae:
            boolean r0 = com.google.android.gms.internal.ads.C2013zv.b(r11)
            if (r0 == 0) goto L_0x00b5
            goto L_0x00e8
        L_0x00b5:
            long r4 = (long) r11
            int r0 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x00bc
            r0 = r1
            goto L_0x00bd
        L_0x00bc:
            r0 = -1
        L_0x00bd:
            long r2 = (long) r0
            long r4 = r4 + r2
            double r2 = (double) r4
            goto L_0x00e9
        L_0x00c1:
            int r0 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x00e8
            boolean r0 = com.google.android.gms.internal.ads.C2013zv.b(r11)
            if (r0 == 0) goto L_0x00cc
            goto L_0x00e8
        L_0x00cc:
            long r2 = (long) r11
            r4 = 1
        L_0x00cf:
            long r2 = r2 + r4
            double r2 = (double) r2
            goto L_0x00e9
        L_0x00d2:
            int r0 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x00e8
            boolean r0 = com.google.android.gms.internal.ads.C2013zv.b(r11)
            if (r0 == 0) goto L_0x00dd
            goto L_0x00e8
        L_0x00dd:
            long r2 = (long) r11
            r4 = -1
            goto L_0x00cf
        L_0x00e1:
            boolean r0 = com.google.android.gms.internal.ads.C2013zv.b(r11)
            com.google.android.gms.internal.ads.I7.C(r0)
        L_0x00e8:
            r2 = r11
        L_0x00e9:
            double r13 = r13 - r2
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 0
            if (r13 >= 0) goto L_0x00f3
            r13 = r1
            goto L_0x00f4
        L_0x00f3:
            r13 = r14
        L_0x00f4:
            int r9 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r9 >= 0) goto L_0x00f9
            goto L_0x00fa
        L_0x00f9:
            r1 = r14
        L_0x00fa:
            r9 = r13 & r1
            if (r9 == 0) goto L_0x0100
            long r9 = (long) r2
            return r9
        L_0x0100:
            java.lang.ArithmeticException r9 = new java.lang.ArithmeticException
            java.lang.String r10 = java.lang.String.valueOf(r15)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "rounded value is out of range for input "
            r13.<init>(r14)
            r13.append(r11)
            java.lang.String r11 = " and rounding mode "
            r13.append(r11)
            r13.append(r10)
            java.lang.String r10 = r13.toString()
            r9.<init>(r10)
            throw r9
        L_0x0120:
            java.lang.ArithmeticException r9 = new java.lang.ArithmeticException
            java.lang.String r10 = "input is infinite or NaN"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.So.h(long, long, long, java.math.RoundingMode):long");
    }

    public static String i(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", new Class[]{String.class}).invoke(cls, new Object[]{str});
        } catch (Exception e4) {
            Ih.B("Util", "Failed to read system property ".concat(str), e4);
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0017  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int j(int[] r3, int r4, boolean r5, boolean r6) {
        /*
            int r0 = java.util.Arrays.binarySearch(r3, r4)
            if (r0 >= 0) goto L_0x000a
            int r0 = r0 + 2
            int r3 = -r0
            goto L_0x001a
        L_0x000a:
            int r1 = r0 + -1
            if (r1 < 0) goto L_0x0015
            r2 = r3[r1]
            if (r2 == r4) goto L_0x0013
            goto L_0x0015
        L_0x0013:
            r0 = r1
            goto L_0x000a
        L_0x0015:
            if (r5 == 0) goto L_0x0019
            r3 = r0
            goto L_0x001a
        L_0x0019:
            r3 = r1
        L_0x001a:
            if (r6 == 0) goto L_0x0021
            r4 = 0
            int r3 = java.lang.Math.max(r4, r3)
        L_0x0021:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.So.j(int[], int, boolean, boolean):int");
    }

    public static int k(long[] jArr, long j5, boolean z3) {
        int i6;
        int binarySearch = Arrays.binarySearch(jArr, j5);
        if (binarySearch < 0) {
            i6 = -(binarySearch + 2);
        } else {
            while (true) {
                int i7 = binarySearch - 1;
                if (i7 < 0 || jArr[i7] != j5) {
                    i6 = binarySearch;
                } else {
                    binarySearch = i7;
                }
            }
            i6 = binarySearch;
        }
        if (z3) {
            return Math.max(0, i6);
        }
        return i6;
    }

    public static int l(int i6, int i7, int i8, byte[] bArr) {
        while (i6 < i7) {
            i8 = f11897h[(i8 >>> 24) ^ (bArr[i6] & 255)] ^ (i8 << 8);
            i6++;
        }
        return i8;
    }

    public static int m(int i6) {
        if (i6 == 20) {
            return 30;
        }
        if (i6 == 22) {
            return 31;
        }
        if (i6 == 30) {
            return 34;
        }
        switch (i6) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case 9:
            case 10:
            case 11:
            case 12:
                return 28;
            default:
                switch (i6) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        return Integer.MAX_VALUE;
                }
        }
    }

    public static int n(int i6) {
        int i7;
        int i8 = 6396;
        if (i6 == 10) {
            i7 = 737532;
        } else if (i6 == 12) {
            return 743676;
        } else {
            if (i6 != 24) {
                switch (i6) {
                    case 1:
                        return 4;
                    case 2:
                        return 12;
                    case 3:
                        return 28;
                    case 4:
                        return 204;
                    case 5:
                        return 220;
                    case 6:
                        return 252;
                    case 7:
                        return 1276;
                    case 8:
                        return 6396;
                    default:
                        return 0;
                }
            } else {
                i7 = 67108860;
                i8 = 0;
            }
        }
        return f11890a >= 32 ? i7 : i8;
    }

    public static int o(int i6) {
        if (i6 != 2) {
            if (i6 == 3) {
                return 1;
            }
            if (i6 != 4) {
                if (i6 != 21) {
                    if (i6 != 22) {
                        if (i6 != 268435456) {
                            if (i6 != 1342177280) {
                                if (i6 != 1610612736) {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                }
                return 3;
            }
            return 4;
        }
        return 2;
    }

    public static int p(int i6) {
        if (i6 == 2 || i6 == 4) {
            return 6005;
        }
        if (i6 == 10) {
            return 6004;
        }
        if (i6 == 7) {
            return 6005;
        }
        if (i6 == 8) {
            return 6003;
        }
        switch (i6) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /*22*/:
                return 6004;
            default:
                switch (i6) {
                    case 24:
                    case Build.API_LEVELS.API_25 /*25*/:
                    case Build.API_LEVELS.API_26 /*26*/:
                    case Build.API_LEVELS.API_27 /*27*/:
                    case Build.API_LEVELS.API_28 /*28*/:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    public static int q(String str) {
        String[] split;
        int length;
        boolean z3;
        if (str == null || (length = (split = str.split("_", -1)).length) < 2) {
            return 0;
        }
        String str2 = split[length - 1];
        if (length < 3 || !"neg".equals(split[length - 2])) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (str2 != null) {
            try {
                int parseInt = Integer.parseInt(str2);
                if (z3) {
                    return -parseInt;
                }
                return parseInt;
            } catch (NumberFormatException unused) {
                return 0;
            }
        } else {
            throw null;
        }
    }

    public static int r(int i6) {
        if (i6 == 8) {
            return 3;
        }
        if (i6 == 16) {
            return 2;
        }
        if (i6 != 24) {
            return i6 != 32 ? 0 : 22;
        }
        return 21;
    }

    public static long s(long j5, float f6) {
        if (f6 == 1.0f) {
            return j5;
        }
        return Math.round(((double) j5) * ((double) f6));
    }

    public static long t(long j5) {
        return (j5 == -9223372036854775807L || j5 == Long.MIN_VALUE) ? j5 : j5 * 1000;
    }

    public static long u(long j5, int i6) {
        return v(j5, 1000000, (long) i6, RoundingMode.DOWN);
    }

    public static long v(long j5, long j6, long j7, RoundingMode roundingMode) {
        if (j5 == 0 || j6 == 0) {
            return 0;
        }
        int i6 = (j7 > j6 ? 1 : (j7 == j6 ? 0 : -1));
        if (i6 >= 0 && j7 % j6 == 0) {
            return C7.A(j5, C7.A(j7, j6, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (i6 < 0 && j6 % j7 == 0) {
            return C7.S(j5, C7.A(j6, j7, RoundingMode.UNNECESSARY));
        }
        int i7 = (j7 > j5 ? 1 : (j7 == j5 ? 0 : -1));
        if (i7 >= 0 && j7 % j5 == 0) {
            return C7.A(j6, C7.A(j7, j5, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (i7 >= 0 || j5 % j7 != 0) {
            return h(j5, j6, j7, roundingMode);
        }
        return C7.S(j6, C7.A(j5, j7, RoundingMode.UNNECESSARY));
    }

    public static long w(long j5) {
        return (j5 == -9223372036854775807L || j5 == Long.MIN_VALUE) ? j5 : j5 / 1000;
    }
}
