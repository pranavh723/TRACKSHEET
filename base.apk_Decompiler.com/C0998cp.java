package com.google.android.gms.internal.ads;

import M1.C0159q;
import M1.r;
import P1.F;
import android.os.Bundle;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.cp  reason: case insensitive filesystem */
public final class C0998cp implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13731a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f13732b;

    public /* synthetic */ C0998cp(int i6, Object obj) {
        this.f13731a = i6;
        this.f13732b = obj;
    }

    public final /* synthetic */ void k(Object obj) {
        int i6 = this.f13731a;
    }

    public final void p(Object obj) {
        boolean z3;
        boolean z6;
        switch (this.f13731a) {
            case 0:
                C1384lh lhVar = (C1384lh) obj;
                if (((C1656rq) this.f13732b) != null) {
                    if (!((Boolean) r.f3035d.f3038c.a(H7.Fb)).booleanValue()) {
                        Bundle bundle = lhVar.f15077a;
                        C1656rq rqVar = (C1656rq) this.f13732b;
                        synchronized (rqVar.f16309c) {
                            rqVar.b();
                            z3 = false;
                            if (rqVar.f16311e == 2) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                        }
                        bundle.putBoolean("render_in_browser", z6);
                        Bundle bundle2 = lhVar.f15077a;
                        C1656rq rqVar2 = (C1656rq) this.f13732b;
                        synchronized (rqVar2.f16309c) {
                            rqVar2.b();
                            if (rqVar2.f16311e == 3) {
                                z3 = true;
                            }
                        }
                        bundle2.putBoolean("disable_ml", z3);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                try {
                    ((JSONObject) obj).put("cache_state", (JSONObject) this.f13732b);
                    return;
                } catch (JSONException unused) {
                    F.m("Unable to get cache_state");
                    return;
                }
            case 2:
                try {
                    ((JSONObject) obj).put("gms_sdk_env", ((Dp) this.f13732b).f9370a);
                    return;
                } catch (JSONException unused2) {
                    F.m("Failed putting version constants.");
                    return;
                }
            default:
                try {
                    ((JSONObject) obj).put("video_decoders", C0159q.f3029f.f3030a.j((HashMap) this.f13732b));
                    return;
                } catch (JSONException e4) {
                    F.m("Could not encode video decoder properties: ".concat(String.valueOf(e4.getMessage())));
                    return;
                }
        }
    }

    private final /* synthetic */ void a(Object obj) {
    }

    private final /* synthetic */ void b(Object obj) {
    }

    private final /* synthetic */ void c(Object obj) {
    }

    private final /* synthetic */ void d(Object obj) {
    }
}
