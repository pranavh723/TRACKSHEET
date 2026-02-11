package com.google.android.gms.internal.ads;

import M1.r;
import P1.F;
import P1.H;
import Q1.j;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.concurrent.Executor;
import o2.C2502a;

/* renamed from: com.google.android.gms.internal.ads.xj  reason: case insensitive filesystem */
public final class C1913xj {

    /* renamed from: k  reason: collision with root package name */
    public static final ImageView.ScaleType f17631k = ImageView.ScaleType.CENTER_INSIDE;

    /* renamed from: a  reason: collision with root package name */
    public final H f17632a;

    /* renamed from: b  reason: collision with root package name */
    public final Dq f17633b;

    /* renamed from: c  reason: collision with root package name */
    public final C1649rj f17634c;

    /* renamed from: d  reason: collision with root package name */
    public final C1562pj f17635d;

    /* renamed from: e  reason: collision with root package name */
    public final Ej f17636e;

    /* renamed from: f  reason: collision with root package name */
    public final Hj f17637f;

    /* renamed from: g  reason: collision with root package name */
    public final Executor f17638g;

    /* renamed from: h  reason: collision with root package name */
    public final C1838vw f17639h;

    /* renamed from: i  reason: collision with root package name */
    public final D8 f17640i;
    public final C1474nj j;

    public C1913xj(H h6, Dq dq, C1649rj rjVar, C1562pj pjVar, Ej ej, Hj hj, Executor executor, C1838vw vwVar, C1474nj njVar) {
        this.f17632a = h6;
        this.f17633b = dq;
        this.f17640i = dq.f9379i;
        this.f17634c = rjVar;
        this.f17635d = pjVar;
        this.f17636e = ej;
        this.f17637f = hj;
        this.f17638g = executor;
        this.f17639h = vwVar;
        this.j = njVar;
    }

    public static void b(RelativeLayout.LayoutParams layoutParams, int i6) {
        if (i6 == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i6 == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i6 != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    public final void a(Ij ij) {
        if (ij != null) {
            Context context = ij.c().getContext();
            if (!C2502a.A(context, this.f17634c.f16273a)) {
                return;
            }
            if (!(context instanceof Activity)) {
                j.d("Activity context is needed for policy validator.");
                return;
            }
            Hj hj = this.f17637f;
            if (hj != null && ij.g() != null) {
                try {
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    windowManager.addView(hj.a(ij.g(), windowManager), C2502a.u());
                } catch (C0802Pe e4) {
                    F.n("web view can not be obtained", e4);
                }
            }
        }
    }

    public final boolean c(ViewGroup viewGroup, boolean z3) {
        View view;
        FrameLayout.LayoutParams layoutParams;
        if (z3) {
            C1562pj pjVar = this.f17635d;
            synchronized (pjVar) {
                view = pjVar.f15944o;
            }
        } else {
            C1562pj pjVar2 = this.f17635d;
            synchronized (pjVar2) {
                view = pjVar2.f15945p;
            }
        }
        if (view == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.f9938R3)).booleanValue()) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        }
        viewGroup.addView(view, layoutParams);
        return true;
    }
}
