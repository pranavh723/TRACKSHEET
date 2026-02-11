package com.google.android.gms.internal.ads;

import L1.a;
import L1.m;
import M1.r;
import O1.d;
import P1.K;
import Q1.j;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.Je  reason: case insensitive filesystem */
public final class C0760Je extends WebChromeClient {

    /* renamed from: a  reason: collision with root package name */
    public final C0816Re f10433a;

    public C0760Je(C0816Re re) {
        this.f10433a = re;
    }

    public static final Context b(WebView webView) {
        if (!(webView instanceof C0767Ke)) {
            return webView.getContext();
        }
        C0767Ke ke = (C0767Ke) webView;
        Activity d6 = ke.d();
        if (d6 != null) {
            return d6;
        }
        return ke.getContext();
    }

    public final boolean a(Context context, String str, String str2, String str3, String str4, JsResult jsResult, JsPromptResult jsPromptResult, boolean z3) {
        a aVar;
        C0816Re re = this.f10433a;
        if (re != null) {
            try {
                C0865Ye ye = re.f11636r.E;
                if (!(ye == null || (aVar = ye.f12902N) == null || aVar == null || aVar.b())) {
                    aVar.a("window." + str + "('" + str3 + "')");
                    return false;
                }
            } catch (WindowManager.BadTokenException e4) {
                j.j("Fail to display Dialog.", e4);
                return true;
            }
        }
        K k5 = m.f2706B.f2710c;
        AlertDialog.Builder j = K.j(context);
        j.setTitle(str2);
        if (z3) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            TextView textView = new TextView(context);
            textView.setText(str3);
            EditText editText = new EditText(context);
            editText.setText(str4);
            linearLayout.addView(textView);
            linearLayout.addView(editText);
            j.setView(linearLayout).setPositiveButton(17039370, new Bm(2, jsPromptResult, editText)).setNegativeButton(17039360, new C1949yb(1, jsPromptResult)).setOnCancelListener(new C0732Fe(1, jsPromptResult)).create().show();
            return true;
        }
        j.setMessage(str3).setPositiveButton(17039370, new C0739Ge(jsResult, 1)).setNegativeButton(17039360, new C0739Ge(jsResult, 0)).setOnCancelListener(new C0732Fe(0, jsResult)).create().show();
        return true;
    }

    public final void onCloseWindow(WebView webView) {
        if (!(webView instanceof C0767Ke)) {
            j.i("Tried to close a WebView that wasn't an AdWebView.");
            return;
        }
        d Y5 = ((C0767Ke) webView).Y();
        if (Y5 == null) {
            j.i("Tried to close an AdWebView not associated with an overlay.");
        } else {
            Y5.r();
        }
    }

    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String message = consoleMessage.message();
        String sourceId = consoleMessage.sourceId();
        int lineNumber = consoleMessage.lineNumber();
        StringBuilder sb = new StringBuilder("JS: ");
        sb.append(message);
        sb.append(" (");
        sb.append(sourceId);
        sb.append(":");
        String g6 = C2477s.g(sb, lineNumber, ")");
        if (g6.contains("Application Cache")) {
            return super.onConsoleMessage(consoleMessage);
        }
        int i6 = C0746He.f10178a[consoleMessage.messageLevel().ordinal()];
        if (i6 == 1) {
            j.f(g6);
        } else if (i6 == 2) {
            j.i(g6);
        } else if (i6 == 3 || i6 == 4) {
            j.h(g6);
        } else if (i6 != 5) {
            j.h(g6);
        } else {
            j.d(g6);
        }
        return super.onConsoleMessage(consoleMessage);
    }

    public final boolean onCreateWindow(WebView webView, boolean z3, boolean z6, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        WebView webView2 = new WebView(webView.getContext());
        C0865Ye ye = this.f10433a.f11636r.E;
        if (ye != null) {
            webView2.setWebViewClient(ye);
        }
        webViewTransport.setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    public final void onExceededDatabaseQuota(String str, String str2, long j, long j5, long j6, WebStorage.QuotaUpdater quotaUpdater) {
        long j7 = 5242880 - j6;
        if (j7 <= 0) {
            quotaUpdater.updateQuota(j);
            return;
        }
        if (j == 0) {
            if (j5 > j7 || j5 > 1048576) {
                j5 = 0;
            }
        } else if (j5 == 0) {
            j5 = Math.min(Math.min(131072, j7) + j, 1048576);
        } else {
            if (j5 <= Math.min(1048576 - j, j7)) {
                j += j5;
            }
            j5 = j;
        }
        quotaUpdater.updateQuota(j5);
    }

    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        boolean z3;
        if (callback != null) {
            K k5 = m.f2706B.f2710c;
            C0816Re re = this.f10433a;
            if (K.b(re.getContext(), "android.permission.ACCESS_FINE_LOCATION") || K.b(re.getContext(), "android.permission.ACCESS_COARSE_LOCATION")) {
                z3 = true;
            } else {
                z3 = false;
            }
            D7 d7 = H7.Pc;
            r rVar = r.f3035d;
            if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                callback.invoke(str, false, true);
            } else {
                callback.invoke(str, z3, true);
            }
            if (((Boolean) rVar.f3038c.a(H7.Qc)).booleanValue()) {
                j.d("AdWebChromeClient.onGeolocationPermissionsShowPrompt()");
            }
        }
    }

    public final void onHideCustomView() {
        d Y5 = this.f10433a.f11636r.Y();
        if (Y5 == null) {
            j.i("Could not get ad overlay when hiding custom view.");
        } else {
            Y5.f();
        }
    }

    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return a(b(webView), "alert", str, str2, (String) null, jsResult, (JsPromptResult) null, false);
    }

    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        return a(b(webView), "onBeforeUnload", str, str2, (String) null, jsResult, (JsPromptResult) null, false);
    }

    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        return a(b(webView), "confirm", str, str2, (String) null, jsResult, (JsPromptResult) null, false);
    }

    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return a(b(webView), "prompt", str, str2, str3, (JsResult) null, jsPromptResult, true);
    }

    public final void onShowCustomView(View view, int i6, WebChromeClient.CustomViewCallback customViewCallback) {
        d Y5 = this.f10433a.f11636r.Y();
        if (Y5 == null) {
            j.i("Could not get ad overlay when showing custom view.");
            customViewCallback.onCustomViewHidden();
            return;
        }
        Activity activity = Y5.f3594s;
        FrameLayout frameLayout = new FrameLayout(activity);
        Y5.f3600y = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        Y5.f3600y.addView(view, -1, -1);
        activity.setContentView(Y5.f3600y);
        Y5.I = true;
        Y5.f3601z = customViewCallback;
        Y5.f3599x = true;
        Y5.c4(i6);
    }

    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, -1, customViewCallback);
    }
}
