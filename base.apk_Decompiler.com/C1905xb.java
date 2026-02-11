package com.google.android.gms.internal.ads;

import B2.W0;
import M1.r;
import Q1.j;
import android.app.Activity;
import android.os.Looper;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import java.util.Collections;
import s.f;

/* renamed from: com.google.android.gms.internal.ads.xb  reason: case insensitive filesystem */
public final class C1905xb extends C0841Vb {

    /* renamed from: A  reason: collision with root package name */
    public int f17572A = 0;

    /* renamed from: B  reason: collision with root package name */
    public int f17573B = 0;

    /* renamed from: C  reason: collision with root package name */
    public int f17574C = -1;

    /* renamed from: D  reason: collision with root package name */
    public final Object f17575D = new Object();
    public final C0816Re E;

    /* renamed from: F  reason: collision with root package name */
    public final Activity f17576F;

    /* renamed from: G  reason: collision with root package name */
    public C0920b f17577G;

    /* renamed from: H  reason: collision with root package name */
    public ImageView f17578H;
    public LinearLayout I;

    /* renamed from: J  reason: collision with root package name */
    public final X4 f17579J;

    /* renamed from: K  reason: collision with root package name */
    public PopupWindow f17580K;

    /* renamed from: L  reason: collision with root package name */
    public RelativeLayout f17581L;

    /* renamed from: M  reason: collision with root package name */
    public ViewGroup f17582M;

    /* renamed from: v  reason: collision with root package name */
    public String f17583v = "top-right";

    /* renamed from: w  reason: collision with root package name */
    public boolean f17584w = true;

    /* renamed from: x  reason: collision with root package name */
    public int f17585x = 0;

    /* renamed from: y  reason: collision with root package name */
    public int f17586y = 0;

    /* renamed from: z  reason: collision with root package name */
    public int f17587z = -1;

    static {
        f fVar = new f(7);
        Collections.addAll(fVar, new String[]{"top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center"});
        Collections.unmodifiableSet(fVar);
    }

    public C1905xb(C0816Re re, X4 x42) {
        super(9, re, "resize");
        this.E = re;
        this.f17576F = re.d();
        this.f17579J = x42;
    }

    public final void y(boolean z3) {
        synchronized (this.f17575D) {
            try {
                if (this.f17580K != null) {
                    if (!((Boolean) r.f3035d.f3038c.a(H7.za)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                        z(z3);
                    } else {
                        C0724Ed.f9486f.a(new W0(4, this, z3));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(boolean z3) {
        D7 d7 = H7.Aa;
        r rVar = r.f3035d;
        boolean booleanValue = ((Boolean) rVar.f3038c.a(d7)).booleanValue();
        C0816Re re = this.E;
        if (booleanValue) {
            this.f17581L.removeView(re);
            this.f17580K.dismiss();
        } else {
            this.f17580K.dismiss();
            this.f17581L.removeView(re);
        }
        D7 d72 = H7.Ba;
        F7 f7 = rVar.f3038c;
        if (((Boolean) f7.a(d72)).booleanValue()) {
            ViewParent parent = re.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(re);
            }
        }
        ViewGroup viewGroup = this.f17582M;
        if (viewGroup != null) {
            viewGroup.removeView(this.f17578H);
            if (((Boolean) f7.a(H7.Ca)).booleanValue()) {
                try {
                    this.f17582M.addView(re);
                    re.S0(this.f17577G);
                } catch (IllegalStateException e4) {
                    j.g("Unable to add webview back to view hierarchy.", e4);
                }
            } else {
                this.f17582M.addView(re);
                re.S0(this.f17577G);
            }
        }
        if (z3) {
            w("default");
            X4 x42 = this.f17579J;
            if (x42 != null) {
                ((Ck) x42.f12678s).f9178c.l1(new C1509oa(28));
            }
        }
        this.f17580K = null;
        this.f17581L = null;
        this.f17582M = null;
        this.I = null;
    }
}
