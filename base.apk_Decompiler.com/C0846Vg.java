package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import N2.c;
import java.util.Collections;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.Vg  reason: case insensitive filesystem */
public final class C0846Vg {

    /* renamed from: a  reason: collision with root package name */
    public final Ul f12437a;

    /* renamed from: b  reason: collision with root package name */
    public final Dq f12438b;

    /* renamed from: c  reason: collision with root package name */
    public final C1438mr f12439c;

    /* renamed from: d  reason: collision with root package name */
    public final C0841Vb f12440d;

    /* renamed from: e  reason: collision with root package name */
    public final Fn f12441e;

    /* renamed from: f  reason: collision with root package name */
    public final C1167gi f12442f;

    /* renamed from: g  reason: collision with root package name */
    public C1964yq f12443g = null;

    /* renamed from: h  reason: collision with root package name */
    public final Kq f12444h;

    /* renamed from: i  reason: collision with root package name */
    public final C1428mh f12445i;
    public final C1838vw j;

    /* renamed from: k  reason: collision with root package name */
    public final C0995cm f12446k;

    /* renamed from: l  reason: collision with root package name */
    public final Tm f12447l;

    public C0846Vg(Ul ul, Dq dq, C1438mr mrVar, C0841Vb vb, Fn fn, C1167gi giVar, Kq kq, C1428mh mhVar, C1838vw vwVar, C0995cm cmVar, Tm tm) {
        this.f12437a = ul;
        this.f12438b = dq;
        this.f12439c = mrVar;
        this.f12440d = vb;
        this.f12441e = fn;
        this.f12442f = giVar;
        this.f12444h = kq;
        this.f12445i = mhVar;
        this.j = vwVar;
        this.f12446k = cmVar;
        this.f12447l = tm;
    }

    public final C1306jr a(c cVar) {
        C1498o6 o6 = this.f12439c.a(cVar, C1350kr.RENDERER).m(new X4(15, (Object) this)).o(this.f12441e);
        D7 d7 = H7.f10098q5;
        r rVar = r.f3035d;
        if (!((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            D7 d72 = H7.f10105r5;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            o6 = o6.s((long) ((Integer) rVar.f3038c.a(d72)).intValue());
        }
        return o6.a();
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0261  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01e1 A[Catch:{ all -> 0x022e, UnsupportedEncodingException | IllegalArgumentException -> 0x012a, all -> 0x00e2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01eb A[Catch:{ all -> 0x022e, UnsupportedEncodingException | IllegalArgumentException -> 0x012a, all -> 0x00e2 }] */
    public final com.google.android.gms.internal.ads.C1306jr b() {
        /*
            r16 = this;
            r1 = r16
            com.google.android.gms.internal.ads.Dq r0 = r1.f12438b
            M1.b1 r0 = r0.f9374d
            java.lang.String r2 = r0.f2943O
            if (r2 != 0) goto L_0x001a
            M1.N r0 = r0.f2938J
            if (r0 == 0) goto L_0x000f
            goto L_0x001a
        L_0x000f:
            com.google.android.gms.internal.ads.mh r0 = r1.f12445i
            com.google.android.gms.internal.ads.jr r0 = r0.b()
            com.google.android.gms.internal.ads.jr r0 = r1.c(r0)
            return r0
        L_0x001a:
            com.google.android.gms.internal.ads.mr r3 = r1.f12439c
            com.google.android.gms.internal.ads.Ul r2 = r1.f12437a
            com.google.android.gms.internal.ads.kr r4 = com.google.android.gms.internal.ads.C1350kr.PRELOADED_LOADER
            com.google.android.gms.internal.ads.Dq r0 = r2.f12288d
            M1.b1 r0 = r0.f9374d
            java.lang.String r5 = r0.f2943O
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L_0x0270
            java.lang.String r0 = com.google.android.gms.internal.ads.Ul.d(r5)
            com.google.android.gms.internal.ads.D7 r6 = com.google.android.gms.internal.ads.H7.K6
            M1.r r7 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r8 = r7.f3038c
            java.lang.Object r8 = r8.a(r6)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r9 = -1
            if (r8 == 0) goto L_0x0057
            boolean r8 = r0.isEmpty()
            if (r8 == 0) goto L_0x0057
            java.lang.String r0 = "&request_id="
            int r0 = r5.lastIndexOf(r0)
            if (r0 == r9) goto L_0x0059
            int r0 = r0 + 12
            java.lang.String r0 = r5.substring(r0)
        L_0x0057:
            r8 = r0
            goto L_0x005c
        L_0x0059:
            java.lang.String r0 = ""
            goto L_0x0057
        L_0x005c:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 == 0) goto L_0x0072
            com.google.android.gms.internal.ads.En r0 = new com.google.android.gms.internal.ads.En
            java.lang.String r2 = "Invalid ad string."
            r5 = 15
            r0.<init>((int) r5, (java.lang.String) r2)
            com.google.android.gms.internal.ads.qw r0 = com.google.android.gms.internal.ads.C7.o0(r0)
        L_0x006f:
            r8 = r0
            goto L_0x02e8
        L_0x0072:
            java.lang.Object r10 = r2.f12294k
            monitor-enter(r10)
            com.google.android.gms.internal.ads.pf r0 = r2.f12285a     // Catch:{ all -> 0x00e2 }
            com.google.android.gms.internal.ads.mD r0 = r0.f15857L     // Catch:{ all -> 0x00e2 }
            java.lang.Object r0 = r0.e()     // Catch:{ all -> 0x00e2 }
            r11 = r0
            W1.I r11 = (W1.I) r11     // Catch:{ all -> 0x00e2 }
            com.google.android.gms.internal.ads.Wk r0 = r2.f12293i     // Catch:{ all -> 0x00e2 }
            java.lang.String r12 = r11.a(r8, r0)     // Catch:{ all -> 0x00e2 }
            com.google.android.gms.internal.ads.F7 r0 = r7.f3038c     // Catch:{ all -> 0x00e2 }
            java.lang.Object r0 = r0.a(r6)     // Catch:{ all -> 0x00e2 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x00e2 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x00e2 }
            r13 = 0
            if (r0 == 0) goto L_0x0161
            com.google.android.gms.internal.ads.Wk r14 = r2.f12293i     // Catch:{ all -> 0x00e2 }
            boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch:{ all -> 0x00e2 }
            if (r0 != 0) goto L_0x0161
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0161 }
            r0.<init>(r12)     // Catch:{ JSONException -> 0x0161 }
            com.google.android.gms.internal.ads.D7 r15 = com.google.android.gms.internal.ads.H7.L6     // Catch:{ JSONException -> 0x0161 }
            com.google.android.gms.internal.ads.F7 r6 = r7.f3038c     // Catch:{ JSONException -> 0x0161 }
            java.lang.Object r6 = r6.a(r15)     // Catch:{ JSONException -> 0x0161 }
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ JSONException -> 0x0161 }
            boolean r6 = r6.booleanValue()     // Catch:{ JSONException -> 0x0161 }
            if (r6 == 0) goto L_0x00e5
            java.lang.String r6 = "extras"
            org.json.JSONObject r0 = r0.optJSONObject(r6)     // Catch:{ JSONException -> 0x0161 }
            if (r0 == 0) goto L_0x0161
            java.lang.String r6 = "query_info_type"
            java.lang.String r15 = ""
            java.lang.String r0 = r0.optString(r6, r15)     // Catch:{ JSONException -> 0x0161 }
            com.google.android.gms.internal.ads.D7 r6 = com.google.android.gms.internal.ads.H7.M6     // Catch:{ JSONException -> 0x0161 }
            com.google.android.gms.internal.ads.F7 r7 = r7.f3038c     // Catch:{ JSONException -> 0x0161 }
            java.lang.Object r6 = r7.a(r6)     // Catch:{ JSONException -> 0x0161 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ JSONException -> 0x0161 }
            java.lang.String r7 = ","
            java.lang.String[] r6 = r6.split(r7)     // Catch:{ JSONException -> 0x0161 }
            java.util.List r6 = java.util.Arrays.asList(r6)     // Catch:{ JSONException -> 0x0161 }
            java.lang.String r0 = com.google.android.gms.internal.measurement.E1.S(r0)     // Catch:{ JSONException -> 0x0161 }
            boolean r0 = r6.contains(r0)     // Catch:{ JSONException -> 0x0161 }
            if (r0 != 0) goto L_0x00f5
            goto L_0x0161
        L_0x00e2:
            r0 = move-exception
            goto L_0x026e
        L_0x00e5:
            java.lang.String r6 = "is_gbid"
            java.lang.String r0 = r0.optString(r6)     // Catch:{ JSONException -> 0x0161 }
            java.lang.String r6 = "true"
            boolean r0 = r0.equals(r6)     // Catch:{ JSONException -> 0x0161 }
            if (r0 != 0) goto L_0x00f5
            goto L_0x0161
        L_0x00f5:
            java.lang.String r0 = "&"
            int r0 = r5.lastIndexOf(r0)     // Catch:{ all -> 0x00e2 }
            if (r0 == r9) goto L_0x0102
            java.lang.String r0 = r5.substring(r13, r0)     // Catch:{ all -> 0x00e2 }
            goto L_0x0103
        L_0x0102:
            r0 = 0
        L_0x0103:
            boolean r6 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x00e2 }
            if (r6 == 0) goto L_0x010a
            goto L_0x0161
        L_0x010a:
            r6 = 11
            byte[] r6 = android.util.Base64.decode(r0, r6)     // Catch:{ UnsupportedEncodingException -> 0x012c, IllegalArgumentException -> 0x012a }
            java.lang.String r0 = "UTF-8"
            byte[] r7 = r8.getBytes(r0)     // Catch:{ UnsupportedEncodingException -> 0x012c, IllegalArgumentException -> 0x012a }
            boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch:{ UnsupportedEncodingException -> 0x012c, IllegalArgumentException -> 0x012a }
            if (r0 == 0) goto L_0x011e
        L_0x011c:
            r0 = 0
            goto L_0x0146
        L_0x011e:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x012e }
            r0.<init>(r12)     // Catch:{ JSONException -> 0x012e }
            java.lang.String r9 = "arek"
            java.lang.String r0 = r0.getString(r9)     // Catch:{ JSONException -> 0x012e }
            goto L_0x0146
        L_0x012a:
            r0 = move-exception
            goto L_0x014b
        L_0x012c:
            r0 = move-exception
            goto L_0x014b
        L_0x012e:
            r0 = move-exception
            java.lang.String r9 = r0.toString()     // Catch:{ UnsupportedEncodingException -> 0x012c, IllegalArgumentException -> 0x012a }
            java.lang.String r15 = "Failed to get key from QueryJSONMap"
            java.lang.String r9 = r15.concat(r9)     // Catch:{ UnsupportedEncodingException -> 0x012c, IllegalArgumentException -> 0x012a }
            P1.F.m(r9)     // Catch:{ UnsupportedEncodingException -> 0x012c, IllegalArgumentException -> 0x012a }
            L1.m r9 = L1.m.f2706B     // Catch:{ UnsupportedEncodingException -> 0x012c, IllegalArgumentException -> 0x012a }
            com.google.android.gms.internal.ads.xd r9 = r9.f2714g     // Catch:{ UnsupportedEncodingException -> 0x012c, IllegalArgumentException -> 0x012a }
            java.lang.String r15 = "CryptoUtils.getKeyFromQueryJsonMap"
            r9.h(r15, r0)     // Catch:{ UnsupportedEncodingException -> 0x012c, IllegalArgumentException -> 0x012a }
            goto L_0x011c
        L_0x0146:
            java.lang.String r5 = com.google.android.gms.internal.ads.Hq.a(r6, r7, r0, r14)     // Catch:{ UnsupportedEncodingException -> 0x012c, IllegalArgumentException -> 0x012a }
            goto L_0x0161
        L_0x014b:
            java.lang.String r6 = r0.toString()     // Catch:{ all -> 0x00e2 }
            java.lang.String r7 = "Failed to decode the adResponse. "
            java.lang.String r6 = r7.concat(r6)     // Catch:{ all -> 0x00e2 }
            P1.F.m(r6)     // Catch:{ all -> 0x00e2 }
            L1.m r6 = L1.m.f2706B     // Catch:{ all -> 0x00e2 }
            com.google.android.gms.internal.ads.xd r6 = r6.f2714g     // Catch:{ all -> 0x00e2 }
            java.lang.String r7 = "PreloadedLoader.decryptAdResponseIfNecessary"
            r6.h(r7, r0)     // Catch:{ all -> 0x00e2 }
        L_0x0161:
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x00e2 }
            if (r0 == 0) goto L_0x016b
            java.lang.String r0 = ""
        L_0x0169:
            r6 = r0
            goto L_0x017c
        L_0x016b:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0179 }
            r0.<init>(r5)     // Catch:{ JSONException -> 0x0179 }
            java.lang.String r6 = "render_id"
            java.lang.String r7 = ""
            java.lang.String r0 = r0.optString(r6, r7)     // Catch:{ all -> 0x00e2 }
            goto L_0x0169
        L_0x0179:
            java.lang.String r0 = ""
            goto L_0x0169
        L_0x017c:
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x00e2 }
            if (r0 != 0) goto L_0x01dd
            java.lang.String r7 = ""
            java.lang.String r0 = new java.lang.String     // Catch:{ IllegalArgumentException -> 0x0191 }
            byte[] r9 = android.util.Base64.decode(r6, r13)     // Catch:{ IllegalArgumentException -> 0x0191 }
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ IllegalArgumentException -> 0x0191 }
            r0.<init>(r9, r14)     // Catch:{ IllegalArgumentException -> 0x0191 }
            r7 = r0
            goto L_0x01a8
        L_0x0191:
            r0 = move-exception
            java.lang.String r9 = "Ad grouping: Has render_id, but not base64 encoded: "
            java.lang.String r14 = java.lang.String.valueOf(r6)     // Catch:{ all -> 0x00e2 }
            java.lang.String r9 = r9.concat(r14)     // Catch:{ all -> 0x00e2 }
            P1.F.m(r9)     // Catch:{ all -> 0x00e2 }
            L1.m r9 = L1.m.f2706B     // Catch:{ all -> 0x00e2 }
            com.google.android.gms.internal.ads.xd r9 = r9.f2714g     // Catch:{ all -> 0x00e2 }
            java.lang.String r14 = "PreloadedLoader.decodeRenderId"
            r9.h(r14, r0)     // Catch:{ all -> 0x00e2 }
        L_0x01a8:
            com.google.android.gms.internal.ads.Ot r0 = new com.google.android.gms.internal.ads.Ot     // Catch:{ all -> 0x00e2 }
            r9 = 58
            r0.<init>(r9)     // Catch:{ all -> 0x00e2 }
            com.google.android.gms.internal.ads.iq r0 = com.google.android.gms.internal.ads.C1262iq.d(r0)     // Catch:{ all -> 0x00e2 }
            java.util.List r0 = r0.g(r7)     // Catch:{ all -> 0x00e2 }
            int r7 = r0.size()     // Catch:{ all -> 0x00e2 }
            r9 = 2
            if (r7 != r9) goto L_0x01d0
            java.lang.Object r6 = r0.get(r13)     // Catch:{ all -> 0x00e2 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x00e2 }
            r7 = 1
            java.lang.Object r0 = r0.get(r7)     // Catch:{ all -> 0x00e2 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x00e2 }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ all -> 0x00e2 }
            goto L_0x01df
        L_0x01d0:
            java.lang.String r0 = "Ad grouping: Has render_id, but invalid format: "
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch:{ all -> 0x00e2 }
            java.lang.String r0 = r0.concat(r6)     // Catch:{ all -> 0x00e2 }
            P1.F.m(r0)     // Catch:{ all -> 0x00e2 }
        L_0x01dd:
            r0 = r13
            r6 = 0
        L_0x01df:
            if (r6 == 0) goto L_0x01eb
            android.util.Pair r7 = new android.util.Pair     // Catch:{ all -> 0x00e2 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x00e2 }
            r7.<init>(r6, r0)     // Catch:{ all -> 0x00e2 }
            goto L_0x01f6
        L_0x01eb:
            android.util.Pair r7 = new android.util.Pair     // Catch:{ all -> 0x00e2 }
            java.lang.String r0 = ""
            java.lang.Integer r6 = java.lang.Integer.valueOf(r13)     // Catch:{ all -> 0x00e2 }
            r7.<init>(r0, r6)     // Catch:{ all -> 0x00e2 }
        L_0x01f6:
            java.lang.Object r0 = r7.first     // Catch:{ all -> 0x00e2 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x00e2 }
            java.lang.Object r6 = r7.second     // Catch:{ all -> 0x00e2 }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ all -> 0x00e2 }
            int r6 = r6.intValue()     // Catch:{ all -> 0x00e2 }
            boolean r7 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x00e2 }
            if (r7 != 0) goto L_0x0252
            if (r6 <= 0) goto L_0x0252
            monitor-enter(r11)     // Catch:{ all -> 0x00e2 }
            java.util.Map r7 = r11.f6255e     // Catch:{ all -> 0x022e }
            java.lang.Object r7 = r7.get(r8)     // Catch:{ all -> 0x022e }
            W1.H r7 = (W1.H) r7     // Catch:{ all -> 0x022e }
            if (r7 == 0) goto L_0x0230
            java.util.HashSet r7 = r7.f6250c     // Catch:{ all -> 0x022e }
            boolean r7 = r7.contains(r0)     // Catch:{ all -> 0x022e }
            if (r7 == 0) goto L_0x0230
            monitor-exit(r11)     // Catch:{ all -> 0x00e2 }
            com.google.android.gms.internal.ads.En r0 = new com.google.android.gms.internal.ads.En     // Catch:{ all -> 0x00e2 }
            java.lang.String r2 = "The ad has already been shown."
            r5 = 10
            r0.<init>((int) r5, (java.lang.String) r2)     // Catch:{ all -> 0x00e2 }
            com.google.android.gms.internal.ads.qw r0 = com.google.android.gms.internal.ads.C7.o0(r0)     // Catch:{ all -> 0x00e2 }
            monitor-exit(r10)     // Catch:{ all -> 0x00e2 }
            goto L_0x006f
        L_0x022e:
            r0 = move-exception
            goto L_0x0250
        L_0x0230:
            monitor-exit(r11)     // Catch:{ all -> 0x00e2 }
            monitor-enter(r11)     // Catch:{ all -> 0x00e2 }
            java.util.Map r7 = r11.f6255e     // Catch:{ all -> 0x024d }
            java.lang.Object r7 = r7.get(r8)     // Catch:{ all -> 0x024d }
            W1.H r7 = (W1.H) r7     // Catch:{ all -> 0x024d }
            if (r7 == 0) goto L_0x024b
            java.util.HashSet r9 = r7.f6250c     // Catch:{ all -> 0x024d }
            r9.add(r0)     // Catch:{ all -> 0x024d }
            java.util.HashSet r0 = r7.f6250c     // Catch:{ all -> 0x024d }
            int r0 = r0.size()     // Catch:{ all -> 0x024d }
            if (r0 >= r6) goto L_0x024b
            monitor-exit(r11)     // Catch:{ all -> 0x00e2 }
            goto L_0x0259
        L_0x024b:
            monitor-exit(r11)     // Catch:{ all -> 0x00e2 }
            goto L_0x0252
        L_0x024d:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x024d }
            throw r0     // Catch:{ all -> 0x00e2 }
        L_0x0250:
            monitor-exit(r11)     // Catch:{ all -> 0x022e }
            throw r0     // Catch:{ all -> 0x00e2 }
        L_0x0252:
            monitor-enter(r11)     // Catch:{ all -> 0x00e2 }
            java.util.Map r0 = r11.f6255e     // Catch:{ all -> 0x026b }
            r0.remove(r8)     // Catch:{ all -> 0x026b }
            monitor-exit(r11)     // Catch:{ all -> 0x00e2 }
        L_0x0259:
            monitor-exit(r10)     // Catch:{ all -> 0x00e2 }
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            if (r0 == 0) goto L_0x0261
            goto L_0x0270
        L_0x0261:
            java.lang.String r0 = r2.b(r12)
            com.google.android.gms.internal.ads.Sv r0 = r2.a(r5, r0)
            goto L_0x006f
        L_0x026b:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x026b }
            throw r0     // Catch:{ all -> 0x00e2 }
        L_0x026e:
            monitor-exit(r10)     // Catch:{ all -> 0x00e2 }
            throw r0
        L_0x0270:
            com.google.android.gms.internal.ads.Dq r0 = r2.f12288d
            M1.b1 r0 = r0.f9374d
            M1.N r0 = r0.f2938J
            if (r0 == 0) goto L_0x02d9
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.C6
            M1.r r6 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L_0x028b
            goto L_0x02bd
        L_0x028b:
            java.lang.String r5 = r0.f2907r
            java.lang.String r6 = r0.f2908s
            java.lang.String r5 = com.google.android.gms.internal.ads.Ul.d(r5)
            java.lang.String r6 = com.google.android.gms.internal.ads.Ul.d(r6)
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L_0x02ce
            boolean r6 = r5.equals(r6)
            if (r6 == 0) goto L_0x02ce
            com.google.android.gms.internal.ads.pf r6 = r2.f12285a
            com.google.android.gms.internal.ads.mD r6 = r6.f15857L
            java.lang.Object r6 = r6.e()
            W1.I r6 = (W1.I) r6
            monitor-enter(r6)
            java.util.Map r7 = r6.f6255e     // Catch:{ all -> 0x02cb }
            r7.remove(r5)     // Catch:{ all -> 0x02cb }
            monitor-exit(r6)
            com.google.android.gms.internal.ads.Wk r6 = r2.f12293i
            java.util.concurrent.ConcurrentHashMap r6 = r6.f12631a
            java.lang.String r7 = "request_id"
            r6.put(r7, r5)
        L_0x02bd:
            java.lang.String r5 = r0.f2907r
            java.lang.String r0 = r0.f2908s
            java.lang.String r0 = r2.b(r0)
            com.google.android.gms.internal.ads.Sv r0 = r2.a(r5, r0)
            goto L_0x006f
        L_0x02cb:
            r0 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x02cb }
            throw r0
        L_0x02ce:
            com.google.android.gms.internal.ads.Wk r0 = r2.f12293i
            java.util.concurrent.ConcurrentHashMap r0 = r0.f12631a
            java.lang.String r2 = "ridmm"
            java.lang.String r5 = "true"
            r0.put(r2, r5)
        L_0x02d9:
            com.google.android.gms.internal.ads.En r0 = new com.google.android.gms.internal.ads.En
            java.lang.String r2 = "Mismatch request IDs."
            r5 = 14
            r0.<init>((int) r5, (java.lang.String) r2)
            com.google.android.gms.internal.ads.qw r0 = com.google.android.gms.internal.ads.C7.o0(r0)
            goto L_0x006f
        L_0x02e8:
            com.google.android.gms.internal.ads.o6 r2 = new com.google.android.gms.internal.ads.o6
            com.google.android.gms.internal.ads.rw r6 = com.google.android.gms.internal.ads.C1438mr.f15306d
            java.util.List r7 = java.util.Collections.EMPTY_LIST
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.google.android.gms.internal.ads.jr r0 = r2.a()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0846Vg.b():com.google.android.gms.internal.ads.jr");
    }

    public final C1306jr c(c cVar) {
        C1964yq yqVar = this.f12443g;
        if (yqVar != null) {
            return new C1498o6(this.f12439c, C1350kr.SERVER_TRANSACTION, (String) null, C1438mr.f15306d, Collections.EMPTY_LIST, C7.t0(yqVar)).a();
        }
        C1498o6 o6Var = m.f2706B.f2716i;
        o6Var.getClass();
        D7 d7 = H7.f10055j4;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            synchronized (o6Var.f15508t) {
                try {
                    o6Var.w();
                    ScheduledFuture scheduledFuture = (ScheduledFuture) o6Var.f15506r;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    o6Var.f15506r = C0724Ed.f9484d.schedule((O4) o6Var.f15507s, ((Long) rVar.f3038c.a(H7.f10060k4)).longValue(), TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f12439c.a(cVar, C1350kr.SERVER_TRANSACTION).o(new M9(4, (Object) this.f12446k)).a();
    }
}
