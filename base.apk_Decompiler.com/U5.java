package com.google.android.gms.internal.ads;

import L1.m;
import Q1.j;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import org.json.JSONException;
import org.json.JSONObject;

public final /* synthetic */ class U5 implements ValueCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1710t f12096a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ R5 f12097b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WebView f12098c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f12099d;

    public /* synthetic */ U5(C1710t tVar, R5 r52, WebView webView, boolean z3) {
        this.f12096a = tVar;
        this.f12097b = r52;
        this.f12098c = webView;
        this.f12099d = z3;
    }

    /* JADX INFO: finally extract failed */
    public final void onReceiveValue(Object obj) {
        boolean z3;
        V5 v52 = (V5) this.f12096a.f16673u;
        R5 r52 = this.f12097b;
        WebView webView = this.f12098c;
        String str = (String) obj;
        boolean z6 = this.f12099d;
        v52.getClass();
        synchronized (r52.f11602g) {
            try {
                r52.f11607m--;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                String optString = new JSONObject(str).optString("text");
                if (v52.E || TextUtils.isEmpty(webView.getTitle())) {
                    r52.a(optString, z6, webView.getX(), webView.getY(), (float) webView.getWidth(), (float) webView.getHeight());
                } else {
                    r52.a(webView.getTitle() + "\n" + optString, z6, webView.getX(), webView.getY(), (float) webView.getWidth(), (float) webView.getHeight());
                }
            }
            synchronized (r52.f11602g) {
                if (r52.f11607m == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            if (z3) {
                v52.f12350u.i(r52);
            }
        } catch (JSONException unused) {
            j.d("Json string may be malformed.");
        } catch (Throwable th2) {
            Throwable th3 = th2;
            j.e("Failed to get webview content.", th3);
            m.f2706B.f2714g.h("ContentFetchTask.processWebViewContent", th3);
        }
    }
}
