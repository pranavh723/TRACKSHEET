package com.google.android.gms.internal.ads;

import Q1.j;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.s9  reason: case insensitive filesystem */
public final /* synthetic */ class C1676s9 implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f16433r;

    public /* synthetic */ C1676s9(int i6) {
        this.f16433r = i6;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v13, resolved type: com.google.android.gms.internal.ads.re} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v32, resolved type: com.google.android.gms.internal.ads.re} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v33, resolved type: com.google.android.gms.internal.ads.re} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v34, resolved type: com.google.android.gms.internal.ads.re} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v35, resolved type: com.google.android.gms.internal.ads.re} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v36, resolved type: com.google.android.gms.internal.ads.re} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v38, resolved type: com.google.android.gms.internal.ads.re} */
    /* JADX WARNING: type inference failed for: r0v14, types: [com.google.android.gms.internal.ads.pe, com.google.android.gms.internal.ads.oe] */
    /* JADX WARNING: type inference failed for: r0v22, types: [com.google.android.gms.internal.ads.oe, com.google.android.gms.internal.ads.se, com.google.android.gms.internal.ads.Rd] */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01b0, code lost:
        if (r3.setExecutable(true, false) == false) goto L_0x01b2;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00e0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a(java.lang.Object r13, java.util.Map r14) {
        /*
            r12 = this;
            com.google.android.gms.internal.ads.Ke r13 = (com.google.android.gms.internal.ads.C0767Ke) r13
            r0 = 3
            boolean r0 = Q1.j.l(r0)
            if (r0 == 0) goto L_0x0020
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r14)
            java.lang.String r1 = "google.afma.Notify_dt"
            r0.remove(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Precache GMSG: "
            java.lang.String r0 = r1.concat(r0)
            Q1.j.d(r0)
        L_0x0020:
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.je r0 = r0.f2732z
            java.lang.String r1 = "abort"
            boolean r1 = r14.containsKey(r1)
            if (r1 == 0) goto L_0x0038
            boolean r13 = r0.b(r13)
            if (r13 != 0) goto L_0x0225
            java.lang.String r13 = "Precache abort but no precache task running."
            Q1.j.i(r13)
            return
        L_0x0038:
            java.lang.String r1 = "src"
            java.lang.Object r1 = r14.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "periodicReportIntervalMs"
            java.lang.Integer r2 = c(r2, r14)
            java.lang.String r3 = "exoPlayerRenderingIntervalMs"
            c(r3, r14)
            java.lang.String r3 = "exoPlayerIdleIntervalMs"
            c(r3, r14)
            com.google.android.gms.internal.ads.Vd r3 = new com.google.android.gms.internal.ads.Vd
            java.lang.String r4 = "flags"
            java.lang.Object r4 = r14.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            r3.<init>(r4)
            r4 = 0
            if (r1 == 0) goto L_0x01ce
            r5 = 1
            java.lang.String[] r6 = new java.lang.String[r5]
            r7 = 0
            r6[r7] = r1
            java.lang.String r8 = "demuxed"
            java.lang.Object r8 = r14.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L_0x0097
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch:{ JSONException -> 0x008d }
            r6.<init>(r8)     // Catch:{ JSONException -> 0x008d }
            int r9 = r6.length()     // Catch:{ JSONException -> 0x008d }
            java.lang.String[] r9 = new java.lang.String[r9]     // Catch:{ JSONException -> 0x008d }
            r10 = r7
        L_0x007c:
            int r11 = r6.length()     // Catch:{ JSONException -> 0x008d }
            if (r10 >= r11) goto L_0x008b
            java.lang.String r11 = r6.getString(r10)     // Catch:{ JSONException -> 0x008d }
            r9[r10] = r11     // Catch:{ JSONException -> 0x008d }
            int r10 = r10 + 1
            goto L_0x007c
        L_0x008b:
            r6 = r9
            goto L_0x0097
        L_0x008d:
            java.lang.String r6 = "Malformed demuxed URL list for precache: "
            java.lang.String r6 = r6.concat(r8)
            Q1.j.i(r6)
            r6 = r4
        L_0x0097:
            if (r6 != 0) goto L_0x009d
            java.lang.String[] r6 = new java.lang.String[r5]
            r6[r7] = r1
        L_0x009d:
            boolean r8 = r3.f12424k
            if (r8 == 0) goto L_0x00c2
            java.util.ArrayList r0 = r0.f14685r
            java.util.Iterator r0 = r0.iterator()
        L_0x00a7:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L_0x00c0
            java.lang.Object r8 = r0.next()
            com.google.android.gms.internal.ads.ie r8 = (com.google.android.gms.internal.ads.C1251ie) r8
            com.google.android.gms.internal.ads.Ke r9 = r8.f14565t
            if (r9 != r13) goto L_0x00a7
            java.lang.String r9 = r8.f14567v
            boolean r9 = r1.equals(r9)
            if (r9 == 0) goto L_0x00a7
            goto L_0x00d8
        L_0x00c0:
            r8 = r4
            goto L_0x00d8
        L_0x00c2:
            java.util.ArrayList r0 = r0.f14685r
            java.util.Iterator r0 = r0.iterator()
        L_0x00c8:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L_0x00c0
            java.lang.Object r8 = r0.next()
            com.google.android.gms.internal.ads.ie r8 = (com.google.android.gms.internal.ads.C1251ie) r8
            com.google.android.gms.internal.ads.Ke r9 = r8.f14565t
            if (r9 != r13) goto L_0x00c8
        L_0x00d8:
            if (r8 == 0) goto L_0x00e0
            java.lang.String r13 = "Precache task is already running."
            Q1.j.i(r13)
            return
        L_0x00e0:
            A.j r0 = r13.i()
            if (r0 != 0) goto L_0x00ec
            java.lang.String r13 = "Precache requires a dependency provider."
            Q1.j.i(r13)
            return
        L_0x00ec:
            java.lang.String r0 = "player"
            java.lang.Integer r0 = c(r0, r14)
            if (r0 != 0) goto L_0x00f8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
        L_0x00f8:
            if (r2 == 0) goto L_0x0101
            int r2 = r2.intValue()
            r13.H0(r2)
        L_0x0101:
            int r0 = r0.intValue()
            A.j r2 = r13.i()
            java.lang.Object r2 = r2.f100t
            if (r0 <= 0) goto L_0x0160
            java.util.concurrent.atomic.AtomicInteger r0 = com.google.android.gms.internal.ads.C0697Ae.f8768M
            int r0 = r0.get()
            int r2 = r3.f12421g
            if (r0 >= r2) goto L_0x0138
            com.google.android.gms.internal.ads.se r0 = new com.google.android.gms.internal.ads.se
            r0.<init>(r13)
            android.content.Context r2 = r13.getContext()
            com.google.android.gms.internal.ads.Ae r5 = new com.google.android.gms.internal.ads.Ae
            java.lang.ref.WeakReference r7 = r0.f15560t
            java.lang.Object r7 = r7.get()
            com.google.android.gms.internal.ads.Ke r7 = (com.google.android.gms.internal.ads.C0767Ke) r7
            r5.<init>(r2, r3, r7, r4)
            java.lang.String r2 = "ExoPlayerAdapter initialized."
            Q1.j.h(r2)
            r0.f16452u = r5
            r5.f8769A = r0
            goto L_0x01c5
        L_0x0138:
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f10073n
            M1.r r4 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c
            java.lang.Object r2 = r4.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0150
            java.util.concurrent.atomic.AtomicInteger r0 = com.google.android.gms.internal.ads.C1644re.f16241F
            int r0 = r0.get()
        L_0x0150:
            int r2 = r3.f12416b
            if (r0 >= r2) goto L_0x015a
            com.google.android.gms.internal.ads.re r0 = new com.google.android.gms.internal.ads.re
            r0.<init>(r13, r3)
            goto L_0x01c5
        L_0x015a:
            com.google.android.gms.internal.ads.qe r0 = new com.google.android.gms.internal.ads.qe
            r0.<init>(r13)
            goto L_0x01c5
        L_0x0160:
            com.google.android.gms.internal.ads.pe r0 = new com.google.android.gms.internal.ads.pe
            r0.<init>(r13)
            android.content.Context r2 = r0.f15558r
            java.io.File r2 = r2.getCacheDir()
            if (r2 != 0) goto L_0x0173
            java.lang.String r2 = "Context.getCacheDir() returned null"
            Q1.j.i(r2)
            goto L_0x01c5
        L_0x0173:
            java.io.File r3 = new java.io.File
            java.io.File r8 = new java.io.File
            java.lang.String r9 = "admobVideoStreams"
            r8.<init>(r2, r9)
            java.lang.String r2 = r8.getPath()
            r3.<init>(r2)
            r0.f15834u = r3
            boolean r2 = r3.isDirectory()
            if (r2 != 0) goto L_0x01a6
            boolean r2 = r3.mkdirs()
            if (r2 == 0) goto L_0x0192
            goto L_0x01a6
        L_0x0192:
            java.lang.String r2 = r3.getAbsolutePath()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = "Could not create preload cache directory at "
            java.lang.String r2 = r3.concat(r2)
            Q1.j.i(r2)
            r0.f15834u = r4
            goto L_0x01c5
        L_0x01a6:
            boolean r2 = r3.setReadable(r5, r7)
            if (r2 == 0) goto L_0x01b2
            boolean r2 = r3.setExecutable(r5, r7)
            if (r2 != 0) goto L_0x01c5
        L_0x01b2:
            java.lang.String r2 = r3.getAbsolutePath()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = "Could not set cache file permissions at "
            java.lang.String r2 = r3.concat(r2)
            Q1.j.i(r2)
            r0.f15834u = r4
        L_0x01c5:
            com.google.android.gms.internal.ads.ie r2 = new com.google.android.gms.internal.ads.ie
            r2.<init>(r13, r0, r1, r6)
            r2.q()
            goto L_0x01e9
        L_0x01ce:
            java.util.ArrayList r0 = r0.f14685r
            java.util.Iterator r0 = r0.iterator()
        L_0x01d4:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01e5
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.ads.ie r1 = (com.google.android.gms.internal.ads.C1251ie) r1
            com.google.android.gms.internal.ads.Ke r2 = r1.f14565t
            if (r2 != r13) goto L_0x01d4
            r4 = r1
        L_0x01e5:
            if (r4 == 0) goto L_0x0226
            com.google.android.gms.internal.ads.oe r0 = r4.f14566u
        L_0x01e9:
            java.lang.String r13 = "minBufferMs"
            java.lang.Integer r13 = c(r13, r14)
            if (r13 == 0) goto L_0x01f8
            int r13 = r13.intValue()
            r0.p(r13)
        L_0x01f8:
            java.lang.String r13 = "maxBufferMs"
            java.lang.Integer r13 = c(r13, r14)
            if (r13 == 0) goto L_0x0207
            int r13 = r13.intValue()
            r0.o(r13)
        L_0x0207:
            java.lang.String r13 = "bufferForPlaybackMs"
            java.lang.Integer r13 = c(r13, r14)
            if (r13 == 0) goto L_0x0216
            int r13 = r13.intValue()
            r0.m(r13)
        L_0x0216:
            java.lang.String r13 = "bufferForPlaybackAfterRebufferMs"
            java.lang.Integer r13 = c(r13, r14)
            if (r13 == 0) goto L_0x0225
            int r13 = r13.intValue()
            r0.n(r13)
        L_0x0225:
            return
        L_0x0226:
            java.lang.String r13 = "Precache must specify a source."
            Q1.j.i(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1676s9.a(java.lang.Object, java.util.Map):void");
    }

    public static final Integer c(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt((String) map.get(str)));
        } catch (NumberFormatException unused) {
            j.i("Precache invalid numeric parameter '" + str + "': " + ((String) map.get(str)));
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v29, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v31, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v32, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v8, resolved type: int} */
    /* JADX WARNING: type inference failed for: r16v6 */
    /* JADX WARNING: type inference failed for: r3v31, types: [com.google.android.gms.internal.ads.At, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x03cf  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x03dd  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.lang.Object r19, java.util.Map r20) {
        /*
            r18 = this;
            r0 = r20
            r2 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            r7 = r18
            int r8 = r7.f16433r
            switch(r8) {
                case 0: goto L_0x081e;
                case 1: goto L_0x07aa;
                case 2: goto L_0x076e;
                case 3: goto L_0x0654;
                case 4: goto L_0x061d;
                case 5: goto L_0x05c4;
                case 6: goto L_0x05a5;
                case 7: goto L_0x0586;
                case 8: goto L_0x0551;
                case 9: goto L_0x0469;
                case 10: goto L_0x0436;
                case 11: goto L_0x0403;
                case 12: goto L_0x0376;
                case 13: goto L_0x033a;
                case 14: goto L_0x02eb;
                case 15: goto L_0x025a;
                case 16: goto L_0x021e;
                case 17: goto L_0x01f1;
                case 18: goto L_0x01dd;
                case 19: goto L_0x01c7;
                case 20: goto L_0x01b9;
                case 21: goto L_0x01a4;
                case 22: goto L_0x0180;
                case 23: goto L_0x0116;
                case 24: goto L_0x00f3;
                case 25: goto L_0x0022;
                case 26: goto L_0x001e;
                default: goto L_0x000d;
            }
        L_0x000d:
            r0 = r19
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            java.lang.String r1 = "Show native ad policy validator overlay."
            Q1.j.d(r1)
            android.view.View r0 = r0.L()
            r0.setVisibility(r5)
            return
        L_0x001e:
            r18.a(r19, r20)
            return
        L_0x0022:
            java.lang.String r1 = "Video Meta GMSG: currentTime : "
            r3 = r19
            com.google.android.gms.internal.ads.Ke r3 = (com.google.android.gms.internal.ads.C0767Ke) r3
            com.google.android.gms.internal.ads.We r4 = r3.o()
            java.lang.String r6 = "duration"
            java.lang.String r8 = "1"
            if (r4 != 0) goto L_0x0060
            java.lang.Object r4 = r0.get(r6)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            float r4 = java.lang.Float.parseFloat(r4)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r9 = "customControlsAllowed"
            java.lang.Object r9 = r0.get(r9)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            boolean r9 = r8.equals(r9)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r10 = "clickToExpandAllowed"
            java.lang.Object r10 = r0.get(r10)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            boolean r10 = r8.equals(r10)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            com.google.android.gms.internal.ads.We r11 = new com.google.android.gms.internal.ads.We     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            r11.<init>(r3, r4, r9, r10)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            r3.N(r11)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            r4 = r11
            goto L_0x0060
        L_0x005a:
            r0 = move-exception
            goto L_0x00e4
        L_0x005d:
            r0 = move-exception
            goto L_0x00e4
        L_0x0060:
            java.lang.Object r3 = r0.get(r6)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            float r3 = java.lang.Float.parseFloat(r3)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r6 = "muted"
            java.lang.Object r6 = r0.get(r6)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            boolean r6 = r8.equals(r6)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r8 = "currentTime"
            java.lang.Object r8 = r0.get(r8)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            float r8 = java.lang.Float.parseFloat(r8)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r9 = "playbackState"
            java.lang.Object r9 = r0.get(r9)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            int r9 = java.lang.Integer.parseInt(r9)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            if (r9 < 0) goto L_0x0092
            if (r9 <= r2) goto L_0x0091
            goto L_0x0092
        L_0x0091:
            r5 = r9
        L_0x0092:
            java.lang.String r9 = "aspectRatio"
            java.lang.Object r0 = r0.get(r9)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            boolean r9 = android.text.TextUtils.isEmpty(r0)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            if (r9 == 0) goto L_0x00a2
            r9 = 0
            goto L_0x00a6
        L_0x00a2:
            float r9 = java.lang.Float.parseFloat(r0)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
        L_0x00a6:
            boolean r2 = Q1.j.l(r2)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            if (r2 == 0) goto L_0x00db
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            r2.<init>(r1)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            r2.append(r8)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r1 = " , duration : "
            r2.append(r1)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            r2.append(r3)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r1 = " , isMuted : "
            r2.append(r1)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            r2.append(r6)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r1 = " , playbackState : "
            r2.append(r1)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            r2.append(r5)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r1 = " , aspectRatio : "
            r2.append(r1)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            r2.append(r0)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            java.lang.String r0 = r2.toString()     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            Q1.j.d(r0)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
        L_0x00db:
            r1 = r4
            r4 = r5
            r5 = r6
            r2 = r8
            r6 = r9
            r1.d4(r2, r3, r4, r5, r6)     // Catch:{ NullPointerException -> 0x005d, NumberFormatException -> 0x005a }
            goto L_0x00f2
        L_0x00e4:
            java.lang.String r1 = "Unable to parse videoMeta message."
            Q1.j.g(r1, r0)
            L1.m r1 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g
            java.lang.String r2 = "VideoMetaGmsgHandler.onGmsg"
            r1.h(r2, r0)
        L_0x00f2:
            return
        L_0x00f3:
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            java.util.Set r2 = r0.keySet()
            java.lang.String r3 = "start"
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L_0x0106
            r1.J0(r6)
        L_0x0106:
            java.util.Set r0 = r0.keySet()
            java.lang.String r2 = "stop"
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L_0x0115
            r1.J0(r5)
        L_0x0115:
            return
        L_0x0116:
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            java.util.Set r2 = r0.keySet()
            java.lang.String r3 = "start"
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L_0x013a
            com.google.android.gms.internal.ads.Ye r0 = r1.I()
            java.lang.Object r2 = r0.f12915u
            monitor-enter(r2)
            monitor-exit(r2)     // Catch:{ all -> 0x0137 }
            int r1 = r0.f12908T
            int r1 = r1 + r6
            r0.f12908T = r1
            r0.M()
            goto L_0x017f
        L_0x0137:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0137 }
            throw r0
        L_0x013a:
            java.util.Set r2 = r0.keySet()
            java.lang.String r3 = "stop"
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L_0x0154
            com.google.android.gms.internal.ads.Ye r0 = r1.I()
            int r1 = r0.f12908T
            int r1 = r1 + -1
            r0.f12908T = r1
            r0.M()
            goto L_0x017f
        L_0x0154:
            java.util.Set r0 = r0.keySet()
            java.lang.String r2 = "cancel"
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L_0x017f
            com.google.android.gms.internal.ads.Ye r0 = r1.I()
            com.google.android.gms.internal.ads.y6 r1 = r0.f12913s
            if (r1 == 0) goto L_0x016d
            r2 = 10005(0x2715, float:1.402E-41)
            r1.b(r2)
        L_0x016d:
            r0.f12907S = r6
            r1 = 10004(0x2714, float:1.4019E-41)
            r0.E = r1
            java.lang.String r1 = "Page loaded delay cancel."
            r0.f12895F = r1
            r0.M()
            com.google.android.gms.internal.ads.Re r0 = r0.f12912r
            r0.destroy()
        L_0x017f:
            return
        L_0x0180:
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            java.lang.String r2 = "action"
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r2 = "pause"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0198
            r1.r()
            goto L_0x01a3
        L_0x0198:
            java.lang.String r2 = "resume"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x01a3
            r1.B()
        L_0x01a3:
            return
        L_0x01a4:
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            java.lang.String r2 = "disabled"
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
            r0 = r0 ^ r6
            r1.D(r0)
            return
        L_0x01b9:
            r0 = r19
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            com.google.android.gms.internal.ads.C8 r0 = r0.S()
            if (r0 == 0) goto L_0x01c6
            r0.j()
        L_0x01c6:
            return
        L_0x01c7:
            java.lang.String r1 = "string"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "Received log message: "
            java.lang.String r0 = r1.concat(r0)
            Q1.j.h(r0)
            return
        L_0x01dd:
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            java.lang.String r2 = "custom_close"
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r2 = "1"
            boolean r0 = r2.equals(r0)
            r1.R0(r0)
            return
        L_0x01f1:
            r0 = r19
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            com.google.android.gms.internal.ads.b6 r1 = r0.y()
            if (r1 == 0) goto L_0x0204
            com.google.android.gms.internal.ads.b6 r1 = r0.y()
            com.google.android.gms.internal.ads.Pp r1 = (com.google.android.gms.internal.ads.Pp) r1
            r1.c4(r2)
        L_0x0204:
            O1.d r1 = r0.Y()
            if (r1 == 0) goto L_0x020e
            r1.r()
            goto L_0x021d
        L_0x020e:
            O1.d r0 = r0.G()
            if (r0 == 0) goto L_0x0218
            r0.r()
            goto L_0x021d
        L_0x0218:
            java.lang.String r0 = "A GMSG tried to close something that wasn't an overlay."
            Q1.j.i(r0)
        L_0x021d:
            return
        L_0x021e:
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            java.lang.String r2 = "args"
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch:{ JSONException -> 0x024a }
            r2.<init>(r0)     // Catch:{ JSONException -> 0x024a }
            android.content.Context r0 = r1.getContext()     // Catch:{ JSONException -> 0x024a }
            android.content.SharedPreferences r0 = android.preference.PreferenceManager.getDefaultSharedPreferences(r0)     // Catch:{ JSONException -> 0x024a }
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ JSONException -> 0x024a }
        L_0x023b:
            int r1 = r2.length()     // Catch:{ JSONException -> 0x024a }
            if (r5 >= r1) goto L_0x024c
            java.lang.String r1 = r2.getString(r5)     // Catch:{ JSONException -> 0x024a }
            r0.remove(r1)     // Catch:{ JSONException -> 0x024a }
            int r5 = r5 + r6
            goto L_0x023b
        L_0x024a:
            r0 = move-exception
            goto L_0x0250
        L_0x024c:
            r0.apply()     // Catch:{ JSONException -> 0x024a }
            goto L_0x0259
        L_0x0250:
            L1.m r1 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g
            java.lang.String r2 = "GMSG clear local storage keys handler"
            r1.h(r2, r0)
        L_0x0259:
            return
        L_0x025a:
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            java.lang.String r2 = "args"
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0299 }
            r2.<init>(r0)     // Catch:{ JSONException -> 0x0299 }
            java.util.Iterator r0 = r2.keys()     // Catch:{ JSONException -> 0x0299 }
            android.content.Context r1 = r1.getContext()     // Catch:{ JSONException -> 0x0299 }
            android.content.SharedPreferences r1 = android.preference.PreferenceManager.getDefaultSharedPreferences(r1)     // Catch:{ JSONException -> 0x0299 }
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch:{ JSONException -> 0x0299 }
        L_0x027b:
            boolean r3 = r0.hasNext()     // Catch:{ JSONException -> 0x0299 }
            if (r3 == 0) goto L_0x02dd
            java.lang.Object r3 = r0.next()     // Catch:{ JSONException -> 0x0299 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ JSONException -> 0x0299 }
            java.lang.Object r4 = r2.get(r3)     // Catch:{ JSONException -> 0x0299 }
            boolean r5 = r4 instanceof java.lang.Integer     // Catch:{ JSONException -> 0x0299 }
            if (r5 == 0) goto L_0x029b
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ JSONException -> 0x0299 }
            int r4 = r4.intValue()     // Catch:{ JSONException -> 0x0299 }
            r1.putInt(r3, r4)     // Catch:{ JSONException -> 0x0299 }
            goto L_0x027b
        L_0x0299:
            r0 = move-exception
            goto L_0x02e1
        L_0x029b:
            boolean r5 = r4 instanceof java.lang.Long     // Catch:{ JSONException -> 0x0299 }
            if (r5 == 0) goto L_0x02a9
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ JSONException -> 0x0299 }
            long r4 = r4.longValue()     // Catch:{ JSONException -> 0x0299 }
            r1.putLong(r3, r4)     // Catch:{ JSONException -> 0x0299 }
            goto L_0x027b
        L_0x02a9:
            boolean r5 = r4 instanceof java.lang.Double     // Catch:{ JSONException -> 0x0299 }
            if (r5 == 0) goto L_0x02b7
            java.lang.Double r4 = (java.lang.Double) r4     // Catch:{ JSONException -> 0x0299 }
            float r4 = r4.floatValue()     // Catch:{ JSONException -> 0x0299 }
            r1.putFloat(r3, r4)     // Catch:{ JSONException -> 0x0299 }
            goto L_0x027b
        L_0x02b7:
            boolean r5 = r4 instanceof java.lang.Float     // Catch:{ JSONException -> 0x0299 }
            if (r5 == 0) goto L_0x02c5
            java.lang.Float r4 = (java.lang.Float) r4     // Catch:{ JSONException -> 0x0299 }
            float r4 = r4.floatValue()     // Catch:{ JSONException -> 0x0299 }
            r1.putFloat(r3, r4)     // Catch:{ JSONException -> 0x0299 }
            goto L_0x027b
        L_0x02c5:
            boolean r5 = r4 instanceof java.lang.Boolean     // Catch:{ JSONException -> 0x0299 }
            if (r5 == 0) goto L_0x02d3
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ JSONException -> 0x0299 }
            boolean r4 = r4.booleanValue()     // Catch:{ JSONException -> 0x0299 }
            r1.putBoolean(r3, r4)     // Catch:{ JSONException -> 0x0299 }
            goto L_0x027b
        L_0x02d3:
            boolean r5 = r4 instanceof java.lang.String     // Catch:{ JSONException -> 0x0299 }
            if (r5 == 0) goto L_0x027b
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ JSONException -> 0x0299 }
            r1.putString(r3, r4)     // Catch:{ JSONException -> 0x0299 }
            goto L_0x027b
        L_0x02dd:
            r1.apply()     // Catch:{ JSONException -> 0x0299 }
            goto L_0x02ea
        L_0x02e1:
            L1.m r1 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g
            java.lang.String r2 = "GMSG write local storage KV pairs handler"
            r1.h(r2, r0)
        L_0x02ea:
            return
        L_0x02eb:
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            java.lang.String r2 = "enabled"
            java.lang.Object r0 = r0.get(r2)     // Catch:{ IOException -> 0x030a }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ IOException -> 0x030a }
            com.google.android.gms.internal.ads.s9 r2 = com.google.android.gms.internal.ads.C1808v9.f17164a     // Catch:{ IOException -> 0x030a }
            java.lang.String r2 = "true"
            boolean r2 = com.google.android.gms.internal.ads.J7.L(r0, r2)     // Catch:{ IOException -> 0x030a }
            if (r2 != 0) goto L_0x030c
            java.lang.String r2 = "false"
            boolean r2 = com.google.android.gms.internal.ads.J7.L(r0, r2)     // Catch:{ IOException -> 0x030a }
            if (r2 == 0) goto L_0x0339
            goto L_0x030c
        L_0x030a:
            r0 = move-exception
            goto L_0x0330
        L_0x030c:
            android.content.Context r1 = r1.getContext()     // Catch:{ IOException -> 0x030a }
            com.google.android.gms.internal.ads.ot r1 = com.google.android.gms.internal.ads.C1528ot.c(r1)     // Catch:{ IOException -> 0x030a }
            boolean r0 = java.lang.Boolean.parseBoolean(r0)     // Catch:{ IOException -> 0x030a }
            r1.getClass()     // Catch:{ IOException -> 0x030a }
            java.lang.Class<com.google.android.gms.internal.ads.ot> r2 = com.google.android.gms.internal.ads.C1528ot.class
            monitor-enter(r2)     // Catch:{ IOException -> 0x030a }
            java.lang.Object r1 = r1.f15724s     // Catch:{ all -> 0x032d }
            com.google.android.gms.internal.ads.Xr r1 = (com.google.android.gms.internal.ads.Xr) r1     // Catch:{ all -> 0x032d }
            java.lang.String r3 = "paidv2_user_option"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ all -> 0x032d }
            r1.g(r3, r0)     // Catch:{ all -> 0x032d }
            monitor-exit(r2)     // Catch:{ all -> 0x032d }
            goto L_0x0339
        L_0x032d:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x032d }
            throw r0     // Catch:{ IOException -> 0x030a }
        L_0x0330:
            java.lang.String r1 = "DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled"
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r2 = r2.f2714g
            r2.h(r1, r0)
        L_0x0339:
            return
        L_0x033a:
            r0 = r19
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            android.content.Context r1 = r0.getContext()     // Catch:{ IOException -> 0x0367 }
            com.google.android.gms.internal.ads.qt r1 = com.google.android.gms.internal.ads.C1616qt.f(r1)     // Catch:{ IOException -> 0x0367 }
            r1.getClass()     // Catch:{ IOException -> 0x0367 }
            java.lang.Class<com.google.android.gms.internal.ads.qt> r2 = com.google.android.gms.internal.ads.C1616qt.class
            monitor-enter(r2)     // Catch:{ IOException -> 0x0367 }
            r1.d(r5)     // Catch:{ all -> 0x0369 }
            monitor-exit(r2)     // Catch:{ all -> 0x0369 }
            android.content.Context r1 = r0.getContext()     // Catch:{ IOException -> 0x0367 }
            com.google.android.gms.internal.ads.rt r1 = com.google.android.gms.internal.ads.C1659rt.g(r1)     // Catch:{ IOException -> 0x0367 }
            r1.h()     // Catch:{ IOException -> 0x0367 }
            android.content.Context r0 = r0.getContext()     // Catch:{ IOException -> 0x0367 }
            com.google.android.gms.internal.ads.tt r0 = com.google.android.gms.internal.ads.C1747tt.j(r0)     // Catch:{ IOException -> 0x0367 }
            r0.M()     // Catch:{ IOException -> 0x0367 }
            goto L_0x0375
        L_0x0367:
            r0 = move-exception
            goto L_0x036c
        L_0x0369:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0369 }
            throw r0     // Catch:{ IOException -> 0x0367 }
        L_0x036c:
            L1.m r1 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g
            java.lang.String r2 = "DefaultGmsgHandlers.ResetPaid"
            r1.h(r2, r0)
        L_0x0375:
            return
        L_0x0376:
            r0 = r19
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            L1.m r0 = L1.m.f2706B
            M4.b0 r0 = r0.f2724r
            boolean r1 = r0.f3109u
            if (r1 == 0) goto L_0x03fd
            java.lang.Object r1 = r0.f3111w
            com.google.android.gms.internal.ads.ot r1 = (com.google.android.gms.internal.ads.C1528ot) r1
            if (r1 != 0) goto L_0x038a
            goto L_0x03fd
        L_0x038a:
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.ib
            M1.r r4 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c
            java.lang.Object r2 = r4.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x03ac
            java.lang.Object r2 = r0.f3108t
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x03ac
            java.lang.Object r2 = r0.f3108t
            java.lang.String r2 = (java.lang.String) r2
        L_0x03aa:
            r3 = 0
            goto L_0x03be
        L_0x03ac:
            java.lang.Object r2 = r0.f3107s
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L_0x03b5
            r3 = r2
            r2 = 0
            goto L_0x03be
        L_0x03b5:
            java.lang.String r2 = "Missing session token and/or appId"
            java.lang.String r4 = "onLMDupdate"
            r0.h(r2, r4)
            r2 = 0
            goto L_0x03aa
        L_0x03be:
            com.google.android.gms.internal.ads.zt r4 = new com.google.android.gms.internal.ads.zt
            r4.<init>(r3, r2)
            java.lang.Object r0 = r0.f3112x
            N0.h r0 = (N0.h) r0
            java.lang.Object r1 = r1.f15724s
            com.google.android.gms.internal.ads.Ht r1 = (com.google.android.gms.internal.ads.Ht) r1
            com.google.android.gms.internal.ads.Yb r5 = r1.f10225a
            if (r5 != 0) goto L_0x03dd
            java.lang.String r0 = "Play Store not found."
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "error: %s"
            com.google.android.gms.internal.ads.lx r2 = com.google.android.gms.internal.ads.Ht.f10223c
            r2.b(r1, r0)
            goto L_0x0402
        L_0x03dd:
            java.lang.String[] r2 = new java.lang.String[]{r3, r2}
            java.util.List r2 = java.util.Arrays.asList(r2)
            java.lang.String r3 = "Failed to apply OverlayDisplayDismissRequest: missing appId and sessionToken."
            boolean r2 = com.google.android.gms.internal.ads.Ht.c(r0, r3, r2)
            if (r2 != 0) goto L_0x03ee
            goto L_0x0402
        L_0x03ee:
            com.google.android.gms.internal.ads.t r2 = new com.google.android.gms.internal.ads.t
            r3 = 6
            r2.<init>((java.lang.Object) r1, (java.lang.Object) r4, (java.lang.Object) r0, (int) r3)
            com.google.android.gms.internal.ads.Kt r0 = new com.google.android.gms.internal.ads.Kt
            r0.<init>(r5, r2, r6)
            r5.l(r0)
            goto L_0x0402
        L_0x03fd:
            java.lang.String r0 = "LastMileDelivery not connected"
            P1.F.m(r0)
        L_0x0402:
            return
        L_0x0403:
            r0 = r19
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            L1.m r0 = L1.m.f2706B
            M4.b0 r0 = r0.f2724r
            boolean r1 = r0.f3109u
            if (r1 == 0) goto L_0x0430
            java.lang.Object r1 = r0.f3111w
            com.google.android.gms.internal.ads.ot r1 = (com.google.android.gms.internal.ads.C1528ot) r1
            if (r1 != 0) goto L_0x0416
            goto L_0x0430
        L_0x0416:
            com.google.android.gms.internal.ads.Dt r2 = r0.k()
            java.lang.Object r3 = r0.f3112x
            N0.h r3 = (N0.h) r3
            java.lang.Object r1 = r1.f15724s
            com.google.android.gms.internal.ads.Ht r1 = (com.google.android.gms.internal.ads.Ht) r1
            r1.a(r2, r3, r4)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r2 = "onLMDOverlayCollapse"
            r0.g(r2, r1)
            goto L_0x0435
        L_0x0430:
            java.lang.String r0 = "LastMileDelivery not connected"
            P1.F.m(r0)
        L_0x0435:
            return
        L_0x0436:
            r0 = r19
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            L1.m r0 = L1.m.f2706B
            M4.b0 r0 = r0.f2724r
            boolean r1 = r0.f3109u
            if (r1 == 0) goto L_0x0463
            java.lang.Object r1 = r0.f3111w
            com.google.android.gms.internal.ads.ot r1 = (com.google.android.gms.internal.ads.C1528ot) r1
            if (r1 != 0) goto L_0x0449
            goto L_0x0463
        L_0x0449:
            com.google.android.gms.internal.ads.Dt r2 = r0.k()
            java.lang.Object r3 = r0.f3112x
            N0.h r3 = (N0.h) r3
            java.lang.Object r1 = r1.f15724s
            com.google.android.gms.internal.ads.Ht r1 = (com.google.android.gms.internal.ads.Ht) r1
            r1.a(r2, r3, r6)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r2 = "onLMDOverlayExpand"
            r0.g(r2, r1)
            goto L_0x0468
        L_0x0463:
            java.lang.String r0 = "LastMileDelivery not connected"
            P1.F.m(r0)
        L_0x0468:
            return
        L_0x0469:
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            java.lang.String r2 = "appId"
            java.lang.Object r3 = r0.get(r2)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L_0x0482
            java.lang.String r0 = "Missing App Id, cannot show LMD Overlay without it"
            P1.F.m(r0)
            goto L_0x0548
        L_0x0482:
            com.google.android.gms.internal.ads.At r3 = new com.google.android.gms.internal.ads.At
            r3.<init>()
            r5 = 8388691(0x800053, float:1.175506E-38)
            r3.f8906c = r5
            byte r5 = r3.f8910g
            r5 = r5 | r6
            byte r5 = (byte) r5
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.f8907d = r8
            r5 = r5 | r4
            byte r5 = (byte) r5
            r5 = r5 | 4
            byte r5 = (byte) r5
            r5 = r5 | 8
            byte r5 = (byte) r5
            r3.f8910g = r5
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            r3.f8905b = r2
            int r2 = r1.getWidth()
            r3.f8908e = r2
            byte r2 = r3.f8910g
            r2 = r2 | 16
            byte r2 = (byte) r2
            r3.f8910g = r2
            android.view.View r2 = r1.L()
            android.os.IBinder r2 = r2.getWindowToken()
            if (r2 == 0) goto L_0x0549
            r3.f8904a = r2
            java.lang.String r2 = "gravityX"
            boolean r5 = r0.containsKey(r2)
            if (r5 == 0) goto L_0x04ed
            java.lang.String r5 = "gravityY"
            boolean r8 = r0.containsKey(r5)
            if (r8 == 0) goto L_0x04ed
            java.lang.Object r5 = r0.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            int r5 = java.lang.Integer.parseInt(r5)
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = java.lang.Integer.parseInt(r2)
            r2 = r2 | r5
            r3.f8906c = r2
            byte r2 = r3.f8910g
            r2 = r2 | r6
            byte r2 = (byte) r2
            r3.f8910g = r2
            goto L_0x04f7
        L_0x04ed:
            r2 = 81
            r3.f8906c = r2
            byte r2 = r3.f8910g
            r2 = r2 | r6
            byte r2 = (byte) r2
            r3.f8910g = r2
        L_0x04f7:
            java.lang.String r2 = "verticalMargin"
            boolean r5 = r0.containsKey(r2)
            if (r5 == 0) goto L_0x0512
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            float r2 = java.lang.Float.parseFloat(r2)
            r3.f8907d = r2
            byte r2 = r3.f8910g
            r2 = r2 | r4
            byte r2 = (byte) r2
            r3.f8910g = r2
            goto L_0x051d
        L_0x0512:
            r2 = 1017370378(0x3ca3d70a, float:0.02)
            r3.f8907d = r2
            byte r2 = r3.f8910g
            r2 = r2 | r4
            byte r2 = (byte) r2
            r3.f8910g = r2
        L_0x051d:
            java.lang.String r2 = "enifd"
            boolean r4 = r0.containsKey(r2)
            if (r4 == 0) goto L_0x052d
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            r3.f8909f = r0
        L_0x052d:
            L1.m r0 = L1.m.f2706B     // Catch:{ NullPointerException -> 0x0539 }
            M4.b0 r0 = r0.f2724r     // Catch:{ NullPointerException -> 0x0539 }
            com.google.android.gms.internal.ads.Bt r2 = r3.a()     // Catch:{ NullPointerException -> 0x0539 }
            r0.i(r1, r2)     // Catch:{ NullPointerException -> 0x0539 }
            goto L_0x0548
        L_0x0539:
            r0 = move-exception
            L1.m r1 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g
            java.lang.String r2 = "DefaultGmsgHandlers.ShowLMDOverlay"
            r1.h(r2, r0)
            java.lang.String r0 = "Missing parameters for LMD Overlay show request"
            P1.F.m(r0)
        L_0x0548:
            return
        L_0x0549:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null windowToken"
            r0.<init>(r1)
            throw r0
        L_0x0551:
            r0 = r19
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            L1.m r1 = L1.m.f2706B
            M4.b0 r1 = r1.f2724r
            android.content.Context r2 = r0.getContext()
            monitor-enter(r1)
            r1.f3110v = r0     // Catch:{ all -> 0x056f }
            boolean r0 = r1.j(r2)     // Catch:{ all -> 0x056f }
            if (r0 != 0) goto L_0x0571
            java.lang.String r0 = "Unable to bind"
            java.lang.String r2 = "on_play_store_bind"
            r1.h(r0, r2)     // Catch:{ all -> 0x056f }
            monitor-exit(r1)
            goto L_0x0583
        L_0x056f:
            r0 = move-exception
            goto L_0x0584
        L_0x0571:
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ all -> 0x056f }
            r0.<init>()     // Catch:{ all -> 0x056f }
            java.lang.String r2 = "action"
            java.lang.String r3 = "fetch_completed"
            r0.put(r2, r3)     // Catch:{ all -> 0x056f }
            java.lang.String r2 = "on_play_store_bind"
            r1.g(r2, r0)     // Catch:{ all -> 0x056f }
            monitor-exit(r1)
        L_0x0583:
            return
        L_0x0584:
            monitor-exit(r1)     // Catch:{ all -> 0x056f }
            throw r0
        L_0x0586:
            r0 = r19
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            com.google.android.gms.internal.ads.C8 r1 = r0.S()
            java.lang.String r2 = "nativeClickMetaReady"
            if (r1 == 0) goto L_0x059c
            org.json.JSONObject r1 = r1.e()
            if (r1 == 0) goto L_0x059c
            r0.j(r2, r1)
            goto L_0x05a4
        L_0x059c:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r0.j(r2, r1)
        L_0x05a4:
            return
        L_0x05a5:
            r0 = r19
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            com.google.android.gms.internal.ads.C8 r1 = r0.S()
            java.lang.String r2 = "nativeAdViewSignalsReady"
            if (r1 == 0) goto L_0x05bb
            org.json.JSONObject r1 = r1.a()
            if (r1 == 0) goto L_0x05bb
            r0.j(r2, r1)
            goto L_0x05c3
        L_0x05bb:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r0.j(r2, r1)
        L_0x05c3:
            return
        L_0x05c4:
            r0 = r19
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            android.content.Context r1 = r0.getContext()
            java.lang.String r2 = "window"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.WindowManager r1 = (android.view.WindowManager) r1
            L1.m r2 = L1.m.f2706B
            P1.K r2 = r2.f2710c
            r2 = r0
            android.view.View r2 = (android.view.View) r2
            android.util.DisplayMetrics r3 = new android.util.DisplayMetrics
            r3.<init>()
            android.view.Display r1 = r1.getDefaultDisplay()
            r1.getMetrics(r3)
            int r1 = r3.widthPixels
            int r3 = r3.heightPixels
            int[] r4 = new int[r4]
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            r2.getLocationInWindow(r4)
            r2 = r4[r5]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r5 = "xInPixels"
            r8.put(r5, r2)
            r2 = r4[r6]
            java.lang.String r4 = "yInPixels"
            java.lang.String r5 = "windowWidthInPixels"
            androidx.fragment.app.C0564w.p(r2, r8, r4, r1, r5)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.String r2 = "windowHeightInPixels"
            r8.put(r2, r1)
            java.lang.String r1 = "locationReady"
            r0.a(r1, r8)
            java.lang.String r0 = "GET LOCATION COMPILED"
            Q1.j.i(r0)
            return
        L_0x061d:
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            com.google.android.gms.internal.ads.s9 r2 = com.google.android.gms.internal.ads.C1808v9.f17164a
            java.lang.String r2 = "u"
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0633
            java.lang.String r0 = "URL missing from httpTrack GMSG."
            Q1.j.i(r0)
            goto L_0x0653
        L_0x0633:
            com.google.android.gms.internal.ads.sq r2 = r1.D0()
            if (r2 == 0) goto L_0x0640
            com.google.android.gms.internal.ads.sq r2 = r1.D0()
            y0.c r3 = r2.f16639x0
            goto L_0x0641
        L_0x0640:
            r3 = 0
        L_0x0641:
            P1.x r2 = new P1.x
            android.content.Context r4 = r1.getContext()
            Q1.a r1 = r1.m()
            java.lang.String r1 = r1.f5011r
            r2.<init>(r4, r1, r0, r3)
            r2.q()
        L_0x0653:
            return
        L_0x0654:
            r2 = r19
            com.google.android.gms.internal.ads.Ke r2 = (com.google.android.gms.internal.ads.C0767Ke) r2
            java.lang.String r8 = "openableIntents"
            android.content.Context r9 = r2.getContext()
            android.content.pm.PackageManager r9 = r9.getPackageManager()
            java.lang.String r10 = "data"
            java.lang.Object r0 = r0.get(r10)
            java.lang.String r0 = (java.lang.String) r0
            org.json.JSONObject r10 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0765 }
            r10.<init>(r0)     // Catch:{ JSONException -> 0x0765 }
            java.lang.String r0 = "intents"
            org.json.JSONArray r10 = r10.getJSONArray(r0)     // Catch:{ JSONException -> 0x075c }
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>()
            r12 = r5
        L_0x067b:
            int r0 = r10.length()
            if (r12 >= r0) goto L_0x0758
            org.json.JSONObject r0 = r10.getJSONObject(r12)     // Catch:{ JSONException -> 0x0745 }
            java.lang.String r13 = "id"
            java.lang.String r13 = r0.optString(r13)
            java.lang.String r14 = "u"
            java.lang.String r14 = r0.optString(r14)
            java.lang.String r15 = "i"
            java.lang.String r15 = r0.optString(r15)
            java.lang.String r3 = "m"
            java.lang.String r3 = r0.optString(r3)
            r16 = r6
            java.lang.String r6 = "p"
            java.lang.String r6 = r0.optString(r6)
            java.lang.String r1 = "c"
            java.lang.String r1 = r0.optString(r1)
            java.lang.String r4 = "intent_url"
            java.lang.String r4 = r0.optString(r4)
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L_0x06d0
            android.content.Intent r0 = android.content.Intent.parseUri(r4, r5)     // Catch:{ URISyntaxException -> 0x06be }
            r17 = r5
            goto L_0x06d3
        L_0x06be:
            r0 = move-exception
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r17 = r5
            java.lang.String r5 = "Error parsing the url: "
            java.lang.String r4 = r5.concat(r4)
            Q1.j.g(r4, r0)
        L_0x06ce:
            r0 = 0
            goto L_0x06d3
        L_0x06d0:
            r17 = r5
            goto L_0x06ce
        L_0x06d3:
            if (r0 != 0) goto L_0x071e
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            boolean r4 = android.text.TextUtils.isEmpty(r14)
            if (r4 != 0) goto L_0x06e7
            android.net.Uri r4 = android.net.Uri.parse(r14)
            r0.setData(r4)
        L_0x06e7:
            boolean r4 = android.text.TextUtils.isEmpty(r15)
            if (r4 != 0) goto L_0x06f0
            r0.setAction(r15)
        L_0x06f0:
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L_0x06f9
            r0.setType(r3)
        L_0x06f9:
            boolean r3 = android.text.TextUtils.isEmpty(r6)
            if (r3 != 0) goto L_0x0702
            r0.setPackage(r6)
        L_0x0702:
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L_0x071e
            java.lang.String r3 = "/"
            r4 = 2
            java.lang.String[] r1 = r1.split(r3, r4)
            int r3 = r1.length
            if (r3 != r4) goto L_0x071e
            android.content.ComponentName r3 = new android.content.ComponentName
            r4 = r1[r17]
            r1 = r1[r16]
            r3.<init>(r4, r1)
            r0.setComponent(r3)
        L_0x071e:
            r1 = r0
            r3 = 65536(0x10000, float:9.18355E-41)
            android.content.pm.ResolveInfo r0 = r9.resolveActivity(r1, r3)     // Catch:{ NullPointerException -> 0x0726 }
            goto L_0x0733
        L_0x0726:
            r0 = move-exception
            L1.m r3 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r3 = r3.f2714g
            java.lang.String r1 = r1.toString()
            r3.h(r1, r0)
            r0 = 0
        L_0x0733:
            if (r0 == 0) goto L_0x0738
            r0 = r16
            goto L_0x073a
        L_0x0738:
            r0 = r17
        L_0x073a:
            r11.put(r13, r0)     // Catch:{ JSONException -> 0x073e }
            goto L_0x074f
        L_0x073e:
            r0 = move-exception
            java.lang.String r1 = "Error constructing openable urls response."
            Q1.j.g(r1, r0)
            goto L_0x074f
        L_0x0745:
            r0 = move-exception
            r17 = r5
            r16 = r6
            java.lang.String r1 = "Error parsing the intent data."
            Q1.j.g(r1, r0)
        L_0x074f:
            int r12 = r12 + 1
            r6 = r16
            r5 = r17
            r4 = 2
            goto L_0x067b
        L_0x0758:
            r2.j(r8, r11)
            goto L_0x076d
        L_0x075c:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r2.j(r8, r0)
            goto L_0x076d
        L_0x0765:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r2.j(r8, r0)
        L_0x076d:
            return
        L_0x076e:
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            com.google.android.gms.internal.ads.s9 r2 = com.google.android.gms.internal.ads.C1808v9.f17164a
            java.lang.String r2 = "tx"
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "ty"
            java.lang.Object r3 = r0.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "td"
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ NumberFormatException -> 0x07a4 }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x07a4 }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x07a4 }
            com.google.android.gms.internal.ads.T4 r1 = r1.d0()     // Catch:{ NumberFormatException -> 0x07a4 }
            if (r1 == 0) goto L_0x07a9
            com.google.android.gms.internal.ads.R4 r1 = r1.f11951b     // Catch:{ NumberFormatException -> 0x07a4 }
            r1.i(r2, r3, r0)     // Catch:{ NumberFormatException -> 0x07a4 }
            goto L_0x07a9
        L_0x07a4:
            java.lang.String r0 = "Could not parse touch parameters from gmsg."
            Q1.j.i(r0)
        L_0x07a9:
            return
        L_0x07aa:
            r17 = r5
            r16 = r6
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            com.google.android.gms.internal.ads.s9 r2 = com.google.android.gms.internal.ads.C1808v9.f17164a
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.W7
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L_0x07cc
            java.lang.String r0 = "canOpenAppGmsgHandler disabled."
            Q1.j.i(r0)
            goto L_0x081d
        L_0x07cc:
            java.lang.String r2 = "package_name"
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 == 0) goto L_0x07e0
            java.lang.String r0 = "Package name missing in canOpenApp GMSG."
            Q1.j.i(r0)
            goto L_0x081d
        L_0x07e0:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            android.content.Context r3 = r1.getContext()
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            android.content.Intent r3 = r3.getLaunchIntentForPackage(r0)
            if (r3 == 0) goto L_0x07f6
            r5 = r16
            goto L_0x07f8
        L_0x07f6:
            r5 = r17
        L_0x07f8:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r5)
            r2.put(r0, r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "/canOpenApp;"
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ";"
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = r4.toString()
            P1.F.m(r0)
            java.lang.String r0 = "openableApp"
            r1.a(r0, r2)
        L_0x081d:
            return
        L_0x081e:
            r17 = r5
            r16 = r6
            r1 = r19
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            com.google.android.gms.internal.ads.s9 r2 = com.google.android.gms.internal.ads.C1808v9.f17164a
            java.lang.String r2 = "urls"
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 == 0) goto L_0x083d
            java.lang.String r0 = "URLs missing in canOpenURLs GMSG."
            Q1.j.i(r0)
            goto L_0x08af
        L_0x083d:
            java.lang.String r2 = ","
            java.lang.String[] r0 = r0.split(r2)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            android.content.Context r3 = r1.getContext()
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            int r4 = r0.length
            r5 = r17
        L_0x0853:
            if (r5 >= r4) goto L_0x08aa
            r6 = r0[r5]
            java.lang.String r8 = ";"
            r9 = 2
            java.lang.String[] r10 = r6.split(r8, r9)
            r11 = r10[r17]
            java.lang.String r11 = r11.trim()
            int r12 = r10.length
            r13 = r16
            if (r12 <= r13) goto L_0x0870
            r10 = r10[r13]
            java.lang.String r10 = r10.trim()
            goto L_0x0872
        L_0x0870:
            java.lang.String r10 = "android.intent.action.VIEW"
        L_0x0872:
            android.net.Uri r11 = android.net.Uri.parse(r11)
            android.content.Intent r12 = new android.content.Intent
            r12.<init>(r10, r11)
            r10 = 65536(0x10000, float:9.18355E-41)
            android.content.pm.ResolveInfo r11 = r3.resolveActivity(r12, r10)
            if (r11 == 0) goto L_0x0885
            r13 = 1
            goto L_0x0887
        L_0x0885:
            r13 = r17
        L_0x0887:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r13)
            r2.put(r6, r11)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "/canOpenURLs;"
            r12.<init>(r13)
            r12.append(r6)
            r12.append(r8)
            r12.append(r11)
            java.lang.String r6 = r12.toString()
            P1.F.m(r6)
            r16 = 1
            int r5 = r5 + 1
            goto L_0x0853
        L_0x08aa:
            java.lang.String r0 = "openableURLs"
            r1.a(r0, r2)
        L_0x08af:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1676s9.b(java.lang.Object, java.util.Map):void");
    }
}
