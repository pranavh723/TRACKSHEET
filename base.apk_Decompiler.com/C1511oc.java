package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;

/* renamed from: com.google.android.gms.internal.ads.oc  reason: case insensitive filesystem */
public final class C1511oc {

    /* renamed from: a  reason: collision with root package name */
    public int f15545a;

    /* renamed from: b  reason: collision with root package name */
    public int f15546b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f15547c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f15548d;

    /* renamed from: e  reason: collision with root package name */
    public final String f15549e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f15550f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f15551g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f15552h;

    /* renamed from: i  reason: collision with root package name */
    public final String f15553i;
    public final String j;

    /* renamed from: k  reason: collision with root package name */
    public final float f15554k;

    /* renamed from: l  reason: collision with root package name */
    public final int f15555l;

    /* renamed from: m  reason: collision with root package name */
    public final int f15556m;

    /* renamed from: n  reason: collision with root package name */
    public final String f15557n;

    /* JADX WARNING: Removed duplicated region for block: B:21:0x009c A[Catch:{ Exception -> 0x00b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1511oc(android.content.Context r7) {
        /*
            r6 = this;
            r6.<init>()
            android.content.pm.PackageManager r0 = r7.getPackageManager()
            com.google.android.gms.internal.ads.H7.a(r7)
            r6.c(r7)
            r6.e(r7)
            r6.d(r7)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r2 = "geo:0,0?q=donuts"
            android.content.pm.ResolveInfo r2 = b(r0, r2)
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0023
            r2 = r3
            goto L_0x0024
        L_0x0023:
            r2 = r4
        L_0x0024:
            r6.f15547c = r2
            java.lang.String r2 = "http://www.google.com"
            android.content.pm.ResolveInfo r2 = b(r0, r2)
            if (r2 == 0) goto L_0x002f
            goto L_0x0030
        L_0x002f:
            r3 = r4
        L_0x0030:
            r6.f15548d = r3
            java.lang.String r2 = r1.getCountry()
            r6.f15549e = r2
            L1.m r2 = L1.m.f2706B
            P1.K r2 = r2.f2710c
            M1.q r2 = M1.C0159q.f3029f
            Q1.e r2 = r2.f3030a
            boolean r2 = Q1.e.m()
            r6.f15550f = r2
            boolean r2 = m2.b.k(r7)
            r6.f15551g = r2
            boolean r2 = m2.b.o(r7)
            r6.f15552h = r2
            java.lang.String r1 = r1.getLanguage()
            r6.f15553i = r1
            java.lang.String r1 = "market://details?id=com.google.android.gms.ads"
            android.content.pm.ResolveInfo r0 = b(r0, r1)
            java.lang.String r1 = "."
            r2 = 0
            if (r0 != 0) goto L_0x0065
        L_0x0063:
            r0 = r2
            goto L_0x008c
        L_0x0065:
            android.content.pm.ActivityInfo r0 = r0.activityInfo
            if (r0 != 0) goto L_0x006a
            goto L_0x0063
        L_0x006a:
            B2.a2 r3 = o2.C2503b.a(r7)     // Catch:{ NameNotFoundException -> 0x0063 }
            java.lang.String r5 = r0.packageName     // Catch:{ NameNotFoundException -> 0x0063 }
            android.content.pm.PackageInfo r3 = r3.d(r4, r5)     // Catch:{ NameNotFoundException -> 0x0063 }
            if (r3 == 0) goto L_0x0063
            int r3 = r3.versionCode     // Catch:{ NameNotFoundException -> 0x0063 }
            java.lang.String r0 = r0.packageName     // Catch:{ NameNotFoundException -> 0x0063 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ NameNotFoundException -> 0x0063 }
            r4.<init>()     // Catch:{ NameNotFoundException -> 0x0063 }
            r4.append(r3)     // Catch:{ NameNotFoundException -> 0x0063 }
            r4.append(r1)     // Catch:{ NameNotFoundException -> 0x0063 }
            r4.append(r0)     // Catch:{ NameNotFoundException -> 0x0063 }
            java.lang.String r0 = r4.toString()     // Catch:{ NameNotFoundException -> 0x0063 }
        L_0x008c:
            r6.j = r0
            B2.a2 r0 = o2.C2503b.a(r7)     // Catch:{ Exception -> 0x00b2 }
            java.lang.String r3 = "com.android.vending"
            r4 = 128(0x80, float:1.794E-43)
            android.content.pm.PackageInfo r0 = r0.d(r4, r3)     // Catch:{ Exception -> 0x00b2 }
            if (r0 == 0) goto L_0x00b2
            int r3 = r0.versionCode     // Catch:{ Exception -> 0x00b2 }
            java.lang.String r0 = r0.packageName     // Catch:{ Exception -> 0x00b2 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00b2 }
            r4.<init>()     // Catch:{ Exception -> 0x00b2 }
            r4.append(r3)     // Catch:{ Exception -> 0x00b2 }
            r4.append(r1)     // Catch:{ Exception -> 0x00b2 }
            r4.append(r0)     // Catch:{ Exception -> 0x00b2 }
            java.lang.String r2 = r4.toString()     // Catch:{ Exception -> 0x00b2 }
        L_0x00b2:
            r6.f15557n = r2
            android.content.res.Resources r7 = r7.getResources()
            if (r7 != 0) goto L_0x00bb
            goto L_0x00cd
        L_0x00bb:
            android.util.DisplayMetrics r7 = r7.getDisplayMetrics()
            if (r7 == 0) goto L_0x00cd
            float r0 = r7.density
            r6.f15554k = r0
            int r0 = r7.widthPixels
            r6.f15555l = r0
            int r7 = r7.heightPixels
            r6.f15556m = r7
        L_0x00cd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1511oc.<init>(android.content.Context):void");
    }

    public static ResolveInfo b(PackageManager packageManager, String str) {
        try {
            return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
        } catch (Throwable th) {
            m.f2706B.f2714g.h("DeviceInfo.getResolveInfo", th);
            return null;
        }
    }

    public final C1555pc a() {
        return new C1555pc(this.f15547c, this.f15548d, this.f15549e, this.f15550f, this.f15551g, this.f15552h, this.f15553i, this.j, this.f15557n, this.f15545a, this.f15546b, this.f15554k, this.f15555l, this.f15556m);
    }

    public final void c(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            try {
                audioManager.getMode();
                audioManager.isMusicActive();
                audioManager.isSpeakerphoneOn();
                audioManager.getStreamVolume(3);
                audioManager.getRingerMode();
                audioManager.getStreamVolume(2);
            } catch (Throwable th) {
                m.f2706B.f2714g.h("DeviceInfo.gatherAudioInfo", th);
            }
        }
    }

    public final void d(Context context) {
        Intent intent;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        if (!((Boolean) r.f3035d.f3038c.a(H7.Ja)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            intent = context.registerReceiver((BroadcastReceiver) null, intentFilter);
        } else {
            intent = context.registerReceiver((BroadcastReceiver) null, intentFilter, 4);
        }
        if (intent != null) {
            intent.getIntExtra("status", -1);
            intent.getIntExtra("level", -1);
            intent.getIntExtra("scale", -1);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x002a, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.r8)).booleanValue() != false) goto L_0x0031;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(android.content.Context r6) {
        /*
            r5 = this;
            java.lang.String r0 = "phone"
            java.lang.Object r0 = r6.getSystemService(r0)
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0
            java.lang.String r1 = "connectivity"
            java.lang.Object r1 = r6.getSystemService(r1)
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            r0.getNetworkOperator()
            boolean r2 = m2.b.i()
            r3 = 0
            if (r2 == 0) goto L_0x002d
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.r8
            M1.r r4 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c
            java.lang.Object r2 = r4.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x002d
            goto L_0x0031
        L_0x002d:
            int r3 = r0.getNetworkType()
        L_0x0031:
            r5.f15546b = r3
            r0.getPhoneType()
            r0 = -2
            r5.f15545a = r0
            r0 = -1
            L1.m r2 = L1.m.f2706B
            P1.K r2 = r2.f2710c
            java.lang.String r2 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r6 = P1.K.b(r6, r2)
            if (r6 == 0) goto L_0x005f
            android.net.NetworkInfo r6 = r1.getActiveNetworkInfo()
            if (r6 == 0) goto L_0x005a
            int r0 = r6.getType()
            r5.f15545a = r0
            android.net.NetworkInfo$DetailedState r6 = r6.getDetailedState()
            r6.ordinal()
            goto L_0x005c
        L_0x005a:
            r5.f15545a = r0
        L_0x005c:
            r1.isActiveNetworkMetered()
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1511oc.e(android.content.Context):void");
    }

    public C1511oc(Context context, C1555pc pcVar) {
        H7.a(context);
        c(context);
        e(context);
        d(context);
        String str = Build.FINGERPRINT;
        String str2 = Build.DEVICE;
        S7.a(context);
        this.f15547c = pcVar.f15819a;
        this.f15548d = pcVar.f15820b;
        this.f15549e = pcVar.f15821c;
        this.f15550f = pcVar.f15822d;
        this.f15551g = pcVar.f15823e;
        this.f15552h = pcVar.f15824f;
        this.f15553i = pcVar.f15825g;
        this.j = pcVar.f15826h;
        this.f15557n = pcVar.f15827i;
        this.f15554k = pcVar.f15829l;
        this.f15555l = pcVar.f15830m;
        this.f15556m = pcVar.f15831n;
    }
}
