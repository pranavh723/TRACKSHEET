package com.google.android.gms.internal.ads;

import L1.a;
import M1.C0127a;
import M1.C0159q;
import M1.r;
import N2.c;
import Q1.j;
import Q1.m;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

public final class C9 implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final a f9092r;

    /* renamed from: s  reason: collision with root package name */
    public final Yk f9093s;

    /* renamed from: t  reason: collision with root package name */
    public final m f9094t;

    /* renamed from: u  reason: collision with root package name */
    public final C1905xb f9095u;

    /* renamed from: v  reason: collision with root package name */
    public final C2004zm f9096v;

    /* renamed from: w  reason: collision with root package name */
    public final C0852Wf f9097w;

    /* renamed from: x  reason: collision with root package name */
    public O1.a f9098x = null;

    /* renamed from: y  reason: collision with root package name */
    public final C0710Cd f9099y = C0724Ed.f9487g;

    public C9(a aVar, C1905xb xbVar, C2004zm zmVar, Yk yk, C0852Wf wf) {
        this.f9092r = aVar;
        this.f9095u = xbVar;
        this.f9096v = zmVar;
        this.f9093s = yk;
        this.f9094t = new m((String) null);
        this.f9097w = wf;
    }

    public static int a(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if ("p".equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        if ("c".equalsIgnoreCase(str)) {
            return 14;
        }
        return -1;
    }

    public static Uri c(Context context, T4 t4, Uri uri, View view, Activity activity, Eq eq) {
        if (t4 != null) {
            try {
                if (!((Boolean) r.f3035d.f3038c.a(H7.Ib)).booleanValue() || eq == null) {
                    if (t4.b(uri)) {
                        return t4.a(uri, context, view, activity);
                    }
                } else if (t4.b(uri)) {
                    return eq.a(uri, context, view, activity);
                }
            } catch (U4 unused) {
            } catch (Exception e4) {
                L1.m.f2706B.f2714g.h("OpenGmsgHandler.maybeAddClickSignalsToUri", e4);
            }
        }
        return uri;
    }

    public static Uri d(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") != null) {
                return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
            }
        } catch (UnsupportedOperationException e4) {
            j.g("Error adding click uptime parameter to url: ".concat(String.valueOf(uri.toString())), e4);
        }
        return uri;
    }

    public final void b(Object obj, Map map) {
        c cVar;
        C0852Wf wf;
        C0127a aVar = (C0127a) obj;
        String str = (String) map.get("u");
        HashMap hashMap = new HashMap();
        C0767Ke ke = (C0767Ke) aVar;
        if (ke.D0() != null) {
            hashMap = ke.D0().f16637w0;
        }
        String I = J7.I(str, ke.getContext(), true, hashMap);
        String str2 = (String) map.get("a");
        if (str2 == null) {
            j.i("Action missing from an open GMSG.");
            return;
        }
        a aVar2 = this.f9092r;
        if (aVar2 == null || aVar2.b()) {
            if (!((Boolean) r.f3035d.f3038c.a(H7.L9)).booleanValue() || (wf = this.f9097w) == null || !C0852Wf.b(I)) {
                cVar = C7.t0(I);
            } else {
                cVar = wf.a(I, C0159q.f3029f.f3034e);
            }
            cVar.a(new C1575pw(0, cVar, new C0986cd(this, map, aVar, str2, 14, false)), this.f9099y);
            return;
        }
        aVar2.a(I);
    }

    public final void e(Context context, String str, String str2) {
        this.f9096v.a(str);
        Yk yk = this.f9093s;
        if (yk != null) {
            I7.B("dialog_not_shown_reason", str2);
            Context context2 = context;
            Em.c4(context2, yk, this.f9096v, str, "dialog_not_shown", C1180gv.c(1, new Object[]{"dialog_not_shown_reason", str2}, (J3) null));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0110, code lost:
        if (com.google.android.gms.internal.ads.I7.L(r13, new java.util.ArrayList(), r6) == null) goto L_0x0112;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(M1.C0127a r17, java.util.Map r18, boolean r19, java.lang.String r20, boolean r21, boolean r22) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = r18
            r3 = r20
            r4 = 1
            r1.g(r4)
            r5 = r0
            com.google.android.gms.internal.ads.Ke r5 = (com.google.android.gms.internal.ads.C0767Ke) r5
            android.content.Context r6 = r5.getContext()
            com.google.android.gms.internal.ads.T4 r7 = r5.d0()
            android.view.View r9 = r5.L()
            com.google.android.gms.internal.ads.Eq r11 = r5.W()
            java.lang.String r8 = "activity"
            java.lang.Object r8 = r6.getSystemService(r8)
            r12 = r8
            android.app.ActivityManager r12 = (android.app.ActivityManager) r12
            java.lang.String r8 = "u"
            java.lang.Object r8 = r2.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            boolean r10 = android.text.TextUtils.isEmpty(r8)
            if (r10 == 0) goto L_0x0039
            r13 = 0
            goto L_0x0163
        L_0x0039:
            android.net.Uri r8 = android.net.Uri.parse(r8)
            r10 = 0
            android.net.Uri r7 = c(r6, r7, r8, r9, r10, r11)
            android.net.Uri r7 = d(r7)
            java.lang.String r8 = "use_first_package"
            java.lang.Object r8 = r2.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = java.lang.Boolean.parseBoolean(r8)
            java.lang.String r9 = "use_running_process"
            java.lang.Object r9 = r2.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            boolean r9 = java.lang.Boolean.parseBoolean(r9)
            java.lang.String r10 = "use_custom_tabs"
            java.lang.Object r2 = r2.get(r10)
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = java.lang.Boolean.parseBoolean(r2)
            r10 = 0
            if (r2 != 0) goto L_0x0081
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f10131v4
            M1.r r11 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r11 = r11.f3038c
            java.lang.Object r2 = r11.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0080
            goto L_0x0081
        L_0x0080:
            r4 = r10
        L_0x0081:
            java.lang.String r2 = r7.getScheme()
            java.lang.String r11 = "http"
            boolean r2 = r11.equalsIgnoreCase(r2)
            java.lang.String r14 = "https"
            if (r2 == 0) goto L_0x009c
            android.net.Uri$Builder r2 = r7.buildUpon()
            android.net.Uri$Builder r2 = r2.scheme(r14)
            android.net.Uri r2 = r2.build()
            goto L_0x00b4
        L_0x009c:
            java.lang.String r2 = r7.getScheme()
            boolean r2 = r14.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x00b3
            android.net.Uri$Builder r2 = r7.buildUpon()
            android.net.Uri$Builder r2 = r2.scheme(r11)
            android.net.Uri r2 = r2.build()
            goto L_0x00b4
        L_0x00b3:
            r2 = 0
        L_0x00b4:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            android.content.Intent r14 = new android.content.Intent
            java.lang.String r15 = "android.intent.action.VIEW"
            r14.<init>(r15)
            r13 = 268435456(0x10000000, float:2.5243549E-29)
            r14.addFlags(r13)
            r14.setData(r7)
            r14.setAction(r15)
            if (r2 != 0) goto L_0x00cf
            r13 = 0
            goto L_0x00de
        L_0x00cf:
            android.content.Intent r7 = new android.content.Intent
            r7.<init>(r15)
            r7.addFlags(r13)
            r7.setData(r2)
            r7.setAction(r15)
            r13 = r7
        L_0x00de:
            if (r4 == 0) goto L_0x00ea
            L1.m r2 = L1.m.f2706B
            P1.K r2 = r2.f2710c
            P1.K.E(r6, r14)
            P1.K.E(r6, r13)
        L_0x00ea:
            android.content.pm.ResolveInfo r2 = com.google.android.gms.internal.ads.I7.L(r14, r11, r6)
            if (r2 == 0) goto L_0x00f6
            android.content.Intent r13 = com.google.android.gms.internal.ads.I7.w(r14, r2)
            goto L_0x0163
        L_0x00f6:
            if (r13 == 0) goto L_0x0112
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            android.content.pm.ResolveInfo r2 = com.google.android.gms.internal.ads.I7.L(r13, r2, r6)
            if (r2 == 0) goto L_0x0112
            android.content.Intent r13 = com.google.android.gms.internal.ads.I7.w(r14, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            android.content.pm.ResolveInfo r2 = com.google.android.gms.internal.ads.I7.L(r13, r2, r6)
            if (r2 != 0) goto L_0x0163
        L_0x0112:
            boolean r2 = r11.isEmpty()
            if (r2 == 0) goto L_0x0119
            goto L_0x0162
        L_0x0119:
            if (r9 == 0) goto L_0x0155
            if (r12 == 0) goto L_0x0155
            java.util.List r2 = r12.getRunningAppProcesses()
            if (r2 == 0) goto L_0x0155
            int r4 = r11.size()
            r6 = r10
        L_0x0128:
            if (r6 >= r4) goto L_0x0155
            java.lang.Object r7 = r11.get(r6)
            android.content.pm.ResolveInfo r7 = (android.content.pm.ResolveInfo) r7
            java.util.Iterator r9 = r2.iterator()
        L_0x0134:
            boolean r12 = r9.hasNext()
            int r13 = r6 + 1
            if (r12 == 0) goto L_0x0153
            java.lang.Object r12 = r9.next()
            android.app.ActivityManager$RunningAppProcessInfo r12 = (android.app.ActivityManager.RunningAppProcessInfo) r12
            java.lang.String r12 = r12.processName
            android.content.pm.ActivityInfo r13 = r7.activityInfo
            java.lang.String r13 = r13.packageName
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x0134
            android.content.Intent r13 = com.google.android.gms.internal.ads.I7.w(r14, r7)
            goto L_0x0163
        L_0x0153:
            r6 = r13
            goto L_0x0128
        L_0x0155:
            if (r8 == 0) goto L_0x0162
            java.lang.Object r2 = r11.get(r10)
            android.content.pm.ResolveInfo r2 = (android.content.pm.ResolveInfo) r2
            android.content.Intent r13 = com.google.android.gms.internal.ads.I7.w(r14, r2)
            goto L_0x0163
        L_0x0162:
            r13 = r14
        L_0x0163:
            if (r19 == 0) goto L_0x017f
            com.google.android.gms.internal.ads.zm r2 = r1.f9096v
            if (r2 == 0) goto L_0x017f
            if (r13 == 0) goto L_0x017f
            android.content.Context r2 = r5.getContext()
            android.net.Uri r4 = r13.getData()
            java.lang.String r4 = r4.toString()
            boolean r2 = r1.h(r0, r2, r4, r3)
            if (r2 != 0) goto L_0x017e
            goto L_0x017f
        L_0x017e:
            return
        L_0x017f:
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0     // Catch:{ ActivityNotFoundException -> 0x0190 }
            O1.e r2 = new O1.e     // Catch:{ ActivityNotFoundException -> 0x0190 }
            O1.a r4 = r1.f9098x     // Catch:{ ActivityNotFoundException -> 0x0190 }
            r2.<init>(r13, r4)     // Catch:{ ActivityNotFoundException -> 0x0190 }
            r4 = r21
            r5 = r22
            r0.t0(r2, r4, r5, r3)     // Catch:{ ActivityNotFoundException -> 0x0190 }
            return
        L_0x0190:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            Q1.j.i(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C9.f(M1.a, java.util.Map, boolean, java.lang.String, boolean, boolean):void");
    }

    public final void g(boolean z3) {
        C1905xb xbVar = this.f9095u;
        if (xbVar != null) {
            xbVar.y(z3);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0075, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.m8)).booleanValue() != false) goto L_0x015f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00d8, code lost:
        if (r2 != false) goto L_0x00e1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h(M1.C0127a r10, android.content.Context r11, java.lang.String r12, java.lang.String r13) {
        /*
            r9 = this;
            com.google.android.gms.internal.ads.zm r3 = r9.f9096v
            com.google.android.gms.internal.ads.Yk r2 = r9.f9093s
            if (r2 == 0) goto L_0x0015
            int r0 = com.google.android.gms.internal.ads.Em.f9525y
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.String r5 = "offline_open"
            r1 = r11
            r4 = r13
            com.google.android.gms.internal.ads.Em.c4(r1, r2, r3, r4, r5, r6)
            goto L_0x0017
        L_0x0015:
            r1 = r11
            r4 = r13
        L_0x0017:
            L1.m r11 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r13 = r11.f2714g
            boolean r13 = r13.a(r1)
            r7 = 0
            if (r13 == 0) goto L_0x0035
            r3.getClass()
            com.google.android.gms.internal.ads.Kq r0 = new com.google.android.gms.internal.ads.Kq
            r2 = r3
            Q1.m r3 = r9.f9094t
            r1 = 18
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            r3 = r2
            r3.b(r0)
            return r7
        L_0x0035:
            r13 = r10
            com.google.android.gms.internal.ads.Ke r13 = (com.google.android.gms.internal.ads.C0767Ke) r13
            com.google.android.gms.internal.ads.sq r0 = r13.D0()
            r5 = 1
            if (r0 == 0) goto L_0x0049
            Q1.h r6 = r0.f16641y0
            if (r6 == 0) goto L_0x0049
            boolean r6 = r6.f5036c
            if (r6 != 0) goto L_0x0049
            r6 = r5
            goto L_0x004a
        L_0x0049:
            r6 = r7
        L_0x004a:
            if (r0 == 0) goto L_0x0060
            J.c r0 = r0.f16602d0
            if (r0 == 0) goto L_0x0060
            boolean r8 = r0.f2377a
            if (r8 == 0) goto L_0x0060
            java.lang.Object r8 = r0.f2379c
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L_0x0060
            boolean r0 = r0.f2378b
            if (r0 == 0) goto L_0x0060
            r0 = r5
            goto L_0x0061
        L_0x0060:
            r0 = r7
        L_0x0061:
            if (r6 != 0) goto L_0x015f
            if (r0 == 0) goto L_0x0079
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.m8
            M1.r r6 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c
            java.lang.Object r0 = r6.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0079
            goto L_0x015f
        L_0x0079:
            P1.w r0 = P1.K.a(r1)
            C.T r2 = new C.T
            r2.<init>(r1)
            android.app.NotificationManager r2 = r2.f1569b
            boolean r2 = r2.areNotificationsEnabled()
            B2.C r11 = r11.f2712e
            boolean r11 = r11.s(r1)
            com.google.android.gms.internal.ads.b r3 = r13.P()
            boolean r3 = r3.b()
            if (r3 == 0) goto L_0x00a0
            android.app.Activity r3 = r13.d()
            if (r3 != 0) goto L_0x00a0
            r3 = r5
            goto L_0x00a1
        L_0x00a0:
            r3 = r7
        L_0x00a1:
            if (r2 != 0) goto L_0x00e1
            C.T r2 = new C.T
            r2.<init>(r1)
            android.app.NotificationManager r2 = r2.f1569b
            boolean r2 = r2.areNotificationsEnabled()
            if (r2 == 0) goto L_0x00b1
            goto L_0x00db
        L_0x00b1:
            int r2 = android.os.Build.VERSION.SDK_INT
            r6 = 33
            if (r2 >= r6) goto L_0x00c8
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.h8
            M1.r r6 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c
            java.lang.Object r2 = r6.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            goto L_0x00d8
        L_0x00c8:
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.g8
            M1.r r6 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c
            java.lang.Object r2 = r6.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
        L_0x00d8:
            if (r2 == 0) goto L_0x00db
            goto L_0x00e1
        L_0x00db:
            java.lang.String r10 = "notifications_disabled"
            r9.e(r1, r4, r10)
            return r7
        L_0x00e1:
            if (r11 == 0) goto L_0x00e9
            java.lang.String r10 = "notification_channel_disabled"
            r9.e(r1, r4, r10)
            return r7
        L_0x00e9:
            if (r0 != 0) goto L_0x00f1
            java.lang.String r10 = "work_manager_unavailable"
            r9.e(r1, r4, r10)
            return r7
        L_0x00f1:
            if (r3 == 0) goto L_0x00f9
            java.lang.String r10 = "ad_no_activity"
            r9.e(r1, r4, r10)
            return r7
        L_0x00f9:
            com.google.android.gms.internal.ads.D7 r11 = com.google.android.gms.internal.ads.H7.e8
            M1.r r0 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c
            java.lang.Object r11 = r0.a(r11)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L_0x0111
            java.lang.String r10 = "notification_flow_disabled"
            r9.e(r1, r4, r10)
            return r7
        L_0x0111:
            O1.d r11 = r13.Y()
            if (r11 == 0) goto L_0x0158
            android.app.Activity r11 = r13.d()
            if (r11 == 0) goto L_0x0158
            android.app.Activity r11 = r13.d()
            if (r11 == 0) goto L_0x0150
            com.google.android.gms.internal.ads.xm r0 = new com.google.android.gms.internal.ads.xm
            r2 = 0
            r0.<init>(r11, r2, r4, r12)
            O1.d r11 = r13.Y()     // Catch:{ Exception -> 0x0146 }
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r11 = r11.f3595t     // Catch:{ Exception -> 0x0146 }
            if (r11 == 0) goto L_0x013e
            com.google.android.gms.internal.ads.Eb r11 = r11.f8645M     // Catch:{ Exception -> 0x0146 }
            if (r11 == 0) goto L_0x013e
            p2.b r12 = new p2.b     // Catch:{ Exception -> 0x0146 }
            r12.<init>(r0)     // Catch:{ Exception -> 0x0146 }
            r11.a2(r12)     // Catch:{ Exception -> 0x0146 }
            goto L_0x015b
        L_0x013e:
            O1.g r10 = new O1.g     // Catch:{ Exception -> 0x0146 }
            java.lang.String r11 = "noioou"
            r10.<init>(r11)     // Catch:{ Exception -> 0x0146 }
            throw r10     // Catch:{ Exception -> 0x0146 }
        L_0x0146:
            r0 = move-exception
            r10 = r0
            java.lang.String r10 = r10.getMessage()
            r9.e(r1, r4, r10)
            return r7
        L_0x0150:
            java.lang.NullPointerException r10 = new java.lang.NullPointerException
            java.lang.String r11 = "Null activity"
            r10.<init>(r11)
            throw r10
        L_0x0158:
            r13.M0(r4, r12)
        L_0x015b:
            r10.onAdClicked()
            return r5
        L_0x015f:
            if (r2 == 0) goto L_0x016d
            int r10 = com.google.android.gms.internal.ads.Em.f9525y
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.String r5 = "onfs"
            com.google.android.gms.internal.ads.Em.c4(r1, r2, r3, r4, r5, r6)
        L_0x016d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C9.h(M1.a, android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    public final void i(int i6) {
        Yk yk;
        String str;
        if (((Boolean) r.f3035d.f3038c.a(H7.f10150y4)).booleanValue() && (yk = this.f9093s) != null) {
            C0841Vb a6 = yk.a();
            a6.l("action", "cct_action");
            switch (i6) {
                case 2:
                    str = "CONTEXT_NOT_AN_ACTIVITY";
                    break;
                case 3:
                    str = "CONTEXT_NULL";
                    break;
                case 4:
                    str = "CCT_NOT_SUPPORTED";
                    break;
                case 5:
                    str = "CCT_READY_TO_OPEN";
                    break;
                case 6:
                    str = "ACTIVITY_NOT_FOUND";
                    break;
                case 7:
                    str = "EMPTY_URL";
                    break;
                case 8:
                    str = "UNKNOWN";
                    break;
                case 9:
                    str = "WRONG_EXP_SETUP";
                    break;
                default:
                    str = "OPT_OUT";
                    break;
            }
            a6.l("cct_open_status", str);
            a6.s();
        }
    }
}
