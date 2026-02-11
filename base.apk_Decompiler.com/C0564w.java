package androidx.fragment.app;

import Y4.h;
import Y4.i;
import com.google.android.gms.internal.ads.C1591qB;
import com.google.android.gms.internal.ads.Ih;
import com.google.android.gms.internal.measurement.C2026b2;
import io.flutter.Build;
import io.flutter.plugins.webviewflutter.AndroidWebKitError;
import java.util.HashMap;
import m5.l;
import w4.C2801C;

/* renamed from: androidx.fragment.app.w  reason: case insensitive filesystem */
public abstract /* synthetic */ class C0564w {
    /* JADX WARNING: type inference failed for: r5v2, types: [android.view.ViewParent] */
    /* JADX WARNING: type inference failed for: r5v7, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(int r5, android.view.View r6, android.view.ViewGroup r7) {
        /*
            java.lang.String r0 = "view"
            n5.h.e(r0, r6)
            java.lang.String r0 = "container"
            n5.h.e(r0, r7)
            int r5 = v.C2717e.d(r5)
            r0 = 0
            java.lang.String r1 = "FragmentManager"
            r2 = 2
            if (r5 == 0) goto L_0x00ad
            r3 = 1
            java.lang.String r4 = "SpecialEffectsController: Setting view "
            if (r5 == r3) goto L_0x005f
            if (r5 == r2) goto L_0x003f
            r7 = 3
            if (r5 == r7) goto L_0x0020
            goto L_0x00dc
        L_0x0020:
            boolean r5 = androidx.fragment.app.h0.J(r2)
            if (r5 == 0) goto L_0x003a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            r5.append(r6)
            java.lang.String r7 = " to INVISIBLE"
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            android.util.Log.v(r1, r5)
        L_0x003a:
            r5 = 4
            r6.setVisibility(r5)
            return
        L_0x003f:
            boolean r5 = androidx.fragment.app.h0.J(r2)
            if (r5 == 0) goto L_0x0059
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            r5.append(r6)
            java.lang.String r7 = " to GONE"
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            android.util.Log.v(r1, r5)
        L_0x0059:
            r5 = 8
            r6.setVisibility(r5)
            return
        L_0x005f:
            boolean r5 = androidx.fragment.app.h0.J(r2)
            if (r5 == 0) goto L_0x0079
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            r5.append(r6)
            java.lang.String r3 = " to VISIBLE"
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            android.util.Log.v(r1, r5)
        L_0x0079:
            android.view.ViewParent r5 = r6.getParent()
            boolean r3 = r5 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x0084
            r0 = r5
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
        L_0x0084:
            if (r0 != 0) goto L_0x00a8
            boolean r5 = androidx.fragment.app.h0.J(r2)
            if (r5 == 0) goto L_0x00a5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "SpecialEffectsController: Adding view "
            r5.<init>(r0)
            r5.append(r6)
            java.lang.String r0 = " to Container "
            r5.append(r0)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            android.util.Log.v(r1, r5)
        L_0x00a5:
            r7.addView(r6)
        L_0x00a8:
            r5 = 0
            r6.setVisibility(r5)
            return
        L_0x00ad:
            android.view.ViewParent r5 = r6.getParent()
            boolean r7 = r5 instanceof android.view.ViewGroup
            if (r7 == 0) goto L_0x00b8
            r0 = r5
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
        L_0x00b8:
            if (r0 == 0) goto L_0x00dc
            boolean r5 = androidx.fragment.app.h0.J(r2)
            if (r5 == 0) goto L_0x00d9
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "SpecialEffectsController: Removing view "
            r5.<init>(r7)
            r5.append(r6)
            java.lang.String r7 = " from container "
            r5.append(r7)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            android.util.Log.v(r1, r5)
        L_0x00d9:
            r0.removeView(r6)
        L_0x00dc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0564w.a(int, android.view.View, android.view.ViewGroup):void");
    }

    public static int b(int i6) {
        switch (i6) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            default:
                switch (i6) {
                    case 20:
                        return 10;
                    case 21:
                        return 11;
                    case Build.API_LEVELS.API_22 /*22*/:
                        return 12;
                    default:
                        return 0;
                }
        }
    }

    public static /* synthetic */ String c(int i6) {
        switch (i6) {
            case 1:
                return "api-call";
            case 2:
                return "dynamite-enter";
            case 3:
                return "read-from-disk-start";
            case 4:
                return "read-from-disk-end";
            case 5:
                return "client-signals-start";
            case 6:
                return "client-signals-end";
            case 7:
                return "service-connected";
            case 8:
                return "gms-signals-start";
            case 9:
                return "gms-signals-end";
            case 10:
                return "get-signals-sdkcore-start";
            case 11:
                return "get-signals-sdkcore-end";
            case 12:
                return "get-ad-dictionary-sdkcore-start";
            case 13:
                return "get-ad-dictionary-sdkcore-end";
            case 14:
                return "http-response-ready";
            case 15:
                return "normalize-ad-response-start";
            case 16:
                return "normalize-ad-response-end";
            case 17:
                return "binder-call-start";
            case 18:
                return "server-response-parse-start";
            case 19:
                return "rendering-start";
            case 20:
                return "public-api-callback";
            case 21:
                return "rendering-webview-creation-start";
            case Build.API_LEVELS.API_22 /*22*/:
                return "rendering-webview-creation-end";
            case Build.API_LEVELS.API_23 /*23*/:
                return "rendering-ad-component-creation-end";
            case 24:
                return "rendering-configure-webview-start";
            case Build.API_LEVELS.API_25 /*25*/:
                return "rendering-configure-webview-end";
            case Build.API_LEVELS.API_26 /*26*/:
                return "rendering-webview-load-html-start";
            case Build.API_LEVELS.API_27 /*27*/:
                return "rendering-webview-load-html-end";
            case Build.API_LEVELS.API_28 /*28*/:
                return "type2-fetch-start";
            case Build.API_LEVELS.API_29 /*29*/:
                return "type2-fetch-end";
            case Build.API_LEVELS.API_30 /*30*/:
                return "sod-validation-start";
            case Build.API_LEVELS.API_31 /*31*/:
                return "sod-validation-end";
            case Build.API_LEVELS.API_32 /*32*/:
                return "sod-cache-key-start";
            case Build.API_LEVELS.API_33 /*33*/:
                return "sod-cache-key-end";
            case Build.API_LEVELS.API_34 /*34*/:
                return "sod-read-and-remove-start";
            case Build.API_LEVELS.API_35 /*35*/:
                return "sod-read-and-remove-end";
            case Build.API_LEVELS.API_36 /*36*/:
                return "sod-decode-start";
            case 37:
                return "sod-decode-end";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String d(int i6) {
        if (i6 == 1) {
            return "htmlDisplay";
        }
        if (i6 == 2) {
            return "nativeDisplay";
        }
        if (i6 == 3) {
            return "video";
        }
        throw null;
    }

    public static /* synthetic */ String e(int i6) {
        if (i6 == 1) {
            return "beginToRender";
        }
        if (i6 == 2) {
            return "definedByJavascript";
        }
        if (i6 == 3) {
            return "onePixel";
        }
        if (i6 == 4) {
            return "unspecified";
        }
        throw null;
    }

    public static /* synthetic */ int f(int i6) {
        if (i6 == 1) {
            return 0;
        }
        if (i6 == 2) {
            return 1;
        }
        if (i6 == 3) {
            return 1000;
        }
        throw null;
    }

    public static /* synthetic */ int g(int i6) {
        switch (i6) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 20;
            case 11:
                return 21;
            case 12:
                return 22;
            default:
                throw null;
        }
    }

    public static int h(int i6, int i7, int i8) {
        return C1591qB.V(i6) + i7 + i8;
    }

    public static int i(int i6, int i7, int i8, int i9) {
        return C1591qB.V(i6) + i7 + i8 + i9;
    }

    public static int j(int i6, int i7, int i8, int i9, int i10) {
        return Math.max(((i6 * i7) / i8) + i9, i10);
    }

    public static h k(String str, String str2, String str3) {
        return C2801C.o(new AndroidWebKitError(str, str2, str3));
    }

    public static ClassCastException l(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static String m(String str, H h6, String str2) {
        return str + h6 + str2;
    }

    public static StringBuilder n(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void o(int i6, String str, String str2) {
        Ih.M(str2, str + i6);
    }

    public static void p(int i6, HashMap hashMap, String str, int i7, String str2) {
        hashMap.put(str, Integer.valueOf(i6));
        hashMap.put(str2, Integer.valueOf(i7));
    }

    public static void q(h hVar, l lVar) {
        lVar.d(new i(hVar));
    }

    public static void r(Y4.l lVar, l lVar2) {
        lVar2.d(new i(lVar));
    }

    public static /* synthetic */ void s(Object obj) {
        throw new ClassCastException();
    }

    public static void t(String str, String str2, String str3) {
        Ih.M(str3, str2.concat(String.valueOf(str)));
    }

    public static int u(int i6, int i7, int i8) {
        return C2026b2.e0(i6) + i7 + i8;
    }

    public static int v(int i6, int i7, int i8, int i9) {
        return C2026b2.e0(i6) + i7 + i8 + i9;
    }

    public static /* synthetic */ String w(int i6) {
        switch (i6) {
            case 1:
                return "CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN";
            case 2:
                return "CLIENT_UPLOAD_ELIGIBLE";
            case 3:
                return "MEASUREMENT_SERVICE_NOT_ENABLED";
            case 4:
                return "ANDROID_TOO_OLD";
            case 5:
                return "NON_PLAY_MODE";
            case 6:
                return "SDK_TOO_OLD";
            case 7:
                return "MISSING_JOB_SCHEDULER";
            case 8:
                return "NOT_ENABLED_IN_MANIFEST";
            case 9:
                return "CLIENT_FLAG_OFF";
            case 10:
                return "SERVICE_FLAG_OFF";
            case 11:
                return "PINNED_TO_SERVICE_UPLOAD";
            case 12:
                return "MISSING_SGTM_SERVER_URL";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String x(int i6) {
        if (i6 == 1) {
            return "NONE";
        }
        if (i6 != 2) {
            return i6 != 3 ? "null" : "REMOVING";
        }
        return "ADDING";
    }

    public static /* synthetic */ String y(int i6) {
        if (i6 == 1) {
            return "REMOVED";
        }
        if (i6 == 2) {
            return "VISIBLE";
        }
        if (i6 != 3) {
            return i6 != 4 ? "null" : "INVISIBLE";
        }
        return "GONE";
    }

    public static /* synthetic */ String z(int i6) {
        if (i6 == 1) {
            return "HTML_DISPLAY";
        }
        if (i6 != 2) {
            return i6 != 3 ? "null" : "VIDEO";
        }
        return "NATIVE_DISPLAY";
    }
}
