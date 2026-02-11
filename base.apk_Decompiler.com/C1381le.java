package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.le  reason: case insensitive filesystem */
public final class C1381le implements Runnable {

    /* renamed from: A  reason: collision with root package name */
    public final /* synthetic */ int f15056A;

    /* renamed from: B  reason: collision with root package name */
    public final /* synthetic */ C1513oe f15057B;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ String f15058r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f15059s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ long f15060t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ long f15061u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ long f15062v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ long f15063w;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ long f15064x;

    /* renamed from: y  reason: collision with root package name */
    public final /* synthetic */ boolean f15065y;

    /* renamed from: z  reason: collision with root package name */
    public final /* synthetic */ int f15066z;

    public C1381le(C1513oe oeVar, String str, String str2, long j, long j5, long j6, long j7, long j8, boolean z3, int i6, int i7) {
        this.f15058r = str;
        this.f15059s = str2;
        this.f15060t = j;
        this.f15061u = j5;
        this.f15062v = j6;
        this.f15063w = j7;
        this.f15064x = j8;
        this.f15065y = z3;
        this.f15066z = i6;
        this.f15056A = i7;
        this.f15057B = oeVar;
    }

    public final void run() {
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("event", "precacheProgress");
        hashMap.put("src", this.f15058r);
        hashMap.put("cachedSrc", this.f15059s);
        hashMap.put("bufferedDuration", Long.toString(this.f15060t));
        hashMap.put("totalDuration", Long.toString(this.f15061u));
        if (((Boolean) r.f3035d.f3038c.a(H7.f9943S1)).booleanValue()) {
            hashMap.put("qoeLoadedBytes", Long.toString(this.f15062v));
            hashMap.put("qoeCachedBytes", Long.toString(this.f15063w));
            hashMap.put("totalBytes", Long.toString(this.f15064x));
            m.f2706B.j.getClass();
            hashMap.put("reportTime", Long.toString(System.currentTimeMillis()));
        }
        if (true != this.f15065y) {
            str = "0";
        } else {
            str = "1";
        }
        hashMap.put("cacheReady", str);
        hashMap.put("playerCount", Integer.toString(this.f15066z));
        hashMap.put("playerPreparedCount", Integer.toString(this.f15056A));
        C1513oe.i(this.f15057B, hashMap);
    }
}
