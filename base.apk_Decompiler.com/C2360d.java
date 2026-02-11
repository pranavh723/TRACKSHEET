package io.flutter.plugins.webviewflutter;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.webviewflutter.AndroidWebkitLibraryPigeonInstanceManagerApi;

/* renamed from: io.flutter.plugins.webviewflutter.d  reason: case insensitive filesystem */
public final /* synthetic */ class C2360d implements BasicMessageChannel.MessageHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20125a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AndroidWebkitLibraryPigeonInstanceManager f20126b;

    public /* synthetic */ C2360d(AndroidWebkitLibraryPigeonInstanceManager androidWebkitLibraryPigeonInstanceManager, int i6) {
        this.f20125a = i6;
        this.f20126b = androidWebkitLibraryPigeonInstanceManager;
    }

    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        switch (this.f20125a) {
            case 0:
                AndroidWebkitLibraryPigeonInstanceManagerApi.Companion.setUpMessageHandlers$lambda$1$lambda$0(this.f20126b, obj, reply);
                return;
            default:
                AndroidWebkitLibraryPigeonInstanceManagerApi.Companion.setUpMessageHandlers$lambda$3$lambda$2(this.f20126b, obj, reply);
                return;
        }
    }
}
