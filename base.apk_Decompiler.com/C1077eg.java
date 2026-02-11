package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.eg  reason: case insensitive filesystem */
public final class C1077eg implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14022r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1121fg f14023s;

    public /* synthetic */ C1077eg(C1121fg fgVar, int i6) {
        this.f14022r = i6;
        this.f14023s = fgVar;
    }

    public final void b(Object obj, Map map) {
        switch (this.f14022r) {
            case 0:
                if (map != null) {
                    String str = (String) map.get("hashCode");
                    if (!TextUtils.isEmpty(str)) {
                        C1121fg fgVar = this.f14023s;
                        if (str.equals(fgVar.f14164a)) {
                            fgVar.f14166c.execute(new O4(19, (Object) this));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (map != null) {
                    String str2 = (String) map.get("hashCode");
                    if (!TextUtils.isEmpty(str2)) {
                        C1121fg fgVar2 = this.f14023s;
                        if (str2.equals(fgVar2.f14164a)) {
                            fgVar2.f14166c.execute(new O4(20, (Object) this));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
