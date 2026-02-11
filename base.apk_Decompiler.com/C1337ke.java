package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.ke  reason: case insensitive filesystem */
public final class C1337ke implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ String f14824r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f14825s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ int f14826t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ int f14827u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ C1557pe f14828v;

    public C1337ke(C1557pe peVar, String str, String str2, int i6, int i7) {
        this.f14824r = str;
        this.f14825s = str2;
        this.f14826t = i6;
        this.f14827u = i7;
        this.f14828v = peVar;
    }

    public final void run() {
        HashMap hashMap = new HashMap();
        hashMap.put("event", "precacheProgress");
        hashMap.put("src", this.f14824r);
        hashMap.put("cachedSrc", this.f14825s);
        hashMap.put("bytesLoaded", Integer.toString(this.f14826t));
        hashMap.put("totalBytes", Integer.toString(this.f14827u));
        hashMap.put("cacheReady", "0");
        C1513oe.i(this.f14828v, hashMap);
    }
}
