package com.google.android.gms.internal.ads;

import N2.c;

/* renamed from: com.google.android.gms.internal.ads.sn  reason: case insensitive filesystem */
public final class C1697sn implements Om {

    /* renamed from: a  reason: collision with root package name */
    public final C1514of f16556a;

    /* renamed from: b  reason: collision with root package name */
    public final C0710Cd f16557b;

    /* renamed from: c  reason: collision with root package name */
    public final Kq f16558c;

    /* renamed from: d  reason: collision with root package name */
    public final Mq f16559d;

    /* renamed from: e  reason: collision with root package name */
    public final C1694sk f16560e;

    /* renamed from: f  reason: collision with root package name */
    public final Wk f16561f;

    public C1697sn(C1514of ofVar, C0710Cd cd, Kq kq, Mq mq, C1694sk skVar, Wk wk) {
        this.f16556a = ofVar;
        this.f16557b = cd;
        this.f16558c = kq;
        this.f16559d = mq;
        this.f16560e = skVar;
        this.f16561f = wk;
    }

    public final c a(C1964yq yqVar, C1700sq sqVar) {
        c a6 = this.f16559d.a();
        C0693Aa aa = new C0693Aa(11, this, sqVar);
        C0710Cd cd = this.f16557b;
        return C7.E0(C7.E0(a6, aa, cd), new C0818Rg(this, yqVar, sqVar, 7), cd);
    }

    public final boolean b(C1964yq yqVar, C1700sq sqVar) {
        C1876wq wqVar = sqVar.f16628s;
        if (wqVar == null || wqVar.f17436c == null) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: com.google.android.gms.internal.ads.rw} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: N2.c[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v24, resolved type: com.google.android.gms.internal.ads.Fd} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v29, resolved type: com.google.android.gms.internal.ads.rw} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v30, resolved type: com.google.android.gms.internal.ads.rw} */
    /* JADX WARNING: type inference failed for: r4v3 */
    /* JADX WARNING: type inference failed for: r2v10, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv] */
    /* JADX WARNING: type inference failed for: r2v11, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv] */
    /* JADX WARNING: type inference failed for: r4v6 */
    /* JADX WARNING: type inference failed for: r4v20 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0368  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x036b  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x026a A[EDGE_INSN: B:129:0x026a->B:73:0x026a ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x019f  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x023b  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0273  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x02c6  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02cf  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.C1267iw c(com.google.android.gms.internal.ads.C1964yq r28, com.google.android.gms.internal.ads.C1700sq r29, org.json.JSONObject r30) {
        /*
            r27 = this;
            r1 = r27
            r4 = r28
            r5 = r29
            r0 = r30
            r13 = 0
            r14 = 1
            com.google.android.gms.internal.ads.D7 r6 = com.google.android.gms.internal.ads.H7.f10040h2
            M1.r r7 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r8 = r7.f3038c
            java.lang.Object r6 = r8.a(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L_0x0029
            com.google.android.gms.internal.ads.Wk r6 = r1.f16561f
            android.os.Bundle r6 = r6.f12634d
            L1.m r8 = L1.m.f2706B
            m2.a r8 = r8.j
            java.lang.String r9 = "rendering-webview-creation-start"
            A.d.p(r8, r6, r9)
        L_0x0029:
            com.google.android.gms.internal.ads.Mq r6 = r1.f16559d
            N2.c r18 = r6.a()
            com.google.android.gms.internal.ads.Kq r15 = r1.f16558c
            com.google.android.gms.internal.ads.kh r6 = new com.google.android.gms.internal.ads.kh
            r6.<init>(r4, r5, r0, r14)
            java.lang.Object r8 = r15.f10598s
            com.google.android.gms.internal.ads.Cd r8 = (com.google.android.gms.internal.ads.C0710Cd) r8
            N2.c r6 = r8.b(r6)
            java.lang.Object r9 = r15.f10599t
            com.google.android.gms.internal.ads.Tj r9 = (com.google.android.gms.internal.ads.Tj) r9
            java.lang.String r10 = "images"
            org.json.JSONArray r11 = r0.optJSONArray(r10)
            com.google.android.gms.internal.ads.D8 r12 = r9.f11997h
            boolean r2 = r12.f9304s
            boolean r3 = r12.f9306u
            N2.c r2 = r9.b(r11, r2, r3)
            com.google.android.gms.internal.ads.cd r3 = r4.f17901b
            com.google.android.gms.internal.ads.D7 r11 = com.google.android.gms.internal.ads.H7.K9
            com.google.android.gms.internal.ads.F7 r7 = r7.f3038c
            java.lang.Object r11 = r7.a(r11)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            java.lang.String r14 = "html"
            if (r11 != 0) goto L_0x0074
            com.google.android.gms.internal.ads.rw r3 = com.google.android.gms.internal.ads.C1662rw.f16339s
        L_0x0068:
            r21 = r2
            r22 = r6
            r2 = r7
            r20 = r8
            r6 = r9
            r13 = r10
            r1 = r12
            goto L_0x011e
        L_0x0074:
            org.json.JSONArray r11 = r0.optJSONArray(r10)
            if (r11 == 0) goto L_0x0080
            int r19 = r11.length()
            if (r19 > 0) goto L_0x008c
        L_0x0080:
            r21 = r2
            r22 = r6
            r2 = r7
            r20 = r8
            r6 = r9
            r13 = r10
            r1 = r12
            goto L_0x011c
        L_0x008c:
            org.json.JSONObject r11 = r11.optJSONObject(r13)
            if (r11 != 0) goto L_0x0095
            com.google.android.gms.internal.ads.rw r3 = com.google.android.gms.internal.ads.C1662rw.f16339s
            goto L_0x0068
        L_0x0095:
            java.lang.String r13 = "base_url"
            java.lang.String r13 = r11.optString(r13)
            java.lang.String r20 = r11.optString(r14)
            java.lang.String r1 = "width"
            r5 = 0
            int r1 = r11.optInt(r1, r5)
            r21 = r1
            java.lang.String r1 = "height"
            int r1 = r11.optInt(r1, r5)
            if (r21 != 0) goto L_0x00bb
            if (r1 == 0) goto L_0x00b4
            r5 = 0
            goto L_0x00bd
        L_0x00b4:
            M1.e1 r1 = M1.e1.c()
            r21 = r6
            goto L_0x00cc
        L_0x00bb:
            r5 = r21
        L_0x00bd:
            M1.e1 r11 = new M1.e1
            r21 = r6
            F1.j r6 = new F1.j
            r6.<init>(r5, r1)
            android.content.Context r1 = r9.f11990a
            r11.<init>((android.content.Context) r1, (F1.j) r6)
            r1 = r11
        L_0x00cc:
            boolean r5 = android.text.TextUtils.isEmpty(r20)
            if (r5 == 0) goto L_0x00e1
            com.google.android.gms.internal.ads.rw r3 = com.google.android.gms.internal.ads.C1662rw.f16339s
            r5 = r29
            r20 = r8
            r6 = r9
            r13 = r10
            r1 = r12
            r22 = r21
            r21 = r2
            r2 = r7
            goto L_0x011e
        L_0x00e1:
            com.google.android.gms.internal.ads.rw r5 = com.google.android.gms.internal.ads.C1662rw.f16339s
            r6 = r5
            com.google.android.gms.internal.ads.Sj r5 = new com.google.android.gms.internal.ads.Sj
            java.lang.Object r3 = r3.f13672t
            com.google.android.gms.internal.ads.uq r3 = (com.google.android.gms.internal.ads.C1788uq) r3
            r11 = r12
            r12 = 0
            r22 = r9
            r9 = r3
            r3 = r6
            r6 = r22
            r22 = r13
            r13 = r10
            r10 = r22
            r22 = r21
            r21 = r2
            r2 = r7
            r7 = r1
            r1 = r11
            r11 = r20
            r20 = r8
            r8 = r29
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r7 = r5
            r5 = r8
            com.google.android.gms.internal.ads.Cd r8 = com.google.android.gms.internal.ads.C0724Ed.f9486f
            com.google.android.gms.internal.ads.Wv r3 = com.google.android.gms.internal.ads.C7.E0(r3, r7, r8)
            com.google.android.gms.internal.ads.Qj r7 = new com.google.android.gms.internal.ads.Qj
            r8 = 1
            r7.<init>(r3, r8)
            com.google.android.gms.internal.ads.Cd r8 = com.google.android.gms.internal.ads.C0724Ed.f9487g
            com.google.android.gms.internal.ads.Wv r3 = com.google.android.gms.internal.ads.C7.E0(r3, r7, r8)
            goto L_0x011e
        L_0x011c:
            com.google.android.gms.internal.ads.rw r3 = com.google.android.gms.internal.ads.C1662rw.f16339s
        L_0x011e:
            java.lang.String r7 = "secondary_image"
            org.json.JSONObject r7 = r0.optJSONObject(r7)
            boolean r8 = r1.f9304s
            N2.c r10 = r6.a(r7, r8)
            java.lang.String r7 = "app_icon"
            org.json.JSONObject r7 = r0.optJSONObject(r7)
            boolean r1 = r1.f9304s
            N2.c r9 = r6.a(r7, r1)
            java.lang.String r1 = "attribution"
            org.json.JSONObject r1 = r0.optJSONObject(r1)
            java.lang.Class<java.lang.Exception> r7 = java.lang.Exception.class
            java.lang.String r8 = "image"
            if (r1 != 0) goto L_0x0146
            com.google.android.gms.internal.ads.rw r1 = com.google.android.gms.internal.ads.C1662rw.f16339s
        L_0x0144:
            r11 = r1
            goto L_0x018d
        L_0x0146:
            org.json.JSONArray r11 = r1.optJSONArray(r13)
            org.json.JSONObject r12 = r1.optJSONObject(r8)
            if (r11 != 0) goto L_0x015a
            if (r12 == 0) goto L_0x015a
            org.json.JSONArray r11 = new org.json.JSONArray
            r11.<init>()
            r11.put(r12)
        L_0x015a:
            r12 = 1
            r13 = 0
            N2.c r11 = r6.b(r11, r13, r12)
            com.google.android.gms.internal.ads.za r13 = new com.google.android.gms.internal.ads.za
            r13.<init>(r12, r6, r1)
            com.google.android.gms.internal.ads.vw r12 = r6.f11996g
            com.google.android.gms.internal.ads.Xv r11 = com.google.android.gms.internal.ads.C7.C0(r11, r13, r12)
            java.lang.String r12 = "require"
            boolean r1 = r1.optBoolean(r12)
            if (r1 == 0) goto L_0x0180
            com.google.android.gms.internal.ads.M9 r1 = new com.google.android.gms.internal.ads.M9
            r12 = 5
            r1.<init>((int) r12, (java.lang.Object) r11)
            com.google.android.gms.internal.ads.Cd r12 = com.google.android.gms.internal.ads.C0724Ed.f9487g
            com.google.android.gms.internal.ads.Wv r1 = com.google.android.gms.internal.ads.C7.E0(r11, r1, r12)
            goto L_0x0144
        L_0x0180:
            com.google.android.gms.internal.ads.Nf r1 = new com.google.android.gms.internal.ads.Nf
            r12 = 1
            r1.<init>(r12)
            com.google.android.gms.internal.ads.Cd r12 = com.google.android.gms.internal.ads.C0724Ed.f9487g
            com.google.android.gms.internal.ads.Ev r1 = com.google.android.gms.internal.ads.C7.j0(r11, r7, r1, r12)
            goto L_0x0144
        L_0x018d:
            com.google.android.gms.internal.ads.cd r1 = r4.f17901b
            java.lang.String r12 = "html_containers"
            java.lang.String r13 = "instream"
            java.lang.String[] r12 = new java.lang.String[]{r12, r13}
            org.json.JSONObject r13 = com.google.android.gms.internal.measurement.C2051g2.G(r0, r12)
            if (r13 != 0) goto L_0x019f
            r12 = 0
            goto L_0x01a7
        L_0x019f:
            r17 = 1
            r12 = r12[r17]
            org.json.JSONObject r12 = r13.optJSONObject(r12)
        L_0x01a7:
            java.lang.Object r1 = r1.f13672t
            com.google.android.gms.internal.ads.uq r1 = (com.google.android.gms.internal.ads.C1788uq) r1
            java.lang.String r13 = "video"
            if (r12 != 0) goto L_0x023b
            org.json.JSONObject r12 = r0.optJSONObject(r13)
            if (r12 != 0) goto L_0x01bd
            com.google.android.gms.internal.ads.rw r1 = com.google.android.gms.internal.ads.C1662rw.f16339s
        L_0x01b7:
            r24 = r9
            r23 = r11
            goto L_0x0243
        L_0x01bd:
            java.lang.String r4 = "vast_xml"
            java.lang.String r4 = r12.optString(r4)
            r23 = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.J9
            java.lang.Object r4 = r2.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x01db
            boolean r4 = r12.has(r14)
            if (r4 == 0) goto L_0x01db
            r4 = 1
            goto L_0x01dc
        L_0x01db:
            r4 = 0
        L_0x01dc:
            boolean r14 = android.text.TextUtils.isEmpty(r23)
            if (r14 == 0) goto L_0x01f1
            if (r4 != 0) goto L_0x01ec
            java.lang.String r1 = "Required field 'vast_xml' or 'html' is missing"
            Q1.j.i(r1)
            com.google.android.gms.internal.ads.rw r1 = com.google.android.gms.internal.ads.C1662rw.f16339s
            goto L_0x01b7
        L_0x01ec:
            r24 = r9
            r23 = r11
            goto L_0x0215
        L_0x01f1:
            if (r4 != 0) goto L_0x01ec
            com.google.android.gms.internal.ads.bk r1 = r6.f11998i
            r1.getClass()
            com.google.android.gms.internal.ads.rw r4 = com.google.android.gms.internal.ads.C1662rw.f16339s
            com.google.android.gms.internal.ads.M9 r14 = new com.google.android.gms.internal.ads.M9
            r23 = r11
            r11 = 6
            r14.<init>((int) r11, (java.lang.Object) r1)
            java.util.concurrent.Executor r11 = r1.f13538b
            com.google.android.gms.internal.ads.Wv r4 = com.google.android.gms.internal.ads.C7.E0(r4, r14, r11)
            com.google.android.gms.internal.ads.Aa r14 = new com.google.android.gms.internal.ads.Aa
            r24 = r9
            r9 = 5
            r14.<init>(r9, r1, r12)
            com.google.android.gms.internal.ads.Wv r1 = com.google.android.gms.internal.ads.C7.E0(r4, r14, r11)
            goto L_0x0219
        L_0x0215:
            com.google.android.gms.internal.ads.Wv r1 = r6.c(r12, r5, r1)
        L_0x0219:
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f9917O3
            java.lang.Object r4 = r2.a(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            long r11 = (long) r4
            java.util.concurrent.ScheduledExecutorService r4 = r6.f11999k
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
            N2.c r1 = com.google.android.gms.internal.ads.C7.F0(r1, r11, r9, r4)
            com.google.android.gms.internal.ads.Nf r4 = new com.google.android.gms.internal.ads.Nf
            r12 = 1
            r4.<init>(r12)
            com.google.android.gms.internal.ads.Cd r9 = com.google.android.gms.internal.ads.C0724Ed.f9487g
            com.google.android.gms.internal.ads.Ev r1 = com.google.android.gms.internal.ads.C7.j0(r1, r7, r4, r9)
            goto L_0x0243
        L_0x023b:
            r24 = r9
            r23 = r11
            com.google.android.gms.internal.ads.Wv r1 = r6.c(r12, r5, r1)
        L_0x0243:
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.Ec
            java.lang.Object r2 = r2.a(r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r4 = 3
            if (r2 == 0) goto L_0x026a
            boolean r2 = r0.has(r13)
            if (r2 == 0) goto L_0x026a
            org.json.JSONObject r2 = r0.optJSONObject(r13)
            java.lang.String r7 = "flags"
            boolean r9 = r2.has(r7)
            if (r9 == 0) goto L_0x026a
            org.json.JSONArray r2 = r2.optJSONArray(r7)
            if (r2 != 0) goto L_0x026c
        L_0x026a:
            r13 = 0
            goto L_0x02b0
        L_0x026c:
            r7 = 0
        L_0x026d:
            int r9 = r2.length()
            if (r7 >= r9) goto L_0x026a
            org.json.JSONObject r9 = r2.optJSONObject(r7)
            if (r9 == 0) goto L_0x02aa
            java.lang.String r11 = "key"
            java.lang.String r11 = r9.optString(r11)
            java.lang.String r12 = "afma_video_player_type"
            boolean r11 = r11.equals(r12)
            if (r11 == 0) goto L_0x02aa
            java.lang.String r2 = "value"
            java.lang.String r2 = r9.optString(r2)     // Catch:{ NumberFormatException -> 0x026a }
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ NumberFormatException -> 0x026a }
            if (r2 != r4) goto L_0x026a
            com.google.android.gms.internal.ads.Fd r2 = new com.google.android.gms.internal.ads.Fd
            r2.<init>()
            com.google.android.gms.internal.ads.N9 r7 = new com.google.android.gms.internal.ads.N9
            r7.<init>(r2)
            com.google.android.gms.internal.ads.Cd r9 = com.google.android.gms.internal.ads.C0724Ed.f9486f
            com.google.android.gms.internal.ads.pw r11 = new com.google.android.gms.internal.ads.pw
            r13 = 0
            r11.<init>(r13, r1, r7)
            r1.a(r11, r9)
        L_0x02a8:
            r14 = r2
            goto L_0x02ba
        L_0x02aa:
            r13 = 0
            r17 = 1
            int r7 = r7 + 1
            goto L_0x026d
        L_0x02b0:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.google.android.gms.internal.ads.rw r2 = com.google.android.gms.internal.ads.C7.t0(r2)
            goto L_0x02a8
        L_0x02ba:
            java.lang.Object r2 = r15.f10600u
            com.google.android.gms.internal.ads.Vb r2 = (com.google.android.gms.internal.ads.C0841Vb) r2
            java.lang.String r7 = "custom_assets"
            org.json.JSONArray r7 = r0.optJSONArray(r7)
            if (r7 != 0) goto L_0x02cf
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            com.google.android.gms.internal.ads.rw r2 = com.google.android.gms.internal.ads.C7.t0(r2)
            r4 = 1
            goto L_0x0360
        L_0x02cf:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r11 = r7.length()
            r12 = r13
        L_0x02d9:
            java.lang.Object r13 = r2.f12405s
            com.google.android.gms.internal.ads.vw r13 = (com.google.android.gms.internal.ads.C1838vw) r13
            if (r12 >= r11) goto L_0x034b
            org.json.JSONObject r4 = r7.optJSONObject(r12)
            if (r4 != 0) goto L_0x02ec
            com.google.android.gms.internal.ads.rw r4 = com.google.android.gms.internal.ads.C1662rw.f16339s
        L_0x02e7:
            r25 = r7
            r26 = r11
            goto L_0x033e
        L_0x02ec:
            java.lang.String r5 = "name"
            java.lang.String r5 = r4.optString(r5)
            if (r5 != 0) goto L_0x02f7
            com.google.android.gms.internal.ads.rw r4 = com.google.android.gms.internal.ads.C1662rw.f16339s
            goto L_0x02e7
        L_0x02f7:
            r25 = r7
            java.lang.String r7 = "type"
            java.lang.String r7 = r4.optString(r7)
            r26 = r11
            java.lang.String r11 = "string"
            boolean r11 = r11.equals(r7)
            if (r11 == 0) goto L_0x0319
            com.google.android.gms.internal.ads.Vj r7 = new com.google.android.gms.internal.ads.Vj
            java.lang.String r11 = "string_value"
            java.lang.String r4 = r4.optString(r11)
            r7.<init>((java.lang.String) r5, (java.lang.String) r4)
            com.google.android.gms.internal.ads.rw r4 = com.google.android.gms.internal.ads.C7.t0(r7)
            goto L_0x033e
        L_0x0319:
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L_0x033c
            java.lang.Object r7 = r2.f12406t
            com.google.android.gms.internal.ads.Tj r7 = (com.google.android.gms.internal.ads.Tj) r7
            java.lang.String r11 = "image_value"
            org.json.JSONObject r4 = r4.optJSONObject(r11)
            com.google.android.gms.internal.ads.D8 r11 = r7.f11997h
            boolean r11 = r11.f9304s
            N2.c r4 = r7.a(r4, r11)
            com.google.android.gms.internal.ads.r9 r7 = new com.google.android.gms.internal.ads.r9
            r11 = 2
            r7.<init>(r5, r11)
            com.google.android.gms.internal.ads.Xv r4 = com.google.android.gms.internal.ads.C7.C0(r4, r7, r13)
            goto L_0x033e
        L_0x033c:
            com.google.android.gms.internal.ads.rw r4 = com.google.android.gms.internal.ads.C1662rw.f16339s
        L_0x033e:
            r9.add(r4)
            r4 = 1
            int r12 = r12 + r4
            r5 = r29
            r7 = r25
            r11 = r26
            r4 = 3
            goto L_0x02d9
        L_0x034b:
            r4 = 1
            com.google.android.gms.internal.ads.fw r2 = new com.google.android.gms.internal.ads.fw
            com.google.android.gms.internal.ads.Mu r5 = com.google.android.gms.internal.ads.Mu.p(r9)
            r2.<init>(r5, r4)
            com.google.android.gms.internal.ads.p1 r5 = new com.google.android.gms.internal.ads.p1
            r7 = 8
            r5.<init>(r7)
            com.google.android.gms.internal.ads.Xv r2 = com.google.android.gms.internal.ads.C7.C0(r2, r5, r13)
        L_0x0360:
            java.lang.String r5 = "enable_omid"
            boolean r5 = r0.optBoolean(r5)
            if (r5 != 0) goto L_0x036b
            com.google.android.gms.internal.ads.rw r5 = com.google.android.gms.internal.ads.C1662rw.f16339s
            goto L_0x0392
        L_0x036b:
            java.lang.String r5 = "omid_settings"
            org.json.JSONObject r5 = r0.optJSONObject(r5)
            if (r5 != 0) goto L_0x0376
            com.google.android.gms.internal.ads.rw r5 = com.google.android.gms.internal.ads.C1662rw.f16339s
            goto L_0x0392
        L_0x0376:
            java.lang.String r7 = "omid_html"
            java.lang.String r5 = r5.optString(r7)
            boolean r7 = android.text.TextUtils.isEmpty(r5)
            if (r7 == 0) goto L_0x0385
            com.google.android.gms.internal.ads.rw r5 = com.google.android.gms.internal.ads.C1662rw.f16339s
            goto L_0x0392
        L_0x0385:
            com.google.android.gms.internal.ads.rw r7 = com.google.android.gms.internal.ads.C1662rw.f16339s
            com.google.android.gms.internal.ads.Aa r8 = new com.google.android.gms.internal.ads.Aa
            r8.<init>(r6, r5)
            com.google.android.gms.internal.ads.Cd r5 = com.google.android.gms.internal.ads.C0724Ed.f9486f
            com.google.android.gms.internal.ads.Wv r5 = com.google.android.gms.internal.ads.C7.E0(r7, r8, r5)
        L_0x0392:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r7 = r22
            r6.add(r7)
            r8 = r21
            r6.add(r8)
            r6.add(r3)
            r6.add(r10)
            r9 = r24
            r6.add(r9)
            r11 = r23
            r6.add(r11)
            r6.add(r1)
            r6.add(r14)
            r6.add(r2)
            com.google.android.gms.internal.ads.D7 r12 = com.google.android.gms.internal.ads.H7.f10029f5
            M1.r r13 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r13 = r13.f3038c
            java.lang.Object r12 = r13.a(r12)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L_0x03d5
            java.lang.String r12 = "template_id"
            int r12 = r0.optInt(r12)
            r13 = 3
            if (r12 != r13) goto L_0x03d8
        L_0x03d5:
            r6.add(r5)
        L_0x03d8:
            com.google.android.gms.internal.ads.Mu r6 = com.google.android.gms.internal.ads.Mu.p(r6)
            r16 = r5
            com.google.android.gms.internal.ads.Oj r5 = new com.google.android.gms.internal.ads.Oj
            r12 = r0
            r13 = r1
            r17 = r2
            r0 = r6
            r6 = r15
            r1 = 0
            r15 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            com.google.android.gms.internal.ads.iw r2 = new com.google.android.gms.internal.ads.iw
            r2.<init>(r0, r1, r1)
            com.google.android.gms.internal.ads.hw r0 = new com.google.android.gms.internal.ads.hw
            r8 = r20
            r0.<init>(r2, r5, r8)
            r2.f14613G = r0
            r2.w()
            r11 = 2
            N2.c[] r0 = new N2.c[r11]
            r0[r1] = r18
            r0[r4] = r2
            com.google.android.gms.internal.ads.bv r7 = com.google.android.gms.internal.ads.Mu.q(r0)
            com.google.android.gms.internal.ads.rn r0 = new com.google.android.gms.internal.ads.rn
            r5 = r29
            r6 = r30
            r13 = r1
            r12 = r4
            r3 = r18
            r1 = r27
            r4 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.google.android.gms.internal.ads.iw r2 = new com.google.android.gms.internal.ads.iw
            r2.<init>(r7, r12, r13)
            com.google.android.gms.internal.ads.hw r3 = new com.google.android.gms.internal.ads.hw
            com.google.android.gms.internal.ads.Cd r4 = r1.f16557b
            r3.<init>(r2, r0, r4)
            r2.f14613G = r3
            r2.w()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1697sn.c(com.google.android.gms.internal.ads.yq, com.google.android.gms.internal.ads.sq, org.json.JSONObject):com.google.android.gms.internal.ads.iw");
    }
}
