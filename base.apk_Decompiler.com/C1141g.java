package com.google.android.gms.internal.ads;

import W3.C0439b;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import io.flutter.Build;
import j4.c;
import j4.g;
import j4.i;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import k4.b;
import k4.e;
import k4.h;
import n.C2477s;
import org.json.JSONException;
import org.json.JSONObject;
import s0.C2633b;
import s0.C2634c;

/* renamed from: com.google.android.gms.internal.ads.g  reason: case insensitive filesystem */
public final class C1141g {

    /* renamed from: a  reason: collision with root package name */
    public boolean f14230a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f14231b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f14232c;

    /* renamed from: d  reason: collision with root package name */
    public Object f14233d;

    /* renamed from: e  reason: collision with root package name */
    public Object f14234e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f14235f;

    /* renamed from: g  reason: collision with root package name */
    public Object f14236g;

    /* renamed from: h  reason: collision with root package name */
    public Object f14237h;

    public C1141g(Context context, C1359l lVar) {
        this.f14231b = context.getApplicationContext();
        this.f14232c = lVar;
        Ku ku = Mu.f10874s;
        this.f14235f = C0960bv.f13573v;
        this.f14236g = C1712t1.f16688y;
        this.f14237h = An.f8893a;
    }

    public void a(long j, int i6) {
        if (i6 == 0) {
            e(new i("Unable to fetch the latest version of the template."));
            return;
        }
        int nextInt = ((Random) this.f14237h).nextInt(4);
        ((ScheduledExecutorService) this.f14236g).schedule(new C1666s(this, i6, j, 1), (long) nextInt, TimeUnit.SECONDS);
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [j4.g, com.google.android.gms.internal.ads.jD] */
    public void b(InputStream inputStream) {
        boolean isEmpty;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
        String str = "";
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            str = C2477s.d(str, readLine);
            if (readLine.contains("}")) {
                int indexOf = str.indexOf(123);
                int lastIndexOf = str.lastIndexOf(125);
                if (indexOf < 0 || lastIndexOf < 0 || indexOf >= lastIndexOf) {
                    str = "";
                } else {
                    str = str.substring(indexOf, lastIndexOf + 1);
                }
                if (str.isEmpty()) {
                    continue;
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has("featureDisabled") && jSONObject.getBoolean("featureDisabled")) {
                            ((h) this.f14235f).onError(new i("The server is temporarily unavailable. Try again in a few minutes."));
                            break;
                        }
                        synchronized (this) {
                            isEmpty = ((LinkedHashSet) this.f14231b).isEmpty();
                        }
                        if (isEmpty) {
                            break;
                        }
                        if (jSONObject.has("latestTemplateVersionNumber")) {
                            long j = ((e) this.f14233d).f20298g.f20331a.getLong("last_template_version", 0);
                            long j5 = jSONObject.getLong("latestTemplateVersionNumber");
                            if (j5 > j) {
                                a(j5, 3);
                            }
                        }
                        str = "";
                    } catch (JSONException e4) {
                        e(new C1285jD("Unable to parse config update message.", e4.getCause()));
                        Log.e("FirebaseRemoteConfig", "Unable to parse latest config update message.", e4);
                    }
                }
            }
        }
        bufferedReader.close();
    }

    public void c() {
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.f14232c;
        if (httpURLConnection != null) {
            InputStream inputStream = null;
            try {
                inputStream = httpURLConnection.getInputStream();
                b(inputStream);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                        Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e4);
                    }
                }
            } catch (IOException e6) {
                if (!this.f14230a) {
                    Log.d("FirebaseRemoteConfig", "Real-time connection was closed due to an exception.", e6);
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e7) {
                        Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e7);
                    }
                }
                throw th;
            }
        }
    }

    public FileInputStream d(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e4) {
            String message = e4.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((C2633b) this.f14232c).l();
            return null;
        }
    }

    public synchronized void e(g gVar) {
        for (c onError : (LinkedHashSet) this.f14231b) {
            onError.onError(gVar);
        }
    }

    public void f(int i6, Serializable serializable) {
        ((Executor) this.f14231b).execute(new C0439b(i6, 3, this, serializable));
    }

    public C1141g(HttpURLConnection httpURLConnection, e eVar, b bVar, LinkedHashSet linkedHashSet, h hVar, ScheduledExecutorService scheduledExecutorService) {
        this.f14232c = httpURLConnection;
        this.f14233d = eVar;
        this.f14234e = bVar;
        this.f14231b = linkedHashSet;
        this.f14235f = hVar;
        this.f14236g = scheduledExecutorService;
        this.f14237h = new Random();
        this.f14230a = false;
    }

    public C1141g(AssetManager assetManager, Executor executor, C2633b bVar, String str, File file) {
        byte[] bArr;
        this.f14230a = false;
        this.f14231b = executor;
        this.f14232c = bVar;
        this.f14235f = str;
        this.f14234e = file;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 31) {
            switch (i6) {
                case 24:
                case Build.API_LEVELS.API_25 /*25*/:
                    bArr = C2634c.f21326h;
                    break;
                case Build.API_LEVELS.API_26 /*26*/:
                    bArr = C2634c.f21325g;
                    break;
                case Build.API_LEVELS.API_27 /*27*/:
                    bArr = C2634c.f21324f;
                    break;
                case Build.API_LEVELS.API_28 /*28*/:
                case Build.API_LEVELS.API_29 /*29*/:
                case Build.API_LEVELS.API_30 /*30*/:
                    bArr = C2634c.f21323e;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = C2634c.f21322d;
        }
        this.f14233d = bArr;
    }
}
