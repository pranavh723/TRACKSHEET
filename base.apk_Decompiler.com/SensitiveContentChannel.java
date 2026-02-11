package io.flutter.embedding.engine.systemchannels;

import A.d;
import io.flutter.Log;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMethodCodec;

public class SensitiveContentChannel {
    public static final int AUTO_SENSITIVE_CONTENT_SENSITIVITY = 0;
    public static final int NOT_SENSITIVE_CONTENT_SENSITIVITY = 2;
    public static final int SENSITIVE_CONTENT_SENSITIVITY = 1;
    private static final String TAG = "SensitiveContentChannel";
    public static final int UNKNOWN_CONTENT_SENSITIVITY = 3;
    public final MethodChannel channel;
    public final MethodChannel.MethodCallHandler parsingMethodHandler;
    /* access modifiers changed from: private */
    public SensitiveContentMethodHandler sensitiveContentMethodHandler;

    public interface SensitiveContentMethodHandler {
        int getContentSensitivity();

        boolean isSupported();

        void setContentSensitivity(int i6);
    }

    public SensitiveContentChannel(DartExecutor dartExecutor) {
        AnonymousClass1 r02 = new MethodChannel.MethodCallHandler() {
            public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                if (SensitiveContentChannel.this.sensitiveContentMethodHandler != null) {
                    String str = methodCall.method;
                    Log.v(SensitiveContentChannel.TAG, "Received '" + str + "' message.");
                    str.getClass();
                    char c2 = 65535;
                    switch (str.hashCode()) {
                        case -1937987631:
                            if (str.equals("SensitiveContent.getContentSensitivity")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case 598223325:
                            if (str.equals("SensitiveContent.setContentSensitivity")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 1615625817:
                            if (str.equals("SensitiveContent.isSupported")) {
                                c2 = 2;
                                break;
                            }
                            break;
                    }
                    switch (c2) {
                        case 0:
                            try {
                                result.success(Integer.valueOf(SensitiveContentChannel.this.serializeContentSensitivity(SensitiveContentChannel.this.sensitiveContentMethodHandler.getContentSensitivity())));
                                return;
                            } catch (IllegalArgumentException | IllegalStateException e4) {
                                result.error("error", e4.getMessage(), (Object) null);
                                return;
                            }
                        case 1:
                            try {
                                SensitiveContentChannel.this.sensitiveContentMethodHandler.setContentSensitivity(SensitiveContentChannel.this.deserializeContentSensitivity(((Integer) methodCall.arguments()).intValue()));
                                return;
                            } catch (IllegalArgumentException | IllegalStateException e6) {
                                result.error("error", e6.getMessage(), (Object) null);
                                return;
                            }
                        case 2:
                            result.success(Boolean.valueOf(SensitiveContentChannel.this.sensitiveContentMethodHandler.isSupported()));
                            return;
                        default:
                            Log.v(SensitiveContentChannel.TAG, "Method " + str + " is not implemented for the SensitiveContentChannel.");
                            result.notImplemented();
                            return;
                    }
                }
            }
        };
        this.parsingMethodHandler = r02;
        MethodChannel methodChannel = new MethodChannel(dartExecutor, "flutter/sensitivecontent", StandardMethodCodec.INSTANCE);
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(r02);
    }

    /* access modifiers changed from: private */
    public int deserializeContentSensitivity(int i6) {
        if (i6 == 0) {
            return 0;
        }
        if (i6 == 1) {
            return 1;
        }
        if (i6 == 2) {
            return 2;
        }
        throw new IllegalArgumentException(d.h(i6, "contentSensitivityIndex ", " not known to the SensitiveContentChannel."));
    }

    /* access modifiers changed from: private */
    public int serializeContentSensitivity(int i6) {
        if (i6 == 0) {
            return 0;
        }
        int i7 = 1;
        if (i6 != 1) {
            i7 = 2;
            if (i6 != 2) {
                return 3;
            }
        }
        return i7;
    }

    public void setSensitiveContentMethodHandler(SensitiveContentMethodHandler sensitiveContentMethodHandler2) {
        this.sensitiveContentMethodHandler = sensitiveContentMethodHandler2;
    }
}
