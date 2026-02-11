package com.google.android.gms.internal.ads;

import A.d;
import B2.C0044k0;
import L1.m;
import M1.b1;
import M1.r;
import Q1.j;
import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.fragment.app.C0564w;
import com.google.android.gms.internal.measurement.E1;
import java.io.IOException;
import java.math.RoundingMode;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import n.C2477s;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

public abstract class J7 {

    /* renamed from: a  reason: collision with root package name */
    public static UiModeManager f10406a;

    /* renamed from: b  reason: collision with root package name */
    public static String f10407b;

    public static String A(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String str2;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            length = objArr.length;
            if (i7 >= length) {
                break;
            }
            Object obj = objArr[i7];
            if (obj == null) {
                str2 = "null";
            } else {
                try {
                    str2 = obj.toString();
                } catch (Exception e4) {
                    Exception exc = e4;
                    String e6 = C2477s.e(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(e6), exc);
                    str2 = d.l("<", e6, " threw ", exc.getClass().getName(), ">");
                }
            }
            objArr[i7] = str2;
            i7++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i8 = 0;
        while (true) {
            length2 = objArr.length;
            if (i6 >= length2 || (indexOf = str.indexOf("%s", i8)) == -1) {
                sb.append(str, i8, str.length());
            } else {
                sb.append(str, i8, indexOf);
                sb.append(objArr[i6]);
                i6++;
                i8 = indexOf + 2;
            }
        }
        sb.append(str, i8, str.length());
        if (i6 < length2) {
            sb.append(" [");
            sb.append(objArr[i6]);
            for (int i9 = i6 + 1; i9 < objArr.length; i9++) {
                sb.append(", ");
                sb.append(objArr[i9]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static void B(int i6, Object[] objArr) {
        int i7 = 0;
        while (i7 < i6) {
            if (objArr[i7] != null) {
                i7++;
            } else {
                throw new NullPointerException(C2477s.c(i7, "at index "));
            }
        }
    }

    public static void C(SpannableStringBuilder spannableStringBuilder, Object obj, int i6, int i7) {
        for (Object obj2 : spannableStringBuilder.getSpans(i6, i7, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i6 && spannableStringBuilder.getSpanEnd(obj2) == i7 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i6, i7, 33);
    }

    public static void D(C1028da daVar, JSONObject jSONObject) {
        StringBuilder n6 = C0564w.n("(window.AFMA_ReceiveMessage || function() {})('openIntentAsync',", jSONObject.toString(), ");");
        j.d("Dispatching AFMA event: ".concat(n6.toString()));
        daVar.e(n6.toString());
    }

    public static boolean F(JSONArray jSONArray, String str) {
        Pattern pattern;
        if (!(jSONArray == null || str == null)) {
            int i6 = 0;
            while (i6 < jSONArray.length()) {
                String optString = jSONArray.optString(i6);
                try {
                    if (((Boolean) r.f3035d.f3038c.a(H7.Fa)).booleanValue()) {
                        pattern = Pattern.compile(optString, 2);
                    } else {
                        pattern = Pattern.compile(optString);
                    }
                    if (pattern.matcher(str).lookingAt()) {
                        return true;
                    }
                    i6++;
                } catch (PatternSyntaxException e4) {
                    m.f2706B.f2714g.h("RtbAdapterMap.hasAtleastOneRegexMatch", e4);
                }
            }
        }
        return false;
    }

    public static boolean G(XmlPullParser xmlPullParser, String str) {
        if (xmlPullParser.getEventType() != 3 || !xmlPullParser.getName().equals(str)) {
            return false;
        }
        return true;
    }

    public static int H(int i6, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i6] & 255;
        }
        if (obj instanceof short[]) {
            return (char) ((short[]) obj)[i6];
        }
        return ((int[]) obj)[i6];
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0026, code lost:
        r0 = r10.f2730x;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String I(java.lang.String r8, android.content.Context r9, boolean r10, java.util.HashMap r11) {
        /*
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10114t0
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0014
            if (r10 == 0) goto L_0x0127
        L_0x0014:
            L1.m r10 = L1.m.f2706B
            com.google.android.gms.internal.ads.fd r0 = r10.f2730x
            boolean r0 = r0.e(r9)
            if (r0 == 0) goto L_0x0127
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 == 0) goto L_0x0026
            goto L_0x0127
        L_0x0026:
            com.google.android.gms.internal.ads.fd r0 = r10.f2730x
            java.lang.String r2 = r0.a(r9)
            if (r2 == 0) goto L_0x0127
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.f10068m0
            com.google.android.gms.internal.ads.F7 r4 = r1.f3038c
            java.lang.Object r3 = r4.a(r3)
            java.lang.String r3 = (java.lang.String) r3
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10062l0
            java.lang.Object r5 = r4.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            java.lang.String r6 = "_ac"
            java.lang.String r7 = "_ai"
            P1.K r10 = r10.f2710c
            if (r5 == 0) goto L_0x00ae
            boolean r5 = r8.contains(r3)
            if (r5 == 0) goto L_0x00ae
            r10.getClass()
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10045i0
            com.google.android.gms.internal.ads.F7 r5 = r1.f3038c
            java.lang.Object r4 = r5.a(r4)
            java.lang.String r4 = (java.lang.String) r4
            java.util.concurrent.atomic.AtomicReference r5 = r10.f4521a
            boolean r4 = P1.K.v(r8, r5, r4)
            if (r4 == 0) goto L_0x0080
            java.lang.Object r10 = r11.get(r6)
            java.util.Map r10 = (java.util.Map) r10
            r0.getClass()
            android.os.Bundle r10 = com.google.android.gms.internal.ads.C1118fd.f(r10)
            r0.k(r9, r6, r2, r10)
            java.lang.String r8 = P(r9, r8)
            java.lang.String r8 = r8.replace(r3, r2)
            return r8
        L_0x0080:
            r10.getClass()
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10051j0
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r1 = r1.a(r4)
            java.lang.String r1 = (java.lang.String) r1
            java.util.concurrent.atomic.AtomicReference r10 = r10.f4522b
            boolean r10 = P1.K.v(r8, r10, r1)
            if (r10 == 0) goto L_0x0127
            java.lang.Object r10 = r11.get(r7)
            java.util.Map r10 = (java.util.Map) r10
            r0.getClass()
            android.os.Bundle r10 = com.google.android.gms.internal.ads.C1118fd.f(r10)
            r0.k(r9, r7, r2, r10)
            java.lang.String r8 = P(r9, r8)
            java.lang.String r8 = r8.replace(r3, r2)
            return r8
        L_0x00ae:
            java.lang.String r3 = "fbs_aeid"
            boolean r5 = r8.contains(r3)
            if (r5 != 0) goto L_0x0127
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.k0
            java.lang.Object r4 = r4.a(r5)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L_0x0127
            r10.getClass()
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10045i0
            com.google.android.gms.internal.ads.F7 r5 = r1.f3038c
            java.lang.Object r4 = r5.a(r4)
            java.lang.String r4 = (java.lang.String) r4
            java.util.concurrent.atomic.AtomicReference r5 = r10.f4521a
            boolean r4 = P1.K.v(r8, r5, r4)
            if (r4 == 0) goto L_0x00f6
            java.lang.Object r10 = r11.get(r6)
            java.util.Map r10 = (java.util.Map) r10
            r0.getClass()
            android.os.Bundle r10 = com.google.android.gms.internal.ads.C1118fd.f(r10)
            r0.k(r9, r6, r2, r10)
            java.lang.String r8 = P(r9, r8)
            android.net.Uri r8 = c(r8, r3, r2)
            java.lang.String r8 = r8.toString()
            return r8
        L_0x00f6:
            r10.getClass()
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10051j0
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r1 = r1.a(r4)
            java.lang.String r1 = (java.lang.String) r1
            java.util.concurrent.atomic.AtomicReference r10 = r10.f4522b
            boolean r10 = P1.K.v(r8, r10, r1)
            if (r10 == 0) goto L_0x0127
            java.lang.Object r10 = r11.get(r7)
            java.util.Map r10 = (java.util.Map) r10
            r0.getClass()
            android.os.Bundle r10 = com.google.android.gms.internal.ads.C1118fd.f(r10)
            r0.k(r9, r7, r2, r10)
            java.lang.String r8 = P(r9, r8)
            android.net.Uri r8 = c(r8, r3, r2)
            java.lang.String r8 = r8.toString()
        L_0x0127:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.J7.I(java.lang.String, android.content.Context, boolean, java.util.HashMap):java.lang.String");
    }

    public static void J(String str, String str2, Bundle bundle) {
        if (str2 != null) {
            bundle.putString(str, str2);
        }
    }

    public static void K(List list, Tt tt, int i6, int i7) {
        int size = list.size();
        while (true) {
            size--;
            if (size <= i7) {
                break;
            } else if (tt.k(list.get(size))) {
                list.remove(size);
            }
        }
        while (true) {
            i7--;
            if (i7 >= i6) {
                list.remove(i7);
            } else {
                return;
            }
        }
    }

    public static boolean L(CharSequence charSequence, String str) {
        char c2;
        int length = str.length();
        if (str == charSequence) {
            return true;
        }
        if (length == charSequence.length()) {
            int i6 = 0;
            while (i6 < length) {
                char charAt = str.charAt(i6);
                char charAt2 = charSequence.charAt(i6);
                if (charAt == charAt2 || ((c2 = (char) ((charAt | ' ') - 'a')) < 26 && c2 == ((char) ((charAt2 | ' ') - 'a')))) {
                    i6++;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean M(XmlPullParser xmlPullParser, String str) {
        if (xmlPullParser.getEventType() != 2 || !xmlPullParser.getName().equals(str)) {
            return false;
        }
        return true;
    }

    public static int N(byte[] bArr) {
        boolean z3;
        int length = bArr.length;
        if (length >= 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            return (bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
        }
        throw new IllegalArgumentException(A("array too small: %s < %s", Integer.valueOf(length), 4));
    }

    public static Object O(int i6) {
        if (i6 < 2 || i6 > 1073741824 || Integer.highestOneBit(i6) != i6) {
            throw new IllegalArgumentException(C2477s.c(i6, "must be power of 2 between 2^1 and 2^30: "));
        } else if (i6 <= 256) {
            return new byte[i6];
        } else {
            if (i6 <= 65536) {
                return new short[i6];
            }
            return new int[i6];
        }
    }

    public static String P(Context context, String str) {
        m mVar = m.f2706B;
        String c2 = mVar.f2730x.c(context);
        String b6 = mVar.f2730x.b(context);
        if (!str.contains("gmp_app_id") && !TextUtils.isEmpty(c2)) {
            str = c(str, "gmp_app_id", c2).toString();
        }
        if (str.contains("fbs_aiid") || TextUtils.isEmpty(b6)) {
            return str;
        }
        return c(str, "fbs_aiid", b6).toString();
    }

    public static void Q(Bundle bundle, String str, List list) {
        if (list != null) {
            bundle.putStringArrayList(str, new ArrayList(list));
        }
    }

    public static final void R(byte[] bArr, String str, C0044k0 k0Var) {
        StringBuilder sb = new StringBuilder("os.arch:");
        sb.append(System.getProperty("os.arch"));
        sb.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get((Object) null);
            if (strArr != null) {
                sb.append("supported_abis:");
                sb.append(Arrays.toString(strArr));
                sb.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb.append("CPU_ABI:");
        sb.append(Build.CPU_ABI);
        sb.append(";CPU_ABI2:");
        sb.append(Build.CPU_ABI2);
        sb.append(";");
        if (bArr != null) {
            sb.append("ELF:");
            sb.append(Arrays.toString(bArr));
            sb.append(";");
        }
        if (str != null) {
            sb.append("dbg:");
            sb.append(str);
            sb.append(";");
        }
        k0Var.o(4007, 0, (Exception) null, (String) null, sb.toString());
    }

    public static int S(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static TextView T(Context context, String str, int i6, int i7, float f6, String str2) {
        TextView textView = new TextView(context);
        textView.setTag(str2);
        Z(textView, -2, -2);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.bottomMargin = (int) TypedValue.applyDimension(1, f6, textView.getResources().getDisplayMetrics());
        textView.setLayoutParams(marginLayoutParams);
        textView.setTextAppearance(context, i6);
        textView.setTextColor(i7);
        textView.setText(str);
        return textView;
    }

    public static void U(int i6, Object obj, int i7) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i6] = (byte) i7;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i6] = (short) i7;
        } else {
            ((int[]) obj)[i6] = i7;
        }
    }

    public static void V(Bundle bundle, String str, int i6, boolean z3) {
        if (z3) {
            bundle.putInt(str, i6);
        }
    }

    public static boolean W(char c2) {
        if (c2 < 'A' || c2 > 'Z') {
            return false;
        }
        return true;
    }

    public static Integer X(String str) {
        Long l5;
        byte b6;
        byte b7;
        str.getClass();
        if (!str.isEmpty()) {
            int i6 = 0;
            char charAt = str.charAt(0);
            if (charAt == '-') {
                i6 = 1;
            }
            if (i6 != str.length()) {
                int i7 = i6 + 1;
                char charAt2 = str.charAt(i6);
                if (charAt2 < 128) {
                    b6 = Dv.f9393a[charAt2];
                } else {
                    byte[] bArr = Dv.f9393a;
                    b6 = -1;
                }
                if (b6 >= 0 && b6 < 10) {
                    long j = (long) (-b6);
                    while (true) {
                        if (i7 < str.length()) {
                            int i8 = i7 + 1;
                            char charAt3 = str.charAt(i7);
                            if (charAt3 < 128) {
                                b7 = Dv.f9393a[charAt3];
                            } else {
                                byte[] bArr2 = Dv.f9393a;
                                b7 = -1;
                            }
                            if (b7 < 0 || b7 >= 10 || j < -922337203685477580L) {
                                break;
                            }
                            long j5 = j * 10;
                            long j6 = (long) b7;
                            if (j5 < Long.MIN_VALUE + j6) {
                                break;
                            }
                            j = j5 - j6;
                            i7 = i8;
                        } else if (charAt == '-') {
                            l5 = Long.valueOf(j);
                        } else if (j != Long.MIN_VALUE) {
                            l5 = Long.valueOf(-j);
                        }
                    }
                }
            }
        }
        l5 = null;
        if (l5 == null || l5.longValue() != ((long) l5.intValue())) {
            return null;
        }
        return Integer.valueOf(l5.intValue());
    }

    public static void Y(Bundle bundle, String str, String str2, boolean z3) {
        if (z3 && str2 != null) {
            bundle.putString(str, str2);
        }
    }

    public static void Z(View view, int i6, int i7) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams);
        layoutParams2.height = i6;
        layoutParams2.width = i7;
        view.setLayoutParams(layoutParams2);
    }

    public static int a(int i6, int i7) {
        long j = ((long) i6) + ((long) i7);
        int i8 = (int) j;
        if (j == ((long) i8)) {
            return i8;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + i6 + ", " + i7 + ")");
    }

    public static List a0(int... iArr) {
        int length = iArr.length;
        if (length == 0) {
            return Collections.EMPTY_LIST;
        }
        return new Cv(0, length, iArr);
    }

    public static void b0(Bundle bundle, String str, boolean z3, boolean z6) {
        if (z6) {
            bundle.putBoolean(str, z3);
        }
    }

    public static Uri c(String str, String str2, String str3) {
        int indexOf = str.indexOf("&adurl");
        if (indexOf == -1) {
            indexOf = str.indexOf("?adurl");
        }
        if (indexOf == -1) {
            return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
        }
        int i6 = indexOf + 1;
        return Uri.parse(str.substring(0, i6) + str2 + "=" + str3 + "&" + str.substring(i6));
    }

    public static int[] c0(Pu pu) {
        Object[] array = pu.toArray(Hu.f10227r);
        int length = array.length;
        int[] iArr = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            Object obj = array[i6];
            obj.getClass();
            iArr[i6] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static Bundle d(Bundle bundle, String str) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 == null) {
            return new Bundle();
        }
        return bundle2;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.pr, java.lang.Object] */
    public static C1570pr e(Context context, int i6) {
        boolean z3;
        if (C1789ur.a()) {
            int i7 = i6 - 2;
            if (i7 != 20 && i7 != 21) {
                switch (i7) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        z3 = ((Boolean) C1062e8.f13994c.p()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        z3 = ((Boolean) C1062e8.f13995d.p()).booleanValue();
                        break;
                    case 5:
                        z3 = ((Boolean) C1062e8.f13993b.p()).booleanValue();
                        break;
                }
            } else {
                z3 = ((Boolean) C1062e8.f13996e.p()).booleanValue();
            }
            if (z3) {
                return new C1614qr(context, i6);
            }
        }
        return new Object();
    }

    public static Rw f(byte[] bArr) {
        try {
            C1634rB rBVar = C1634rB.f16231a;
            YB yb = YB.f12805c;
            C1502oA y2 = C1502oA.y(bArr, C1634rB.f16232b);
            Dy dy = Dy.f9403b;
            C0932bB a6 = C0963bz.a(y2.B());
            Uy uy = new Uy(y2, a6);
            C0919az azVar = (C0919az) dy.f9404a.get();
            azVar.getClass();
            if (!azVar.f13332d.containsKey(new Yy(Uy.class, a6))) {
                return new C1752ty(uy);
            }
            return dy.b(uy);
        } catch (IOException e4) {
            throw new GeneralSecurityException("Failed to parse proto", e4);
        }
    }

    public static Object g(C1354kv kvVar, String str) {
        Qu qu = new Qu(kvVar.f14910r, kvVar.f14911s);
        if (qu.hasNext()) {
            return qu.next();
        }
        return str;
    }

    public static Object h(Future future) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static String i(Context context) {
        String str;
        String str2 = f10407b;
        if (str2 != null) {
            return str2;
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.example.com"));
        ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
        if (resolveActivity != null) {
            str = resolveActivity.activityInfo.packageName;
        } else {
            str = null;
        }
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo next : queryIntentActivities) {
            Intent intent2 = new Intent();
            intent2.setAction("android.support.customtabs.action.CustomTabsService");
            intent2.setPackage(next.activityInfo.packageName);
            if (packageManager.resolveService(intent2, 0) != null) {
                arrayList.add(next.activityInfo.packageName);
            }
        }
        if (arrayList.isEmpty()) {
            f10407b = null;
        } else if (arrayList.size() == 1) {
            f10407b = (String) arrayList.get(0);
        } else {
            if (!TextUtils.isEmpty(str)) {
                try {
                    List<ResolveInfo> queryIntentActivities2 = context.getPackageManager().queryIntentActivities(intent, 64);
                    if (queryIntentActivities2 != null) {
                        if (queryIntentActivities2.size() != 0) {
                            Iterator<ResolveInfo> it = queryIntentActivities2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                ResolveInfo next2 = it.next();
                                IntentFilter intentFilter = next2.filter;
                                if (intentFilter != null && intentFilter.countDataAuthorities() != 0 && intentFilter.countDataPaths() != 0 && next2.activityInfo != null) {
                                    break;
                                }
                            }
                        }
                    }
                } catch (RuntimeException unused) {
                    Log.e("CustomTabsHelper", "Runtime exception while getting specialized handlers");
                }
                if (arrayList.contains(str)) {
                    f10407b = str;
                }
            }
            if (arrayList.contains("com.android.chrome")) {
                f10407b = "com.android.chrome";
            } else if (arrayList.contains("com.chrome.beta")) {
                f10407b = "com.chrome.beta";
            } else if (arrayList.contains("com.chrome.dev")) {
                f10407b = "com.chrome.dev";
            }
        }
        return f10407b;
    }

    public static String j(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static String k(C1283jB jBVar) {
        StringBuilder sb = new StringBuilder(jBVar.h());
        for (int i6 = 0; i6 < jBVar.h(); i6++) {
            byte c2 = jBVar.c(i6);
            if (c2 == 34) {
                sb.append("\\\"");
            } else if (c2 == 39) {
                sb.append("\\'");
            } else if (c2 != 92) {
                switch (c2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (c2 >= 32 && c2 <= 126) {
                            sb.append((char) c2);
                            break;
                        } else {
                            sb.append('\\');
                            sb.append((char) (((c2 >>> 6) & 3) + 48));
                            sb.append((char) (((c2 >>> 3) & 7) + 48));
                            sb.append((char) ((c2 & 7) + 48));
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static String l(String str) {
        int length = str.length();
        int i6 = 0;
        while (i6 < length) {
            if (W(str.charAt(i6))) {
                char[] charArray = str.toCharArray();
                while (i6 < length) {
                    char c2 = charArray[i6];
                    if (W(c2)) {
                        charArray[i6] = (char) (c2 ^ ' ');
                    }
                    i6++;
                }
                return String.valueOf(charArray);
            }
            i6++;
        }
        return str;
    }

    public static String m(JSONObject jSONObject, String str, String str2) {
        JSONArray optJSONArray;
        if (!(jSONObject == null || (optJSONArray = jSONObject.optJSONArray(str2)) == null)) {
            for (int i6 = 0; i6 < optJSONArray.length(); i6++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i6);
                if (optJSONObject != null) {
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("including");
                    JSONArray optJSONArray3 = optJSONObject.optJSONArray("excluding");
                    if (F(optJSONArray2, str) && !F(optJSONArray3, str)) {
                        return optJSONObject.optString("effective_ad_unit_id", "");
                    }
                }
            }
        }
        return "";
    }

    public static String n(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i6 = 0; i6 < attributeCount; i6++) {
            if (xmlPullParser.getAttributeName(i6).equals(str)) {
                return xmlPullParser.getAttributeValue(i6);
            }
        }
        return null;
    }

    public static void o(int i6) {
        if (i6 != 16 && i6 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", new Object[]{Integer.valueOf(i6 * 8)}));
        }
    }

    public static /* synthetic */ void q(AtomicReference atomicReference, RuntimeException runtimeException) {
        while (!atomicReference.compareAndSet((Object) null, runtimeException)) {
            if (atomicReference.get() != null && atomicReference.get() != null) {
                return;
            }
        }
    }

    public static boolean r(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || !obj.equals(obj2)) {
            return false;
        }
        return true;
    }

    public static byte[] s(byte[] bArr) {
        if (bArr.length == 16) {
            byte[] bArr2 = new byte[16];
            int i6 = 0;
            while (i6 < 16) {
                int i7 = i6 + 1;
                byte b6 = bArr[i6];
                byte b7 = (byte) ((b6 + b6) & 254);
                bArr2[i6] = b7;
                if (i6 < 15) {
                    bArr2[i6] = (byte) (((bArr[i7] >> 7) & 1) | b7);
                }
                i6 = i7;
            }
            bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
            return bArr2;
        }
        throw new IllegalArgumentException("value must be a block.");
    }

    public static int t(int i6, int i7) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i7 != 0) {
            int i8 = i6 / i7;
            int i9 = i6 - (i7 * i8);
            if (i9 == 0) {
                return i8;
            }
            int i10 = ((i6 ^ i7) >> 31) | 1;
            switch (Av.f8921a[roundingMode.ordinal()]) {
                case 1:
                    I7.C(false);
                    return i8;
                case 2:
                    return i8;
                case 3:
                    if (i10 >= 0) {
                        return i8;
                    }
                    break;
                case 4:
                    break;
                case 5:
                    if (i10 <= 0) {
                        return i8;
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    int abs = Math.abs(i9);
                    int abs2 = abs - (Math.abs(i7) - abs);
                    if (abs2 == 0) {
                        RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                        RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                        return i8;
                    } else if (abs2 <= 0) {
                        return i8;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
            return i8 + i10;
        }
        throw new ArithmeticException("/ by zero");
    }

    public static int u(long j) {
        boolean z3;
        int i6 = (int) j;
        if (((long) i6) == j) {
            z3 = true;
        } else {
            z3 = false;
        }
        I7.P(j, "Out of range: %s", z3);
        return i6;
    }

    /* JADX WARNING: Removed duplicated region for block: B:108:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x017d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int v(android.content.Context r16, B2.C0044k0 r17) {
        /*
            java.io.File r0 = new java.io.File
            java.io.File r1 = new java.io.File
            android.content.pm.ApplicationInfo r2 = r16.getApplicationInfo()
            java.lang.String r2 = r2.dataDir
            r1.<init>(r2)
            java.lang.String r2 = "lib"
            r0.<init>(r1, r2)
            boolean r1 = r0.exists()
            r2 = 5017(0x1399, float:7.03E-42)
            r8 = 7
            r9 = 6
            r10 = 8
            r11 = 1000(0x3e8, float:1.401E-42)
            r12 = 3
            r13 = 5
            r14 = 0
            r3 = 1
            if (r1 != 0) goto L_0x0036
            r5 = 0
            r6 = 0
            r1 = r3
            r3 = 0
            java.lang.String r7 = "No lib/"
            r15 = r1
            r16 = 0
            r1 = r17
            r1.o(r2, r3, r5, r6, r7)
        L_0x0033:
            r3 = r11
            goto L_0x00da
        L_0x0036:
            r1 = r17
            r15 = r3
            r16 = 0
            com.google.android.gms.internal.ads.xv r3 = new com.google.android.gms.internal.ads.xv
            java.lang.String r4 = ".*\\.so$"
            r5 = 2
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4, r5)
            r3.<init>(r4)
            java.io.File[] r0 = r0.listFiles(r3)
            if (r0 == 0) goto L_0x00cf
            int r3 = r0.length
            if (r3 != 0) goto L_0x0052
            goto L_0x00cf
        L_0x0052:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ IOException -> 0x0076 }
            r0 = r0[r16]     // Catch:{ IOException -> 0x0076 }
            r2.<init>(r0)     // Catch:{ IOException -> 0x0076 }
            r0 = 20
            byte[] r3 = new byte[r0]     // Catch:{ all -> 0x0078 }
            int r4 = r2.read(r3)     // Catch:{ all -> 0x0078 }
            if (r4 != r0) goto L_0x0070
            byte[] r0 = new byte[r5]     // Catch:{ all -> 0x0078 }
            r0[r16] = r16     // Catch:{ all -> 0x0078 }
            r0[r15] = r16     // Catch:{ all -> 0x0078 }
            byte r4 = r3[r13]     // Catch:{ all -> 0x0078 }
            if (r4 != r5) goto L_0x007b
            R(r3, r14, r1)     // Catch:{ all -> 0x0078 }
        L_0x0070:
            r2.close()     // Catch:{ IOException -> 0x0076 }
        L_0x0073:
            r3 = r15
            goto L_0x00da
        L_0x0076:
            r0 = move-exception
            goto L_0x00c7
        L_0x0078:
            r0 = move-exception
            r3 = r0
            goto L_0x00be
        L_0x007b:
            r4 = 19
            byte r4 = r3[r4]     // Catch:{ all -> 0x0078 }
            r0[r16] = r4     // Catch:{ all -> 0x0078 }
            r4 = 18
            byte r4 = r3[r4]     // Catch:{ all -> 0x0078 }
            r0[r15] = r4     // Catch:{ all -> 0x0078 }
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)     // Catch:{ all -> 0x0078 }
            short r0 = r0.getShort()     // Catch:{ all -> 0x0078 }
            if (r0 == r12) goto L_0x00b9
            r4 = 40
            if (r0 == r4) goto L_0x00b4
            r4 = 62
            if (r0 == r4) goto L_0x00af
            r4 = 183(0xb7, float:2.56E-43)
            if (r0 == r4) goto L_0x00aa
            r4 = 243(0xf3, float:3.4E-43)
            if (r0 == r4) goto L_0x00a5
            R(r3, r14, r1)     // Catch:{ all -> 0x0078 }
            goto L_0x0070
        L_0x00a5:
            r2.close()     // Catch:{ IOException -> 0x0076 }
            r3 = r10
            goto L_0x00da
        L_0x00aa:
            r2.close()     // Catch:{ IOException -> 0x0076 }
            r3 = r9
            goto L_0x00da
        L_0x00af:
            r2.close()     // Catch:{ IOException -> 0x0076 }
            r3 = r8
            goto L_0x00da
        L_0x00b4:
            r2.close()     // Catch:{ IOException -> 0x0076 }
            r3 = r12
            goto L_0x00da
        L_0x00b9:
            r2.close()     // Catch:{ IOException -> 0x0076 }
            r3 = r13
            goto L_0x00da
        L_0x00be:
            r2.close()     // Catch:{ all -> 0x00c2 }
            goto L_0x00c6
        L_0x00c2:
            r0 = move-exception
            r3.addSuppressed(r0)     // Catch:{ IOException -> 0x0076 }
        L_0x00c6:
            throw r3     // Catch:{ IOException -> 0x0076 }
        L_0x00c7:
            java.lang.String r0 = r0.toString()
            R(r14, r0, r1)
            goto L_0x0073
        L_0x00cf:
            r5 = 0
            r6 = 0
            r3 = 0
            java.lang.String r7 = "No .so"
            r1.o(r2, r3, r5, r6, r7)
            goto L_0x0033
        L_0x00da:
            if (r3 != r11) goto L_0x017a
            java.util.HashSet r0 = new java.util.HashSet
            java.lang.String r2 = "i686"
            java.lang.String r3 = "armv71"
            java.lang.String[] r4 = new java.lang.String[]{r2, r3}
            java.util.List r4 = java.util.Arrays.asList(r4)
            r0.<init>(r4)
            java.lang.String r4 = "os.arch"
            java.lang.String r4 = java.lang.System.getProperty(r4)
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L_0x00ff
            boolean r0 = r0.contains(r4)
            if (r0 != 0) goto L_0x012b
        L_0x00ff:
            r4 = 0
            r6 = 2024(0x7e8, float:2.836E-42)
            java.lang.Class<android.os.Build> r0 = android.os.Build.class
            java.lang.String r7 = "SUPPORTED_ABIS"
            java.lang.reflect.Field r0 = r0.getField(r7)     // Catch:{ NoSuchFieldException -> 0x011b, IllegalAccessException -> 0x0119 }
            java.lang.Object r0 = r0.get(r14)     // Catch:{ NoSuchFieldException -> 0x011b, IllegalAccessException -> 0x0119 }
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch:{ NoSuchFieldException -> 0x011b, IllegalAccessException -> 0x0119 }
            if (r0 == 0) goto L_0x0124
            int r7 = r0.length     // Catch:{ NoSuchFieldException -> 0x011b, IllegalAccessException -> 0x0119 }
            if (r7 <= 0) goto L_0x0124
            r4 = r0[r16]     // Catch:{ NoSuchFieldException -> 0x011b, IllegalAccessException -> 0x0119 }
            goto L_0x012b
        L_0x0119:
            r0 = move-exception
            goto L_0x011d
        L_0x011b:
            r0 = move-exception
            goto L_0x0121
        L_0x011d:
            r1.m(r6, r4, r0)
            goto L_0x0124
        L_0x0121:
            r1.m(r6, r4, r0)
        L_0x0124:
            java.lang.String r4 = android.os.Build.CPU_ABI
            if (r4 == 0) goto L_0x0129
            goto L_0x012b
        L_0x0129:
            java.lang.String r4 = android.os.Build.CPU_ABI2
        L_0x012b:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L_0x0138
            java.lang.String r0 = "Empty dev arch"
            R(r14, r0, r1)
        L_0x0136:
            r0 = r15
            goto L_0x017b
        L_0x0138:
            boolean r0 = r4.equalsIgnoreCase(r2)
            if (r0 != 0) goto L_0x0146
            java.lang.String r0 = "x86"
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x0148
        L_0x0146:
            r0 = r13
            goto L_0x017b
        L_0x0148:
            java.lang.String r0 = "x86_64"
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x0152
            r0 = r8
            goto L_0x017b
        L_0x0152:
            java.lang.String r0 = "arm64-v8a"
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x015c
            r0 = r9
            goto L_0x017b
        L_0x015c:
            java.lang.String r0 = "armeabi-v7a"
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 != 0) goto L_0x016a
            boolean r0 = r4.equalsIgnoreCase(r3)
            if (r0 == 0) goto L_0x016c
        L_0x016a:
            r0 = r12
            goto L_0x017b
        L_0x016c:
            java.lang.String r0 = "riscv64"
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x0176
            r0 = r10
            goto L_0x017b
        L_0x0176:
            R(r14, r4, r1)
            goto L_0x0136
        L_0x017a:
            r0 = r3
        L_0x017b:
            if (r0 == r15) goto L_0x019a
            if (r0 == r12) goto L_0x0197
            if (r0 == r13) goto L_0x0194
            if (r0 == r9) goto L_0x0191
            if (r0 == r8) goto L_0x018e
            if (r0 == r10) goto L_0x018b
            java.lang.String r2 = "null"
        L_0x0189:
            r7 = r2
            goto L_0x019d
        L_0x018b:
            java.lang.String r2 = "RISCV64"
            goto L_0x0189
        L_0x018e:
            java.lang.String r2 = "X86_64"
            goto L_0x0189
        L_0x0191:
            java.lang.String r2 = "ARM64"
            goto L_0x0189
        L_0x0194:
            java.lang.String r2 = "X86"
            goto L_0x0189
        L_0x0197:
            java.lang.String r2 = "ARM7"
            goto L_0x0189
        L_0x019a:
            java.lang.String r2 = "UNSUPPORTED"
            goto L_0x0189
        L_0x019d:
            r5 = 0
            r6 = 0
            r2 = 5018(0x139a, float:7.032E-42)
            r3 = 0
            r1.o(r2, r3, r5, r6, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.J7.v(android.content.Context, B2.k0):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002a, code lost:
        if (r5 != -1) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002c, code lost:
        U(r1, r11, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0030, code lost:
        r12[r5] = (r12[r5] & r4) | (r7 & r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0038, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int w(java.lang.Object r8, java.lang.Object r9, int r10, java.lang.Object r11, int[] r12, java.lang.Object[] r13, java.lang.Object[] r14) {
        /*
            int r0 = com.google.android.gms.internal.ads.I7.u(r8)
            r1 = r0 & r10
            int r2 = H(r1, r11)
            r3 = -1
            if (r2 == 0) goto L_0x003e
            int r4 = ~r10
            r0 = r0 & r4
            r5 = r3
        L_0x0010:
            int r2 = r2 + r3
            r6 = r12[r2]
            r7 = r6 & r10
            r6 = r6 & r4
            if (r6 != r0) goto L_0x0039
            r6 = r13[r2]
            boolean r6 = r(r8, r6)
            if (r6 == 0) goto L_0x0039
            if (r14 == 0) goto L_0x002a
            r6 = r14[r2]
            boolean r6 = r(r9, r6)
            if (r6 == 0) goto L_0x0039
        L_0x002a:
            if (r5 != r3) goto L_0x0030
            U(r1, r11, r7)
            return r2
        L_0x0030:
            r8 = r12[r5]
            r8 = r8 & r4
            r9 = r7 & r10
            r8 = r8 | r9
            r12[r5] = r8
            return r2
        L_0x0039:
            if (r7 == 0) goto L_0x003e
            r5 = r2
            r2 = r7
            goto L_0x0010
        L_0x003e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.J7.w(java.lang.Object, java.lang.Object, int, java.lang.Object, int[], java.lang.Object[], java.lang.Object[]):int");
    }

    public static J7 x(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            return new C1155gD(cls.getSimpleName(), 0);
        }
        return new C1155gD(cls.getSimpleName(), 1);
    }

    public static C1570pr y(Context context, int i6, int i7, b1 b1Var) {
        boolean z3;
        C1570pr e4 = e(context, i6);
        if (e4 instanceof C1614qr) {
            e4.d();
            e4.f(i7);
            e4.e(E1.Q(b1Var.f2934D));
            String str = b1Var.f2936G;
            if (TextUtils.isEmpty(str)) {
                z3 = false;
            } else {
                z3 = Pattern.matches((String) r.f3035d.f3038c.a(H7.A8), str);
            }
            if (z3) {
                e4.Z(str);
            }
        }
        return e4;
    }

    public static String z(String str) {
        int length = str.length();
        int i6 = 0;
        while (i6 < length) {
            char charAt = str.charAt(i6);
            if (charAt < 'a' || charAt > 'z') {
                i6++;
            } else {
                char[] charArray = str.toCharArray();
                while (i6 < length) {
                    char c2 = charArray[i6];
                    if (c2 >= 'a' && c2 <= 'z') {
                        charArray[i6] = (char) (c2 ^ ' ');
                    }
                    i6++;
                }
                return String.valueOf(charArray);
            }
        }
        return str;
    }

    public abstract void E(Zv zv, Set set);

    public abstract int b(Zv zv);

    public abstract void p(String str);
}
