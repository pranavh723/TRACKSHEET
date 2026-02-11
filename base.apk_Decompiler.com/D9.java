package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

public final class D9 implements E9 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9312a;

    /* renamed from: b  reason: collision with root package name */
    public final C0731Fd f9313b;

    public /* synthetic */ D9(C0731Fd fd, int i6) {
        this.f9312a = i6;
        this.f9313b = fd;
    }

    public final void a(JSONObject jSONObject) {
        switch (this.f9312a) {
            case 0:
                this.f9313b.b(jSONObject);
                return;
            default:
                C0731Fd fd = this.f9313b;
                try {
                    fd.b(jSONObject);
                    return;
                } catch (IllegalStateException unused) {
                    return;
                } catch (JSONException e4) {
                    fd.c(e4);
                    return;
                }
        }
    }

    public final void e(String str) {
        switch (this.f9312a) {
            case 0:
                this.f9313b.c(new Exception(str));
                return;
            default:
                C0731Fd fd = this.f9313b;
                if (str == null) {
                    try {
                        fd.c(new Exception());
                        return;
                    } catch (IllegalStateException unused) {
                        return;
                    }
                } else {
                    fd.c(new Exception(str));
                    return;
                }
        }
    }
}
