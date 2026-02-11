package com.google.android.gms.internal.ads;

import B2.C;
import L1.m;
import M1.r;
import android.text.TextUtils;
import android.webkit.CookieManager;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.Of  reason: case insensitive filesystem */
public final class C0796Of implements C0761Jf {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11231a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f11232b;

    public /* synthetic */ C0796Of(int i6, Object obj) {
        this.f11231a = i6;
        this.f11232b = obj;
    }

    public final void a(HashMap hashMap) {
        switch (this.f11231a) {
            case 0:
                if (((Boolean) r.f3035d.f3038c.a(H7.ea)).booleanValue()) {
                    C7.j0(C1443mw.r(((B7) this.f11232b).b(true)), Throwable.class, new C0789Nf(0), C0724Ed.f9481a);
                    return;
                }
                return;
            case 1:
                String str = (String) hashMap.get("render_in_browser");
                if (!TextUtils.isEmpty(str)) {
                    try {
                        ((C1656rq) this.f11232b).a(Boolean.parseBoolean(str));
                        return;
                    } catch (Exception e4) {
                        throw new IllegalStateException("Invalid render_in_browser state", e4);
                    }
                } else {
                    return;
                }
            default:
                CookieManager cookieManager = (CookieManager) this.f11232b;
                if (cookieManager != null) {
                    if (((String) hashMap.get("clear")) != null) {
                        String str2 = (String) r.f3035d.f3038c.a(H7.f9942S0);
                        String cookie = cookieManager.getCookie(str2);
                        if (cookie != null) {
                            List g6 = C1262iq.d(new Ot(';')).g(cookie);
                            int i6 = 0;
                            while (i6 < g6.size()) {
                                String str3 = (String) g6.get(i6);
                                C1262iq d6 = C1262iq.d(new Ot('='));
                                str3.getClass();
                                Zt zt = (Zt) ((C0914au) d6.f14604s).b(d6, str3);
                                if (zt.hasNext()) {
                                    cookieManager.setCookie(str2, String.valueOf((String) zt.next()).concat(String.valueOf((String) r.f3035d.f3038c.a(H7.f9849E0))));
                                    i6++;
                                } else {
                                    throw new IndexOutOfBoundsException("position (0) must be less than the number of elements that remained (0)");
                                }
                            }
                            return;
                        }
                        return;
                    }
                    String str4 = (String) hashMap.get("cookie");
                    if (!TextUtils.isEmpty(str4)) {
                        cookieManager.setCookie((String) r.f3035d.f3038c.a(H7.f9942S0), str4);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public C0796Of() {
        this.f11231a = 2;
        m.f2706B.f2712e.getClass();
        this.f11232b = C.o();
    }
}
