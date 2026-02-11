package com.google.android.gms.ads.nativead;

import M1.C0151m;
import M1.C0153n;
import M1.C0159q;
import M1.r;
import Q1.j;
import Q3.A;
import V1.a;
import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.internal.ads.H7;
import com.google.android.gms.internal.ads.J8;
import com.google.android.gms.internal.ads.P8;
import i4.c;
import p2.C2573a;
import p2.C2574b;

public final class NativeAdView extends FrameLayout {

    /* renamed from: r  reason: collision with root package name */
    public final FrameLayout f8666r;

    /* renamed from: s  reason: collision with root package name */
    public final P8 f8667s = b();

    public NativeAdView(Context context) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        this.f8666r = frameLayout;
    }

    public final View a(String str) {
        P8 p8 = this.f8667s;
        if (p8 == null) {
            return null;
        }
        try {
            C2573a E = p8.E(str);
            if (E != null) {
                return (View) C2574b.j2(E);
            }
            return null;
        } catch (RemoteException e4) {
            j.g("Unable to call getAssetView on delegate", e4);
            return null;
        }
    }

    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        super.bringChildToFront(this.f8666r);
    }

    public final P8 b() {
        if (isInEditMode()) {
            return null;
        }
        C0153n nVar = C0159q.f3029f.f3031b;
        FrameLayout frameLayout = this.f8666r;
        Context context = frameLayout.getContext();
        nVar.getClass();
        return (P8) new C0151m(nVar, this, frameLayout, context).d(context, false);
    }

    public final void bringChildToFront(View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.f8666r;
        if (frameLayout != view) {
            super.bringChildToFront(frameLayout);
        }
    }

    public final void c(View view, String str) {
        P8 p8 = this.f8667s;
        if (p8 != null) {
            try {
                p8.t2(str, new C2574b(view));
            } catch (RemoteException e4) {
                j.g("Unable to call setAssetView on delegate", e4);
            }
        }
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        P8 p8 = this.f8667s;
        if (p8 != null) {
            if (((Boolean) r.f3035d.f3038c.a(H7.kb)).booleanValue()) {
                try {
                    p8.K2(new C2574b(motionEvent));
                } catch (RemoteException e4) {
                    j.g("Unable to call handleTouchEvent on delegate", e4);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public a getAdChoicesView() {
        a("3011");
        return null;
    }

    public final View getAdvertiserView() {
        return a("3005");
    }

    public final View getBodyView() {
        return a("3004");
    }

    public final View getCallToActionView() {
        return a("3002");
    }

    public final View getHeadlineView() {
        return a("3001");
    }

    public final View getIconView() {
        return a("3003");
    }

    public final View getImageView() {
        return a("3008");
    }

    public final MediaView getMediaView() {
        View a6 = a("3010");
        if (a6 instanceof MediaView) {
            return (MediaView) a6;
        }
        if (a6 == null) {
            return null;
        }
        j.d("View is not an instance of MediaView");
        return null;
    }

    public final View getPriceView() {
        return a("3007");
    }

    public final View getStarRatingView() {
        return a("3009");
    }

    public final View getStoreView() {
        return a("3006");
    }

    public final void onVisibilityChanged(View view, int i6) {
        super.onVisibilityChanged(view, i6);
        P8 p8 = this.f8667s;
        if (p8 != null) {
            try {
                p8.H3(new C2574b(view), i6);
            } catch (RemoteException e4) {
                j.g("Unable to call onVisibilityChanged on delegate", e4);
            }
        }
    }

    public final void removeAllViews() {
        super.removeAllViews();
        addView(this.f8666r);
    }

    public final void removeView(View view) {
        if (this.f8666r != view) {
            super.removeView(view);
        }
    }

    public void setAdChoicesView(a aVar) {
        c(aVar, "3011");
    }

    public final void setAdvertiserView(View view) {
        c(view, "3005");
    }

    public final void setBodyView(View view) {
        c(view, "3004");
    }

    public final void setCallToActionView(View view) {
        c(view, "3002");
    }

    public final void setClickConfirmingView(View view) {
        P8 p8 = this.f8667s;
        if (p8 != null) {
            try {
                p8.J3(new C2574b(view));
            } catch (RemoteException e4) {
                j.g("Unable to call setClickConfirmingView on delegate", e4);
            }
        }
    }

    public final void setHeadlineView(View view) {
        c(view, "3001");
    }

    public final void setIconView(View view) {
        c(view, "3003");
    }

    public final void setImageView(View view) {
        c(view, "3008");
    }

    public final void setMediaView(MediaView mediaView) {
        P8 p8;
        c(mediaView, "3010");
        if (mediaView != null) {
            A a6 = new A(6, (Object) this);
            synchronized (mediaView) {
                mediaView.f8664u = a6;
                if (mediaView.f8661r && (p8 = this.f8667s) != null) {
                    try {
                        p8.I0((J8) null);
                    } catch (RemoteException e4) {
                        j.g("Unable to call setMediaContent on delegate", e4);
                    }
                }
            }
            c cVar = new c(28, (Object) this);
            synchronized (mediaView) {
                mediaView.f8665v = cVar;
                if (mediaView.f8663t) {
                    ImageView.ScaleType scaleType = mediaView.f8662s;
                    P8 p82 = this.f8667s;
                    if (!(p82 == null || scaleType == null)) {
                        try {
                            p82.H2(new C2574b(scaleType));
                        } catch (RemoteException e6) {
                            j.g("Unable to call setMediaViewImageScaleType on delegate", e6);
                        }
                    }
                }
            }
        }
    }

    public void setNativeAd(NativeAd nativeAd) {
        P8 p8 = this.f8667s;
        if (p8 != null) {
            try {
                p8.s1(nativeAd.k());
            } catch (RemoteException e4) {
                j.g("Unable to call setNativeAd on delegate", e4);
            }
        }
    }

    public final void setPriceView(View view) {
        c(view, "3007");
    }

    public final void setStarRatingView(View view) {
        c(view, "3009");
    }

    public final void setStoreView(View view) {
        c(view, "3006");
    }

    public NativeAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        this.f8666r = frameLayout;
    }
}
