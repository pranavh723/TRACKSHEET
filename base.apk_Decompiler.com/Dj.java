package com.google.android.gms.internal.ads;

import Q1.j;
import android.text.TextUtils;
import java.util.Map;

public final /* synthetic */ class Dj implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9344r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Ej f9345s;

    public /* synthetic */ Dj(Ej ej, int i6) {
        this.f9344r = i6;
        this.f9345s = ej;
    }

    public final void b(Object obj, Map map) {
        switch (this.f9344r) {
            case 0:
                C0767Ke ke = (C0767Ke) obj;
                this.f9345s.f9502b.b(map);
                return;
            case 1:
                C0767Ke ke2 = (C0767Ke) obj;
                this.f9345s.f9504d.y();
                return;
            case 2:
                C0767Ke ke3 = (C0767Ke) obj;
                ke3.I().f12918x = new C0841Vb(18, this.f9345s, map);
                String str = (String) map.get("overlayHtml");
                String str2 = (String) map.get("baseUrl");
                if (TextUtils.isEmpty(str2)) {
                    ke3.loadData(str, "text/html", "UTF-8");
                    return;
                } else {
                    ke3.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", (String) null);
                    return;
                }
            case 3:
                j.h("Showing native ads overlay.");
                ((C0767Ke) obj).L().setVisibility(0);
                this.f9345s.f9503c.f15075w = true;
                return;
            default:
                j.h("Hiding native ads overlay.");
                ((C0767Ke) obj).L().setVisibility(8);
                this.f9345s.f9503c.f15075w = false;
                return;
        }
    }
}
