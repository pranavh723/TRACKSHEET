package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;

public final class T4 {

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f11949c = {"/aclk", "/pcs/click", "/dbm/clk"};

    /* renamed from: a  reason: collision with root package name */
    public final String[] f11950a = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};

    /* renamed from: b  reason: collision with root package name */
    public final R4 f11951b;

    public T4(R4 r42) {
        this.f11951b = r42;
    }

    public static Uri d(Uri uri, String str) {
        if (uri != null) {
            try {
                if (uri.getHost().equals("ad.doubleclick.net") && uri.getPath().contains(";")) {
                    try {
                        if (!uri.toString().contains("dc_ms=")) {
                            String uri2 = uri.toString();
                            int indexOf = uri2.indexOf(";adurl");
                            if (indexOf != -1) {
                                int i6 = indexOf + 1;
                                return Uri.parse(uri2.substring(0, i6) + "dc_ms=" + str + ";" + uri2.substring(i6));
                            }
                            String encodedPath = uri.getEncodedPath();
                            int indexOf2 = uri2.indexOf(encodedPath);
                            return Uri.parse(uri2.substring(0, encodedPath.length() + indexOf2) + ";dc_ms=" + str + ";" + uri2.substring(indexOf2 + encodedPath.length()));
                        }
                        throw new Exception("Parameter already exists: dc_ms");
                    } catch (UnsupportedOperationException unused) {
                        throw new Exception("Provided Uri is not in a valid state");
                    }
                }
            } catch (NullPointerException unused2) {
            }
            if (uri.getQueryParameter("ms") == null) {
                String uri3 = uri.toString();
                int indexOf3 = uri3.indexOf("&adurl");
                if (indexOf3 == -1) {
                    indexOf3 = uri3.indexOf("?adurl");
                }
                if (indexOf3 == -1) {
                    return uri.buildUpon().appendQueryParameter("ms", str).build();
                }
                int i7 = indexOf3 + 1;
                return Uri.parse(uri3.substring(0, i7) + "ms=" + str + "&" + uri3.substring(i7));
            }
            throw new Exception("Query parameter already exists: ms");
        }
        throw null;
    }

    public final Uri a(Uri uri, Context context, View view, Activity activity) {
        try {
            return d(uri, this.f11951b.h(context, uri.getQueryParameter("ai"), view, activity));
        } catch (UnsupportedOperationException unused) {
            throw new Exception("Provided Uri is not in a valid state");
        }
    }

    public final boolean b(Uri uri) {
        if (c(uri)) {
            String[] strArr = f11949c;
            for (int i6 = 0; i6 < 3; i6++) {
                if (uri.getPath().endsWith(strArr[i6])) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean c(Uri uri) {
        uri.getClass();
        try {
            String host = uri.getHost();
            String[] strArr = this.f11950a;
            for (int i6 = 0; i6 < 3; i6++) {
                if (host.endsWith(strArr[i6])) {
                    return true;
                }
            }
        } catch (NullPointerException unused) {
        }
        return false;
    }
}
