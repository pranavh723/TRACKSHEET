package com.google.android.gms.internal.ads;

import Q1.j;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.Ce  reason: case insensitive filesystem */
public final class C0711Ce extends C1703st implements C1370lA {

    /* renamed from: M  reason: collision with root package name */
    public static final Pattern f9152M = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: A  reason: collision with root package name */
    public HttpURLConnection f9153A;

    /* renamed from: B  reason: collision with root package name */
    public final ArrayDeque f9154B;

    /* renamed from: C  reason: collision with root package name */
    public InputStream f9155C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f9156D;
    public int E;

    /* renamed from: F  reason: collision with root package name */
    public long f9157F;

    /* renamed from: G  reason: collision with root package name */
    public long f9158G;

    /* renamed from: H  reason: collision with root package name */
    public long f9159H;
    public long I;

    /* renamed from: J  reason: collision with root package name */
    public long f9160J;

    /* renamed from: K  reason: collision with root package name */
    public final long f9161K;

    /* renamed from: L  reason: collision with root package name */
    public final long f9162L;

    /* renamed from: v  reason: collision with root package name */
    public final int f9163v;

    /* renamed from: w  reason: collision with root package name */
    public final int f9164w;

    /* renamed from: x  reason: collision with root package name */
    public final String f9165x;

    /* renamed from: y  reason: collision with root package name */
    public final C0956br f9166y;

    /* renamed from: z  reason: collision with root package name */
    public Dw f9167z;

    public C0711Ce(String str, C0697Ae ae, int i6, int i7, long j, long j5) {
        super(true);
        if (!TextUtils.isEmpty(str)) {
            this.f9165x = str;
            this.f9166y = new C0956br(6);
            this.f9163v = i6;
            this.f9164w = i7;
            this.f9154B = new ArrayDeque();
            this.f9161K = j;
            this.f9162L = j5;
            if (ae != null) {
                d(ae);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    public final long a(Dw dw) {
        this.f9167z = dw;
        this.f9158G = 0;
        long j = dw.f9397c;
        long j5 = dw.f9398d;
        int i6 = (j5 > -1 ? 1 : (j5 == -1 ? 0 : -1));
        long j6 = this.f9161K;
        if (i6 != 0) {
            j6 = Math.min(j6, j5);
        }
        long j7 = (j6 + j) - 1;
        this.f9159H = j;
        HttpURLConnection l5 = l(1, j, j7);
        this.f9153A = l5;
        String headerField = l5.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
            Matcher matcher = f9152M.matcher(headerField);
            if (matcher.find()) {
                try {
                    Long.parseLong(matcher.group(1));
                    long parseLong = Long.parseLong(matcher.group(2));
                    long parseLong2 = Long.parseLong(matcher.group(3));
                    if (i6 != 0) {
                        this.f9157F = j5;
                        this.I = Math.max(parseLong, (this.f9159H + j5) - 1);
                    } else {
                        this.f9157F = parseLong2 - this.f9159H;
                        this.I = parseLong2 - 1;
                    }
                    this.f9160J = parseLong;
                    this.f9156D = true;
                    k(dw);
                    return this.f9157F;
                } catch (NumberFormatException unused) {
                    j.f("Unexpected Content-Range [" + headerField + "]");
                }
            }
        }
        throw new C1184gz("Invalid content range: ".concat(String.valueOf(headerField)), 2000, 1);
    }

    public final Map b() {
        HttpURLConnection httpURLConnection = this.f9153A;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    public final int e(byte[] bArr, int i6, int i7) {
        int i8 = i7;
        if (i8 == 0) {
            return 0;
        }
        try {
            long j = this.f9157F;
            long j5 = this.f9158G;
            if (j - j5 == 0) {
                return -1;
            }
            long j6 = this.f9159H + j5;
            long j7 = (long) i8;
            long j8 = this.f9162L;
            long j9 = this.f9160J;
            long j10 = j8;
            long j11 = j9 + 1;
            if (j6 + j7 + j8 > j11) {
                long j12 = this.I;
                if (j9 < j12) {
                    long min = Math.min(j12, Math.max(((this.f9161K + j11) - j10) - 1, (j11 + j7) - 1));
                    l(2, j11, min);
                    this.f9160J = min;
                    j9 = min;
                }
            }
            int read = this.f9155C.read(bArr, i6, (int) Math.min(j7, ((j9 + 1) - this.f9159H) - this.f9158G));
            if (read != -1) {
                this.f9158G += (long) read;
                w(read);
                return read;
            }
            throw new EOFException();
        } catch (IOException e4) {
            throw new C1184gz(2000, 2, e4);
        }
    }

    public final void h() {
        try {
            InputStream inputStream = this.f9155C;
            if (inputStream != null) {
                inputStream.close();
            }
            this.f9155C = null;
            m();
            if (this.f9156D) {
                this.f9156D = false;
                f();
            }
        } catch (IOException e4) {
            throw new C1184gz(2000, 3, e4);
        } catch (Throwable th) {
            this.f9155C = null;
            m();
            if (this.f9156D) {
                this.f9156D = false;
                f();
            }
            throw th;
        }
    }

    public final Uri j() {
        HttpURLConnection httpURLConnection = this.f9153A;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final HttpURLConnection l(int i6, long j, long j5) {
        String uri = this.f9167z.f9395a.toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri).openConnection();
            httpURLConnection.setConnectTimeout(this.f9163v);
            httpURLConnection.setReadTimeout(this.f9164w);
            for (Map.Entry entry : this.f9166y.r().entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-" + j5);
            httpURLConnection.setRequestProperty("User-Agent", this.f9165x);
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            this.f9154B.add(httpURLConnection);
            String uri2 = this.f9167z.f9395a.toString();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                this.E = responseCode;
                if (responseCode < 200 || responseCode > 299) {
                    httpURLConnection.getHeaderFields();
                    m();
                    throw new C1184gz(C2477s.c(this.E, "Response code: "), 2000, i6);
                }
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (this.f9155C != null) {
                        inputStream = new SequenceInputStream(this.f9155C, inputStream);
                    }
                    this.f9155C = inputStream;
                    return httpURLConnection;
                } catch (IOException e4) {
                    m();
                    throw new C1184gz(2000, i6, e4);
                }
            } catch (IOException e6) {
                m();
                throw new C1184gz("Unable to connect to ".concat(String.valueOf(uri2)), e6, 2000, i6);
            }
        } catch (IOException e7) {
            throw new C1184gz("Unable to connect to ".concat(String.valueOf(uri)), e7, 2000, i6);
        }
    }

    public final void m() {
        while (true) {
            ArrayDeque arrayDeque = this.f9154B;
            if (!arrayDeque.isEmpty()) {
                try {
                    ((HttpURLConnection) arrayDeque.remove()).disconnect();
                } catch (Exception e4) {
                    j.g("Unexpected error while disconnecting", e4);
                }
            } else {
                this.f9153A = null;
                return;
            }
        }
    }
}
