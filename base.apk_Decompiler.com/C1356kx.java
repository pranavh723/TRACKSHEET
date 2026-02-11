package com.google.android.gms.internal.ads;

import L1.m;
import android.database.sqlite.SQLiteDatabase;

/* renamed from: com.google.android.gms.internal.ads.kx  reason: case insensitive filesystem */
public final class C1356kx implements C1531ow, C1220hr {

    /* renamed from: A  reason: collision with root package name */
    public static final C1356kx f14912A = new C1356kx("NO_PREFIX", 1);

    /* renamed from: B  reason: collision with root package name */
    public static final C1356kx f14913B = new C1356kx("TINK", 2);

    /* renamed from: C  reason: collision with root package name */
    public static final C1356kx f14914C = new C1356kx("NO_PREFIX", 2);

    /* renamed from: t  reason: collision with root package name */
    public static final C1356kx f14915t = new C1356kx("SHA1", 0);

    /* renamed from: u  reason: collision with root package name */
    public static final C1356kx f14916u = new C1356kx("SHA224", 0);

    /* renamed from: v  reason: collision with root package name */
    public static final C1356kx f14917v = new C1356kx("SHA256", 0);

    /* renamed from: w  reason: collision with root package name */
    public static final C1356kx f14918w = new C1356kx("SHA384", 0);

    /* renamed from: x  reason: collision with root package name */
    public static final C1356kx f14919x = new C1356kx("SHA512", 0);

    /* renamed from: y  reason: collision with root package name */
    public static final C1356kx f14920y = new C1356kx("TINK", 1);

    /* renamed from: z  reason: collision with root package name */
    public static final C1356kx f14921z = new C1356kx("CRUNCHY", 1);

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14922r;

    /* renamed from: s  reason: collision with root package name */
    public String f14923s;

    public /* synthetic */ C1356kx() {
        this.f14922r = 5;
    }

    public Object k(Object obj) {
        ((SQLiteDatabase) obj).delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{this.f14923s, Integer.toString(0)});
        return null;
    }

    public void t(Throwable th) {
        m.f2706B.f2714g.g(this.f14923s, th);
    }

    public String toString() {
        switch (this.f14922r) {
            case 0:
                return this.f14923s;
            case 1:
                return this.f14923s;
            case 2:
                return this.f14923s;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C1356kx(String str, int i6) {
        this.f14922r = i6;
        this.f14923s = str;
    }

    public void p(Object obj) {
    }
}
