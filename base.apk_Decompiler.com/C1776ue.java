package com.google.android.gms.internal.ads;

import Q1.j;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.ue  reason: case insensitive filesystem */
public final class C1776ue extends C1703st implements C1370lA {

    /* renamed from: K  reason: collision with root package name */
    public static final Pattern f16936K = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: L  reason: collision with root package name */
    public static final AtomicReference f16937L = new AtomicReference();

    /* renamed from: A  reason: collision with root package name */
    public HttpURLConnection f16938A;

    /* renamed from: B  reason: collision with root package name */
    public InputStream f16939B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f16940C;

    /* renamed from: D  reason: collision with root package name */
    public int f16941D;
    public long E;

    /* renamed from: F  reason: collision with root package name */
    public long f16942F;

    /* renamed from: G  reason: collision with root package name */
    public long f16943G;

    /* renamed from: H  reason: collision with root package name */
    public long f16944H;
    public int I;

    /* renamed from: J  reason: collision with root package name */
    public final HashSet f16945J = new HashSet();

    /* renamed from: v  reason: collision with root package name */
    public final C1732te f16946v = new C1732te(this);

    /* renamed from: w  reason: collision with root package name */
    public final int f16947w;

    /* renamed from: x  reason: collision with root package name */
    public final int f16948x;

    /* renamed from: y  reason: collision with root package name */
    public final String f16949y;

    /* renamed from: z  reason: collision with root package name */
    public final C0956br f16950z;

    public C1776ue(String str, C0697Ae ae, int i6, int i7, int i8) {
        super(true);
        if (!TextUtils.isEmpty(str)) {
            this.f16949y = str;
            this.f16950z = new C0956br(6);
            this.f16947w = i6;
            this.f16948x = i7;
            this.I = i8;
            if (ae != null) {
                d(ae);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARNING: Removed duplicated region for block: B:112:0x00eb A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00e9 A[Catch:{ IOException -> 0x0033 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01b1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long a(com.google.android.gms.internal.ads.Dw r21) {
        /*
            r20 = this;
            r1 = r20
            r2 = r21
            r3 = 1
            java.lang.String r4 = "Unable to connect to "
            r5 = 0
            r1.f16944H = r5
            r1.f16943G = r5
            java.net.URL r0 = new java.net.URL     // Catch:{ IOException -> 0x0033 }
            android.net.Uri r8 = r2.f9395a     // Catch:{ IOException -> 0x0033 }
            java.lang.String r8 = r8.toString()     // Catch:{ IOException -> 0x0033 }
            r0.<init>(r8)     // Catch:{ IOException -> 0x0033 }
            r8 = 0
            r9 = r8
        L_0x001a:
            int r10 = r9 + 1
            r11 = 20
            if (r9 > r11) goto L_0x0253
            java.net.URLConnection r9 = r0.openConnection()     // Catch:{ IOException -> 0x0033 }
            java.net.HttpURLConnection r9 = (java.net.HttpURLConnection) r9     // Catch:{ IOException -> 0x0033 }
            boolean r11 = r9 instanceof javax.net.ssl.HttpsURLConnection     // Catch:{ IOException -> 0x0033 }
            if (r11 == 0) goto L_0x0036
            r11 = r9
            javax.net.ssl.HttpsURLConnection r11 = (javax.net.ssl.HttpsURLConnection) r11     // Catch:{ IOException -> 0x0033 }
            com.google.android.gms.internal.ads.te r12 = r1.f16946v     // Catch:{ IOException -> 0x0033 }
            r11.setSSLSocketFactory(r12)     // Catch:{ IOException -> 0x0033 }
            goto L_0x0036
        L_0x0033:
            r0 = move-exception
            goto L_0x026a
        L_0x0036:
            int r11 = r1.f16947w     // Catch:{ IOException -> 0x0033 }
            r9.setConnectTimeout(r11)     // Catch:{ IOException -> 0x0033 }
            int r11 = r1.f16948x     // Catch:{ IOException -> 0x0033 }
            r9.setReadTimeout(r11)     // Catch:{ IOException -> 0x0033 }
            com.google.android.gms.internal.ads.br r11 = r1.f16950z     // Catch:{ IOException -> 0x0033 }
            java.util.Map r11 = r11.r()     // Catch:{ IOException -> 0x0033 }
            java.util.Set r11 = r11.entrySet()     // Catch:{ IOException -> 0x0033 }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ IOException -> 0x0033 }
        L_0x004e:
            boolean r12 = r11.hasNext()     // Catch:{ IOException -> 0x0033 }
            if (r12 == 0) goto L_0x006a
            java.lang.Object r12 = r11.next()     // Catch:{ IOException -> 0x0033 }
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12     // Catch:{ IOException -> 0x0033 }
            java.lang.Object r13 = r12.getKey()     // Catch:{ IOException -> 0x0033 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ IOException -> 0x0033 }
            java.lang.Object r12 = r12.getValue()     // Catch:{ IOException -> 0x0033 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ IOException -> 0x0033 }
            r9.setRequestProperty(r13, r12)     // Catch:{ IOException -> 0x0033 }
            goto L_0x004e
        L_0x006a:
            long r11 = r2.f9397c
            int r13 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            r14 = -1
            r16 = r5
            long r5 = r2.f9398d
            if (r13 != 0) goto L_0x0082
            int r18 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r18 == 0) goto L_0x007f
            r18 = r14
            r14 = r16
            goto L_0x0085
        L_0x007f:
            r18 = r14
            goto L_0x00b6
        L_0x0082:
            r18 = r14
            r14 = r11
        L_0x0085:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0033 }
            r7.<init>()     // Catch:{ IOException -> 0x0033 }
            java.lang.String r3 = "bytes="
            r7.append(r3)     // Catch:{ IOException -> 0x0033 }
            r7.append(r14)     // Catch:{ IOException -> 0x0033 }
            java.lang.String r3 = "-"
            r7.append(r3)     // Catch:{ IOException -> 0x0033 }
            java.lang.String r3 = r7.toString()     // Catch:{ IOException -> 0x0033 }
            int r7 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r7 == 0) goto L_0x00b1
            long r14 = r14 + r5
            long r14 = r14 + r18
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0033 }
            r7.<init>()     // Catch:{ IOException -> 0x0033 }
            r7.append(r3)     // Catch:{ IOException -> 0x0033 }
            r7.append(r14)     // Catch:{ IOException -> 0x0033 }
            java.lang.String r3 = r7.toString()     // Catch:{ IOException -> 0x0033 }
        L_0x00b1:
            java.lang.String r7 = "Range"
            r9.setRequestProperty(r7, r3)     // Catch:{ IOException -> 0x0033 }
        L_0x00b6:
            java.lang.String r3 = "User-Agent"
            java.lang.String r7 = r1.f16949y     // Catch:{ IOException -> 0x0033 }
            r9.setRequestProperty(r3, r7)     // Catch:{ IOException -> 0x0033 }
            java.lang.String r3 = "Accept-Encoding"
            java.lang.String r7 = "identity"
            r9.setRequestProperty(r3, r7)     // Catch:{ IOException -> 0x0033 }
            r9.setInstanceFollowRedirects(r8)     // Catch:{ IOException -> 0x0033 }
            r9.setDoOutput(r8)     // Catch:{ IOException -> 0x0033 }
            r9.connect()     // Catch:{ IOException -> 0x0033 }
            int r3 = r9.getResponseCode()     // Catch:{ IOException -> 0x0033 }
            r7 = 300(0x12c, float:4.2E-43)
            if (r3 == r7) goto L_0x020f
            r7 = 301(0x12d, float:4.22E-43)
            if (r3 == r7) goto L_0x020f
            r7 = 302(0x12e, float:4.23E-43)
            if (r3 == r7) goto L_0x020f
            r7 = 303(0x12f, float:4.25E-43)
            if (r3 == r7) goto L_0x020f
            r7 = 307(0x133, float:4.3E-43)
            if (r3 == r7) goto L_0x020f
            r7 = 308(0x134, float:4.32E-43)
            if (r3 != r7) goto L_0x00eb
            goto L_0x020f
        L_0x00eb:
            r1.f16938A = r9     // Catch:{ IOException -> 0x0033 }
            int r0 = r9.getResponseCode()     // Catch:{ IOException -> 0x01f4 }
            r1.f16941D = r0     // Catch:{ IOException -> 0x01f4 }
            r3 = 200(0xc8, float:2.8E-43)
            if (r0 < r3) goto L_0x01d3
            r4 = 299(0x12b, float:4.19E-43)
            if (r0 <= r4) goto L_0x00fd
            goto L_0x01d3
        L_0x00fd:
            if (r0 != r3) goto L_0x0101
            if (r13 != 0) goto L_0x0103
        L_0x0101:
            r11 = r16
        L_0x0103:
            r1.E = r11
            int r0 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r0 == 0) goto L_0x010d
            r1.f16942F = r5
            goto L_0x01b5
        L_0x010d:
            java.net.HttpURLConnection r0 = r1.f16938A
            java.lang.String r3 = "Content-Length"
            java.lang.String r3 = r0.getHeaderField(r3)
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            java.lang.String r5 = "]"
            if (r4 != 0) goto L_0x0136
            long r6 = java.lang.Long.parseLong(r3)     // Catch:{ NumberFormatException -> 0x0122 }
            goto L_0x0138
        L_0x0122:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Unexpected Content-Length ["
            r4.<init>(r6)
            r4.append(r3)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            Q1.j.f(r4)
        L_0x0136:
            r6 = r18
        L_0x0138:
            java.lang.String r4 = "Content-Range"
            java.lang.String r0 = r0.getHeaderField(r4)
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 != 0) goto L_0x01a8
            java.util.regex.Pattern r4 = f16936K
            java.util.regex.Matcher r4 = r4.matcher(r0)
            boolean r8 = r4.find()
            if (r8 == 0) goto L_0x01a8
            r8 = 2
            java.lang.String r8 = r4.group(r8)     // Catch:{ NumberFormatException -> 0x0194 }
            long r8 = java.lang.Long.parseLong(r8)     // Catch:{ NumberFormatException -> 0x0194 }
            r10 = 1
            java.lang.String r4 = r4.group(r10)     // Catch:{ NumberFormatException -> 0x0194 }
            long r10 = java.lang.Long.parseLong(r4)     // Catch:{ NumberFormatException -> 0x0194 }
            long r8 = r8 - r10
            int r4 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            r10 = 1
            long r8 = r8 + r10
            if (r4 >= 0) goto L_0x016c
            r6 = r8
            goto L_0x01a8
        L_0x016c:
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 == 0) goto L_0x01a8
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0194 }
            r4.<init>()     // Catch:{ NumberFormatException -> 0x0194 }
            java.lang.String r10 = "Inconsistent headers ["
            r4.append(r10)     // Catch:{ NumberFormatException -> 0x0194 }
            r4.append(r3)     // Catch:{ NumberFormatException -> 0x0194 }
            java.lang.String r3 = "] ["
            r4.append(r3)     // Catch:{ NumberFormatException -> 0x0194 }
            r4.append(r0)     // Catch:{ NumberFormatException -> 0x0194 }
            r4.append(r5)     // Catch:{ NumberFormatException -> 0x0194 }
            java.lang.String r3 = r4.toString()     // Catch:{ NumberFormatException -> 0x0194 }
            Q1.j.i(r3)     // Catch:{ NumberFormatException -> 0x0194 }
            long r6 = java.lang.Math.max(r6, r8)     // Catch:{ NumberFormatException -> 0x0194 }
            goto L_0x01a8
        L_0x0194:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Unexpected Content-Range ["
            r3.<init>(r4)
            r3.append(r0)
            r3.append(r5)
            java.lang.String r0 = r3.toString()
            Q1.j.f(r0)
        L_0x01a8:
            int r0 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            if (r0 == 0) goto L_0x01b1
            long r3 = r1.E
            long r14 = r6 - r3
            goto L_0x01b3
        L_0x01b1:
            r14 = r18
        L_0x01b3:
            r1.f16942F = r14
        L_0x01b5:
            java.net.HttpURLConnection r0 = r1.f16938A     // Catch:{ IOException -> 0x01c6 }
            java.io.InputStream r0 = r0.getInputStream()     // Catch:{ IOException -> 0x01c6 }
            r1.f16939B = r0     // Catch:{ IOException -> 0x01c6 }
            r10 = 1
            r1.f16940C = r10
            r20.k(r21)
            long r2 = r1.f16942F
            return r2
        L_0x01c6:
            r0 = move-exception
            r1.l()
            com.google.android.gms.internal.ads.gz r2 = new com.google.android.gms.internal.ads.gz
            r3 = 2000(0x7d0, float:2.803E-42)
            r10 = 1
            r2.<init>((int) r3, (int) r10, (java.io.IOException) r0)
            throw r2
        L_0x01d3:
            java.net.HttpURLConnection r0 = r1.f16938A
            r0.getHeaderFields()
            r1.l()
            com.google.android.gms.internal.ads.Dz r0 = new com.google.android.gms.internal.ads.Dz
            int r2 = r1.f16941D
            int r3 = com.google.android.gms.internal.ads.So.f11890a
            r3 = 0
            r0.<init>(r2, r3)
            int r2 = r1.f16941D
            r3 = 416(0x1a0, float:5.83E-43)
            if (r2 != r3) goto L_0x01f3
            com.google.android.gms.internal.ads.iv r2 = new com.google.android.gms.internal.ads.iv
            r2.<init>()
            r0.initCause(r2)
        L_0x01f3:
            throw r0
        L_0x01f4:
            r0 = move-exception
            r1.l()
            com.google.android.gms.internal.ads.gz r3 = new com.google.android.gms.internal.ads.gz
            android.net.Uri r2 = r2.f9395a
            java.lang.String r2 = r2.toString()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r2 = r4.concat(r2)
            r4 = 2000(0x7d0, float:2.803E-42)
            r10 = 1
            r3.<init>(r2, r0, r4, r10)
            throw r3
        L_0x020f:
            java.lang.String r3 = "Location"
            java.lang.String r3 = r9.getHeaderField(r3)     // Catch:{ IOException -> 0x0033 }
            r9.disconnect()     // Catch:{ IOException -> 0x0033 }
            if (r3 == 0) goto L_0x024b
            java.net.URL r5 = new java.net.URL     // Catch:{ IOException -> 0x0033 }
            r5.<init>(r0, r3)     // Catch:{ IOException -> 0x0033 }
            java.lang.String r0 = r5.getProtocol()     // Catch:{ IOException -> 0x0033 }
            java.lang.String r3 = "https"
            boolean r3 = r3.equals(r0)     // Catch:{ IOException -> 0x0033 }
            if (r3 != 0) goto L_0x0244
            java.lang.String r3 = "http"
            boolean r3 = r3.equals(r0)     // Catch:{ IOException -> 0x0033 }
            if (r3 == 0) goto L_0x0234
            goto L_0x0244
        L_0x0234:
            java.net.ProtocolException r3 = new java.net.ProtocolException     // Catch:{ IOException -> 0x0033 }
            java.lang.String r5 = "Unsupported protocol redirect: "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ IOException -> 0x0033 }
            java.lang.String r0 = r5.concat(r0)     // Catch:{ IOException -> 0x0033 }
            r3.<init>(r0)     // Catch:{ IOException -> 0x0033 }
            throw r3     // Catch:{ IOException -> 0x0033 }
        L_0x0244:
            r0 = r5
            r9 = r10
            r5 = r16
            r3 = 1
            goto L_0x001a
        L_0x024b:
            java.net.ProtocolException r0 = new java.net.ProtocolException     // Catch:{ IOException -> 0x0033 }
            java.lang.String r3 = "Null location redirect"
            r0.<init>(r3)     // Catch:{ IOException -> 0x0033 }
            throw r0     // Catch:{ IOException -> 0x0033 }
        L_0x0253:
            java.net.NoRouteToHostException r0 = new java.net.NoRouteToHostException     // Catch:{ IOException -> 0x0033 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0033 }
            r3.<init>()     // Catch:{ IOException -> 0x0033 }
            java.lang.String r5 = "Too many redirects: "
            r3.append(r5)     // Catch:{ IOException -> 0x0033 }
            r3.append(r10)     // Catch:{ IOException -> 0x0033 }
            java.lang.String r3 = r3.toString()     // Catch:{ IOException -> 0x0033 }
            r0.<init>(r3)     // Catch:{ IOException -> 0x0033 }
            throw r0     // Catch:{ IOException -> 0x0033 }
        L_0x026a:
            com.google.android.gms.internal.ads.gz r3 = new com.google.android.gms.internal.ads.gz
            android.net.Uri r2 = r2.f9395a
            java.lang.String r2 = r2.toString()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r2 = r4.concat(r2)
            r4 = 2000(0x7d0, float:2.803E-42)
            r10 = 1
            r3.<init>(r2, r0, r4, r10)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1776ue.a(com.google.android.gms.internal.ads.Dw):long");
    }

    public final Map b() {
        HttpURLConnection httpURLConnection = this.f16938A;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    public final int e(byte[] bArr, int i6, int i7) {
        try {
            if (this.f16943G != this.E) {
                AtomicReference atomicReference = f16937L;
                byte[] bArr2 = (byte[]) atomicReference.getAndSet((Object) null);
                if (bArr2 == null) {
                    bArr2 = new byte[4096];
                }
                while (true) {
                    long j = this.f16943G;
                    long j5 = this.E;
                    if (j == j5) {
                        atomicReference.set(bArr2);
                        break;
                    }
                    int read = this.f16939B.read(bArr2, 0, (int) Math.min(j5 - j, (long) bArr2.length));
                    if (Thread.interrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f16943G += (long) read;
                        w(read);
                    } else {
                        throw new EOFException();
                    }
                }
            }
            if (i7 == 0) {
                return 0;
            }
            long j6 = this.f16942F;
            if (j6 != -1) {
                long j7 = j6 - this.f16944H;
                if (j7 == 0) {
                    return -1;
                }
                i7 = (int) Math.min((long) i7, j7);
            }
            int read2 = this.f16939B.read(bArr, i6, i7);
            if (read2 == -1) {
                if (this.f16942F != -1) {
                    throw new EOFException();
                }
                return -1;
            }
            this.f16944H += (long) read2;
            w(read2);
            return read2;
        } catch (IOException e4) {
            throw new C1184gz(2000, 2, e4);
        }
    }

    public final void h() {
        HashSet hashSet = this.f16945J;
        try {
            InputStream inputStream = this.f16939B;
            if (inputStream != null) {
                int i6 = So.f11890a;
                inputStream.close();
            }
            this.f16939B = null;
            l();
            if (this.f16940C) {
                this.f16940C = false;
                f();
            }
            hashSet.clear();
        } catch (IOException e4) {
            throw new C1184gz(2000, 3, e4);
        } catch (Throwable th) {
            this.f16939B = null;
            l();
            if (this.f16940C) {
                this.f16940C = false;
                f();
            }
            hashSet.clear();
            throw th;
        }
    }

    public final Uri j() {
        HttpURLConnection httpURLConnection = this.f16938A;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final void l() {
        HttpURLConnection httpURLConnection = this.f16938A;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e4) {
                j.g("Unexpected error while disconnecting", e4);
            }
            this.f16938A = null;
        }
    }
}
