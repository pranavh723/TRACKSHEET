package io.flutter.plugins.webviewflutter;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.webviewflutter.PigeonApiSslError;

/* renamed from: io.flutter.plugins.webviewflutter.r  reason: case insensitive filesystem */
public final /* synthetic */ class C2363r implements BasicMessageChannel.MessageHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20156a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PigeonApiSslError f20157b;

    public /* synthetic */ C2363r(PigeonApiSslError pigeonApiSslError, int i6) {
        this.f20156a = i6;
        this.f20157b = pigeonApiSslError;
    }

    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        switch (this.f20156a) {
            case 0:
                PigeonApiSslError.Companion.setUpMessageHandlers$lambda$1$lambda$0(this.f20157b, obj, reply);
                return;
            default:
                PigeonApiSslError.Companion.setUpMessageHandlers$lambda$3$lambda$2(this.f20157b, obj, reply);
                return;
        }
    }
}
