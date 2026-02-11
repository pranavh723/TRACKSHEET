package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.PowerManager;

/* renamed from: com.google.android.gms.internal.ads.gg  reason: case insensitive filesystem */
public final class C1165gg implements C1816va {

    /* renamed from: r  reason: collision with root package name */
    public final Context f14283r;

    /* renamed from: s  reason: collision with root package name */
    public final J5 f14284s;

    /* renamed from: t  reason: collision with root package name */
    public final PowerManager f14285t;

    public C1165gg(Context context, J5 j5) {
        this.f14283r = context;
        this.f14284s = j5;
        this.f14285t = (PowerManager) context.getSystemService("power");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x01bd  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0204  */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject p(com.google.android.gms.internal.ads.C1252ig r14) {
        /*
            r13 = this;
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            com.google.android.gms.internal.ads.K5 r2 = r14.f14575e
            if (r2 != 0) goto L_0x0015
            org.json.JSONObject r14 = new org.json.JSONObject
            r14.<init>()
            goto L_0x020c
        L_0x0015:
            com.google.android.gms.internal.ads.J5 r3 = r13.f14284s
            org.json.JSONObject r4 = r3.f10394b
            if (r4 == 0) goto L_0x0218
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r5 = r3.f10396d
            java.lang.String r6 = "afmaVersion"
            org.json.JSONObject r5 = r4.put(r6, r5)
            org.json.JSONObject r6 = r3.f10394b
            java.lang.String r7 = "activeViewJSON"
            org.json.JSONObject r5 = r5.put(r7, r6)
            long r6 = r14.f14573c
            java.lang.String r8 = "timestamp"
            org.json.JSONObject r5 = r5.put(r8, r6)
            java.lang.String r6 = r3.f10393a
            java.lang.String r7 = "adFormat"
            org.json.JSONObject r5 = r5.put(r7, r6)
            java.lang.String r6 = r3.f10395c
            java.lang.String r7 = "hashCode"
            org.json.JSONObject r5 = r5.put(r7, r6)
            java.lang.String r6 = "isMraid"
            r7 = 0
            org.json.JSONObject r5 = r5.put(r6, r7)
            java.lang.String r6 = "isStopped"
            org.json.JSONObject r5 = r5.put(r6, r7)
            boolean r6 = r14.f14572b
            java.lang.String r7 = "isPaused"
            org.json.JSONObject r5 = r5.put(r7, r6)
            boolean r3 = r3.f10397e
            java.lang.String r6 = "isNative"
            org.json.JSONObject r3 = r5.put(r6, r3)
            java.lang.String r5 = "isScreenOn"
            android.os.PowerManager r6 = r13.f14285t
            boolean r6 = r6.isInteractive()
            org.json.JSONObject r3 = r3.put(r5, r6)
            L1.m r5 = L1.m.f2706B
            P1.a r6 = r5.f2715h
            monitor-enter(r6)
            boolean r7 = r6.f4532a     // Catch:{ all -> 0x0215 }
            monitor-exit(r6)
            java.lang.String r6 = "appMuted"
            org.json.JSONObject r3 = r3.put(r6, r7)
            P1.a r5 = r5.f2715h
            float r5 = r5.a()
            double r5 = (double) r5
            java.lang.String r7 = "appVolume"
            org.json.JSONObject r3 = r3.put(r7, r5)
            android.content.Context r5 = r13.f14283r
            android.content.Context r6 = r5.getApplicationContext()
            java.lang.String r7 = "audio"
            java.lang.Object r6 = r6.getSystemService(r7)
            android.media.AudioManager r6 = (android.media.AudioManager) r6
            if (r6 != 0) goto L_0x009d
            goto L_0x00ac
        L_0x009d:
            r7 = 3
            int r8 = r6.getStreamMaxVolume(r7)
            int r6 = r6.getStreamVolume(r7)
            if (r8 == 0) goto L_0x00ac
            float r6 = (float) r6
            float r7 = (float) r8
            float r6 = r6 / r7
            goto L_0x00ad
        L_0x00ac:
            r6 = 0
        L_0x00ad:
            double r6 = (double) r6
            java.lang.String r8 = "deviceVolume"
            r3.put(r8, r6)
            android.content.res.Resources r3 = r5.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r5 = r2.f10510b
            java.lang.String r6 = "windowVisibility"
            org.json.JSONObject r5 = r4.put(r6, r5)
            java.lang.String r6 = "isAttachedToWindow"
            boolean r7 = r2.f10509a
            org.json.JSONObject r5 = r5.put(r6, r7)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            android.graphics.Rect r7 = r2.f10511c
            int r8 = r7.top
            java.lang.String r9 = "top"
            org.json.JSONObject r6 = r6.put(r9, r8)
            int r8 = r7.bottom
            java.lang.String r10 = "bottom"
            org.json.JSONObject r6 = r6.put(r10, r8)
            int r8 = r7.left
            java.lang.String r11 = "left"
            org.json.JSONObject r6 = r6.put(r11, r8)
            int r7 = r7.right
            java.lang.String r8 = "right"
            org.json.JSONObject r6 = r6.put(r8, r7)
            java.lang.String r7 = "viewBox"
            org.json.JSONObject r5 = r5.put(r7, r6)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            android.graphics.Rect r7 = r2.f10512d
            int r12 = r7.top
            org.json.JSONObject r6 = r6.put(r9, r12)
            int r12 = r7.bottom
            org.json.JSONObject r6 = r6.put(r10, r12)
            int r12 = r7.left
            org.json.JSONObject r6 = r6.put(r11, r12)
            int r7 = r7.right
            org.json.JSONObject r6 = r6.put(r8, r7)
            java.lang.String r7 = "adBox"
            org.json.JSONObject r5 = r5.put(r7, r6)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            android.graphics.Rect r7 = r2.f10513e
            int r12 = r7.top
            org.json.JSONObject r6 = r6.put(r9, r12)
            int r12 = r7.bottom
            org.json.JSONObject r6 = r6.put(r10, r12)
            int r12 = r7.left
            org.json.JSONObject r6 = r6.put(r11, r12)
            int r7 = r7.right
            org.json.JSONObject r6 = r6.put(r8, r7)
            java.lang.String r7 = "globalVisibleBox"
            org.json.JSONObject r5 = r5.put(r7, r6)
            boolean r6 = r2.f10514f
            java.lang.String r7 = "globalVisibleBoxVisible"
            org.json.JSONObject r5 = r5.put(r7, r6)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            android.graphics.Rect r7 = r2.f10515g
            int r12 = r7.top
            org.json.JSONObject r6 = r6.put(r9, r12)
            int r12 = r7.bottom
            org.json.JSONObject r6 = r6.put(r10, r12)
            int r12 = r7.left
            org.json.JSONObject r6 = r6.put(r11, r12)
            int r7 = r7.right
            org.json.JSONObject r6 = r6.put(r8, r7)
            java.lang.String r7 = "localVisibleBox"
            org.json.JSONObject r5 = r5.put(r7, r6)
            boolean r6 = r2.f10516h
            java.lang.String r7 = "localVisibleBoxVisible"
            org.json.JSONObject r5 = r5.put(r7, r6)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            android.graphics.Rect r7 = r2.f10517i
            int r12 = r7.top
            org.json.JSONObject r6 = r6.put(r9, r12)
            int r12 = r7.bottom
            org.json.JSONObject r6 = r6.put(r10, r12)
            int r12 = r7.left
            org.json.JSONObject r6 = r6.put(r11, r12)
            int r7 = r7.right
            org.json.JSONObject r6 = r6.put(r8, r7)
            java.lang.String r7 = "hitBox"
            org.json.JSONObject r5 = r5.put(r7, r6)
            float r3 = r3.density
            double r6 = (double) r3
            java.lang.String r3 = "screenDensity"
            r5.put(r3, r6)
            boolean r3 = r14.f14571a
            java.lang.String r5 = "isVisible"
            r4.put(r5, r3)
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.f10108s1
            M1.r r5 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c
            java.lang.Object r3 = r5.a(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x01fc
            org.json.JSONArray r3 = new org.json.JSONArray
            r3.<init>()
            java.util.List r2 = r2.f10518k
            if (r2 == 0) goto L_0x01f7
            java.util.Iterator r2 = r2.iterator()
        L_0x01ca:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x01f7
            java.lang.Object r5 = r2.next()
            android.graphics.Rect r5 = (android.graphics.Rect) r5
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            int r7 = r5.top
            org.json.JSONObject r6 = r6.put(r9, r7)
            int r7 = r5.bottom
            org.json.JSONObject r6 = r6.put(r10, r7)
            int r7 = r5.left
            org.json.JSONObject r6 = r6.put(r11, r7)
            int r5 = r5.right
            org.json.JSONObject r5 = r6.put(r8, r5)
            r3.put(r5)
            goto L_0x01ca
        L_0x01f7:
            java.lang.String r2 = "scrollableContainerBoxes"
            r4.put(r2, r3)
        L_0x01fc:
            java.lang.String r14 = r14.f14574d
            boolean r14 = android.text.TextUtils.isEmpty(r14)
            if (r14 != 0) goto L_0x020b
            java.lang.String r14 = "doneReasonCode"
            java.lang.String r2 = "u"
            r4.put(r14, r2)
        L_0x020b:
            r14 = r4
        L_0x020c:
            r0.put(r14)
            java.lang.String r14 = "units"
            r1.put(r14, r0)
            return r1
        L_0x0215:
            r14 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0215 }
            throw r14
        L_0x0218:
            org.json.JSONException r14 = new org.json.JSONException
            java.lang.String r0 = "Active view Info cannot be null."
            r14.<init>(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1165gg.p(com.google.android.gms.internal.ads.ig):org.json.JSONObject");
    }
}
