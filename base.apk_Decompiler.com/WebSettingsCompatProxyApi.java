package io.flutter.plugins.webviewflutter;

import N0.h;
import N0.l;
import N0.m;
import W5.b;
import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

public class WebSettingsCompatProxyApi extends PigeonApiWebSettingsCompat {
    public WebSettingsCompatProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    public void setPaymentRequestEnabled(WebSettings webSettings, boolean z3) {
        h hVar;
        if (l.f3363g.b()) {
            try {
                hVar = new h((WebSettingsBoundaryInterface) b.h(WebSettingsBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) m.f3364a.f3354r).convertSettings(webSettings)));
            } catch (ClassCastException e4) {
                if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                    throw e4;
                }
                Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e4);
                hVar = new h((Object) null);
            }
            hVar.r(z3);
            return;
        }
        throw l.a();
    }
}
