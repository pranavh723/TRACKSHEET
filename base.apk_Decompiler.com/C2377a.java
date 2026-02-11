package k1;

import Y0.C0466i;
import Z4.j;
import android.media.MediaDrm;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.UUID;
import n5.h;

/* renamed from: k1.a  reason: case insensitive filesystem */
public final class C2377a implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* renamed from: r  reason: collision with root package name */
    public MethodChannel f20259r;

    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        h.e("flutterPluginBinding", flutterPluginBinding);
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "mobile_device_identifier");
        this.f20259r = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        h.e("binding", flutterPluginBinding);
        MethodChannel methodChannel = this.f20259r;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        } else {
            h.i("channel");
            throw null;
        }
    }

    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str;
        h.e("call", methodCall);
        h.e("result", result);
        if (h.a(methodCall.method, "getDeviceId")) {
            try {
                byte[] propertyByteArray = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L)).getPropertyByteArray("deviceUniqueId");
                h.d("getPropertyByteArray(...)", propertyByteArray);
                str = j.I(propertyByteArray, ":", new C0466i(13), 30);
            } catch (Exception unused) {
                str = null;
            }
            result.success(str);
            return;
        }
        result.notImplemented();
    }
}
