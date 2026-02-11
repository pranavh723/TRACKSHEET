package com.google.android.gms.ads.nativead;

import F1.q;
import Q1.j;
import Q3.A;
import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.internal.ads.J8;
import com.google.android.gms.internal.ads.P8;
import com.google.android.gms.internal.ads.W8;
import i4.c;
import p2.C2574b;

public class MediaView extends FrameLayout {

    /* renamed from: r  reason: collision with root package name */
    public boolean f8661r;

    /* renamed from: s  reason: collision with root package name */
    public ImageView.ScaleType f8662s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f8663t;

    /* renamed from: u  reason: collision with root package name */
    public A f8664u;

    /* renamed from: v  reason: collision with root package name */
    public c f8665v;

    public MediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public q getMediaContent() {
        return null;
    }

    public void setImageScaleType(ImageView.ScaleType scaleType) {
        P8 p8;
        this.f8663t = true;
        this.f8662s = scaleType;
        c cVar = this.f8665v;
        if (cVar != null && (p8 = ((NativeAdView) cVar.f19947s).f8667s) != null && scaleType != null) {
            try {
                p8.H2(new C2574b(scaleType));
            } catch (RemoteException e4) {
                j.g("Unable to call setMediaViewImageScaleType on delegate", e4);
            }
        }
    }

    public void setMediaContent(q qVar) {
        boolean z3;
        P8 p8;
        this.f8661r = true;
        A a6 = this.f8664u;
        if (!(a6 == null || (p8 = ((NativeAdView) a6.f5106s).f8667s) == null)) {
            try {
                p8.I0((J8) null);
            } catch (RemoteException e4) {
                j.g("Unable to call setMediaContent on delegate", e4);
            }
        }
        if (qVar != null) {
            try {
                W8 a7 = qVar.a();
                if (a7 != null) {
                    if (qVar.f()) {
                        z3 = a7.M(new C2574b(this));
                    } else {
                        if (qVar.e()) {
                            z3 = a7.h0(new C2574b(this));
                        }
                        removeAllViews();
                    }
                    if (z3) {
                        return;
                    }
                    removeAllViews();
                }
            } catch (RemoteException e6) {
                removeAllViews();
                j.g("", e6);
            }
        }
    }
}
