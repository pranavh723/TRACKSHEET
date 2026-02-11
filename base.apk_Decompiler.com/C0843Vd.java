package com.google.android.gms.internal.ads;

import M1.r;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Vd  reason: case insensitive filesystem */
public final class C0843Vd {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f12415a;

    /* renamed from: b  reason: collision with root package name */
    public final int f12416b;

    /* renamed from: c  reason: collision with root package name */
    public final int f12417c;

    /* renamed from: d  reason: collision with root package name */
    public final int f12418d;

    /* renamed from: e  reason: collision with root package name */
    public final int f12419e;

    /* renamed from: f  reason: collision with root package name */
    public final int f12420f;

    /* renamed from: g  reason: collision with root package name */
    public final int f12421g;

    /* renamed from: h  reason: collision with root package name */
    public final int f12422h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f12423i;
    public final boolean j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f12424k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f12425l;

    /* renamed from: m  reason: collision with root package name */
    public final long f12426m;

    /* renamed from: n  reason: collision with root package name */
    public final long f12427n;

    /* JADX WARNING: Removed duplicated region for block: B:14:0x00a5 A[SYNTHETIC, Splitter:B:14:0x00a5] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00c0 A[SYNTHETIC, Splitter:B:20:0x00c0] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0843Vd(java.lang.String r4) {
        /*
            r3 = this;
            r3.<init>()
            r0 = 0
            if (r4 == 0) goto L_0x000c
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x000c }
            r1.<init>(r4)     // Catch:{ JSONException -> 0x000c }
            r0 = r1
        L_0x000c:
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f9914O
            java.lang.String r1 = "aggressive_media_codec_release"
            boolean r4 = a(r0, r1, r4)
            r3.f12415a = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10044i
            java.lang.String r1 = "byte_buffer_precache_limit"
            int r4 = b(r0, r1, r4)
            r3.f12416b = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10106s
            java.lang.String r1 = "exo_cache_buffer_size"
            int r4 = b(r0, r1, r4)
            r3.f12417c = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10017e
            java.lang.String r1 = "exo_connect_timeout_millis"
            int r4 = b(r0, r1, r4)
            r3.f12418d = r4
            java.lang.String r4 = "exo_player_version"
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f10010d
            if (r0 == 0) goto L_0x003e
            r0.getString(r4)     // Catch:{ JSONException -> 0x003e }
            goto L_0x0048
        L_0x003e:
            M1.r r4 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c
            java.lang.Object r4 = r4.a(r1)
            java.lang.String r4 = (java.lang.String) r4
        L_0x0048:
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10023f
            java.lang.String r1 = "exo_read_timeout_millis"
            int r4 = b(r0, r1, r4)
            r3.f12419e = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10030g
            java.lang.String r1 = "load_check_interval_bytes"
            int r4 = b(r0, r1, r4)
            r3.f12420f = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10037h
            java.lang.String r1 = "player_precache_limit"
            int r4 = b(r0, r1, r4)
            r3.f12421g = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.j
            java.lang.String r1 = "socket_receive_buffer_size"
            int r4 = b(r0, r1, r4)
            r3.f12422h = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10066l4
            java.lang.String r1 = "use_cache_data_source"
            boolean r4 = a(r0, r1, r4)
            r3.f12423i = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10056k
            java.lang.String r1 = "min_retry_count"
            b(r0, r1, r4)
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10067m
            java.lang.String r1 = "treat_load_exception_as_non_fatal"
            boolean r4 = a(r0, r1, r4)
            r3.j = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f9949T1
            java.lang.String r1 = "enable_multiple_video_playback"
            boolean r4 = a(r0, r1, r4)
            r3.f12424k = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f9962V1
            java.lang.String r1 = "use_range_http_data_source"
            boolean r4 = a(r0, r1, r4)
            r3.f12425l = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f9969W1
            java.lang.String r1 = "range_http_data_source_high_water_mark"
            if (r0 == 0) goto L_0x00aa
            long r1 = r0.getLong(r1)     // Catch:{ JSONException -> 0x00aa }
            goto L_0x00b8
        L_0x00aa:
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r4 = r1.a(r4)
            java.lang.Long r4 = (java.lang.Long) r4
            long r1 = r4.longValue()
        L_0x00b8:
            r3.f12426m = r1
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.X1
            java.lang.String r1 = "range_http_data_source_low_water_mark"
            if (r0 == 0) goto L_0x00c5
            long r0 = r0.getLong(r1)     // Catch:{ JSONException -> 0x00c5 }
            goto L_0x00d3
        L_0x00c5:
            M1.r r0 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c
            java.lang.Object r4 = r0.a(r4)
            java.lang.Long r4 = (java.lang.Long) r4
            long r0 = r4.longValue()
        L_0x00d3:
            r3.f12427n = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0843Vd.<init>(java.lang.String):void");
    }

    public static final boolean a(JSONObject jSONObject, String str, D7 d7) {
        boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(d7)).booleanValue();
        if (jSONObject != null) {
            try {
                return jSONObject.getBoolean(str);
            } catch (JSONException unused) {
            }
        }
        return booleanValue;
    }

    public static final int b(JSONObject jSONObject, String str, D7 d7) {
        if (jSONObject != null) {
            try {
                return jSONObject.getInt(str);
            } catch (JSONException unused) {
            }
        }
        return ((Integer) r.f3035d.f3038c.a(d7)).intValue();
    }
}
