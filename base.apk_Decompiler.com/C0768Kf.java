package com.google.android.gms.internal.ads;

import P1.H;
import android.content.SharedPreferences;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.Kf  reason: case insensitive filesystem */
public final class C0768Kf implements C0761Jf {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10546a;

    /* renamed from: b  reason: collision with root package name */
    public final H f10547b;

    public /* synthetic */ C0768Kf(H h6, int i6) {
        this.f10546a = i6;
        this.f10547b = h6;
    }

    public final void a(HashMap hashMap) {
        switch (this.f10546a) {
            case 0:
                boolean parseBoolean = Boolean.parseBoolean((String) hashMap.get("content_url_opted_out"));
                H h6 = this.f10547b;
                h6.l();
                synchronized (h6.f4491a) {
                    try {
                        if (h6.f4510u != parseBoolean) {
                            h6.f4510u = parseBoolean;
                            SharedPreferences.Editor editor = h6.f4497g;
                            if (editor != null) {
                                editor.putBoolean("content_url_opted_out", parseBoolean);
                                h6.f4497g.apply();
                            }
                            h6.m();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                boolean parseBoolean2 = Boolean.parseBoolean((String) hashMap.get("content_vertical_opted_out"));
                H h7 = this.f10547b;
                h7.l();
                synchronized (h7.f4491a) {
                    try {
                        if (h7.f4511v != parseBoolean2) {
                            h7.f4511v = parseBoolean2;
                            SharedPreferences.Editor editor2 = h7.f4497g;
                            if (editor2 != null) {
                                editor2.putBoolean("content_vertical_opted_out", parseBoolean2);
                                h7.f4497g.apply();
                            }
                            h7.m();
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }
}
