package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.uq  reason: case insensitive filesystem */
public final class C1788uq {

    /* renamed from: a  reason: collision with root package name */
    public final List f17076a;

    /* renamed from: b  reason: collision with root package name */
    public final String f17077b;

    /* renamed from: c  reason: collision with root package name */
    public final int f17078c;

    /* renamed from: d  reason: collision with root package name */
    public final int f17079d;

    /* renamed from: e  reason: collision with root package name */
    public final String f17080e;

    /* renamed from: f  reason: collision with root package name */
    public final int f17081f;

    /* renamed from: g  reason: collision with root package name */
    public final long f17082g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f17083h;

    /* renamed from: i  reason: collision with root package name */
    public final String f17084i;
    public final C1356kx j;

    /* renamed from: k  reason: collision with root package name */
    public final Bundle f17085k;

    /* renamed from: l  reason: collision with root package name */
    public final String f17086l;

    /* renamed from: m  reason: collision with root package name */
    public final String f17087m;

    /* renamed from: n  reason: collision with root package name */
    public final String f17088n;

    /* renamed from: o  reason: collision with root package name */
    public final JSONObject f17089o;

    /* renamed from: p  reason: collision with root package name */
    public final JSONObject f17090p;

    /* renamed from: q  reason: collision with root package name */
    public final String f17091q;

    /* renamed from: r  reason: collision with root package name */
    public final int f17092r;

    /* renamed from: s  reason: collision with root package name */
    public final long f17093s;

    /* renamed from: t  reason: collision with root package name */
    public final long f17094t;

    /* JADX WARNING: Removed duplicated region for block: B:50:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0120  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1788uq(android.util.JsonReader r42) {
        /*
            r41 = this;
            r0 = r41
            r0.<init>()
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            r42.beginObject()
            java.lang.String r8 = ""
            r10 = 0
            r22 = r8
            r23 = r22
            r26 = r23
            r27 = r26
            r28 = r27
            r29 = r28
            r30 = r29
            r19 = r10
            r5 = -1
            r9 = 0
            r11 = -1
            r14 = 0
            r15 = -1
            r16 = 1
            r17 = 0
            r20 = -1
            r24 = 0
            r25 = 0
        L_0x003e:
            boolean r31 = r42.hasNext()
            if (r31 == 0) goto L_0x029a
            java.lang.String r13 = r42.nextName()
            java.lang.String r7 = "nofill_urls"
            boolean r7 = java.util.Objects.equals(r13, r7)
            if (r7 == 0) goto L_0x0059
            java.util.ArrayList r1 = com.google.android.gms.internal.measurement.C2051g2.z(r42)
        L_0x0054:
            r32 = r8
        L_0x0056:
            r8 = 1
            goto L_0x0296
        L_0x0059:
            java.lang.String r7 = "refresh_interval"
            boolean r7 = r7.equals(r13)
            if (r7 == 0) goto L_0x0066
            int r14 = r42.nextInt()
            goto L_0x0054
        L_0x0066:
            java.lang.String r7 = "refresh_load_delay_time_interval"
            boolean r7 = java.util.Objects.equals(r13, r7)
            if (r7 == 0) goto L_0x0073
            int r15 = r42.nextInt()
            goto L_0x0054
        L_0x0073:
            java.lang.String r7 = "gws_query_id"
            boolean r7 = r7.equals(r13)
            if (r7 == 0) goto L_0x0080
            java.lang.String r22 = r42.nextString()
            goto L_0x0054
        L_0x0080:
            java.lang.String r7 = "analytics_query_ad_event_id"
            boolean r7 = r7.equals(r13)
            if (r7 == 0) goto L_0x008d
            java.lang.String r23 = r42.nextString()
            goto L_0x0054
        L_0x008d:
            java.lang.String r7 = "is_idless"
            boolean r7 = r7.equals(r13)
            if (r7 == 0) goto L_0x009a
            boolean r25 = r42.nextBoolean()
            goto L_0x0054
        L_0x009a:
            java.lang.String r7 = "response_code"
            boolean r7 = r7.equals(r13)
            if (r7 == 0) goto L_0x00a7
            int r24 = r42.nextInt()
            goto L_0x0054
        L_0x00a7:
            java.lang.String r7 = "latency"
            boolean r7 = r7.equals(r13)
            if (r7 == 0) goto L_0x00b4
            long r9 = r42.nextLong()
            goto L_0x0054
        L_0x00b4:
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.Z7
            r32 = r8
            M1.r r8 = M1.r.f3035d
            r33 = r5
            com.google.android.gms.internal.ads.F7 r5 = r8.f3038c
            java.lang.Object r5 = r5.a(r7)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x012f
            java.lang.String r5 = "public_error"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x012f
            android.util.JsonToken r5 = r42.peek()
            android.util.JsonToken r6 = android.util.JsonToken.BEGIN_OBJECT
            if (r5 != r6) goto L_0x012f
            com.google.android.gms.internal.ads.kx r5 = new com.google.android.gms.internal.ads.kx
            r5.<init>()
            r42.beginObject()
            r6 = r32
        L_0x00e4:
            boolean r7 = r42.hasNext()
            if (r7 == 0) goto L_0x0124
            java.lang.String r7 = r42.nextName()
            int r8 = r7.hashCode()
            r13 = -1724546052(0xffffffff993583fc, float:-9.384135E-24)
            if (r8 == r13) goto L_0x0107
            r13 = 3059181(0x2eaded, float:4.286826E-39)
            if (r8 == r13) goto L_0x00fd
            goto L_0x0111
        L_0x00fd:
            java.lang.String r8 = "code"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x0111
            r7 = 0
            goto L_0x0112
        L_0x0107:
            java.lang.String r8 = "description"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x0111
            r7 = 1
            goto L_0x0112
        L_0x0111:
            r7 = -1
        L_0x0112:
            if (r7 == 0) goto L_0x0120
            r8 = 1
            if (r7 == r8) goto L_0x011b
            r42.skipValue()
            goto L_0x00e4
        L_0x011b:
            java.lang.String r6 = r42.nextString()
            goto L_0x00e4
        L_0x0120:
            r42.nextInt()
            goto L_0x00e4
        L_0x0124:
            r42.endObject()
            r5.f14923s = r6
            r19 = r5
        L_0x012b:
            r5 = r33
            goto L_0x0056
        L_0x012f:
            java.lang.String r5 = "bidding_data"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x013c
            java.lang.String r26 = r42.nextString()
            goto L_0x012b
        L_0x013c:
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.ea
            com.google.android.gms.internal.ads.F7 r6 = r8.f3038c
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x015a
            java.lang.String r5 = "topics_should_record_observation"
            boolean r5 = java.util.Objects.equals(r13, r5)
            if (r5 == 0) goto L_0x015a
            r42.nextBoolean()
        L_0x0157:
            r8 = 1
            goto L_0x0218
        L_0x015a:
            java.lang.String r5 = "adapter_response_replacement_key"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x0167
            java.lang.String r30 = r42.nextString()
            goto L_0x012b
        L_0x0167:
            java.lang.String r5 = "response_info_extras"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x0191
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.x6
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x018d
            org.json.JSONObject r5 = com.google.android.gms.internal.measurement.C2051g2.C(r42)     // Catch:{ IOException | JSONException -> 0x0157, IllegalStateException -> 0x0189 }
            android.os.Bundle r5 = com.google.android.gms.internal.measurement.C2051g2.w(r5)     // Catch:{ IOException | JSONException -> 0x0157, IllegalStateException -> 0x0189 }
            if (r5 == 0) goto L_0x012b
            r2 = r5
            goto L_0x012b
        L_0x0189:
            r42.skipValue()
            goto L_0x0157
        L_0x018d:
            r42.skipValue()
            goto L_0x0157
        L_0x0191:
            java.lang.String r5 = "adRequestPostBody"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x01b1
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.Z8
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x01ad
            java.lang.String r28 = r42.nextString()
            goto L_0x012b
        L_0x01ad:
            r42.skipValue()
            goto L_0x0157
        L_0x01b1:
            java.lang.String r5 = "adRequestUrl"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x01d1
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.Z8
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x01cd
            java.lang.String r27 = r42.nextString()
            goto L_0x012b
        L_0x01cd:
            r42.skipValue()
            goto L_0x0157
        L_0x01d1:
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.a9
            java.lang.Object r7 = r6.a(r5)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x01ed
            java.lang.String r7 = "adResponseBody"
            boolean r7 = java.util.Objects.equals(r13, r7)
            if (r7 == 0) goto L_0x01ed
            java.lang.String r29 = r42.nextString()
            goto L_0x012b
        L_0x01ed:
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x0207
            java.lang.String r5 = "adResponseHeaders"
            boolean r5 = java.util.Objects.equals(r13, r5)
            if (r5 == 0) goto L_0x0207
            org.json.JSONObject r3 = com.google.android.gms.internal.measurement.C2051g2.C(r42)
            goto L_0x012b
        L_0x0207:
            java.lang.String r5 = "max_parallel_renderers"
            boolean r5 = java.util.Objects.equals(r13, r5)
            if (r5 == 0) goto L_0x021c
            int r5 = r42.nextInt()
            r8 = 1
            int r16 = java.lang.Math.max(r8, r5)
        L_0x0218:
            r5 = r33
            goto L_0x0296
        L_0x021c:
            r8 = 1
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.h9
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x0238
            java.lang.String r5 = "inspector_ad_transaction_extras"
            boolean r5 = java.util.Objects.equals(r13, r5)
            if (r5 == 0) goto L_0x0238
            org.json.JSONObject r4 = com.google.android.gms.internal.measurement.C2051g2.C(r42)
            goto L_0x0218
        L_0x0238:
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10033g2
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x0292
            java.lang.String r5 = "latency_extras"
            boolean r5 = java.util.Objects.equals(r13, r5)
            if (r5 == 0) goto L_0x0292
            org.json.JSONObject r5 = com.google.android.gms.internal.measurement.C2051g2.C(r42)     // Catch:{ IOException | JSONException -> 0x0218, IllegalStateException -> 0x028e }
            android.os.Bundle r5 = com.google.android.gms.internal.measurement.C2051g2.w(r5)     // Catch:{ IOException | JSONException -> 0x0218, IllegalStateException -> 0x028e }
            if (r5 == 0) goto L_0x0218
            java.lang.String r6 = "start_time"
            double r6 = r5.getDouble(r6)     // Catch:{ IOException | JSONException -> 0x0218, IllegalStateException -> 0x028e }
            r11 = 4890909195324358656(0x43e0000000000000, double:9.223372036854776E18)
            int r13 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            r35 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            if (r13 > 0) goto L_0x026d
            int r13 = (r6 > r35 ? 1 : (r6 == r35 ? 0 : -1))
            if (r13 >= 0) goto L_0x026b
            goto L_0x026d
        L_0x026b:
            long r6 = (long) r6
            goto L_0x026f
        L_0x026d:
            r6 = r20
        L_0x026f:
            java.lang.String r13 = "end_time"
            r37 = r11
            double r11 = r5.getDouble(r13)     // Catch:{ IOException | JSONException -> 0x028c, IllegalStateException -> 0x028a }
            int r5 = (r11 > r37 ? 1 : (r11 == r37 ? 0 : -1))
            if (r5 > 0) goto L_0x0282
            int r5 = (r11 > r35 ? 1 : (r11 == r35 ? 0 : -1))
            if (r5 >= 0) goto L_0x0280
            goto L_0x0282
        L_0x0280:
            long r11 = (long) r11
            goto L_0x0284
        L_0x0282:
            r11 = r20
        L_0x0284:
            r39 = r11
            r11 = r6
            r5 = r39
            goto L_0x0296
        L_0x028a:
            r11 = r6
            goto L_0x028e
        L_0x028c:
            r11 = r6
            goto L_0x0218
        L_0x028e:
            r42.skipValue()
            goto L_0x0218
        L_0x0292:
            r42.skipValue()
            goto L_0x0218
        L_0x0296:
            r8 = r32
            goto L_0x003e
        L_0x029a:
            r33 = r5
            r42.endObject()
            r0.f17076a = r1
            r0.f17078c = r14
            com.google.android.gms.internal.ads.J3 r1 = com.google.android.gms.internal.ads.C1544p8.f15761c
            java.lang.Object r1 = r1.p()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x02b7
            r1 = -1
            r0.f17079d = r1
        L_0x02b4:
            r8 = r22
            goto L_0x02d7
        L_0x02b7:
            com.google.android.gms.internal.ads.J3 r1 = com.google.android.gms.internal.ads.C0884a8.f13198a
            java.lang.Object r5 = r1.p()
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            int r5 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            if (r5 <= 0) goto L_0x02d4
            java.lang.Object r1 = r1.p()
            java.lang.Long r1 = (java.lang.Long) r1
            int r1 = r1.intValue()
            r0.f17079d = r1
            goto L_0x02b4
        L_0x02d4:
            r0.f17079d = r15
            goto L_0x02b4
        L_0x02d7:
            r0.f17077b = r8
            r8 = r23
            r0.f17080e = r8
            r1 = r24
            r0.f17081f = r1
            r0.f17082g = r9
            r10 = r19
            r0.j = r10
            r9 = r25
            r0.f17083h = r9
            r8 = r26
            r0.f17084i = r8
            r0.f17085k = r2
            r8 = r27
            r0.f17086l = r8
            r8 = r28
            r0.f17087m = r8
            r8 = r29
            r0.f17088n = r8
            r0.f17089o = r3
            r0.f17090p = r4
            r8 = r30
            r0.f17091q = r8
            com.google.android.gms.internal.ads.J3 r1 = com.google.android.gms.internal.ads.C1456n8.f15341a
            java.lang.Object r2 = r1.p()
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 <= 0) goto L_0x031f
            java.lang.Object r1 = r1.p()
            java.lang.Long r1 = (java.lang.Long) r1
            int r16 = r1.intValue()
        L_0x031f:
            r1 = r16
            r0.f17092r = r1
            r0.f17093s = r11
            r5 = r33
            r0.f17094t = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1788uq.<init>(android.util.JsonReader):void");
    }
}
