package com.google.android.gms.internal.ads;

import M1.r;
import android.text.TextUtils;
import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.ref.WeakReference;
import java.util.Map;

public final class Zi implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13087r;

    /* renamed from: s  reason: collision with root package name */
    public final WeakReference f13088s;

    public /* synthetic */ Zi(C0903aj ajVar, int i6) {
        this.f13087r = i6;
        switch (i6) {
            case 1:
                this.f13088s = new WeakReference(ajVar);
                return;
            default:
                this.f13088s = new WeakReference(ajVar);
                return;
        }
    }

    public final void b(Object obj, Map map) {
        switch (this.f13087r) {
            case 0:
                C0903aj ajVar = (C0903aj) this.f13088s.get();
                if (ajVar != null && "_ac".equals((String) map.get(Constants.EVENT_NAME))) {
                    ajVar.f13271h.onAdClicked();
                    if (((Boolean) r.f3035d.f3038c.a(H7.wa)).booleanValue()) {
                        Bi bi = ajVar.f13272i;
                        bi.A();
                        if (!TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                            bi.u();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                C0903aj ajVar2 = (C0903aj) this.f13088s.get();
                if (ajVar2 != null) {
                    ajVar2.f13271h.onAdClicked();
                    if (((Boolean) r.f3035d.f3038c.a(H7.wa)).booleanValue()) {
                        Bi bi2 = ajVar2.f13272i;
                        bi2.A();
                        if (!TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                            bi2.u();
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
