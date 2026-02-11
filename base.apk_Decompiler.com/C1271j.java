package com.google.android.gms.internal.ads;

import P3.d;
import W3.g;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.google.android.gms.internal.ads.j  reason: case insensitive filesystem */
public final class C1271j {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14623a;

    /* renamed from: b  reason: collision with root package name */
    public final g f14624b = new g();

    /* renamed from: c  reason: collision with root package name */
    public final C1229i f14625c;

    /* renamed from: d  reason: collision with root package name */
    public final SparseArray f14626d;

    /* renamed from: e  reason: collision with root package name */
    public final C0960bv f14627e;

    /* renamed from: f  reason: collision with root package name */
    public final d f14628f;

    /* renamed from: g  reason: collision with root package name */
    public final An f14629g;

    /* renamed from: h  reason: collision with root package name */
    public final CopyOnWriteArraySet f14630h;

    /* renamed from: i  reason: collision with root package name */
    public Yn f14631i;
    public Pair j;

    /* renamed from: k  reason: collision with root package name */
    public int f14632k;

    /* renamed from: l  reason: collision with root package name */
    public long f14633l;

    /* renamed from: m  reason: collision with root package name */
    public int f14634m;

    public /* synthetic */ C1271j(C1141g gVar) {
        this.f14623a = (Context) gVar.f14231b;
        C1229i iVar = (C1229i) gVar.f14234e;
        C7.I(iVar);
        this.f14625c = iVar;
        this.f14626d = new SparseArray();
        this.f14627e = (C0960bv) gVar.f14235f;
        An an = (An) gVar.f14237h;
        this.f14629g = an;
        this.f14628f = new d((C1359l) gVar.f14232c, an);
        this.f14630h = new CopyOnWriteArraySet();
        new C1947yG().e();
        this.f14634m = -1;
        this.f14632k = 0;
    }

    public static void a(C1271j jVar, WG wg) {
        boolean z3;
        if (jVar.f14632k == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.k0(z3);
        SD sd = wg.f12533A;
        if (sd == null || !sd.d()) {
            sd = SD.f11783h;
        }
        if (sd.f11786c == 7 && So.f11890a < 34) {
        }
        Looper myLooper = Looper.myLooper();
        C7.I(myLooper);
        jVar.f14631i = jVar.f14629g.a(myLooper, (Handler.Callback) null);
        try {
            jVar.f14625c.a();
            throw null;
        } catch (C1556pd e4) {
            throw new C1754u(e4, wg);
        }
    }

    public final void b(Surface surface, C1610qn qnVar) {
        Pair pair = this.j;
        if (pair == null || !((Surface) pair.first).equals(surface) || !((C1610qn) this.j.second).equals(qnVar)) {
            this.j = Pair.create(surface, qnVar);
            qnVar.getClass();
        }
    }
}
