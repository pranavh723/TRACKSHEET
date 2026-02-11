package com.google.android.gms.internal.ads;

import A.d;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.jy  reason: case insensitive filesystem */
public final class C1313jy extends C1703st implements C1370lA {

    /* renamed from: A  reason: collision with root package name */
    public final C0956br f14746A = new C0956br(6);

    /* renamed from: B  reason: collision with root package name */
    public Dw f14747B;

    /* renamed from: C  reason: collision with root package name */
    public HttpURLConnection f14748C;

    /* renamed from: D  reason: collision with root package name */
    public InputStream f14749D;
    public boolean E;

    /* renamed from: F  reason: collision with root package name */
    public int f14750F;

    /* renamed from: G  reason: collision with root package name */
    public long f14751G;

    /* renamed from: H  reason: collision with root package name */
    public long f14752H;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f14753v;

    /* renamed from: w  reason: collision with root package name */
    public final int f14754w;

    /* renamed from: x  reason: collision with root package name */
    public final int f14755x;

    /* renamed from: y  reason: collision with root package name */
    public final String f14756y;

    /* renamed from: z  reason: collision with root package name */
    public final C0956br f14757z;

    public /* synthetic */ C1313jy(String str, int i6, int i7, boolean z3, C0956br brVar) {
        super(true);
        this.f14756y = str;
        this.f14754w = i6;
        this.f14755x = i7;
        this.f14753v = z3;
        this.f14757z = brVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x01a3  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0235  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x018b A[Catch:{ IOException -> 0x0196 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long a(com.google.android.gms.internal.ads.Dw r31) {
        /*
            r30 = this;
            r1 = r30
            r0 = r31
            r10 = 1
            r1.f14747B = r0
            r11 = 0
            r1.f14752H = r11
            r1.f14751G = r11
            r30.g(r31)
            java.net.URL r2 = new java.net.URL     // Catch:{ IOException -> 0x0266 }
            android.net.Uri r3 = r0.f9395a     // Catch:{ IOException -> 0x0266 }
            java.lang.String r3 = r3.toString()     // Catch:{ IOException -> 0x0266 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x0266 }
            long r3 = r0.f9397c     // Catch:{ IOException -> 0x0266 }
            long r5 = r0.f9398d     // Catch:{ IOException -> 0x0266 }
            boolean r7 = r1.f14753v     // Catch:{ IOException -> 0x0266 }
            r8 = r7
            r7 = 0
            if (r8 != 0) goto L_0x0034
            java.util.Map r9 = r0.f9396b     // Catch:{ IOException -> 0x002f }
            r8 = 1
            java.net.HttpURLConnection r2 = r1.l(r2, r3, r5, r7, r8, r9)     // Catch:{ IOException -> 0x002f }
            r1 = r30
            goto L_0x006c
        L_0x002f:
            r0 = move-exception
            r1 = r30
            goto L_0x0297
        L_0x0034:
            r1 = 0
        L_0x0035:
            int r14 = r1 + 1
            r8 = 20
            if (r1 > r8) goto L_0x0276
            java.util.Map r9 = r0.f9396b     // Catch:{ IOException -> 0x002f }
            r8 = 0
            r1 = r30
            java.net.HttpURLConnection r8 = r1.l(r2, r3, r5, r7, r8, r9)     // Catch:{ IOException -> 0x0266 }
            int r9 = r8.getResponseCode()     // Catch:{ IOException -> 0x0266 }
            java.lang.String r15 = "Location"
            java.lang.String r15 = r8.getHeaderField(r15)     // Catch:{ IOException -> 0x0266 }
            r7 = 300(0x12c, float:4.2E-43)
            if (r9 == r7) goto L_0x0066
            r7 = 301(0x12d, float:4.22E-43)
            if (r9 == r7) goto L_0x0066
            r7 = 302(0x12e, float:4.23E-43)
            if (r9 == r7) goto L_0x0066
            r7 = 303(0x12f, float:4.25E-43)
            if (r9 == r7) goto L_0x0066
            r7 = 307(0x133, float:4.3E-43)
            if (r9 == r7) goto L_0x0066
            r7 = 308(0x134, float:4.32E-43)
            if (r9 != r7) goto L_0x006b
        L_0x0066:
            r19 = r11
            r7 = 0
            goto L_0x0268
        L_0x006b:
            r2 = r8
        L_0x006c:
            r1.f14748C = r2     // Catch:{ IOException -> 0x0266 }
            int r3 = r2.getResponseCode()     // Catch:{ IOException -> 0x0266 }
            r1.f14750F = r3     // Catch:{ IOException -> 0x0266 }
            r2.getResponseMessage()     // Catch:{ IOException -> 0x0266 }
            int r3 = r1.f14750F
            java.lang.String r5 = "Content-Range"
            r6 = 200(0xc8, float:2.8E-43)
            long r14 = r0.f9397c
            r16 = -1
            long r7 = r0.f9398d
            if (r3 < r6) goto L_0x0089
            r9 = 299(0x12b, float:4.19E-43)
            if (r3 <= r9) goto L_0x008f
        L_0x0089:
            r19 = r11
            r18 = 0
            goto L_0x01ff
        L_0x008f:
            r2.getContentType()
            int r3 = r1.f14750F
            if (r3 != r6) goto L_0x009a
            int r3 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r3 != 0) goto L_0x009b
        L_0x009a:
            r14 = r11
        L_0x009b:
            java.lang.String r3 = "Content-Encoding"
            java.lang.String r3 = r2.getHeaderField(r3)
            java.lang.String r6 = "gzip"
            boolean r3 = r6.equalsIgnoreCase(r3)
            if (r3 != 0) goto L_0x017d
            int r6 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r6 == 0) goto L_0x00b3
            r1.f14751G = r7
            r19 = r11
            goto L_0x0181
        L_0x00b3:
            java.lang.String r6 = "Content-Length"
            java.lang.String r6 = r2.getHeaderField(r6)
            java.lang.String r5 = r2.getHeaderField(r5)
            java.util.regex.Pattern r7 = com.google.android.gms.internal.ads.DA.f9314a
            java.lang.String r7 = "Inconsistent headers ["
            boolean r8 = android.text.TextUtils.isEmpty(r6)
            java.lang.String r9 = "HttpUtil"
            r18 = 0
            java.lang.String r4 = "]"
            if (r8 != 0) goto L_0x00f1
            long r19 = java.lang.Long.parseLong(r6)     // Catch:{ NumberFormatException -> 0x00d8 }
            r28 = r19
            r19 = r11
            r11 = r28
            goto L_0x00f4
        L_0x00d8:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r19 = r11
            java.lang.String r11 = "Unexpected Content-Length ["
            r8.<init>(r11)
            r8.append(r6)
            r8.append(r4)
            java.lang.String r8 = r8.toString()
            com.google.android.gms.internal.ads.Ih.w(r9, r8)
        L_0x00ee:
            r11 = r16
            goto L_0x00f4
        L_0x00f1:
            r19 = r11
            goto L_0x00ee
        L_0x00f4:
            boolean r8 = android.text.TextUtils.isEmpty(r5)
            if (r8 != 0) goto L_0x016f
            java.util.regex.Pattern r8 = com.google.android.gms.internal.ads.DA.f9314a
            java.util.regex.Matcher r8 = r8.matcher(r5)
            boolean r21 = r8.matches()
            if (r21 == 0) goto L_0x016f
            r13 = 2
            java.lang.String r13 = r8.group(r13)     // Catch:{ NumberFormatException -> 0x0154 }
            if (r13 == 0) goto L_0x0158
            long r22 = java.lang.Long.parseLong(r13)     // Catch:{ NumberFormatException -> 0x0154 }
            java.lang.String r8 = r8.group(r10)     // Catch:{ NumberFormatException -> 0x0154 }
            if (r8 == 0) goto L_0x0156
            long r24 = java.lang.Long.parseLong(r8)     // Catch:{ NumberFormatException -> 0x0154 }
            long r22 = r22 - r24
            int r8 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            r24 = 1
            r26 = r11
            long r10 = r22 + r24
            if (r8 >= 0) goto L_0x0129
            r11 = r10
            goto L_0x0171
        L_0x0129:
            int r8 = (r26 > r10 ? 1 : (r26 == r10 ? 0 : -1))
            if (r8 == 0) goto L_0x0151
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x014e }
            r8.<init>(r7)     // Catch:{ NumberFormatException -> 0x014e }
            r8.append(r6)     // Catch:{ NumberFormatException -> 0x014e }
            java.lang.String r6 = "] ["
            r8.append(r6)     // Catch:{ NumberFormatException -> 0x014e }
            r8.append(r5)     // Catch:{ NumberFormatException -> 0x014e }
            r8.append(r4)     // Catch:{ NumberFormatException -> 0x014e }
            java.lang.String r6 = r8.toString()     // Catch:{ NumberFormatException -> 0x014e }
            com.google.android.gms.internal.ads.Ih.M(r9, r6)     // Catch:{ NumberFormatException -> 0x014e }
            r6 = r26
            long r11 = java.lang.Math.max(r6, r10)     // Catch:{ NumberFormatException -> 0x015a }
            goto L_0x0171
        L_0x014e:
            r6 = r26
            goto L_0x015a
        L_0x0151:
            r6 = r26
            goto L_0x0170
        L_0x0154:
            r6 = r11
            goto L_0x015a
        L_0x0156:
            r6 = r11
            throw r18     // Catch:{ NumberFormatException -> 0x015a }
        L_0x0158:
            r6 = r11
            throw r18     // Catch:{ NumberFormatException -> 0x015a }
        L_0x015a:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "Unexpected Content-Range ["
            r8.<init>(r10)
            r8.append(r5)
            r8.append(r4)
            java.lang.String r4 = r8.toString()
            com.google.android.gms.internal.ads.Ih.w(r9, r4)
            goto L_0x0170
        L_0x016f:
            r6 = r11
        L_0x0170:
            r11 = r6
        L_0x0171:
            int r4 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r4 == 0) goto L_0x0178
            long r7 = r11 - r14
            goto L_0x017a
        L_0x0178:
            r7 = r16
        L_0x017a:
            r1.f14751G = r7
            goto L_0x0181
        L_0x017d:
            r19 = r11
            r1.f14751G = r7
        L_0x0181:
            r4 = 2000(0x7d0, float:2.803E-42)
            java.io.InputStream r2 = r2.getInputStream()     // Catch:{ IOException -> 0x0196 }
            r1.f14749D = r2     // Catch:{ IOException -> 0x0196 }
            if (r3 == 0) goto L_0x0194
            java.util.zip.GZIPInputStream r2 = new java.util.zip.GZIPInputStream     // Catch:{ IOException -> 0x0196 }
            java.io.InputStream r3 = r1.f14749D     // Catch:{ IOException -> 0x0196 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x0196 }
            r1.f14749D = r2     // Catch:{ IOException -> 0x0196 }
        L_0x0194:
            r13 = 1
            goto L_0x0199
        L_0x0196:
            r0 = move-exception
            r13 = 1
            goto L_0x01f6
        L_0x0199:
            r1.E = r13
            r30.k(r31)
            int r0 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
            if (r0 != 0) goto L_0x01a3
            goto L_0x01e2
        L_0x01a3:
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r0 = new byte[r0]     // Catch:{ IOException -> 0x01ce }
        L_0x01a7:
            int r2 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
            if (r2 <= 0) goto L_0x01e2
            r2 = 4096(0x1000, double:2.0237E-320)
            long r2 = java.lang.Math.min(r14, r2)     // Catch:{ IOException -> 0x01ce }
            int r2 = (int) r2     // Catch:{ IOException -> 0x01ce }
            java.io.InputStream r3 = r1.f14749D     // Catch:{ IOException -> 0x01ce }
            int r5 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ IOException -> 0x01ce }
            r7 = 0
            int r2 = r3.read(r0, r7, r2)     // Catch:{ IOException -> 0x01ce }
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch:{ IOException -> 0x01ce }
            boolean r3 = r3.isInterrupted()     // Catch:{ IOException -> 0x01ce }
            if (r3 != 0) goto L_0x01d6
            r3 = -1
            if (r2 == r3) goto L_0x01d0
            long r5 = (long) r2     // Catch:{ IOException -> 0x01ce }
            long r14 = r14 - r5
            r1.w(r2)     // Catch:{ IOException -> 0x01ce }
            goto L_0x01a7
        L_0x01ce:
            r0 = move-exception
            goto L_0x01e5
        L_0x01d0:
            com.google.android.gms.internal.ads.gz r0 = new com.google.android.gms.internal.ads.gz     // Catch:{ IOException -> 0x01ce }
            r0.<init>()     // Catch:{ IOException -> 0x01ce }
            throw r0     // Catch:{ IOException -> 0x01ce }
        L_0x01d6:
            com.google.android.gms.internal.ads.gz r0 = new com.google.android.gms.internal.ads.gz     // Catch:{ IOException -> 0x01ce }
            java.io.InterruptedIOException r2 = new java.io.InterruptedIOException     // Catch:{ IOException -> 0x01ce }
            r2.<init>()     // Catch:{ IOException -> 0x01ce }
            r13 = 1
            r0.<init>((int) r4, (int) r13, (java.io.IOException) r2)     // Catch:{ IOException -> 0x01ce }
            throw r0     // Catch:{ IOException -> 0x01ce }
        L_0x01e2:
            long r2 = r1.f14751G
            return r2
        L_0x01e5:
            r1.n()
            boolean r2 = r0 instanceof com.google.android.gms.internal.ads.C1184gz
            if (r2 == 0) goto L_0x01ef
            com.google.android.gms.internal.ads.gz r0 = (com.google.android.gms.internal.ads.C1184gz) r0
            throw r0
        L_0x01ef:
            com.google.android.gms.internal.ads.gz r2 = new com.google.android.gms.internal.ads.gz
            r13 = 1
            r2.<init>((int) r4, (int) r13, (java.io.IOException) r0)
            throw r2
        L_0x01f6:
            r1.n()
            com.google.android.gms.internal.ads.gz r2 = new com.google.android.gms.internal.ads.gz
            r2.<init>((int) r4, (int) r13, (java.io.IOException) r0)
            throw r2
        L_0x01ff:
            r2.getHeaderFields()
            int r3 = r1.f14750F
            r4 = 416(0x1a0, float:5.83E-43)
            if (r3 != r4) goto L_0x0240
            java.lang.String r3 = r2.getHeaderField(r5)
            java.util.regex.Pattern r5 = com.google.android.gms.internal.ads.DA.f9314a
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 == 0) goto L_0x0216
        L_0x0214:
            r13 = 1
            goto L_0x022f
        L_0x0216:
            java.util.regex.Pattern r5 = com.google.android.gms.internal.ads.DA.f9315b
            java.util.regex.Matcher r3 = r5.matcher(r3)
            boolean r5 = r3.matches()
            if (r5 == 0) goto L_0x0214
            r13 = 1
            java.lang.String r3 = r3.group(r13)
            r3.getClass()
            long r5 = java.lang.Long.parseLong(r3)
            goto L_0x0231
        L_0x022f:
            r5 = r16
        L_0x0231:
            int r3 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x0240
            r1.E = r13
            r30.k(r31)
            int r0 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r0 == 0) goto L_0x023f
            return r7
        L_0x023f:
            return r19
        L_0x0240:
            java.io.InputStream r0 = r2.getErrorStream()
            if (r0 == 0) goto L_0x024a
            com.google.android.gms.internal.ads.C1881wv.a(r0)     // Catch:{ IOException -> 0x024d }
            goto L_0x024f
        L_0x024a:
            int r0 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ IOException -> 0x024d }
            goto L_0x024f
        L_0x024d:
            int r0 = com.google.android.gms.internal.ads.So.f11890a
        L_0x024f:
            r1.n()
            int r0 = r1.f14750F
            if (r0 != r4) goto L_0x025c
            com.google.android.gms.internal.ads.iv r4 = new com.google.android.gms.internal.ads.iv
            r4.<init>()
            goto L_0x025e
        L_0x025c:
            r4 = r18
        L_0x025e:
            com.google.android.gms.internal.ads.Dz r0 = new com.google.android.gms.internal.ads.Dz
            int r2 = r1.f14750F
            r0.<init>(r2, r4)
            throw r0
        L_0x0266:
            r0 = move-exception
            goto L_0x0297
        L_0x0268:
            r8.disconnect()     // Catch:{ IOException -> 0x0266 }
            java.net.URL r2 = r1.m(r2, r15)     // Catch:{ IOException -> 0x0266 }
            r1 = r14
            r11 = r19
            r7 = 0
            r10 = 1
            goto L_0x0035
        L_0x0276:
            r1 = r30
            com.google.android.gms.internal.ads.gz r0 = new com.google.android.gms.internal.ads.gz     // Catch:{ IOException -> 0x0266 }
            java.net.NoRouteToHostException r2 = new java.net.NoRouteToHostException     // Catch:{ IOException -> 0x0266 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0266 }
            r3.<init>()     // Catch:{ IOException -> 0x0266 }
            java.lang.String r4 = "Too many redirects: "
            r3.append(r4)     // Catch:{ IOException -> 0x0266 }
            r3.append(r14)     // Catch:{ IOException -> 0x0266 }
            java.lang.String r3 = r3.toString()     // Catch:{ IOException -> 0x0266 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x0266 }
            r3 = 2001(0x7d1, float:2.804E-42)
            r13 = 1
            r0.<init>((int) r3, (int) r13, (java.io.IOException) r2)     // Catch:{ IOException -> 0x0266 }
            throw r0     // Catch:{ IOException -> 0x0266 }
        L_0x0297:
            r1.n()
            r13 = 1
            com.google.android.gms.internal.ads.gz r0 = com.google.android.gms.internal.ads.C1184gz.a(r13, r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1313jy.a(com.google.android.gms.internal.ads.Dw):long");
    }

    public final Map b() {
        HttpURLConnection httpURLConnection = this.f14748C;
        if (httpURLConnection == null) {
            return C1180gv.f14330x;
        }
        return new Qx(httpURLConnection.getHeaderFields());
    }

    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        try {
            long j = this.f14751G;
            if (j != -1) {
                long j5 = j - this.f14752H;
                if (j5 == 0) {
                    return -1;
                }
                i7 = (int) Math.min((long) i7, j5);
            }
            InputStream inputStream = this.f14749D;
            int i8 = So.f11890a;
            int read = inputStream.read(bArr, i6, i7);
            if (read != -1) {
                this.f14752H += (long) read;
                w(read);
                return read;
            }
            return -1;
        } catch (IOException e4) {
            int i9 = So.f11890a;
            throw C1184gz.a(2, e4);
        }
    }

    public final void h() {
        try {
            InputStream inputStream = this.f14749D;
            if (inputStream != null) {
                inputStream.close();
            }
            this.f14749D = null;
            n();
            if (this.E) {
                this.E = false;
                f();
            }
            this.f14748C = null;
            this.f14747B = null;
        } catch (IOException e4) {
            int i6 = So.f11890a;
            throw new C1184gz(2000, 3, e4);
        } catch (Throwable th) {
            this.f14749D = null;
            n();
            if (this.E) {
                this.E = false;
                f();
            }
            this.f14748C = null;
            this.f14747B = null;
            throw th;
        }
    }

    public final Uri j() {
        HttpURLConnection httpURLConnection = this.f14748C;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        Dw dw = this.f14747B;
        if (dw != null) {
            return dw.f9395a;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0088  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.net.HttpURLConnection l(java.net.URL r5, long r6, long r8, boolean r10, boolean r11, java.util.Map r12) {
        /*
            r4 = this;
            java.net.URLConnection r5 = r5.openConnection()
            java.net.HttpURLConnection r5 = (java.net.HttpURLConnection) r5
            int r0 = r4.f14754w
            r5.setConnectTimeout(r0)
            int r0 = r4.f14755x
            r5.setReadTimeout(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.gms.internal.ads.br r1 = r4.f14757z
            java.util.Map r1 = r1.r()
            r0.putAll(r1)
            com.google.android.gms.internal.ads.br r1 = r4.f14746A
            java.util.Map r1 = r1.r()
            r0.putAll(r1)
            r0.putAll(r12)
            java.util.Set r12 = r0.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L_0x0032:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L_0x004e
            java.lang.Object r0 = r12.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r5.setRequestProperty(r1, r0)
            goto L_0x0032
        L_0x004e:
            r0 = 0
            int r12 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r2 = -1
            if (r12 != 0) goto L_0x005d
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 != 0) goto L_0x005c
            r6 = 0
            goto L_0x0072
        L_0x005c:
            r6 = r0
        L_0x005d:
            java.lang.String r12 = "bytes="
            java.lang.String r0 = "-"
            java.lang.StringBuilder r12 = n.C2477s.j(r6, r12, r0)
            int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x006e
            long r6 = r6 + r8
            long r6 = r6 + r2
            r12.append(r6)
        L_0x006e:
            java.lang.String r6 = r12.toString()
        L_0x0072:
            if (r6 == 0) goto L_0x0079
            java.lang.String r7 = "Range"
            r5.setRequestProperty(r7, r6)
        L_0x0079:
            java.lang.String r6 = r4.f14756y
            if (r6 == 0) goto L_0x0082
            java.lang.String r7 = "User-Agent"
            r5.setRequestProperty(r7, r6)
        L_0x0082:
            r6 = 1
            if (r6 == r10) goto L_0x0088
            java.lang.String r6 = "identity"
            goto L_0x008a
        L_0x0088:
            java.lang.String r6 = "gzip"
        L_0x008a:
            java.lang.String r7 = "Accept-Encoding"
            r5.setRequestProperty(r7, r6)
            r5.setInstanceFollowRedirects(r11)
            r6 = 0
            r5.setDoOutput(r6)
            int r6 = com.google.android.gms.internal.ads.Dw.f9394f
            java.lang.String r6 = "GET"
            r5.setRequestMethod(r6)
            r5.connect()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1313jy.l(java.net.URL, long, long, boolean, boolean, java.util.Map):java.net.HttpURLConnection");
    }

    public final URL m(URL url, String str) {
        if (str != null) {
            try {
                URL url2 = new URL(url, str);
                String protocol = url2.getProtocol();
                if (!"https".equals(protocol) && !"http".equals(protocol)) {
                    throw new C1184gz("Unsupported protocol redirect: ".concat(String.valueOf(protocol)), 2001, 1);
                } else if (this.f14753v || protocol.equals(url.getProtocol())) {
                    return url2;
                } else {
                    throw new C1184gz(d.l("Disallowed cross-protocol redirect (", url.getProtocol(), " to ", protocol, ")"), 2001, 1);
                }
            } catch (MalformedURLException e4) {
                throw new C1184gz(2001, 1, (IOException) e4);
            }
        } else {
            throw new C1184gz("Null location redirect", 2001, 1);
        }
    }

    public final void n() {
        HttpURLConnection httpURLConnection = this.f14748C;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e4) {
                Ih.B("DefaultHttpDataSource", "Unexpected error while disconnecting", e4);
            }
        }
    }
}
