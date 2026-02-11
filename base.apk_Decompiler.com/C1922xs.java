package com.google.android.gms.internal.ads;

import L1.h;
import android.os.Handler;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.xs  reason: case insensitive filesystem */
public final class C1922xs extends C1834vs {

    /* renamed from: e  reason: collision with root package name */
    public WebView f17655e;

    /* renamed from: f  reason: collision with root package name */
    public Long f17656f = null;

    /* renamed from: g  reason: collision with root package name */
    public final Map f17657g;

    public C1922xs(String str, Map map) {
        super(str);
        this.f17657g = map;
    }

    public final void b() {
        long j;
        super.b();
        if (this.f17656f == null) {
            j = 4000;
        } else {
            j = TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f17656f.longValue(), TimeUnit.NANOSECONDS);
        }
        new Handler().postDelayed(new Tl(this), Math.max(4000 - j, 2000));
        this.f17655e = null;
    }

    public final void d(C1133fs fsVar, C0967c2 c2Var) {
        JSONObject jSONObject = new JSONObject();
        Map unmodifiableMap = Collections.unmodifiableMap((HashMap) c2Var.f13624u);
        Iterator it = unmodifiableMap.keySet().iterator();
        if (!it.hasNext()) {
            e(fsVar, c2Var, jSONObject);
        } else {
            unmodifiableMap.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [com.google.android.gms.internal.ads.Fs, java.lang.ref.WeakReference] */
    public final void f() {
        WebView webView = new WebView(C1702ss.f16646b.f16647a);
        this.f17655e = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f17655e.getSettings().setAllowContentAccess(false);
        this.f17655e.getSettings().setAllowFileAccess(false);
        this.f17655e.setWebViewClient(new h(1, this));
        this.f17306b = new WeakReference(this.f17655e);
        I7.R(this.f17655e, (String) null);
        Map map = this.f17657g;
        Iterator it = map.keySet().iterator();
        if (!it.hasNext()) {
            this.f17656f = Long.valueOf(System.nanoTime());
        } else {
            map.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
    }
}
