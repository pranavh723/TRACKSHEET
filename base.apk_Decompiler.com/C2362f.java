package io.flutter.plugins.webviewflutter;

import android.webkit.ValueCallback;
import m5.l;

/* renamed from: io.flutter.plugins.webviewflutter.f  reason: case insensitive filesystem */
public final /* synthetic */ class C2362f implements ValueCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20129a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l f20130b;

    public /* synthetic */ C2362f(l lVar, int i6) {
        this.f20129a = i6;
        this.f20130b = lVar;
    }

    public final void onReceiveValue(Object obj) {
        switch (this.f20129a) {
            case 0:
                ResultCompat.success((Boolean) obj, this.f20130b);
                return;
            default:
                ResultCompat.success((String) obj, this.f20130b);
                return;
        }
    }
}
