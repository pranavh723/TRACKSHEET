package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import Q1.g;
import Q1.j;
import java.io.Closeable;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.lt  reason: case insensitive filesystem */
public final class C1396lt implements Closeable {

    /* renamed from: r  reason: collision with root package name */
    public C0959bu f15131r;

    /* renamed from: s  reason: collision with root package name */
    public Mw f15132s;

    /* renamed from: t  reason: collision with root package name */
    public HttpURLConnection f15133t;

    public final HttpURLConnection a(Mw mw) {
        this.f15131r = new Fi(26, (byte) 0);
        this.f15132s = mw;
        ((Integer) this.f15131r.a()).getClass();
        Mw mw2 = this.f15132s;
        mw2.getClass();
        Set set = C1557pe.f15832w;
        C1509oa oaVar = m.f2706B.f2722p;
        int intValue = ((Integer) r.f3035d.f3038c.a(H7.f9855F)).intValue();
        URL url = new URL(mw2.f10892s);
        int i6 = 0;
        while (true) {
            i6++;
            if (i6 <= 20) {
                URLConnection openConnection = url.openConnection();
                openConnection.setConnectTimeout(intValue);
                openConnection.setReadTimeout(intValue);
                if (openConnection instanceof HttpURLConnection) {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                    g gVar = new g();
                    gVar.a(httpURLConnection, (byte[]) null);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    int responseCode = httpURLConnection.getResponseCode();
                    gVar.b(httpURLConnection, responseCode);
                    if (responseCode / 100 == 3) {
                        String headerField = httpURLConnection.getHeaderField("Location");
                        if (headerField != null) {
                            URL url2 = new URL(url, headerField);
                            String protocol = url2.getProtocol();
                            if (protocol == null) {
                                throw new IOException("Protocol is null");
                            } else if (protocol.equals("http") || protocol.equals("https")) {
                                j.d("Redirecting to ".concat(headerField));
                                httpURLConnection.disconnect();
                                url = url2;
                            } else {
                                throw new IOException("Unsupported scheme: ".concat(protocol));
                            }
                        } else {
                            throw new IOException("Missing Location header in redirect");
                        }
                    } else {
                        this.f15133t = httpURLConnection;
                        return httpURLConnection;
                    }
                } else {
                    throw new IOException("Invalid protocol.");
                }
            } else {
                throw new IOException("Too many redirects (20)");
            }
        }
    }

    public final void close() {
        HttpURLConnection httpURLConnection = this.f15133t;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
