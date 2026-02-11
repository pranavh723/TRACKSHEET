package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.vb  reason: case insensitive filesystem */
public final class C1817vb extends C0841Vb {

    /* renamed from: A  reason: collision with root package name */
    public final String f17203A = y("summary");

    /* renamed from: B  reason: collision with root package name */
    public final String f17204B;

    /* renamed from: v  reason: collision with root package name */
    public final Map f17205v;

    /* renamed from: w  reason: collision with root package name */
    public final Activity f17206w;

    /* renamed from: x  reason: collision with root package name */
    public final String f17207x = y("description");

    /* renamed from: y  reason: collision with root package name */
    public final long f17208y;

    /* renamed from: z  reason: collision with root package name */
    public final long f17209z;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0041 A[SYNTHETIC, Splitter:B:8:0x0041] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1817vb(com.google.android.gms.internal.ads.C0767Ke r3, java.util.Map r4) {
        /*
            r2 = this;
            java.lang.String r0 = "createCalendarEvent"
            r1 = 9
            r2.<init>(r1, r3, r0)
            r2.f17205v = r4
            android.app.Activity r3 = r3.d()
            r2.f17206w = r3
            java.lang.String r3 = "description"
            java.lang.String r3 = r2.y(r3)
            r2.f17207x = r3
            java.lang.String r3 = "summary"
            java.lang.String r3 = r2.y(r3)
            r2.f17203A = r3
            java.lang.String r3 = "start_ticks"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            r0 = -1
            if (r3 != 0) goto L_0x002c
            goto L_0x0031
        L_0x002c:
            long r3 = java.lang.Long.parseLong(r3)     // Catch:{ NumberFormatException -> 0x0031 }
            goto L_0x0032
        L_0x0031:
            r3 = r0
        L_0x0032:
            r2.f17208y = r3
            java.util.Map r3 = r2.f17205v
            java.lang.String r4 = "end_ticks"
            java.lang.Object r3 = r3.get(r4)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L_0x0041
            goto L_0x0045
        L_0x0041:
            long r0 = java.lang.Long.parseLong(r3)     // Catch:{ NumberFormatException -> 0x0045 }
        L_0x0045:
            r2.f17209z = r0
            java.lang.String r3 = "location"
            java.lang.String r3 = r2.y(r3)
            r2.f17204B = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1817vb.<init>(com.google.android.gms.internal.ads.Ke, java.util.Map):void");
    }

    public final String y(String str) {
        Map map = this.f17205v;
        if (TextUtils.isEmpty((CharSequence) map.get(str))) {
            return "";
        }
        return (String) map.get(str);
    }
}
