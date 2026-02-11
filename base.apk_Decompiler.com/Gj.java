package com.google.android.gms.internal.ads;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;

public final /* synthetic */ class Gj implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f9768r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0767Ke f9769s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f9770t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ WindowManager.LayoutParams f9771u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f9772v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ WindowManager f9773w;

    public /* synthetic */ Gj(FrameLayout frameLayout, C0767Ke ke, String str, WindowManager.LayoutParams layoutParams, int i6, WindowManager windowManager) {
        this.f9768r = frameLayout;
        this.f9769s = ke;
        this.f9770t = str;
        this.f9771u = layoutParams;
        this.f9772v = i6;
        this.f9773w = windowManager;
    }

    public final void onScrollChanged() {
        Rect rect = new Rect();
        if (this.f9768r.getGlobalVisibleRect(rect)) {
            C0767Ke ke = this.f9769s;
            if (ke.L().getWindowToken() != null) {
                String str = this.f9770t;
                boolean equals = "1".equals(str);
                WindowManager.LayoutParams layoutParams = this.f9771u;
                int i6 = this.f9772v;
                if (equals || "2".equals(str)) {
                    layoutParams.y = rect.bottom - i6;
                } else {
                    layoutParams.y = rect.top - i6;
                }
                this.f9773w.updateViewLayout(ke.L(), layoutParams);
            }
        }
    }
}
