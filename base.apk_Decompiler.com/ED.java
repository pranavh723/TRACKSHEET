package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;

public final class ED {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9455a;

    /* renamed from: b  reason: collision with root package name */
    public final An f9456b;

    /* renamed from: c  reason: collision with root package name */
    public final C1437mq f9457c;

    /* renamed from: d  reason: collision with root package name */
    public final B7 f9458d;

    /* renamed from: e  reason: collision with root package name */
    public C0959bu f9459e;

    /* renamed from: f  reason: collision with root package name */
    public C0959bu f9460f;

    /* renamed from: g  reason: collision with root package name */
    public final C1895x8 f9461g;

    /* renamed from: h  reason: collision with root package name */
    public final Looper f9462h;

    /* renamed from: i  reason: collision with root package name */
    public final int f9463i;
    public final C1960ym j;

    /* renamed from: k  reason: collision with root package name */
    public final int f9464k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f9465l;

    /* renamed from: m  reason: collision with root package name */
    public final C1681sE f9466m;

    /* renamed from: n  reason: collision with root package name */
    public final long f9467n;

    /* renamed from: o  reason: collision with root package name */
    public final long f9468o;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f9469p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f9470q;

    /* renamed from: r  reason: collision with root package name */
    public final String f9471r;

    /* renamed from: s  reason: collision with root package name */
    public final C1988zD f9472s;

    public ED(Context context, X4 x42) {
        C1437mq mqVar = new C1437mq(9, (Object) x42);
        B7 b7 = new B7(context, false);
        G7 g7 = new G7(context, 3);
        C1578pz pzVar = new C1578pz(23);
        C1895x8 x8Var = new C1895x8(context);
        context.getClass();
        this.f9455a = context;
        this.f9457c = mqVar;
        this.f9458d = b7;
        this.f9459e = g7;
        this.f9460f = pzVar;
        this.f9461g = x8Var;
        int i6 = So.f11890a;
        Looper myLooper = Looper.myLooper();
        this.f9462h = myLooper == null ? Looper.getMainLooper() : myLooper;
        this.j = C1960ym.f17882b;
        this.f9464k = 1;
        this.f9465l = true;
        this.f9466m = C1681sE.f16438c;
        this.f9472s = new C1988zD(So.t(20), So.t(500));
        this.f9456b = An.f8893a;
        this.f9467n = 500;
        this.f9468o = 2000;
        this.f9469p = true;
        this.f9471r = "";
        this.f9463i = -1000;
        if (So.f11890a >= 35) {
            int i7 = CD.f9100a;
        }
    }
}
