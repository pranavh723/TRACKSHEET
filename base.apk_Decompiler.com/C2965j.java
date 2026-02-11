package z4;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Map;

/* renamed from: z4.j  reason: case insensitive filesystem */
public class C2965j implements MethodChannel.MethodCallHandler, FlutterPlugin {

    /* renamed from: r  reason: collision with root package name */
    public MethodChannel f23188r;

    /* renamed from: s  reason: collision with root package name */
    public C2960e f23189s;

    /* renamed from: t  reason: collision with root package name */
    public HandlerThread f23190t;

    /* renamed from: u  reason: collision with root package name */
    public Handler f23191u;

    public static String a(C2965j jVar, MethodCall methodCall) {
        C2960e eVar = jVar.f23189s;
        return eVar.f23167a.f23173b + "_" + ((String) ((Map) methodCall.arguments).get(Constants.KEY));
    }

    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        try {
            this.f23189s = new C2960e(flutterPluginBinding.getApplicationContext());
            HandlerThread handlerThread = new HandlerThread("com.it_nomads.fluttersecurestorage.worker");
            this.f23190t = handlerThread;
            handlerThread.start();
            this.f23191u = new Handler(this.f23190t.getLooper());
            MethodChannel methodChannel = new MethodChannel(binaryMessenger, "plugins.it_nomads.com/flutter_secure_storage");
            this.f23188r = methodChannel;
            methodChannel.setMethodCallHandler(this);
        } catch (Exception e4) {
            Log.e("FlutterSecureStoragePlugin", "Registration failed", e4);
        }
    }

    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        if (this.f23188r != null) {
            this.f23190t.quitSafely();
            this.f23190t = null;
            this.f23188r.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
            this.f23188r = null;
        }
        this.f23189s = null;
    }

    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        this.f23191u.post(new C2964i(this, methodCall, new C2962g(result)));
    }
}
