package io.flutter.plugins.urllauncher;

import B2.C0044k0;
import V4.i;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import io.flutter.plugins.urllauncher.Messages;
import java.util.Collections;
import java.util.Map;
import r.g;

final class UrlLauncher implements Messages.UrlLauncherApi {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "UrlLauncher";
    private Activity activity;
    private final Context applicationContext;
    private final IntentResolver intentResolver;

    public interface IntentResolver {
        String getHandlerComponentName(Intent intent);
    }

    public UrlLauncher(Context context, IntentResolver intentResolver2) {
        this.applicationContext = context;
        this.intentResolver = intentResolver2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0010  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean containsRestrictedHeader(java.util.Map<java.lang.String, java.lang.String> r5) {
        /*
            r0 = 1
            r1 = 0
            java.util.Set r5 = r5.keySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x000a:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L_0x0057
            java.lang.Object r2 = r5.next()
            java.lang.String r2 = (java.lang.String) r2
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r2 = r2.toLowerCase(r3)
            r2.getClass()
            r3 = -1
            int r4 = r2.hashCode()
            switch(r4) {
                case -1423461112: goto L_0x0049;
                case -1229727188: goto L_0x003e;
                case 785670158: goto L_0x0033;
                case 802785917: goto L_0x0028;
                default: goto L_0x0027;
            }
        L_0x0027:
            goto L_0x0053
        L_0x0028:
            java.lang.String r4 = "accept-language"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0031
            goto L_0x0053
        L_0x0031:
            r3 = 3
            goto L_0x0053
        L_0x0033:
            java.lang.String r4 = "content-type"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x003c
            goto L_0x0053
        L_0x003c:
            r3 = 2
            goto L_0x0053
        L_0x003e:
            java.lang.String r4 = "content-language"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0047
            goto L_0x0053
        L_0x0047:
            r3 = r0
            goto L_0x0053
        L_0x0049:
            java.lang.String r4 = "accept"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0052
            goto L_0x0053
        L_0x0052:
            r3 = r1
        L_0x0053:
            switch(r3) {
                case 0: goto L_0x000a;
                case 1: goto L_0x000a;
                case 2: goto L_0x000a;
                case 3: goto L_0x000a;
                default: goto L_0x0056;
            }
        L_0x0056:
            return r0
        L_0x0057:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.urllauncher.UrlLauncher.containsRestrictedHeader(java.util.Map):boolean");
    }

    private void ensureActivity() {
        if (this.activity == null) {
            throw new Messages.FlutterError("NO_ACTIVITY", "Launching a URL requires a foreground activity.", (Object) null);
        }
    }

    private static Bundle extractBundle(Map<String, String> map) {
        Bundle bundle = new Bundle();
        for (String next : map.keySet()) {
            bundle.putString(next, map.get(next));
        }
        return bundle;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$new$0(Context context, Intent intent) {
        ComponentName resolveActivity = intent.resolveActivity(context.getPackageManager());
        if (resolveActivity == null) {
            return null;
        }
        return resolveActivity.toShortString();
    }

    private static boolean openCustomTab(Context context, Uri uri, Bundle bundle, Messages.BrowserOptions browserOptions) {
        C0044k0 k0Var = new C0044k0();
        ((Intent) k0Var.f1197s).putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", browserOptions.getShowTitle().booleanValue() ? 1 : 0);
        i f6 = k0Var.f();
        Intent intent = (Intent) f6.f6147s;
        intent.putExtra("com.android.browser.headers", bundle);
        try {
            intent.setData(uri);
            context.startActivity(intent, (Bundle) f6.f6148t);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    public Boolean canLaunchUrl(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        String handlerComponentName = this.intentResolver.getHandlerComponentName(intent);
        if (handlerComponentName == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!"{com.android.fallback/com.android.fallback.Fallback}".equals(handlerComponentName));
    }

    public void closeWebView() {
        this.applicationContext.sendBroadcast(new Intent(WebViewActivity.ACTION_CLOSE));
    }

    public Boolean launchUrl(String str, Map<String, String> map, Boolean bool) {
        ensureActivity();
        Intent putExtra = new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", extractBundle(map));
        if (bool.booleanValue() && Build.VERSION.SDK_INT >= 30) {
            putExtra.addFlags(1024);
        }
        try {
            this.activity.startActivity(putExtra);
            return Boolean.TRUE;
        } catch (ActivityNotFoundException unused) {
            return Boolean.FALSE;
        }
    }

    public Boolean openUrlInApp(String str, Boolean bool, Messages.WebViewOptions webViewOptions, Messages.BrowserOptions browserOptions) {
        ensureActivity();
        Bundle extractBundle = extractBundle(webViewOptions.getHeaders());
        if (bool.booleanValue() && !containsRestrictedHeader(webViewOptions.getHeaders())) {
            if (openCustomTab(this.activity, Uri.parse(str), extractBundle, browserOptions)) {
                return Boolean.TRUE;
            }
        }
        try {
            this.activity.startActivity(WebViewActivity.createIntent(this.activity, str, webViewOptions.getEnableJavaScript().booleanValue(), webViewOptions.getEnableDomStorage().booleanValue(), extractBundle));
            return Boolean.TRUE;
        } catch (ActivityNotFoundException unused) {
            return Boolean.FALSE;
        }
    }

    public void setActivity(Activity activity2) {
        this.activity = activity2;
    }

    public Boolean supportsCustomTabs() {
        boolean z3;
        if (g.b(this.applicationContext, Collections.EMPTY_LIST) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        return Boolean.valueOf(z3);
    }

    public UrlLauncher(Context context) {
        this(context, new a(5, context));
    }
}
