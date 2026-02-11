package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.StrictMode;
import org.json.JSONException;
import org.json.JSONObject;

public final class F7 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final Object f9579a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final ConditionVariable f9580b = new ConditionVariable();

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f9581c = false;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f9582d = false;

    /* renamed from: e  reason: collision with root package name */
    public SharedPreferences f9583e = null;

    /* renamed from: f  reason: collision with root package name */
    public Bundle f9584f = new Bundle();

    /* renamed from: g  reason: collision with root package name */
    public Context f9585g;

    /* renamed from: h  reason: collision with root package name */
    public JSONObject f9586h = new JSONObject();

    /* renamed from: i  reason: collision with root package name */
    public boolean f9587i = false;
    public boolean j = false;

    /* JADX INFO: finally extract failed */
    public final Object a(D7 d7) {
        if (!this.f9580b.block(5000)) {
            synchronized (this.f9579a) {
                try {
                    if (!this.f9582d) {
                        throw new IllegalStateException("Flags.initialize() was not called!");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (!this.f9581c || this.f9583e == null || this.j) {
            synchronized (this.f9579a) {
                if (this.f9581c && this.f9583e != null) {
                    if (this.j) {
                    }
                }
                Object f6 = d7.f();
                return f6;
            }
        }
        int i6 = d7.f9296a;
        if (i6 == 2) {
            Bundle bundle = this.f9584f;
            if (bundle == null) {
                return d7.f();
            }
            switch (d7.f9300e) {
                case 0:
                    String str = d7.f9297b;
                    if (bundle.containsKey("com.google.android.gms.ads.flag.".concat(str))) {
                        return Boolean.valueOf(bundle.getBoolean("com.google.android.gms.ads.flag.".concat(str)));
                    }
                    return (Boolean) d7.f();
                case 1:
                    String str2 = d7.f9297b;
                    if (bundle.containsKey("com.google.android.gms.ads.flag.".concat(str2))) {
                        return Integer.valueOf(bundle.getInt("com.google.android.gms.ads.flag.".concat(str2)));
                    }
                    return (Integer) d7.f();
                case 2:
                    String str3 = d7.f9297b;
                    if (bundle.containsKey("com.google.android.gms.ads.flag.".concat(str3))) {
                        return Long.valueOf(bundle.getLong("com.google.android.gms.ads.flag.".concat(str3)));
                    }
                    return (Long) d7.f();
                case 3:
                    String str4 = d7.f9297b;
                    if (bundle.containsKey("com.google.android.gms.ads.flag.".concat(str4))) {
                        return Float.valueOf(bundle.getFloat("com.google.android.gms.ads.flag.".concat(str4)));
                    }
                    return (Float) d7.f();
                default:
                    String str5 = d7.f9297b;
                    if (bundle.containsKey("com.google.android.gms.ads.flag.".concat(str5))) {
                        return bundle.getString("com.google.android.gms.ads.flag.".concat(str5));
                    }
                    return (String) d7.f();
            }
        } else if (i6 == 1 && this.f9586h.has(d7.f9297b)) {
            return d7.a(this.f9586h);
        } else {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                Object b6 = d7.b(this.f9583e);
                StrictMode.setThreadPolicy(threadPolicy);
                return b6;
            } catch (Throwable th2) {
                StrictMode.setThreadPolicy(threadPolicy);
                throw th2;
            }
        }
    }

    public final Object b(D7 d7) {
        if (this.f9581c || this.f9582d) {
            return a(d7);
        }
        return d7.f();
    }

    public final void c(SharedPreferences sharedPreferences) {
        StrictMode.ThreadPolicy threadPolicy;
        if (sharedPreferences != null) {
            try {
                threadPolicy = StrictMode.getThreadPolicy();
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                String string = sharedPreferences.getString("flag_configuration", "{}");
                StrictMode.setThreadPolicy(threadPolicy);
                this.f9586h = new JSONObject(string);
            } catch (JSONException unused) {
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicy);
                throw th;
            }
        }
    }

    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            c(sharedPreferences);
        }
    }
}
