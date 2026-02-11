package com.google.android.gms.internal.ads;

import M1.r;
import Q1.j;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.Map;
import o2.C2502a;

public final /* synthetic */ class Fj implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9655r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Hj f9656s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f9657t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ WindowManager f9658u;

    public /* synthetic */ Fj(Hj hj, WindowManager windowManager, FrameLayout frameLayout) {
        this.f9656s = hj;
        this.f9658u = windowManager;
        this.f9657t = frameLayout;
    }

    public final void b(Object obj, Map map) {
        int i6;
        switch (this.f9655r) {
            case 0:
                C0767Ke ke = (C0767Ke) obj;
                j.d("Hide native ad policy validator overlay.");
                ke.L().setVisibility(8);
                if (ke.L().getWindowToken() != null) {
                    this.f9658u.removeView(ke.L());
                }
                ke.destroy();
                ViewTreeObserver viewTreeObserver = this.f9657t.getViewTreeObserver();
                Hj hj = this.f9656s;
                if (hj.f10194c != null && viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(hj.f10194c);
                    return;
                }
                return;
            default:
                C0767Ke ke2 = (C0767Ke) obj;
                C0865Ye I = ke2.I();
                Hj hj2 = this.f9656s;
                I.f12918x = new Xi(19, (Object) hj2, (Object) map);
                if (map != null) {
                    FrameLayout frameLayout = this.f9657t;
                    Context context = frameLayout.getContext();
                    D7 d7 = H7.O7;
                    r rVar = r.f3035d;
                    int b6 = Hj.b(((Integer) rVar.f3038c.a(d7)).intValue(), context, (String) map.get("validator_width"));
                    D7 d72 = H7.P7;
                    F7 f7 = rVar.f3038c;
                    int b7 = Hj.b(((Integer) f7.a(d72)).intValue(), context, (String) map.get("validator_height"));
                    int b8 = Hj.b(0, context, (String) map.get("validator_x"));
                    int b9 = Hj.b(0, context, (String) map.get("validator_y"));
                    ke2.S0(new C0920b(1, b6, b7));
                    try {
                        ke2.q().getSettings().setUseWideViewPort(((Boolean) f7.a(H7.Q7)).booleanValue());
                        ke2.q().getSettings().setLoadWithOverviewMode(((Boolean) f7.a(H7.R7)).booleanValue());
                    } catch (NullPointerException unused) {
                    }
                    int i7 = b8;
                    WindowManager.LayoutParams u6 = C2502a.u();
                    u6.x = i7;
                    u6.y = b9;
                    View L6 = ke2.L();
                    WindowManager windowManager = this.f9658u;
                    windowManager.updateViewLayout(L6, u6);
                    String str = (String) map.get("orientation");
                    Rect rect = new Rect();
                    if (frameLayout.getGlobalVisibleRect(rect)) {
                        if ("1".equals(str) || "2".equals(str)) {
                            i6 = rect.bottom;
                        } else {
                            i6 = rect.top;
                        }
                        hj2.f10194c = new Gj(frameLayout, ke2, str, u6, i6 - b9, windowManager);
                        ViewTreeObserver viewTreeObserver2 = frameLayout.getViewTreeObserver();
                        if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                            viewTreeObserver2.addOnScrollChangedListener(hj2.f10194c);
                        }
                    }
                    String str2 = (String) map.get("overlay_url");
                    if (!TextUtils.isEmpty(str2)) {
                        ke2.loadUrl(str2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ Fj(Hj hj, FrameLayout frameLayout, WindowManager windowManager) {
        this.f9656s = hj;
        this.f9657t = frameLayout;
        this.f9658u = windowManager;
    }
}
