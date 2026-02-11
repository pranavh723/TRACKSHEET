package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.ref.WeakReference;
import java.util.Date;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.vs  reason: case insensitive filesystem */
public abstract class C1834vs {

    /* renamed from: a  reason: collision with root package name */
    public final String f17305a;

    /* renamed from: b  reason: collision with root package name */
    public Fs f17306b;

    /* renamed from: c  reason: collision with root package name */
    public long f17307c = System.nanoTime();

    /* renamed from: d  reason: collision with root package name */
    public int f17308d = 1;

    /* JADX WARNING: type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.Fs, java.lang.ref.WeakReference] */
    public C1834vs(String str) {
        this.f17305a = str;
        this.f17306b = new WeakReference((Object) null);
    }

    public final WebView a() {
        return (WebView) this.f17306b.get();
    }

    public void b() {
        this.f17306b.clear();
    }

    public final void c(Date date) {
        if (date != null) {
            JSONObject jSONObject = new JSONObject();
            C1966ys.c(jSONObject, Constants.TIMESTAMP, Long.valueOf(date.getTime()));
            I7.z(a(), "setLastActivity", jSONObject);
        }
    }

    public void d(C1133fs fsVar, C0967c2 c2Var) {
        e(fsVar, c2Var, (JSONObject) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x005c, code lost:
        if (r1 != 4) goto L_0x0061;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0105  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(com.google.android.gms.internal.ads.C1133fs r7, com.google.android.gms.internal.ads.C0967c2 r8, org.json.JSONObject r9) {
        /*
            r6 = this;
            java.lang.String r7 = r7.f14214g
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "environment"
            java.lang.String r2 = "app"
            com.google.android.gms.internal.ads.C1966ys.c(r0, r1, r2)
            java.lang.Object r1 = r8.f13627x
            com.google.android.gms.internal.ads.es r1 = (com.google.android.gms.internal.ads.C1089es) r1
            java.lang.String r3 = "adSessionType"
            com.google.android.gms.internal.ads.C1966ys.c(r0, r3, r1)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r3 = android.os.Build.MANUFACTURER
            java.lang.String r4 = android.os.Build.MODEL
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            java.lang.String r3 = "; "
            r5.append(r3)
            r5.append(r4)
            java.lang.String r3 = r5.toString()
            java.lang.String r4 = "deviceType"
            com.google.android.gms.internal.ads.C1966ys.c(r1, r4, r3)
            int r3 = android.os.Build.VERSION.SDK_INT
            java.lang.String r3 = java.lang.Integer.toString(r3)
            java.lang.String r4 = "osVersion"
            com.google.android.gms.internal.ads.C1966ys.c(r1, r4, r3)
            java.lang.String r3 = "os"
            java.lang.String r4 = "Android"
            com.google.android.gms.internal.ads.C1966ys.c(r1, r3, r4)
            java.lang.String r3 = "deviceInfo"
            com.google.android.gms.internal.ads.C1966ys.c(r0, r3, r1)
            android.app.UiModeManager r1 = com.google.android.gms.internal.ads.J7.f10406a
            if (r1 == 0) goto L_0x0061
            int r1 = r1.getCurrentModeType()
            r3 = 1
            if (r1 == r3) goto L_0x005f
            r4 = 4
            if (r1 == r4) goto L_0x0062
            goto L_0x0061
        L_0x005f:
            r3 = 2
            goto L_0x0062
        L_0x0061:
            r3 = 3
        L_0x0062:
            r1 = 1
            if (r3 == r1) goto L_0x0073
            r1 = 2
            if (r3 == r1) goto L_0x0070
            r1 = 3
            if (r3 != r1) goto L_0x006e
            java.lang.String r1 = "other"
            goto L_0x0075
        L_0x006e:
            r7 = 0
            throw r7
        L_0x0070:
            java.lang.String r1 = "mobile"
            goto L_0x0075
        L_0x0073:
            java.lang.String r1 = "ctv"
        L_0x0075:
            java.lang.String r3 = "deviceCategory"
            com.google.android.gms.internal.ads.C1966ys.c(r0, r3, r1)
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
            java.lang.String r3 = "clid"
            r1.put(r3)
            java.lang.String r3 = "vlid"
            r1.put(r3)
            java.lang.String r3 = "supports"
            com.google.android.gms.internal.ads.C1966ys.c(r0, r3, r1)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.Object r3 = r8.f13621r
            com.google.android.gms.internal.ads.qi r3 = (com.google.android.gms.internal.ads.C1605qi) r3
            java.lang.String r4 = r3.f16131r
            java.lang.String r5 = "partnerName"
            com.google.android.gms.internal.ads.C1966ys.c(r1, r5, r4)
            java.lang.String r4 = "partnerVersion"
            java.lang.String r3 = r3.f16132s
            com.google.android.gms.internal.ads.C1966ys.c(r1, r4, r3)
            java.lang.String r3 = "omidNativeInfo"
            com.google.android.gms.internal.ads.C1966ys.c(r0, r3, r1)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r3 = "libraryVersion"
            java.lang.String r4 = "1.5.2-google_20241009"
            com.google.android.gms.internal.ads.C1966ys.c(r1, r3, r4)
            com.google.android.gms.internal.ads.ss r3 = com.google.android.gms.internal.ads.C1702ss.f16646b
            android.content.Context r3 = r3.f16647a
            android.content.Context r3 = r3.getApplicationContext()
            java.lang.String r3 = r3.getPackageName()
            java.lang.String r4 = "appId"
            com.google.android.gms.internal.ads.C1966ys.c(r1, r4, r3)
            com.google.android.gms.internal.ads.C1966ys.c(r0, r2, r1)
            java.lang.Object r1 = r8.f13626w
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x00d5
            java.lang.String r2 = "contentUrl"
            com.google.android.gms.internal.ads.C1966ys.c(r0, r2, r1)
        L_0x00d5:
            java.lang.Object r1 = r8.f13625v
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x00e0
            java.lang.String r2 = "customReferenceData"
            com.google.android.gms.internal.ads.C1966ys.c(r0, r2, r1)
        L_0x00e0:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.Object r8 = r8.f13623t
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            java.util.List r8 = java.util.Collections.unmodifiableList(r8)
            java.util.Iterator r8 = r8.iterator()
            boolean r2 = r8.hasNext()
            if (r2 != 0) goto L_0x0105
            android.webkit.WebView r8 = r6.a()
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r0, r1, r9}
            java.lang.String r9 = "startSession"
            com.google.android.gms.internal.ads.I7.z(r8, r9, r7)
            return
        L_0x0105:
            java.lang.Object r7 = r8.next()
            r7.getClass()
            java.lang.ClassCastException r7 = new java.lang.ClassCastException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1834vs.e(com.google.android.gms.internal.ads.fs, com.google.android.gms.internal.ads.c2, org.json.JSONObject):void");
    }

    public void f() {
    }
}
