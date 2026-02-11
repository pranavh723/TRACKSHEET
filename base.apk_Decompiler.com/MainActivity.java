package com.stoopidideas.attendex;

import A4.b;
import C4.a;
import Y4.g;
import Z4.x;
import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import n5.h;

public final class MainActivity extends FlutterActivity {
    private static final String CHANNEL = "com.stoopidideas.attendex/attendance_widget";
    public static final a Companion = new Object();

    /* access modifiers changed from: private */
    public static final void configureFlutterEngine$lambda$0(MethodCall methodCall, MethodChannel.Result result) {
        h.e("call", methodCall);
        h.e("result", result);
        if (h.a(methodCall.method, "getAttendanceData")) {
            result.success(x.a0(new g("percentage", Double.valueOf(85.0d)), new g("subject", "Overall")));
        } else {
            result.notImplemented();
        }
    }

    public void configureFlutterEngine(FlutterEngine flutterEngine) {
        h.e("flutterEngine", flutterEngine);
        super.configureFlutterEngine(flutterEngine);
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), CHANNEL).setMethodCallHandler(new b(6));
    }
}
