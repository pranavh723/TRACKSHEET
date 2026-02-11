package com.google.android.gms.internal.ads;

import L1.c;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ya  reason: case insensitive filesystem */
public final class C1948ya implements E9 {

    /* renamed from: a  reason: collision with root package name */
    public final C1553pa f17756a;

    /* renamed from: b  reason: collision with root package name */
    public final C0731Fd f17757b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f17758c;

    public C1948ya(c cVar, C1553pa paVar, C0731Fd fd) {
        this.f17758c = cVar;
        this.f17756a = paVar;
        this.f17757b = fd;
    }

    public final void a(JSONObject jSONObject) {
        C1553pa paVar = this.f17756a;
        C0731Fd fd = this.f17757b;
        try {
            fd.b(((C1772ua) this.f17758c.f2658b).d(jSONObject));
        } catch (IllegalStateException unused) {
        } catch (JSONException e4) {
            fd.c(e4);
        } catch (Throwable th) {
            paVar.l();
            throw th;
        }
        paVar.l();
    }

    public final void e(String str) {
        C1553pa paVar = this.f17756a;
        C0731Fd fd = this.f17757b;
        if (str == null) {
            try {
                fd.c(new Exception());
            } catch (IllegalStateException unused) {
            } catch (Throwable th) {
                paVar.l();
                throw th;
            }
        } else {
            fd.c(new Exception(str));
        }
        paVar.l();
    }
}
