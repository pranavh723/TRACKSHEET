package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import P1.H;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import o0.d;

/* renamed from: com.google.android.gms.internal.ads.Wf  reason: case insensitive filesystem */
public final class C0852Wf {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12602a;

    /* renamed from: b  reason: collision with root package name */
    public final H f12603b;

    /* renamed from: c  reason: collision with root package name */
    public final Nm f12604c;

    /* renamed from: d  reason: collision with root package name */
    public final Gk f12605d;

    /* renamed from: e  reason: collision with root package name */
    public final C0710Cd f12606e;

    /* renamed from: f  reason: collision with root package name */
    public final C1838vw f12607f;

    /* renamed from: g  reason: collision with root package name */
    public final ScheduledExecutorService f12608g;

    /* renamed from: h  reason: collision with root package name */
    public C0869Zb f12609h;

    /* renamed from: i  reason: collision with root package name */
    public C0869Zb f12610i;

    public C0852Wf(Context context, H h6, Nm nm, Gk gk, C0710Cd cd, C1838vw vwVar, ScheduledExecutorService scheduledExecutorService) {
        this.f12602a = context;
        this.f12603b = h6;
        this.f12604c = nm;
        this.f12605d = gk;
        this.f12606e = cd;
        this.f12607f = vwVar;
        this.f12608g = scheduledExecutorService;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains((CharSequence) r.f3035d.f3038c.a(H7.S9));
    }

    public final c a(String str, Random random) {
        if (TextUtils.isEmpty(str)) {
            return C7.t0(str);
        }
        return C7.j0(c(str, this.f12605d.f9774a, random), Throwable.class, new C1764u9(this, str, 1), this.f12606e);
    }

    public final c c(String str, MotionEvent motionEvent, Random random) {
        Exception exc;
        c cVar;
        try {
            D7 d7 = H7.S9;
            r rVar = r.f3035d;
            F7 f7 = rVar.f3038c;
            F7 f72 = rVar.f3038c;
            if (!str.contains((CharSequence) f7.a(d7)) || this.f12603b.k()) {
                return C7.t0(str);
            }
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            buildUpon.appendQueryParameter((String) f72.a(H7.T9), String.valueOf((long) random.nextInt(Integer.MAX_VALUE)));
            if (motionEvent == null) {
                try {
                    buildUpon.appendQueryParameter((String) f72.a(H7.U9), "11");
                    return C7.t0(buildUpon.toString());
                } catch (Exception e4) {
                    exc = e4;
                    return C7.o0(exc);
                }
            } else {
                Nm nm = this.f12604c;
                nm.getClass();
                try {
                    d b6 = d.b(nm.f11144b);
                    nm.f11143a = b6;
                    if (b6 == null) {
                        cVar = C7.o0(new IllegalStateException("MeasurementManagerFutures is null"));
                    } else {
                        cVar = b6.c();
                    }
                } catch (Exception e6) {
                    cVar = C7.o0(e6);
                }
                try {
                    return C7.j0(C7.E0(C1443mw.r(cVar), new L1.c((Object) this, (Object) buildUpon, (Object) str, (Object) motionEvent, 2), this.f12607f), Throwable.class, new C0693Aa(2, this, buildUpon), this.f12606e);
                } catch (Exception e7) {
                    e = e7;
                    exc = e;
                    return C7.o0(exc);
                }
            }
        } catch (Exception e8) {
            e = e8;
            exc = e;
            return C7.o0(exc);
        }
    }
}
