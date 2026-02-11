package com.google.android.gms.internal.ads;

import P1.F;
import android.os.SystemClock;
import java.util.concurrent.Executor;
import m2.C2399a;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.lg  reason: case insensitive filesystem */
public final class C1383lg implements L5 {

    /* renamed from: r  reason: collision with root package name */
    public C0767Ke f15070r;

    /* renamed from: s  reason: collision with root package name */
    public final Executor f15071s;

    /* renamed from: t  reason: collision with root package name */
    public final C1165gg f15072t;

    /* renamed from: u  reason: collision with root package name */
    public final C2399a f15073u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f15074v = false;

    /* renamed from: w  reason: collision with root package name */
    public boolean f15075w = false;

    /* renamed from: x  reason: collision with root package name */
    public final C1252ig f15076x = new C1252ig();

    public C1383lg(Executor executor, C1165gg ggVar, C2399a aVar) {
        this.f15071s = executor;
        this.f15072t = ggVar;
        this.f15073u = aVar;
    }

    public final void a() {
        try {
            JSONObject a6 = this.f15072t.p(this.f15076x);
            if (this.f15070r != null) {
                this.f15071s.execute(new C1575pw(18, this, a6));
            }
        } catch (JSONException e4) {
            F.n("Failed to call video active view js", e4);
        }
    }

    public final void m0(K5 k5) {
        boolean z3;
        if (this.f15075w) {
            z3 = false;
        } else {
            z3 = k5.j;
        }
        C1252ig igVar = this.f15076x;
        igVar.f14571a = z3;
        this.f15073u.getClass();
        igVar.f14573c = SystemClock.elapsedRealtime();
        igVar.f14575e = k5;
        if (this.f15074v) {
            a();
        }
    }
}
