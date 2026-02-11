package com.google.android.gms.internal.ads;

import A.d;
import B2.C0044k0;
import F1.j;
import G2.i;
import L1.m;
import M1.C0171w0;
import M1.e1;
import M1.r;
import P1.C0346o;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import n.C2477s;

public abstract class I7 {

    /* renamed from: a  reason: collision with root package name */
    public static int f10256a = 2;

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f10257b;

    public static void A(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    public static void B(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        } else if (obj2 == null) {
            throw new NullPointerException(d.k("null value in entry: ", obj.toString(), "=null"));
        }
    }

    public static void C(boolean z3) {
        if (!z3) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static boolean D(double d6) {
        if (Math.getExponent(d6) <= 1023) {
            return true;
        }
        return false;
    }

    public static boolean E(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static C0171w0 F(int i6, C0171w0 w0Var) {
        if (i6 != 0) {
            if (i6 == 8) {
                if (((Integer) r.f3035d.f3038c.a(H7.Y7)).intValue() > 0) {
                    return w0Var;
                }
                i6 = 8;
            }
            return K(i6, (String) null, w0Var);
        }
        throw null;
    }

    public static void G(Class cls, Object obj) {
        if (obj == null) {
            throw new IllegalStateException(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
        }
    }

    public static void H(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final void I(StringBuilder sb, Iterator it, String str) {
        CharSequence charSequence;
        CharSequence charSequence2;
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                if (next instanceof CharSequence) {
                    charSequence = (CharSequence) next;
                } else {
                    charSequence = next.toString();
                }
                sb.append(charSequence);
                while (it.hasNext()) {
                    sb.append(str);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    if (next2 instanceof CharSequence) {
                        charSequence2 = (CharSequence) next2;
                    } else {
                        charSequence2 = next2.toString();
                    }
                    sb.append(charSequence2);
                }
            }
        } catch (IOException e4) {
            throw new AssertionError(e4);
        }
    }

    public static void J(ArrayList arrayList, J3 j32) {
        String str = (String) j32.p();
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(str);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00a5, code lost:
        r3 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00a9, code lost:
        r3 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00d2, code lost:
        return new M1.C0171w0(r3, r4, "com.google.android.gms.ads", r10, (android.os.IBinder) null);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static M1.C0171w0 K(int r8, java.lang.String r9, M1.C0171w0 r10) {
        /*
            int r0 = r8 + -1
            r1 = 0
            if (r9 != 0) goto L_0x000e
            if (r8 == 0) goto L_0x0052
            java.lang.String r9 = "No fill."
            switch(r0) {
                case 1: goto L_0x004f;
                case 2: goto L_0x000e;
                case 3: goto L_0x004c;
                case 4: goto L_0x0049;
                case 5: goto L_0x0046;
                case 6: goto L_0x0043;
                case 7: goto L_0x0040;
                case 8: goto L_0x003d;
                case 9: goto L_0x003a;
                case 10: goto L_0x0037;
                case 11: goto L_0x000c;
                case 12: goto L_0x0022;
                case 13: goto L_0x001f;
                case 14: goto L_0x001c;
                case 15: goto L_0x0019;
                case 16: goto L_0x0016;
                case 17: goto L_0x0013;
                case 18: goto L_0x0010;
                default: goto L_0x000c;
            }
        L_0x000c:
            java.lang.String r9 = "Internal error."
        L_0x000e:
            r4 = r9
            goto L_0x0053
        L_0x0010:
            java.lang.String r9 = "Ad inspector cannot be opened because it is already open."
            goto L_0x000e
        L_0x0013:
            java.lang.String r9 = "Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information."
            goto L_0x000e
        L_0x0016:
            java.lang.String r9 = "Ad inspector failed to load."
            goto L_0x000e
        L_0x0019:
            java.lang.String r9 = "Ad inspector had an internal error."
            goto L_0x000e
        L_0x001c:
            java.lang.String r9 = "Invalid ad string."
            goto L_0x000e
        L_0x001f:
            java.lang.String r9 = "Mismatch request IDs."
            goto L_0x000e
        L_0x0022:
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.b8
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            if (r2 > 0) goto L_0x000e
            java.lang.String r9 = "The mediation adapter did not return an ad."
            goto L_0x000e
        L_0x0037:
            java.lang.String r9 = "The ad can not be shown when app is not in foreground."
            goto L_0x000e
        L_0x003a:
            java.lang.String r9 = "The ad has already been shown."
            goto L_0x000e
        L_0x003d:
            java.lang.String r9 = "The ad is not ready."
            goto L_0x000e
        L_0x0040:
            java.lang.String r9 = "A mediation adapter failed to show the ad."
            goto L_0x000e
        L_0x0043:
            java.lang.String r9 = "Invalid request: Invalid ad size."
            goto L_0x000e
        L_0x0046:
            java.lang.String r9 = "Invalid request: Invalid ad unit ID."
            goto L_0x000e
        L_0x0049:
            java.lang.String r9 = "Network error."
            goto L_0x000e
        L_0x004c:
            java.lang.String r9 = "App ID missing."
            goto L_0x000e
        L_0x004f:
            java.lang.String r9 = "Invalid request."
            goto L_0x000e
        L_0x0052:
            throw r1
        L_0x0053:
            M1.w0 r2 = new M1.w0
            if (r8 == 0) goto L_0x00d3
            r9 = 0
            r1 = 1
            r3 = 2
            r5 = 3
            switch(r0) {
                case 0: goto L_0x00a9;
                case 1: goto L_0x00a7;
                case 2: goto L_0x00a5;
                case 3: goto L_0x00c8;
                case 4: goto L_0x00cb;
                case 5: goto L_0x00a7;
                case 6: goto L_0x00a7;
                case 7: goto L_0x00c6;
                case 8: goto L_0x00cb;
                case 9: goto L_0x00a7;
                case 10: goto L_0x00a5;
                case 11: goto L_0x00a9;
                case 12: goto L_0x00b1;
                case 13: goto L_0x00ae;
                case 14: goto L_0x00ab;
                case 15: goto L_0x00a9;
                case 16: goto L_0x00a7;
                case 17: goto L_0x00cb;
                case 18: goto L_0x00a5;
                default: goto L_0x005e;
            }
        L_0x005e:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            switch(r8) {
                case 1: goto L_0x0099;
                case 2: goto L_0x0096;
                case 3: goto L_0x0093;
                case 4: goto L_0x0090;
                case 5: goto L_0x008d;
                case 6: goto L_0x008a;
                case 7: goto L_0x0087;
                case 8: goto L_0x0084;
                case 9: goto L_0x0081;
                case 10: goto L_0x007e;
                case 11: goto L_0x007b;
                case 12: goto L_0x0078;
                case 13: goto L_0x0075;
                case 14: goto L_0x0072;
                case 15: goto L_0x006f;
                case 16: goto L_0x006c;
                case 17: goto L_0x0069;
                case 18: goto L_0x0066;
                default: goto L_0x0063;
            }
        L_0x0063:
            java.lang.String r8 = "AD_INSPECTOR_ALREADY_OPEN"
            goto L_0x009b
        L_0x0066:
            java.lang.String r8 = "AD_INSPECTOR_NOT_IN_TEST_MODE"
            goto L_0x009b
        L_0x0069:
            java.lang.String r8 = "AD_INSPECTOR_FAILED_TO_LOAD"
            goto L_0x009b
        L_0x006c:
            java.lang.String r8 = "AD_INSPECTOR_INTERNAL_ERROR"
            goto L_0x009b
        L_0x006f:
            java.lang.String r8 = "INVALID_AD_STRING"
            goto L_0x009b
        L_0x0072:
            java.lang.String r8 = "REQUEST_ID_MISMATCH"
            goto L_0x009b
        L_0x0075:
            java.lang.String r8 = "MEDIATION_NO_FILL"
            goto L_0x009b
        L_0x0078:
            java.lang.String r8 = "INTERNAL_SHOW_ERROR"
            goto L_0x009b
        L_0x007b:
            java.lang.String r8 = "APP_NOT_FOREGROUND"
            goto L_0x009b
        L_0x007e:
            java.lang.String r8 = "AD_REUSED"
            goto L_0x009b
        L_0x0081:
            java.lang.String r8 = "NOT_READY"
            goto L_0x009b
        L_0x0084:
            java.lang.String r8 = "MEDIATION_SHOW_ERROR"
            goto L_0x009b
        L_0x0087:
            java.lang.String r8 = "INVALID_AD_SIZE"
            goto L_0x009b
        L_0x008a:
            java.lang.String r8 = "INVALID_AD_UNIT_ID"
            goto L_0x009b
        L_0x008d:
            java.lang.String r8 = "NETWORK_ERROR"
            goto L_0x009b
        L_0x0090:
            java.lang.String r8 = "APP_ID_MISSING"
            goto L_0x009b
        L_0x0093:
            java.lang.String r8 = "NO_FILL"
            goto L_0x009b
        L_0x0096:
            java.lang.String r8 = "INVALID_REQUEST"
            goto L_0x009b
        L_0x0099:
            java.lang.String r8 = "INTERNAL_ERROR"
        L_0x009b:
            java.lang.String r10 = "Unknown SdkError: "
            java.lang.String r8 = r10.concat(r8)
            r9.<init>(r8)
            throw r9
        L_0x00a5:
            r3 = r5
            goto L_0x00cb
        L_0x00a7:
            r3 = r1
            goto L_0x00cb
        L_0x00a9:
            r3 = r9
            goto L_0x00cb
        L_0x00ab:
            r9 = 11
            goto L_0x00a9
        L_0x00ae:
            r9 = 10
            goto L_0x00a9
        L_0x00b1:
            com.google.android.gms.internal.ads.D7 r8 = com.google.android.gms.internal.ads.H7.b8
            M1.r r9 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r9 = r9.f3038c
            java.lang.Object r8 = r9.a(r8)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            if (r8 > 0) goto L_0x00a5
            r9 = 9
            goto L_0x00a9
        L_0x00c6:
            r9 = 4
            goto L_0x00a9
        L_0x00c8:
            r9 = 8
            goto L_0x00a9
        L_0x00cb:
            java.lang.String r5 = "com.google.android.gms.ads"
            r7 = 0
            r6 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        L_0x00d3:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.I7.K(int, java.lang.String, M1.w0):M1.w0");
    }

    public static final ResolveInfo L(Intent intent, ArrayList arrayList, Context context) {
        ResolveInfo resolveInfo = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 65536);
            if (queryIntentActivities != null && resolveActivity != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= queryIntentActivities.size()) {
                        break;
                    } else if (resolveActivity.activityInfo.name.equals(queryIntentActivities.get(i6).activityInfo.name)) {
                        resolveInfo = resolveActivity;
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            arrayList.addAll(queryIntentActivities);
            return resolveInfo;
        } catch (Throwable th) {
            m.f2706B.f2714g.h("OpenSystemBrowserHandler.getDefaultBrowserResolverForIntent", th);
            return null;
        }
    }

    public static Executor M(Executor executor, C1399lw lwVar) {
        executor.getClass();
        if (executor == C1311jw.f14739r) {
            return executor;
        }
        return new C1926xw(executor, lwVar);
    }

    public static void N(boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException();
        }
    }

    public static void O(String str, boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void P(long j, String str, boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException(J7.A(str, Long.valueOf(j)));
        }
    }

    public static void Q(int i6, int i7, int i8) {
        String str;
        if (i6 < 0 || i7 < i6 || i7 > i8) {
            if (i6 < 0 || i6 > i8) {
                str = T(i6, "start index", i8);
            } else if (i7 < 0 || i7 > i8) {
                str = T(i7, "end index", i8);
            } else {
                str = J7.A("end index (%s) must not be less than start index (%s)", Integer.valueOf(i7), Integer.valueOf(i6));
            }
            throw new IndexOutOfBoundsException(str);
        }
    }

    public static final void R(WebView webView, String str) {
        if (webView != null && !TextUtils.isEmpty(str)) {
            try {
                webView.evaluateJavascript(str, (ValueCallback) null);
            } catch (IllegalStateException unused) {
                webView.loadUrl("javascript: ".concat(String.valueOf(str)));
            }
        }
    }

    public static void S(String str, boolean z3) {
        if (!z3) {
            throw new IllegalStateException(str);
        }
    }

    public static String T(int i6, String str, int i7) {
        if (i6 < 0) {
            return J7.A("%s (%s) must not be negative", str, Integer.valueOf(i6));
        }
        if (i7 >= 0) {
            return J7.A("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i6), Integer.valueOf(i7));
        }
        throw new IllegalArgumentException(C2477s.c(i7, "negative size: "));
    }

    public static int a(int i6) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i6) * -862048943), 15)) * 461845907);
    }

    public static long b(double d6) {
        O("not a normal value", D(d6));
        int exponent = Math.getExponent(d6);
        long doubleToRawLongBits = Double.doubleToRawLongBits(d6) & 4503599627370495L;
        if (exponent == -1023) {
            return doubleToRawLongBits + doubleToRawLongBits;
        }
        return doubleToRawLongBits | 4503599627370496L;
    }

    public static C0171w0 c(Throwable th) {
        if (th instanceof Sm) {
            Sm sm = (Sm) th;
            return F(sm.f10715r, sm.f11887s);
        } else if (th instanceof Ll) {
            if (th.getMessage() == null) {
                return K(((Ll) th).f10715r, (String) null, (C0171w0) null);
            }
            return K(((Ll) th).f10715r, th.getMessage(), (C0171w0) null);
        } else if (!(th instanceof C0346o)) {
            return K(1, (String) null, (C0171w0) null);
        } else {
            C0346o oVar = (C0346o) th;
            int i6 = oVar.f4580r;
            String message = oVar.getMessage();
            if (message == null) {
                message = "";
            }
            return new C0171w0(i6, message, "com.google.android.gms.ads", (C0171w0) null, (IBinder) null);
        }
    }

    public static e1 d(Context context, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1744tq tqVar = (C1744tq) it.next();
            if (tqVar.f16799c) {
                arrayList.add(j.f1931k);
            } else {
                arrayList.add(new j(tqVar.f16797a, tqVar.f16798b));
            }
        }
        return new e1(context, (j[]) arrayList.toArray(new j[arrayList.size()]));
    }

    public static Zs e(Context context, int i6, String str, String str2, C0044k0 k0Var) {
        Zs zs;
        Js js = new Js(context, i6, str, str2, k0Var);
        try {
            zs = (Zs) js.f10458u.poll(50000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e4) {
            js.b(2009, js.f10461x, e4);
            zs = null;
        }
        js.b(3004, js.f10461x, (Exception) null);
        if (zs != null) {
            if (zs.f13111t == 7) {
                C0044k0.f1195w = 3;
            } else {
                C0044k0.f1195w = 2;
            }
        }
        if (zs == null) {
            return new Zs();
        }
        return zs;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.ut, java.lang.Object] */
    public static C1791ut f(i iVar) {
        ? obj = new Object();
        obj.f17111y = iVar;
        iVar.c(C1311jw.f14739r, new C1437mq(4, (Object) obj));
        return obj;
    }

    public static Date h(long j) {
        return new Date((j - 2082844800) * 1000);
    }

    public static void i(int i6, int i7) {
        String str;
        if (i6 < 0 || i6 >= i7) {
            if (i6 < 0) {
                str = J7.A("%s (%s) must not be negative", "index", Integer.valueOf(i6));
            } else if (i7 < 0) {
                throw new IllegalArgumentException(C2477s.c(i7, "negative size: "));
            } else {
                str = J7.A("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i6), Integer.valueOf(i7));
            }
            throw new IndexOutOfBoundsException(str);
        }
    }

    public static void j(int i6, String str) {
        if (i6 < 0) {
            throw new IllegalArgumentException(str + " cannot be negative but was: " + i6);
        }
    }

    public static void k(MediaFormat mediaFormat, String str, int i6) {
        if (i6 != -1) {
            mediaFormat.setInteger(str, i6);
        }
    }

    public static void l(String str) {
        if (((Boolean) C1631r8.f16228a.p()).booleanValue()) {
            Q1.j.d(str);
        }
    }

    public static void m(String str, long j) {
        if (j < 0) {
            throw new IllegalArgumentException(str + " (" + j + ") must be >= 0");
        }
    }

    public static void n(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void o(String str, boolean z3) {
        if (!z3) {
            throw new Exception(str);
        }
    }

    public static boolean q(int i6) {
        Boolean bool;
        if (i6 - 1 != 0) {
            if (!C1269iy.a()) {
                return true;
            }
            try {
                bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", new Class[0]).invoke((Object) null, new Object[0]);
            } catch (Exception unused) {
                C1269iy.f14615a.logp(Level.INFO, "com.google.crypto.tink.config.internal.TinkFipsUtil", "checkConscryptIsAvailableAndUsesFipsBoringSsl", "Conscrypt is not available or does not support checking for FIPS build.");
                bool = Boolean.FALSE;
            }
            if (bool.booleanValue()) {
                return true;
            }
        } else if (!C1269iy.a()) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean r(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Sv sv, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(sv, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(sv) != obj && atomicReferenceFieldUpdater.get(sv) != obj) {
                return false;
            }
        }
        return true;
    }

    public static byte[] s(String str) {
        if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                int i7 = i6 + i6;
                int digit = Character.digit(str.charAt(i7), 16);
                int digit2 = Character.digit(str.charAt(i7 + 1), 16);
                if (digit == -1 || digit2 == -1) {
                    throw new IllegalArgumentException("input is not hexadecimal");
                }
                bArr[i6] = (byte) ((digit * 16) + digit2);
            }
            return bArr;
        }
        throw new IllegalArgumentException("Expected a string of even length");
    }

    public static int t(int i6) {
        if (i6 == 20) {
            return 63750;
        }
        if (i6 == 30) {
            return 2250000;
        }
        switch (i6) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i6) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    public static int u(Object obj) {
        int i6;
        if (obj == null) {
            i6 = 0;
        } else {
            i6 = obj.hashCode();
        }
        return a(i6);
    }

    public static C0171w0 v(Throwable th, Tm tm) {
        C0171w0 w0Var;
        C0171w0 c2 = c(th);
        int i6 = c2.f3040r;
        if ((i6 == 3 || i6 == 0) && (w0Var = c2.f3043u) != null && !w0Var.f3042t.equals("com.google.android.gms.ads")) {
            c2.f3043u = null;
        }
        if (tm != null) {
            c2.f3044v = new C1647rh(tm.f12015e, "", tm, tm.f12014d, tm.f12013c);
        }
        return c2;
    }

    public static final Intent w(Intent intent, ResolveInfo resolveInfo) {
        Intent intent2 = new Intent(intent);
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent2.setClassName(activityInfo.packageName, activityInfo.name);
        return intent2;
    }

    public static void x(int i6, int i7) {
        if (i6 < 0 || i6 > i7) {
            throw new IndexOutOfBoundsException(T(i6, "index", i7));
        }
    }

    public static void y(MediaFormat mediaFormat, List list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            mediaFormat.setByteBuffer(C2477s.c(i6, "csd-"), ByteBuffer.wrap((byte[]) list.get(i6)));
        }
    }

    public static void z(WebView webView, String str, Object... objArr) {
        if (webView != null) {
            StringBuilder sb = new StringBuilder(128);
            sb.append("if(window.omidBridge!==undefined){omidBridge.");
            sb.append(str);
            sb.append("(");
            for (Object obj : objArr) {
                if (obj == null) {
                    sb.append("null");
                } else if (obj instanceof String) {
                    String obj2 = obj.toString();
                    if (obj2.startsWith("{")) {
                        sb.append(obj2);
                    } else {
                        sb.append('\"');
                        sb.append(obj2);
                        sb.append('\"');
                    }
                } else {
                    sb.append(obj);
                }
                sb.append(",");
            }
            sb.setLength(sb.length() - 1);
            sb.append(")}");
            String sb2 = sb.toString();
            Handler handler = webView.getHandler();
            if (handler == null || Looper.myLooper() == handler.getLooper()) {
                R(webView, sb2);
            } else {
                handler.post(new Km(10, webView, sb2));
            }
        }
    }

    public abstract Rw g();

    public abstract void p(byte[] bArr, int i6, int i7);
}
