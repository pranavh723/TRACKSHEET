package com.google.android.gms.internal.ads;

import M1.r;
import P1.H;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* renamed from: com.google.android.gms.internal.ads.Xc  reason: case insensitive filesystem */
public final class C0856Xc implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12716a;

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f12717b;

    /* renamed from: c  reason: collision with root package name */
    public final H f12718c;

    /* renamed from: d  reason: collision with root package name */
    public String f12719d = "-1";

    /* renamed from: e  reason: collision with root package name */
    public int f12720e = -1;

    public C0856Xc(Context context, H h6) {
        this.f12717b = PreferenceManager.getDefaultSharedPreferences(context);
        this.f12718c = h6;
        this.f12716a = context;
    }

    public final void a(int i6, String str) {
        Context context;
        D7 d7 = H7.f9844D0;
        r rVar = r.f3035d;
        boolean z3 = true;
        if (!((Boolean) rVar.f3038c.a(d7)).booleanValue() ? !(str.isEmpty() || str.charAt(0) != '1') : !(i6 == 0 || str.isEmpty() || (str.charAt(0) != '1' && !str.equals("-1")))) {
            z3 = false;
        }
        this.f12718c.c(z3);
        if (((Boolean) rVar.f3038c.a(H7.f9959U5)).booleanValue() && z3 && (context = this.f12716a) != null) {
            context.deleteDatabase("OfflineUpload.db");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00aa A[Catch:{ all -> 0x0039 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onSharedPreferenceChanged(android.content.SharedPreferences r10, java.lang.String r11) {
        /*
            r9 = this;
            java.lang.String r0 = "IABTCF_PurposeConsents"
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f9856F0     // Catch:{ all -> 0x0039 }
            M1.r r2 = M1.r.f3035d     // Catch:{ all -> 0x0039 }
            com.google.android.gms.internal.ads.F7 r3 = r2.f3038c     // Catch:{ all -> 0x0039 }
            java.lang.Object r1 = r3.a(r1)     // Catch:{ all -> 0x0039 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x0039 }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0039 }
            r3 = 1
            java.lang.String r4 = "-1"
            r5 = -1
            java.lang.String r6 = "gad_has_consent_for_cookies"
            if (r1 == 0) goto L_0x005d
            boolean r0 = java.util.Objects.equals(r11, r6)     // Catch:{ all -> 0x0039 }
            android.content.Context r1 = r9.f12716a
            P1.H r2 = r9.f12718c
            if (r0 == 0) goto L_0x003c
            int r10 = r10.getInt(r6, r5)     // Catch:{ all -> 0x0039 }
            r2.l()     // Catch:{ all -> 0x0039 }
            int r11 = r2.f4502m     // Catch:{ all -> 0x0039 }
            if (r10 == r11) goto L_0x0035
            r2.c(r3)     // Catch:{ all -> 0x0039 }
            com.google.android.gms.internal.measurement.M1.s(r1)     // Catch:{ all -> 0x0039 }
        L_0x0035:
            r2.a(r10)     // Catch:{ all -> 0x0039 }
            return
        L_0x0039:
            r10 = move-exception
            goto L_0x00be
        L_0x003c:
            java.lang.String r0 = "IABTCF_TCString"
            boolean r0 = java.util.Objects.equals(r11, r0)     // Catch:{ all -> 0x0039 }
            if (r0 == 0) goto L_0x00bd
            java.lang.String r10 = r10.getString(r11, r4)     // Catch:{ all -> 0x0039 }
            r2.l()     // Catch:{ all -> 0x0039 }
            java.lang.String r11 = r2.f4501l     // Catch:{ all -> 0x0039 }
            boolean r11 = java.util.Objects.equals(r10, r11)     // Catch:{ all -> 0x0039 }
            if (r11 != 0) goto L_0x0059
            r2.c(r3)     // Catch:{ all -> 0x0039 }
            com.google.android.gms.internal.measurement.M1.s(r1)     // Catch:{ all -> 0x0039 }
        L_0x0059:
            r2.h(r10)     // Catch:{ all -> 0x0039 }
            return
        L_0x005d:
            java.lang.String r1 = r10.getString(r0, r4)     // Catch:{ all -> 0x0039 }
            int r10 = r10.getInt(r6, r5)     // Catch:{ all -> 0x0039 }
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch:{ all -> 0x0039 }
            int r7 = r11.hashCode()     // Catch:{ all -> 0x0039 }
            r8 = -2004976699(0xffffffff887e7bc5, float:-7.6580835E-34)
            if (r7 == r8) goto L_0x0080
            r0 = -527267622(0xffffffffe09288da, float:-8.447143E19)
            if (r7 == r0) goto L_0x0078
            goto L_0x0088
        L_0x0078:
            boolean r11 = r11.equals(r6)
            if (r11 == 0) goto L_0x0088
            r11 = r3
            goto L_0x0089
        L_0x0080:
            boolean r11 = r11.equals(r0)
            if (r11 == 0) goto L_0x0088
            r11 = 0
            goto L_0x0089
        L_0x0088:
            r11 = r5
        L_0x0089:
            if (r11 == 0) goto L_0x00aa
            if (r11 == r3) goto L_0x008e
            goto L_0x00bd
        L_0x008e:
            com.google.android.gms.internal.ads.D7 r11 = com.google.android.gms.internal.ads.H7.f9844D0     // Catch:{ all -> 0x0039 }
            com.google.android.gms.internal.ads.F7 r0 = r2.f3038c     // Catch:{ all -> 0x0039 }
            java.lang.Object r11 = r0.a(r11)     // Catch:{ all -> 0x0039 }
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch:{ all -> 0x0039 }
            boolean r11 = r11.booleanValue()     // Catch:{ all -> 0x0039 }
            if (r11 == 0) goto L_0x00bd
            if (r10 == r5) goto L_0x00bd
            int r11 = r9.f12720e     // Catch:{ all -> 0x0039 }
            if (r11 == r10) goto L_0x00bd
            r9.f12720e = r10     // Catch:{ all -> 0x0039 }
            r9.a(r10, r1)     // Catch:{ all -> 0x0039 }
            return
        L_0x00aa:
            boolean r11 = r1.equals(r4)     // Catch:{ all -> 0x0039 }
            if (r11 != 0) goto L_0x00bd
            java.lang.String r11 = r9.f12719d     // Catch:{ all -> 0x0039 }
            boolean r11 = r11.equals(r1)     // Catch:{ all -> 0x0039 }
            if (r11 != 0) goto L_0x00bd
            r9.f12719d = r1     // Catch:{ all -> 0x0039 }
            r9.a(r10, r1)     // Catch:{ all -> 0x0039 }
        L_0x00bd:
            return
        L_0x00be:
            L1.m r11 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r11 = r11.f2714g
            java.lang.String r0 = "AdMobPlusIdlessListener.onSharedPreferenceChanged"
            r11.h(r0, r10)
            java.lang.String r11 = "onSharedPreferenceChanged, errorMessage = "
            P1.F.n(r11, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0856Xc.onSharedPreferenceChanged(android.content.SharedPreferences, java.lang.String):void");
    }
}
