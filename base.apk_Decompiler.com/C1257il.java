package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.il  reason: case insensitive filesystem */
public final class C1257il extends E5 {

    /* renamed from: r  reason: collision with root package name */
    public final C1865wf f14586r;

    /* renamed from: s  reason: collision with root package name */
    public final C1528ot f14587s;

    /* renamed from: t  reason: collision with root package name */
    public final HashMap f14588t = new HashMap();

    public C1257il(C1865wf wfVar, C1528ot otVar) {
        super("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
        this.f14586r = wfVar;
        this.f14587s = otVar;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0151  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0159  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static M1.b1 c4(java.util.HashMap r36) {
        /*
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            android.os.Bundle r21 = new android.os.Bundle
            r21.<init>()
            android.os.Bundle r15 = new android.os.Bundle
            r15.<init>()
            java.util.ArrayList r16 = new java.util.ArrayList
            r16.<init>()
            java.util.ArrayList r23 = new java.util.ArrayList
            r23.<init>()
            java.lang.String r0 = "ad_request"
            r1 = r36
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r7 = 0
            r8 = -1
            r22 = 0
            r24 = 60000(0xea60, float:8.4078E-41)
            r34 = 0
            if (r0 != 0) goto L_0x0055
            M1.b1 r0 = new M1.b1
            r19 = 0
            r25 = 0
            r1 = 8
            r2 = -1
            r5 = -1
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r26 = 0
            r14 = r21
            r21 = r8
            r27 = r34
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return r0
        L_0x0055:
            r14 = r21
            java.lang.String r0 = android.net.Uri.decode(r0)
            android.util.JsonReader r1 = new android.util.JsonReader
            java.io.StringReader r2 = new java.io.StringReader
            r2.<init>(r0)
            r1.<init>(r2)
            r1.beginObject()     // Catch:{ IOException -> 0x0142 }
            r0 = r8
        L_0x0069:
            boolean r2 = r1.hasNext()     // Catch:{ IOException -> 0x0143 }
            if (r2 == 0) goto L_0x0137
            java.lang.String r2 = r1.nextName()     // Catch:{ IOException -> 0x0143 }
            int r3 = r2.hashCode()     // Catch:{ IOException -> 0x0143 }
            r5 = 0
            r9 = 1
            switch(r3) {
                case -1289032093: goto L_0x00b9;
                case -839117230: goto L_0x00af;
                case -733436947: goto L_0x00a5;
                case -99890337: goto L_0x009b;
                case 523149226: goto L_0x0091;
                case 597632527: goto L_0x0087;
                case 1411582723: goto L_0x007d;
                default: goto L_0x007c;
            }
        L_0x007c:
            goto L_0x00c3
        L_0x007d:
            java.lang.String r3 = "tagForChildDirectedTreatment"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00c3
            r2 = 3
            goto L_0x00c4
        L_0x0087:
            java.lang.String r3 = "maxAdContentRating"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00c3
            r2 = 5
            goto L_0x00c4
        L_0x0091:
            java.lang.String r3 = "keywords"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00c3
            r2 = r9
            goto L_0x00c4
        L_0x009b:
            java.lang.String r3 = "httpTimeoutMillis"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00c3
            r2 = 6
            goto L_0x00c4
        L_0x00a5:
            java.lang.String r3 = "tagForUnderAgeOfConsent"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00c3
            r2 = 4
            goto L_0x00c4
        L_0x00af:
            java.lang.String r3 = "isTestDevice"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00c3
            r2 = 2
            goto L_0x00c4
        L_0x00b9:
            java.lang.String r3 = "extras"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00c3
            r2 = r5
            goto L_0x00c4
        L_0x00c3:
            r2 = -1
        L_0x00c4:
            switch(r2) {
                case 0: goto L_0x0117;
                case 1: goto L_0x00fb;
                case 2: goto L_0x00f5;
                case 3: goto L_0x00e9;
                case 4: goto L_0x00df;
                case 5: goto L_0x00d0;
                case 6: goto L_0x00cb;
                default: goto L_0x00c7;
            }
        L_0x00c7:
            r1.skipValue()     // Catch:{ IOException -> 0x0143 }
            goto L_0x0069
        L_0x00cb:
            int r24 = r1.nextInt()     // Catch:{ IOException -> 0x0143 }
            goto L_0x0069
        L_0x00d0:
            java.lang.String r2 = r1.nextString()     // Catch:{ IOException -> 0x0143 }
            java.util.List r3 = F1.v.f1953f     // Catch:{ IOException -> 0x0143 }
            boolean r3 = r3.contains(r2)     // Catch:{ IOException -> 0x0143 }
            if (r3 == 0) goto L_0x0069
            r22 = r2
            goto L_0x0069
        L_0x00df:
            boolean r0 = r1.nextBoolean()     // Catch:{ IOException -> 0x0143 }
            if (r0 == 0) goto L_0x00e7
            r0 = r9
            goto L_0x0069
        L_0x00e7:
            r0 = r5
            goto L_0x0069
        L_0x00e9:
            boolean r2 = r1.nextBoolean()     // Catch:{ IOException -> 0x0143 }
            if (r2 == 0) goto L_0x00f2
            r8 = r9
            goto L_0x0069
        L_0x00f2:
            r8 = r5
            goto L_0x0069
        L_0x00f5:
            boolean r7 = r1.nextBoolean()     // Catch:{ IOException -> 0x0143 }
            goto L_0x0069
        L_0x00fb:
            r1.beginArray()     // Catch:{ IOException -> 0x0143 }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ IOException -> 0x0143 }
            r2.<init>()     // Catch:{ IOException -> 0x0143 }
        L_0x0103:
            boolean r3 = r1.hasNext()     // Catch:{ IOException -> 0x0143 }
            if (r3 == 0) goto L_0x0111
            java.lang.String r3 = r1.nextString()     // Catch:{ IOException -> 0x0143 }
            r2.add(r3)     // Catch:{ IOException -> 0x0143 }
            goto L_0x0103
        L_0x0111:
            r1.endArray()     // Catch:{ IOException -> 0x0143 }
            r6 = r2
            goto L_0x0069
        L_0x0117:
            r1.beginObject()     // Catch:{ IOException -> 0x0143 }
            android.os.Bundle r2 = new android.os.Bundle     // Catch:{ IOException -> 0x0143 }
            r2.<init>()     // Catch:{ IOException -> 0x0143 }
        L_0x011f:
            boolean r3 = r1.hasNext()     // Catch:{ IOException -> 0x0143 }
            if (r3 == 0) goto L_0x0131
            java.lang.String r3 = r1.nextName()     // Catch:{ IOException -> 0x0143 }
            java.lang.String r5 = r1.nextString()     // Catch:{ IOException -> 0x0143 }
            r2.putString(r3, r5)     // Catch:{ IOException -> 0x0143 }
            goto L_0x011f
        L_0x0131:
            r1.endObject()     // Catch:{ IOException -> 0x0143 }
            r4 = r2
            goto L_0x0069
        L_0x0137:
            r1.endObject()     // Catch:{ IOException -> 0x0143 }
        L_0x013a:
            r28 = r0
            r13 = r6
            r29 = r22
            r31 = r24
            goto L_0x0149
        L_0x0142:
            r0 = r8
        L_0x0143:
            java.lang.String r1 = "Ad Request json was malformed, parsing ended early."
            Q1.j.d(r1)
            goto L_0x013a
        L_0x0149:
            java.lang.String r0 = "com.google.ads.mediation.admob.AdMobAdapter"
            android.os.Bundle r1 = r14.getBundle(r0)
            if (r1 != 0) goto L_0x0159
            r14.putBundle(r0, r4)
            r11 = r4
        L_0x0155:
            r21 = r14
            r14 = r7
            goto L_0x015b
        L_0x0159:
            r11 = r1
            goto L_0x0155
        L_0x015b:
            M1.b1 r7 = new M1.b1
            r22 = r15
            r15 = r8
            r8 = 8
            r9 = -1
            r12 = -1
            r30 = r23
            r23 = r16
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r32 = 0
            r33 = 0
            r7.<init>(r8, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1257il.c4(java.util.HashMap):M1.b1");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00c2, code lost:
        if (r6.equals("create_interstitial_ad") != false) goto L_0x00e4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0330  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0085  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r23, android.os.Parcel r24, android.os.Parcel r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            java.util.HashMap r2 = r0.f14588t
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == r5) goto L_0x0015
            if (r1 == r4) goto L_0x000e
            return r3
        L_0x000e:
            r2.clear()
        L_0x0011:
            r18 = r5
            goto L_0x0340
        L_0x0015:
            java.lang.String r1 = r24.readString()
            com.google.android.gms.internal.ads.F5.b(r24)
            com.google.android.gms.internal.ads.D7 r6 = com.google.android.gms.internal.ads.H7.G9
            M1.r r7 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r8 = r7.f3038c
            java.lang.Object r6 = r8.a(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L_0x002f
            goto L_0x0011
        L_0x002f:
            java.lang.String r6 = java.lang.String.valueOf(r1)
            java.lang.String r8 = "Received H5 gmsg: "
            java.lang.String r6 = r8.concat(r6)
            P1.F.m(r6)
            android.net.Uri r1 = android.net.Uri.parse(r1)
            L1.m r6 = L1.m.f2706B
            P1.K r6 = r6.f2710c
            java.util.HashMap r1 = P1.K.l(r1)
            java.lang.String r6 = "action"
            java.lang.Object r6 = r1.get(r6)
            java.lang.String r6 = (java.lang.String) r6
            boolean r8 = android.text.TextUtils.isEmpty(r6)
            if (r8 == 0) goto L_0x005c
            java.lang.String r1 = "H5 gmsg did not contain an action"
            Q1.j.d(r1)
            goto L_0x0011
        L_0x005c:
            int r8 = r6.hashCode()
            r9 = 579053441(0x2283a781, float:3.5684973E-18)
            r10 = -1
            java.lang.String r11 = "initialize"
            if (r8 == r9) goto L_0x0076
            r9 = 871091088(0x33ebcb90, float:1.0980068E-7)
            if (r8 == r9) goto L_0x006e
            goto L_0x0080
        L_0x006e:
            boolean r8 = r6.equals(r11)
            if (r8 == 0) goto L_0x0080
            r8 = r3
            goto L_0x0081
        L_0x0076:
            java.lang.String r8 = "dispose_all"
            boolean r8 = r6.equals(r8)
            if (r8 == 0) goto L_0x0080
            r8 = r5
            goto L_0x0081
        L_0x0080:
            r8 = r10
        L_0x0081:
            com.google.android.gms.internal.ads.ot r9 = r0.f14587s
            if (r8 == 0) goto L_0x0330
            if (r8 == r5) goto L_0x0312
            java.lang.String r8 = "obj_id"
            java.lang.Object r8 = r1.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            java.util.Objects.requireNonNull(r8)     // Catch:{ NullPointerException | NumberFormatException -> 0x0302 }
            long r12 = java.lang.Long.parseLong(r8)     // Catch:{ NullPointerException | NumberFormatException -> 0x0302 }
            int r8 = r6.hashCode()
            switch(r8) {
                case -1790951212: goto L_0x00d9;
                case -1266374734: goto L_0x00cf;
                case -257098725: goto L_0x00c5;
                case 393881811: goto L_0x00bc;
                case 585513149: goto L_0x00b2;
                case 1671767583: goto L_0x00a8;
                case 2109237041: goto L_0x009e;
                default: goto L_0x009d;
            }
        L_0x009d:
            goto L_0x00e3
        L_0x009e:
            java.lang.String r3 = "create_rewarded_ad"
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L_0x00e3
            r3 = 3
            goto L_0x00e4
        L_0x00a8:
            java.lang.String r3 = "dispose"
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L_0x00e3
            r3 = 6
            goto L_0x00e4
        L_0x00b2:
            java.lang.String r3 = "load_interstitial_ad"
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L_0x00e3
            r3 = r5
            goto L_0x00e4
        L_0x00bc:
            java.lang.String r4 = "create_interstitial_ad"
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L_0x00e3
            goto L_0x00e4
        L_0x00c5:
            java.lang.String r3 = "load_rewarded_ad"
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L_0x00e3
            r3 = 4
            goto L_0x00e4
        L_0x00cf:
            java.lang.String r3 = "show_rewarded_ad"
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L_0x00e3
            r3 = 5
            goto L_0x00e4
        L_0x00d9:
            java.lang.String r3 = "show_interstitial_ad"
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L_0x00e3
            r3 = r4
            goto L_0x00e4
        L_0x00e3:
            r3 = r10
        L_0x00e4:
            java.lang.String r4 = "interstitial"
            java.lang.String r8 = "nativeObjectCreated"
            java.lang.String r10 = "creation"
            java.lang.String r11 = "rewarded"
            java.lang.String r14 = "onNativeAdObjectNotAvailable"
            com.google.android.gms.internal.ads.F7 r7 = r7.f3038c
            java.lang.String r15 = " with ad unit "
            r18 = r5
            com.google.android.gms.internal.ads.wf r5 = r0.f14586r
            java.lang.String r16 = "Could not create H5 ad, missing ad unit id"
            java.lang.String r0 = "ad_unit"
            java.lang.String r17 = "Could not create H5 ad, object ID already exists"
            java.lang.String r19 = "Could not create H5 ad, too many existing objects"
            java.lang.String r20 = "Could not load H5 ad, object ID does not exist"
            java.lang.String r21 = "Could not show H5 ad, object ID does not exist"
            switch(r3) {
                case 0: goto L_0x0276;
                case 1: goto L_0x0249;
                case 2: goto L_0x0220;
                case 3: goto L_0x0192;
                case 4: goto L_0x0165;
                case 5: goto L_0x013c;
                case 6: goto L_0x0110;
                default: goto L_0x0105;
            }
        L_0x0105:
            java.lang.String r0 = "H5 gmsg contained invalid action: "
            java.lang.String r0 = r0.concat(r6)
            Q1.j.d(r0)
            goto L_0x0340
        L_0x0110:
            java.lang.Long r0 = java.lang.Long.valueOf(r12)
            java.lang.Object r1 = r2.get(r0)
            com.google.android.gms.internal.ads.hl r1 = (com.google.android.gms.internal.ads.C1214hl) r1
            if (r1 != 0) goto L_0x0123
            java.lang.String r0 = "Could not dispose H5 ad, object ID does not exist"
            Q1.j.d(r0)
            goto L_0x0340
        L_0x0123:
            r1.a()
            r2.remove(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Disposed H5 ad #"
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            P1.F.m(r0)
            goto L_0x0340
        L_0x013c:
            java.lang.Long r0 = java.lang.Long.valueOf(r12)
            java.lang.Object r0 = r2.get(r0)
            com.google.android.gms.internal.ads.hl r0 = (com.google.android.gms.internal.ads.C1214hl) r0
            if (r0 != 0) goto L_0x0160
            Q1.j.d(r21)
            r9.getClass()
            com.google.android.gms.internal.ads.o6 r0 = new com.google.android.gms.internal.ads.o6
            r0.<init>((java.lang.String) r11)
            java.lang.Long r1 = java.lang.Long.valueOf(r12)
            r0.f15506r = r1
            r0.f15508t = r14
            r9.s(r0)
            goto L_0x0340
        L_0x0160:
            r0.j()
            goto L_0x0340
        L_0x0165:
            java.lang.Long r0 = java.lang.Long.valueOf(r12)
            java.lang.Object r0 = r2.get(r0)
            com.google.android.gms.internal.ads.hl r0 = (com.google.android.gms.internal.ads.C1214hl) r0
            if (r0 != 0) goto L_0x0189
            Q1.j.d(r20)
            r9.getClass()
            com.google.android.gms.internal.ads.o6 r0 = new com.google.android.gms.internal.ads.o6
            r0.<init>((java.lang.String) r11)
            java.lang.Long r1 = java.lang.Long.valueOf(r12)
            r0.f15506r = r1
            r0.f15508t = r14
            r9.s(r0)
            goto L_0x0340
        L_0x0189:
            M1.b1 r1 = c4(r1)
            r0.b(r1)
            goto L_0x0340
        L_0x0192:
            int r3 = r2.size()
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.H9
            java.lang.Object r4 = r7.a(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            if (r3 < r4) goto L_0x01ac
            Q1.j.i(r19)
            r9.r(r12)
            goto L_0x0340
        L_0x01ac:
            java.lang.Long r3 = java.lang.Long.valueOf(r12)
            boolean r4 = r2.containsKey(r3)
            if (r4 == 0) goto L_0x01be
            Q1.j.d(r17)
            r9.r(r12)
            goto L_0x0340
        L_0x01be:
            java.lang.Object r0 = r1.get(r0)
            r17 = r0
            java.lang.String r17 = (java.lang.String) r17
            boolean r0 = android.text.TextUtils.isEmpty(r17)
            if (r0 == 0) goto L_0x01d4
            Q1.j.i(r16)
            r9.r(r12)
            goto L_0x0340
        L_0x01d4:
            com.google.android.gms.internal.ads.wf r0 = r5.f17382d
            r17.getClass()
            android.content.Context r14 = r0.f17379a
            r1 = r15
            com.google.android.gms.internal.ads.ot r15 = new com.google.android.gms.internal.ads.ot
            com.google.android.gms.internal.ads.G9 r0 = r0.f17380b
            r4 = 19
            r15.<init>((int) r4, (java.lang.Object) r0)
            com.google.android.gms.internal.ads.nl r11 = new com.google.android.gms.internal.ads.nl
            com.google.android.gms.internal.ads.pf r0 = r5.f17381c
            r16 = r0
            r4 = r1
            r11.<init>(r12, r14, r15, r16, r17)
            r0 = r17
            r2.put(r3, r11)
            r9.getClass()
            com.google.android.gms.internal.ads.o6 r1 = new com.google.android.gms.internal.ads.o6
            r1.<init>((java.lang.String) r10)
            java.lang.Long r2 = java.lang.Long.valueOf(r12)
            r1.f15506r = r2
            r1.f15508t = r8
            r9.s(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Created H5 rewarded #"
            r1.<init>(r2)
            r1.append(r12)
            r1.append(r4)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            P1.F.m(r0)
            goto L_0x0340
        L_0x0220:
            java.lang.Long r0 = java.lang.Long.valueOf(r12)
            java.lang.Object r0 = r2.get(r0)
            com.google.android.gms.internal.ads.hl r0 = (com.google.android.gms.internal.ads.C1214hl) r0
            if (r0 != 0) goto L_0x0244
            Q1.j.d(r21)
            r9.getClass()
            com.google.android.gms.internal.ads.o6 r0 = new com.google.android.gms.internal.ads.o6
            r0.<init>((java.lang.String) r4)
            java.lang.Long r1 = java.lang.Long.valueOf(r12)
            r0.f15506r = r1
            r0.f15508t = r14
            r9.s(r0)
            goto L_0x0340
        L_0x0244:
            r0.j()
            goto L_0x0340
        L_0x0249:
            java.lang.Long r0 = java.lang.Long.valueOf(r12)
            java.lang.Object r0 = r2.get(r0)
            com.google.android.gms.internal.ads.hl r0 = (com.google.android.gms.internal.ads.C1214hl) r0
            if (r0 != 0) goto L_0x026d
            Q1.j.d(r20)
            r9.getClass()
            com.google.android.gms.internal.ads.o6 r0 = new com.google.android.gms.internal.ads.o6
            r0.<init>((java.lang.String) r4)
            java.lang.Long r1 = java.lang.Long.valueOf(r12)
            r0.f15506r = r1
            r0.f15508t = r14
            r9.s(r0)
            goto L_0x0340
        L_0x026d:
            M1.b1 r1 = c4(r1)
            r0.b(r1)
            goto L_0x0340
        L_0x0276:
            r4 = r15
            int r3 = r2.size()
            com.google.android.gms.internal.ads.D7 r6 = com.google.android.gms.internal.ads.H7.H9
            java.lang.Object r6 = r7.a(r6)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            if (r3 < r6) goto L_0x0291
            Q1.j.i(r19)
            r9.r(r12)
            goto L_0x0340
        L_0x0291:
            java.lang.Long r3 = java.lang.Long.valueOf(r12)
            boolean r6 = r2.containsKey(r3)
            if (r6 == 0) goto L_0x02a3
            Q1.j.d(r17)
            r9.r(r12)
            goto L_0x0340
        L_0x02a3:
            java.lang.Object r0 = r1.get(r0)
            r17 = r0
            java.lang.String r17 = (java.lang.String) r17
            boolean r0 = android.text.TextUtils.isEmpty(r17)
            if (r0 == 0) goto L_0x02b9
            Q1.j.i(r16)
            r9.r(r12)
            goto L_0x0340
        L_0x02b9:
            com.google.android.gms.internal.ads.wf r0 = r5.f17382d
            r17.getClass()
            android.content.Context r14 = r0.f17379a
            com.google.android.gms.internal.ads.ot r15 = new com.google.android.gms.internal.ads.ot
            com.google.android.gms.internal.ads.G9 r0 = r0.f17380b
            r1 = 19
            r15.<init>((int) r1, (java.lang.Object) r0)
            com.google.android.gms.internal.ads.kl r11 = new com.google.android.gms.internal.ads.kl
            com.google.android.gms.internal.ads.pf r0 = r5.f17381c
            r16 = r0
            r11.<init>(r12, r14, r15, r16, r17)
            r0 = r17
            r2.put(r3, r11)
            r9.getClass()
            com.google.android.gms.internal.ads.o6 r1 = new com.google.android.gms.internal.ads.o6
            r1.<init>((java.lang.String) r10)
            java.lang.Long r2 = java.lang.Long.valueOf(r12)
            r1.f15506r = r2
            r1.f15508t = r8
            r9.s(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Created H5 interstitial #"
            r1.<init>(r2)
            r1.append(r12)
            r1.append(r4)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            P1.F.m(r0)
            goto L_0x0340
        L_0x0302:
            r18 = r5
            java.lang.String r0 = java.lang.String.valueOf(r8)
            java.lang.String r1 = "H5 gmsg did not contain a valid object id: "
            java.lang.String r0 = r1.concat(r0)
            Q1.j.d(r0)
            goto L_0x0340
        L_0x0312:
            r18 = r5
            java.util.Collection r0 = r2.values()
            java.util.Iterator r0 = r0.iterator()
        L_0x031c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x032c
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.ads.hl r1 = (com.google.android.gms.internal.ads.C1214hl) r1
            r1.a()
            goto L_0x031c
        L_0x032c:
            r2.clear()
            goto L_0x0340
        L_0x0330:
            r18 = r5
            r2.clear()
            r9.getClass()
            com.google.android.gms.internal.ads.o6 r0 = new com.google.android.gms.internal.ads.o6
            r0.<init>((java.lang.String) r11)
            r9.s(r0)
        L_0x0340:
            r25.writeNoException()
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1257il.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }
}
