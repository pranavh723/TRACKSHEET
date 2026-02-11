package com.google.android.gms.internal.ads;

import java.io.File;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.pe  reason: case insensitive filesystem */
public final class C1557pe extends C1513oe {

    /* renamed from: w  reason: collision with root package name */
    public static final Set f15832w = Collections.synchronizedSet(new HashSet());

    /* renamed from: x  reason: collision with root package name */
    public static final DecimalFormat f15833x = new DecimalFormat("#,###");

    /* renamed from: u  reason: collision with root package name */
    public File f15834u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f15835v;

    public final void k() {
        this.f15835v = true;
    }

    /* JADX WARNING: type inference failed for: r0v28, types: [com.google.android.gms.internal.ads.lt, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0292, code lost:
        r12 = "downloadTimeout";
        r7 = "Timeout exceeded. Limit: " + java.lang.Long.toString(r21) + " sec";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x02b5, code lost:
        throw new java.io.IOException("stream cache time limit exceeded");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x02b6, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x02b9, code lost:
        r3 = r7;
        r7 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x02bd, code lost:
        r25 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x02c1, code lost:
        r12 = "sizeExceeded";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:?, code lost:
        r7 = "File too big for full file cache. Size: " + java.lang.Integer.toString(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x02e0, code lost:
        throw new java.io.IOException("stream cache file size limit exceeded");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:?, code lost:
        r15.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x02e9, code lost:
        if (Q1.j.l(3) == false) goto L_0x030e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x02eb, code lost:
        Q1.j.d("Preloaded " + f15833x.format((long) r3) + " bytes from " + r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x030e, code lost:
        r8.setReadable(true, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0317, code lost:
        if (r9.isFile() == false) goto L_0x0321;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0319, code lost:
        r9.setLastModified(java.lang.System.currentTimeMillis());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:?, code lost:
        r9.createNewFile();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:?, code lost:
        Q1.e.f5021b.post(new com.google.android.gms.internal.ads.C1469ne((com.google.android.gms.internal.ads.C1513oe) r1, r2, r8.getAbsolutePath(), r3));
        f15832w.remove(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0337, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x033a, code lost:
        r12 = "badUrl";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:?, code lost:
        r3 = "HTTP request failed. Code: " + java.lang.Integer.toString(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x036f, code lost:
        throw new java.io.IOException("HTTP status code " + r4 + " at " + r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0370, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0373, code lost:
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0375, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0378, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x037e, code lost:
        L1.m.f2706B.f2714g.h("VideoStreamFullFileCache.preload", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x038e, code lost:
        Q1.j.h("Preload aborted for URL \"" + r2 + "\"");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x03a5, code lost:
        Q1.j.j("Preload failed for URL \"" + r2 + "\"", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x011a, code lost:
        r12 = "error";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        r4 = new com.google.android.gms.internal.ads.Fi(25, (byte) 0);
        r0 = new java.lang.Object();
        r0.f15131r = r4;
        r0.f15132s = null;
        r0 = r0.a(new com.google.android.gms.internal.ads.Mw(r2, 5));
        r4 = r0.getResponseCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x013d, code lost:
        if (r4 >= 400) goto L_0x033a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x013f, code lost:
        r4 = r0.getContentLength();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0143, code lost:
        if (r4 >= 0) goto L_0x0166;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0145, code lost:
        Q1.j.i("Stream cache aborted, missing content-length header at " + r2);
        l(r2, r8.getAbsolutePath(), "contentLengthMissing", (java.lang.String) null);
        r5.remove(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0165, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0166, code lost:
        r13 = f15833x.format((long) r4);
        r14 = ((java.lang.Integer) r3.f3038c.a(com.google.android.gms.internal.ads.H7.f10099r)).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x017b, code lost:
        if (r4 <= r14) goto L_0x01b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x017d, code lost:
        Q1.j.i("Content length " + r13 + " exceeds limit at " + r2);
        r0 = new java.lang.StringBuilder();
        r0.append("File too big for full file cache. Size: ");
        r0.append(r13);
        l(r2, r8.getAbsolutePath(), "sizeExceeded", r0.toString());
        r5.remove(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x01b6, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x01b7, code lost:
        Q1.j.d("Caching " + r13 + " bytes from " + r2);
        r13 = java.nio.channels.Channels.newChannel(r0.getInputStream());
        r15 = new java.io.FileOutputStream(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:?, code lost:
        r0 = r15.getChannel();
        r5 = java.nio.ByteBuffer.allocate(1048576);
        L1.m.f2706B.j.getClass();
        r16 = java.lang.System.currentTimeMillis();
        r6 = ((java.lang.Long) r3.f3038c.a(com.google.android.gms.internal.ads.H7.E)).longValue();
        r19 = new java.lang.Object();
        r21 = ((java.lang.Long) r3.f3038c.a(com.google.android.gms.internal.ads.H7.f9843D)).longValue();
        r23 = Long.MIN_VALUE;
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0219, code lost:
        r10 = r13.read(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x021d, code lost:
        if (r10 < 0) goto L_0x02e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x021f, code lost:
        r3 = r3 + r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0220, code lost:
        if (r3 > r14) goto L_0x02c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0222, code lost:
        r5.flip();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0229, code lost:
        if (r0.write(r5) > 0) goto L_0x02bd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x022b, code lost:
        r5.clear();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x023a, code lost:
        if ((java.lang.System.currentTimeMillis() - r16) > (1000 * r21)) goto L_0x0292;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x023e, code lost:
        if (r1.f15835v != false) goto L_0x0281;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0240, code lost:
        monitor-enter(r19);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:?, code lost:
        L1.m.f2706B.j.getClass();
        r25 = android.os.SystemClock.elapsedRealtime();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0250, code lost:
        if ((r23 + r6) <= r25) goto L_0x0257;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0252, code lost:
        monitor-exit(r19);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0253, code lost:
        r10 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0255, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0257, code lost:
        monitor-exit(r19);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0258, code lost:
        r23 = r25;
        r10 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x025b, code lost:
        if (r10 == false) goto L_0x0272;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x025d, code lost:
        r10 = r5;
        r5 = r4;
        r4 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:?, code lost:
        r25 = r6;
        r7 = r0;
        Q1.e.f5021b.post(new com.google.android.gms.internal.ads.C1337ke(r1, r2, r8.getAbsolutePath(), r4, r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0272, code lost:
        r10 = r5;
        r25 = r6;
        r7 = r0;
        r5 = r4;
        r4 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0278, code lost:
        r3 = r4;
        r4 = r5;
        r0 = r7;
        r5 = r10;
        r6 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:?, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x028a, code lost:
        throw new java.io.IOException("abort requested");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x028b, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x028d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:123:0x0324 */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x037e  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x038e  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x03a5  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x028b A[Catch:{ all -> 0x0255, IOException -> 0x028d, RuntimeException -> 0x028b }, ExcHandler: RuntimeException (e java.lang.RuntimeException), PHI: r12 
      PHI: (r12v7 java.lang.String) = (r12v0 java.lang.String), (r12v0 java.lang.String), (r12v0 java.lang.String), (r12v0 java.lang.String), (r12v0 java.lang.String), (r12v0 java.lang.String), (r12v8 java.lang.String), (r12v0 java.lang.String), (r12v0 java.lang.String), (r12v0 java.lang.String) binds: [B:62:0x01e0, B:114:0x02e1, B:123:0x0324, B:124:?, B:121:0x0321, B:122:?, B:109:0x02c4, B:93:0x0280, B:87:0x0260, B:88:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:62:0x01e0] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean q(java.lang.String r30) {
        /*
            r29 = this;
            r1 = r29
            r2 = r30
            java.io.File r0 = r1.f15834u
            r6 = 0
            r7 = 0
            if (r0 == 0) goto L_0x03e9
        L_0x000a:
            java.io.File r0 = r1.f15834u
            if (r0 != 0) goto L_0x0010
            r5 = r6
            goto L_0x002c
        L_0x0010:
            java.io.File[] r0 = r0.listFiles()
            int r3 = r0.length
            r4 = r6
            r5 = r4
        L_0x0017:
            if (r4 >= r3) goto L_0x002c
            r8 = r0[r4]
            java.lang.String r8 = r8.getName()
            java.lang.String r9 = ".done"
            boolean r8 = r8.endsWith(r9)
            if (r8 != 0) goto L_0x0029
            int r5 = r5 + 1
        L_0x0029:
            int r4 = r4 + 1
            goto L_0x0017
        L_0x002c:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10092q
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r4 = r3.f3038c
            java.lang.Object r0 = r4.a(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r5 <= r0) goto L_0x0090
            java.io.File r0 = r1.f15834u
            if (r0 != 0) goto L_0x0043
            goto L_0x0085
        L_0x0043:
            java.io.File[] r0 = r0.listFiles()
            int r3 = r0.length
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r8 = r6
            r9 = r7
        L_0x004f:
            if (r8 >= r3) goto L_0x006c
            r10 = r0[r8]
            java.lang.String r11 = r10.getName()
            java.lang.String r12 = ".done"
            boolean r11 = r11.endsWith(r12)
            if (r11 != 0) goto L_0x0069
            long r11 = r10.lastModified()
            int r13 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r13 >= 0) goto L_0x0069
            r9 = r10
            r4 = r11
        L_0x0069:
            int r8 = r8 + 1
            goto L_0x004f
        L_0x006c:
            if (r9 == 0) goto L_0x0082
            boolean r0 = r9.delete()
            java.io.File r3 = r1.t(r9)
            boolean r4 = r3.isFile()
            if (r4 == 0) goto L_0x0083
            boolean r3 = r3.delete()
            r0 = r0 & r3
            goto L_0x0083
        L_0x0082:
            r0 = r6
        L_0x0083:
            if (r0 != 0) goto L_0x000a
        L_0x0085:
            java.lang.String r0 = "Unable to expire stream cache"
            Q1.j.i(r0)
            java.lang.String r0 = "expireFailed"
            r1.l(r2, r7, r0, r7)
            return r6
        L_0x0090:
            java.lang.String r0 = "MD5"
            java.lang.String r0 = Q1.e.a(r2, r0)
            java.io.File r8 = new java.io.File
            java.io.File r4 = r1.f15834u
            java.io.File r5 = new java.io.File
            r5.<init>(r4, r0)
            java.lang.String r0 = r5.getPath()
            r8.<init>(r0)
            java.io.File r9 = r1.t(r8)
            boolean r0 = r8.isFile()
            r10 = 1
            if (r0 == 0) goto L_0x00d9
            boolean r0 = r9.isFile()
            if (r0 != 0) goto L_0x00b8
            goto L_0x00d9
        L_0x00b8:
            long r3 = r8.length()
            int r0 = (int) r3
            java.lang.String r3 = java.lang.String.valueOf(r2)
            java.lang.String r4 = "Stream cache hit at "
            java.lang.String r3 = r4.concat(r3)
            Q1.j.d(r3)
            java.lang.String r3 = r8.getAbsolutePath()
            com.google.android.gms.internal.ads.mt r4 = Q1.e.f5021b
            com.google.android.gms.internal.ads.ne r5 = new com.google.android.gms.internal.ads.ne
            r5.<init>((com.google.android.gms.internal.ads.C1513oe) r1, (java.lang.String) r2, (java.lang.String) r3, (int) r0)
            r4.post(r5)
            return r10
        L_0x00d9:
            java.io.File r0 = r1.f15834u
            java.lang.String r0 = r0.getAbsolutePath()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r4 = java.lang.String.valueOf(r2)
            java.util.Set r5 = f15832w
            java.lang.String r11 = r0.concat(r4)
            monitor-enter(r5)
            boolean r0 = r5.contains(r11)     // Catch:{ all -> 0x0113 }
            if (r0 == 0) goto L_0x0116
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0113 }
            r0.<init>()     // Catch:{ all -> 0x0113 }
            java.lang.String r3 = "Stream cache already in progress at "
            r0.append(r3)     // Catch:{ all -> 0x0113 }
            r0.append(r2)     // Catch:{ all -> 0x0113 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0113 }
            Q1.j.i(r0)     // Catch:{ all -> 0x0113 }
            java.lang.String r0 = r8.getAbsolutePath()     // Catch:{ all -> 0x0113 }
            java.lang.String r3 = "inProgress"
            r1.l(r2, r0, r3, r7)     // Catch:{ all -> 0x0113 }
            monitor-exit(r5)     // Catch:{ all -> 0x0113 }
            return r6
        L_0x0113:
            r0 = move-exception
            goto L_0x03e7
        L_0x0116:
            r5.add(r11)     // Catch:{ all -> 0x0113 }
            monitor-exit(r5)     // Catch:{ all -> 0x0113 }
            java.lang.String r12 = "error"
            com.google.android.gms.internal.ads.lt r0 = new com.google.android.gms.internal.ads.lt     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            com.google.android.gms.internal.ads.Fi r4 = new com.google.android.gms.internal.ads.Fi     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r13 = 25
            r14 = 0
            r4.<init>(r13, r14)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r0.<init>()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r0.f15131r = r4     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r0.f15132s = r7     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            com.google.android.gms.internal.ads.Mw r4 = new com.google.android.gms.internal.ads.Mw     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r13 = 5
            r4.<init>(r2, r13)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.net.HttpURLConnection r0 = r0.a(r4)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            int r4 = r0.getResponseCode()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r13 = 400(0x190, float:5.6E-43)
            if (r4 >= r13) goto L_0x033a
            int r4 = r0.getContentLength()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            if (r4 >= 0) goto L_0x0166
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r0.<init>()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r3 = "Stream cache aborted, missing content-length header at "
            r0.append(r3)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r0.append(r2)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            Q1.j.i(r0)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r0 = r8.getAbsolutePath()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r3 = "contentLengthMissing"
            r1.l(r2, r0, r3, r7)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r5.remove(r11)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            return r6
        L_0x0166:
            java.text.DecimalFormat r13 = f15833x     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            long r14 = (long) r4     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r13 = r13.format(r14)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            com.google.android.gms.internal.ads.D7 r14 = com.google.android.gms.internal.ads.H7.f10099r     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            com.google.android.gms.internal.ads.F7 r15 = r3.f3038c     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.Object r14 = r15.a(r14)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.Integer r14 = (java.lang.Integer) r14     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            int r14 = r14.intValue()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            if (r4 <= r14) goto L_0x01b7
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r0.<init>()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r3 = "Content length "
            r0.append(r3)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r0.append(r13)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r3 = " exceeds limit at "
            r0.append(r3)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r0.append(r2)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            Q1.j.i(r0)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r0.<init>()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r3 = "File too big for full file cache. Size: "
            r0.append(r3)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r0.append(r13)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r3 = r8.getAbsolutePath()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r4 = "sizeExceeded"
            r1.l(r2, r3, r4, r0)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r5.remove(r11)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            return r6
        L_0x01b7:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r5.<init>()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r15 = "Caching "
            r5.append(r15)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r5.append(r13)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r13 = " bytes from "
            r5.append(r13)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r5.append(r2)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r5 = r5.toString()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            Q1.j.d(r5)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.io.InputStream r0 = r0.getInputStream()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.nio.channels.ReadableByteChannel r13 = java.nio.channels.Channels.newChannel(r0)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.io.FileOutputStream r15 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r15.<init>(r8)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.nio.channels.FileChannel r0 = r15.getChannel()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r5 = 1048576(0x100000, float:1.469368E-39)
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.allocate(r5)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            L1.m r7 = L1.m.f2706B     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            m2.a r7 = r7.j     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r7.getClass()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            long r16 = java.lang.System.currentTimeMillis()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.E     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            com.google.android.gms.internal.ads.F7 r6 = r3.f3038c     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.Object r6 = r6.a(r7)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            long r6 = r6.longValue()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.Object r19 = new java.lang.Object     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r19.<init>()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            com.google.android.gms.internal.ads.D7 r10 = com.google.android.gms.internal.ads.H7.f9843D     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.Object r3 = r3.a(r10)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            long r21 = r3.longValue()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r23 = -9223372036854775808
            r3 = 0
        L_0x0219:
            int r10 = r13.read(r5)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            if (r10 < 0) goto L_0x02e1
            int r3 = r3 + r10
            if (r3 > r14) goto L_0x02c1
            r5.flip()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
        L_0x0225:
            int r10 = r0.write(r5)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            if (r10 > 0) goto L_0x02bd
            r5.clear()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            long r25 = java.lang.System.currentTimeMillis()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            long r25 = r25 - r16
            r27 = 1000(0x3e8, double:4.94E-321)
            long r27 = r27 * r21
            int r10 = (r25 > r27 ? 1 : (r25 == r27 ? 0 : -1))
            if (r10 > 0) goto L_0x0292
            boolean r10 = r1.f15835v     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            if (r10 != 0) goto L_0x0281
            monitor-enter(r19)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            L1.m r10 = L1.m.f2706B     // Catch:{ all -> 0x0255 }
            m2.a r10 = r10.j     // Catch:{ all -> 0x0255 }
            r10.getClass()     // Catch:{ all -> 0x0255 }
            long r25 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0255 }
            long r27 = r23 + r6
            int r10 = (r27 > r25 ? 1 : (r27 == r25 ? 0 : -1))
            if (r10 <= 0) goto L_0x0257
            monitor-exit(r19)     // Catch:{ all -> 0x0255 }
            r10 = 0
            goto L_0x025b
        L_0x0255:
            r0 = move-exception
            goto L_0x027f
        L_0x0257:
            monitor-exit(r19)     // Catch:{ all -> 0x0255 }
            r23 = r25
            r10 = 1
        L_0x025b:
            if (r10 == 0) goto L_0x0272
            r10 = r5
            r5 = r4
            r4 = r3
            java.lang.String r3 = r8.getAbsolutePath()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r25 = r6
            com.google.android.gms.internal.ads.mt r6 = Q1.e.f5021b     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r7 = r0
            com.google.android.gms.internal.ads.ke r0 = new com.google.android.gms.internal.ads.ke     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r0.<init>(r1, r2, r3, r4, r5)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r6.post(r0)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            goto L_0x0278
        L_0x0272:
            r10 = r5
            r25 = r6
            r7 = r0
            r5 = r4
            r4 = r3
        L_0x0278:
            r3 = r4
            r4 = r5
            r0 = r7
            r5 = r10
            r6 = r25
            goto L_0x0219
        L_0x027f:
            monitor-exit(r19)     // Catch:{ all -> 0x0255 }
            throw r0     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
        L_0x0281:
            java.lang.String r12 = "externalAbort"
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.String r3 = "abort requested"
            r0.<init>(r3)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            throw r0     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
        L_0x028b:
            r0 = move-exception
            goto L_0x028e
        L_0x028d:
            r0 = move-exception
        L_0x028e:
            r7 = r15
            r3 = 0
            goto L_0x037a
        L_0x0292:
            java.lang.String r12 = "downloadTimeout"
            java.lang.String r0 = java.lang.Long.toString(r21)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r3.<init>()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.String r4 = "Timeout exceeded. Limit: "
            r3.append(r4)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r3.append(r0)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.String r0 = " sec"
            r3.append(r0)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.String r7 = r3.toString()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x02b8, RuntimeException -> 0x02b6 }
            java.lang.String r3 = "stream cache time limit exceeded"
            r0.<init>(r3)     // Catch:{ IOException -> 0x02b8, RuntimeException -> 0x02b6 }
            throw r0     // Catch:{ IOException -> 0x02b8, RuntimeException -> 0x02b6 }
        L_0x02b6:
            r0 = move-exception
            goto L_0x02b9
        L_0x02b8:
            r0 = move-exception
        L_0x02b9:
            r3 = r7
            r7 = r15
            goto L_0x037a
        L_0x02bd:
            r25 = r6
            goto L_0x0225
        L_0x02c1:
            r4 = r3
            java.lang.String r12 = "sizeExceeded"
            java.lang.String r0 = java.lang.Integer.toString(r4)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r3.<init>()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.String r4 = "File too big for full file cache. Size: "
            r3.append(r4)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r3.append(r0)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.String r7 = r3.toString()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x02b8, RuntimeException -> 0x02b6 }
            java.lang.String r3 = "stream cache file size limit exceeded"
            r0.<init>(r3)     // Catch:{ IOException -> 0x02b8, RuntimeException -> 0x02b6 }
            throw r0     // Catch:{ IOException -> 0x02b8, RuntimeException -> 0x02b6 }
        L_0x02e1:
            r15.close()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r0 = 3
            boolean r0 = Q1.j.l(r0)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            if (r0 == 0) goto L_0x030e
            java.text.DecimalFormat r0 = f15833x     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            long r4 = (long) r3     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.String r0 = r0.format(r4)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r4.<init>()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.String r5 = "Preloaded "
            r4.append(r5)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r4.append(r0)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.String r0 = " bytes from "
            r4.append(r0)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r4.append(r2)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.lang.String r0 = r4.toString()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            Q1.j.d(r0)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
        L_0x030e:
            r0 = 1
            r4 = 0
            r8.setReadable(r0, r4)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            boolean r0 = r9.isFile()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            if (r0 == 0) goto L_0x0321
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r9.setLastModified(r4)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            goto L_0x0324
        L_0x0321:
            r9.createNewFile()     // Catch:{ IOException -> 0x0324, RuntimeException -> 0x028b }
        L_0x0324:
            java.lang.String r0 = r8.getAbsolutePath()     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            com.google.android.gms.internal.ads.mt r4 = Q1.e.f5021b     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            com.google.android.gms.internal.ads.ne r5 = new com.google.android.gms.internal.ads.ne     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r5.<init>((com.google.android.gms.internal.ads.C1513oe) r1, (java.lang.String) r2, (java.lang.String) r0, (int) r3)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r4.post(r5)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            java.util.Set r0 = f15832w     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r0.remove(r11)     // Catch:{ IOException -> 0x028d, RuntimeException -> 0x028b }
            r20 = 1
            return r20
        L_0x033a:
            java.lang.String r12 = "badUrl"
            java.lang.String r0 = java.lang.Integer.toString(r4)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r3.<init>()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r5 = "HTTP request failed. Code: "
            r3.append(r5)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            r3.append(r0)     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.lang.String r3 = r3.toString()     // Catch:{ IOException -> 0x0377, RuntimeException -> 0x0375 }
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x0372, RuntimeException -> 0x0370 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0372, RuntimeException -> 0x0370 }
            r5.<init>()     // Catch:{ IOException -> 0x0372, RuntimeException -> 0x0370 }
            java.lang.String r6 = "HTTP status code "
            r5.append(r6)     // Catch:{ IOException -> 0x0372, RuntimeException -> 0x0370 }
            r5.append(r4)     // Catch:{ IOException -> 0x0372, RuntimeException -> 0x0370 }
            java.lang.String r4 = " at "
            r5.append(r4)     // Catch:{ IOException -> 0x0372, RuntimeException -> 0x0370 }
            r5.append(r2)     // Catch:{ IOException -> 0x0372, RuntimeException -> 0x0370 }
            java.lang.String r4 = r5.toString()     // Catch:{ IOException -> 0x0372, RuntimeException -> 0x0370 }
            r0.<init>(r4)     // Catch:{ IOException -> 0x0372, RuntimeException -> 0x0370 }
            throw r0     // Catch:{ IOException -> 0x0372, RuntimeException -> 0x0370 }
        L_0x0370:
            r0 = move-exception
            goto L_0x0373
        L_0x0372:
            r0 = move-exception
        L_0x0373:
            r7 = 0
            goto L_0x037a
        L_0x0375:
            r0 = move-exception
            goto L_0x0378
        L_0x0377:
            r0 = move-exception
        L_0x0378:
            r3 = 0
            goto L_0x0373
        L_0x037a:
            boolean r4 = r0 instanceof java.lang.RuntimeException
            if (r4 == 0) goto L_0x0387
            java.lang.String r4 = "VideoStreamFullFileCache.preload"
            L1.m r5 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r5 = r5.f2714g
            r5.h(r4, r0)
        L_0x0387:
            r7.close()     // Catch:{ IOException | NullPointerException -> 0x038a }
        L_0x038a:
            boolean r4 = r1.f15835v
            if (r4 == 0) goto L_0x03a5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Preload aborted for URL \""
            r0.<init>(r4)
            r0.append(r2)
            java.lang.String r4 = "\""
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            Q1.j.h(r0)
            goto L_0x03bb
        L_0x03a5:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Preload failed for URL \""
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r5 = "\""
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            Q1.j.j(r4, r0)
        L_0x03bb:
            boolean r0 = r8.exists()
            if (r0 == 0) goto L_0x03d8
            boolean r0 = r8.delete()
            if (r0 != 0) goto L_0x03d8
            java.lang.String r0 = r8.getAbsolutePath()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r4 = "Could not delete partial cache file at "
            java.lang.String r0 = r4.concat(r0)
            Q1.j.i(r0)
        L_0x03d8:
            java.lang.String r0 = r8.getAbsolutePath()
            r1.l(r2, r0, r12, r3)
            java.util.Set r0 = f15832w
            r0.remove(r11)
        L_0x03e4:
            r18 = 0
            return r18
        L_0x03e7:
            monitor-exit(r5)     // Catch:{ all -> 0x0113 }
            throw r0
        L_0x03e9:
            java.lang.String r0 = "noCacheDir"
            r3 = 0
            r1.l(r2, r3, r0, r3)
            goto L_0x03e4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1557pe.q(java.lang.String):boolean");
    }

    public final File t(File file) {
        return new File(new File(this.f15834u, String.valueOf(file.getName()).concat(".done")).getPath());
    }
}
