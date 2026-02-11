package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.me  reason: case insensitive filesystem */
public final class C1425me implements Runnable {

    /* renamed from: A  reason: collision with root package name */
    public final /* synthetic */ C1644re f15215A;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ String f15216r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f15217s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ int f15218t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ int f15219u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ long f15220v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ long f15221w;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ boolean f15222x;

    /* renamed from: y  reason: collision with root package name */
    public final /* synthetic */ int f15223y;

    /* renamed from: z  reason: collision with root package name */
    public final /* synthetic */ int f15224z;

    public C1425me(C1644re reVar, String str, String str2, int i6, int i7, long j, long j5, boolean z3, int i8, int i9) {
        this.f15216r = str;
        this.f15217s = str2;
        this.f15218t = i6;
        this.f15219u = i7;
        this.f15220v = j;
        this.f15221w = j5;
        this.f15222x = z3;
        this.f15223y = i8;
        this.f15224z = i9;
        this.f15215A = reVar;
    }

    public final void run() {
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("event", "precacheProgress");
        hashMap.put("src", this.f15216r);
        hashMap.put("cachedSrc", this.f15217s);
        hashMap.put("bytesLoaded", Integer.toString(this.f15218t));
        hashMap.put("totalBytes", Integer.toString(this.f15219u));
        hashMap.put("bufferedDuration", Long.toString(this.f15220v));
        hashMap.put("totalDuration", Long.toString(this.f15221w));
        if (true != this.f15222x) {
            str = "0";
        } else {
            str = "1";
        }
        hashMap.put("cacheReady", str);
        hashMap.put("playerCount", Integer.toString(this.f15223y));
        hashMap.put("playerPreparedCount", Integer.toString(this.f15224z));
        C1513oe.i(this.f15215A, hashMap);
    }
}
