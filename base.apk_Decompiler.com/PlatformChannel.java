package io.flutter.embedding.engine.systemchannels;

import A.d;
import io.flutter.Log;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.plugin.common.JSONMethodCodec;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class PlatformChannel {
    private static final String TAG = "PlatformChannel";
    public final MethodChannel channel;
    final MethodChannel.MethodCallHandler parsingMethodCallHandler;
    /* access modifiers changed from: private */
    public PlatformMessageHandler platformMessageHandler;

    public static class AppSwitcherDescription {
        public final int color;
        public final String label;

        public AppSwitcherDescription(int i6, String str) {
            this.color = i6;
            this.label = str;
        }
    }

    public enum Brightness {
        LIGHT("Brightness.light"),
        DARK("Brightness.dark");
        
        private String encodedName;

        private Brightness(String str) {
            this.encodedName = str;
        }

        public static Brightness fromValue(String str) {
            for (Brightness brightness : values()) {
                if (brightness.encodedName.equals(str)) {
                    return brightness;
                }
            }
            throw new NoSuchFieldException(d.j("No such Brightness: ", str));
        }
    }

    public enum ClipboardContentFormat {
        PLAIN_TEXT("text/plain");
        
        private String encodedName;

        private ClipboardContentFormat(String str) {
            this.encodedName = str;
        }

        public static ClipboardContentFormat fromValue(String str) {
            for (ClipboardContentFormat clipboardContentFormat : values()) {
                if (clipboardContentFormat.encodedName.equals(str)) {
                    return clipboardContentFormat;
                }
            }
            throw new NoSuchFieldException(d.j("No such ClipboardContentFormat: ", str));
        }
    }

    public enum DeviceOrientation {
        PORTRAIT_UP("DeviceOrientation.portraitUp"),
        PORTRAIT_DOWN("DeviceOrientation.portraitDown"),
        LANDSCAPE_LEFT("DeviceOrientation.landscapeLeft"),
        LANDSCAPE_RIGHT("DeviceOrientation.landscapeRight");
        
        private String encodedName;

        private DeviceOrientation(String str) {
            this.encodedName = str;
        }

        public static DeviceOrientation fromValue(String str) {
            for (DeviceOrientation deviceOrientation : values()) {
                if (deviceOrientation.encodedName.equals(str)) {
                    return deviceOrientation;
                }
            }
            throw new NoSuchFieldException(d.j("No such DeviceOrientation: ", str));
        }
    }

    public enum HapticFeedbackType {
        STANDARD((String) null),
        LIGHT_IMPACT("HapticFeedbackType.lightImpact"),
        MEDIUM_IMPACT("HapticFeedbackType.mediumImpact"),
        HEAVY_IMPACT("HapticFeedbackType.heavyImpact"),
        SELECTION_CLICK("HapticFeedbackType.selectionClick");
        
        private final String encodedName;

        private HapticFeedbackType(String str) {
            this.encodedName = str;
        }

        public static HapticFeedbackType fromValue(String str) {
            for (HapticFeedbackType hapticFeedbackType : values()) {
                String str2 = hapticFeedbackType.encodedName;
                if ((str2 == null && str == null) || (str2 != null && str2.equals(str))) {
                    return hapticFeedbackType;
                }
            }
            throw new NoSuchFieldException(d.j("No such HapticFeedbackType: ", str));
        }
    }

    public interface PlatformMessageHandler {
        boolean clipboardHasStrings();

        CharSequence getClipboardData(ClipboardContentFormat clipboardContentFormat);

        void playSystemSound(SoundType soundType);

        void popSystemNavigator();

        void restoreSystemUiOverlays();

        void setApplicationSwitcherDescription(AppSwitcherDescription appSwitcherDescription);

        void setClipboardData(String str);

        void setFrameworkHandlesBack(boolean z3) {
        }

        void setPreferredOrientations(int i6);

        void setSystemUiChangeListener();

        void setSystemUiOverlayStyle(SystemChromeStyle systemChromeStyle);

        void share(String str);

        void showSystemOverlays(List<SystemUiOverlay> list);

        void showSystemUiMode(SystemUiMode systemUiMode);

        void vibrateHapticFeedback(HapticFeedbackType hapticFeedbackType);
    }

    public enum SoundType {
        CLICK("SystemSoundType.click"),
        TICK("SystemSoundType.tick"),
        ALERT("SystemSoundType.alert");
        
        private final String encodedName;

        private SoundType(String str) {
            this.encodedName = str;
        }

        public static SoundType fromValue(String str) {
            for (SoundType soundType : values()) {
                if (soundType.encodedName.equals(str)) {
                    return soundType;
                }
            }
            throw new NoSuchFieldException(d.j("No such SoundType: ", str));
        }
    }

    public static class SystemChromeStyle {
        public final Integer statusBarColor;
        public final Brightness statusBarIconBrightness;
        public final Integer systemNavigationBarColor;
        public final Boolean systemNavigationBarContrastEnforced;
        public final Integer systemNavigationBarDividerColor;
        public final Brightness systemNavigationBarIconBrightness;
        public final Boolean systemStatusBarContrastEnforced;

        public SystemChromeStyle(Integer num, Brightness brightness, Boolean bool, Integer num2, Brightness brightness2, Integer num3, Boolean bool2) {
            this.statusBarColor = num;
            this.statusBarIconBrightness = brightness;
            this.systemStatusBarContrastEnforced = bool;
            this.systemNavigationBarColor = num2;
            this.systemNavigationBarIconBrightness = brightness2;
            this.systemNavigationBarDividerColor = num3;
            this.systemNavigationBarContrastEnforced = bool2;
        }
    }

    public enum SystemUiMode {
        LEAN_BACK("SystemUiMode.leanBack"),
        IMMERSIVE("SystemUiMode.immersive"),
        IMMERSIVE_STICKY("SystemUiMode.immersiveSticky"),
        EDGE_TO_EDGE("SystemUiMode.edgeToEdge");
        
        private String encodedName;

        private SystemUiMode(String str) {
            this.encodedName = str;
        }

        public static SystemUiMode fromValue(String str) {
            for (SystemUiMode systemUiMode : values()) {
                if (systemUiMode.encodedName.equals(str)) {
                    return systemUiMode;
                }
            }
            throw new NoSuchFieldException(d.j("No such SystemUiMode: ", str));
        }
    }

    public enum SystemUiOverlay {
        TOP_OVERLAYS("SystemUiOverlay.top"),
        BOTTOM_OVERLAYS("SystemUiOverlay.bottom");
        
        private String encodedName;

        private SystemUiOverlay(String str) {
            this.encodedName = str;
        }

        public static SystemUiOverlay fromValue(String str) {
            for (SystemUiOverlay systemUiOverlay : values()) {
                if (systemUiOverlay.encodedName.equals(str)) {
                    return systemUiOverlay;
                }
            }
            throw new NoSuchFieldException(d.j("No such SystemUiOverlay: ", str));
        }
    }

    public PlatformChannel(DartExecutor dartExecutor) {
        AnonymousClass1 r02 = new MethodChannel.MethodCallHandler() {
            /* JADX WARNING: Can't fix incorrect switch cases order */
            /* JADX WARNING: Can't wrap try/catch for region: R(2:66|67) */
            /* JADX WARNING: Code restructure failed: missing block: B:67:?, code lost:
                r7.error("error", "No such clipboard content format: ".concat(r6), (java.lang.Object) null);
             */
            /* JADX WARNING: Missing exception handler attribute for start block: B:66:0x012a */
            /* JADX WARNING: Removed duplicated region for block: B:71:0x013e A[Catch:{ JSONException -> 0x003f }] */
            /* JADX WARNING: Removed duplicated region for block: B:72:0x014b A[Catch:{ JSONException -> 0x003f }] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void onMethodCall(io.flutter.plugin.common.MethodCall r6, io.flutter.plugin.common.MethodChannel.Result r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "error"
                    java.lang.String r1 = "No such clipboard content format: "
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r2 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r2 = r2.platformMessageHandler
                    if (r2 != 0) goto L_0x000e
                    goto L_0x0280
                L_0x000e:
                    java.lang.String r2 = r6.method
                    java.lang.Object r6 = r6.arguments
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder
                    java.lang.String r4 = "Received '"
                    r3.<init>(r4)
                    r3.append(r2)
                    java.lang.String r4 = "' message."
                    r3.append(r4)
                    java.lang.String r3 = r3.toString()
                    java.lang.String r4 = "PlatformChannel"
                    io.flutter.Log.v(r4, r3)
                    r3 = 0
                    int r4 = r2.hashCode()     // Catch:{ JSONException -> 0x003f }
                    switch(r4) {
                        case -1501580720: goto L_0x00ce;
                        case -931781241: goto L_0x00c3;
                        case -766342101: goto L_0x00b8;
                        case -720677196: goto L_0x00ad;
                        case -577225884: goto L_0x00a3;
                        case -548468504: goto L_0x0099;
                        case -247230243: goto L_0x008f;
                        case -215273374: goto L_0x0085;
                        case 241845679: goto L_0x007b;
                        case 875995648: goto L_0x0070;
                        case 1128339786: goto L_0x0065;
                        case 1390477857: goto L_0x0059;
                        case 1514180520: goto L_0x004d;
                        case 1674312266: goto L_0x0042;
                        case 2119655719: goto L_0x0034;
                        default: goto L_0x0032;
                    }     // Catch:{ JSONException -> 0x003f }
                L_0x0032:
                    goto L_0x00d9
                L_0x0034:
                    java.lang.String r4 = "SystemChrome.setPreferredOrientations"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 2
                    goto L_0x00da
                L_0x003f:
                    r6 = move-exception
                    goto L_0x026b
                L_0x0042:
                    java.lang.String r4 = "SystemChrome.setEnabledSystemUIOverlays"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 4
                    goto L_0x00da
                L_0x004d:
                    java.lang.String r4 = "Clipboard.getData"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 11
                    goto L_0x00da
                L_0x0059:
                    java.lang.String r4 = "SystemChrome.setSystemUIOverlayStyle"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 8
                    goto L_0x00da
                L_0x0065:
                    java.lang.String r4 = "SystemChrome.setEnabledSystemUIMode"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 5
                    goto L_0x00da
                L_0x0070:
                    java.lang.String r4 = "Clipboard.hasStrings"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 13
                    goto L_0x00da
                L_0x007b:
                    java.lang.String r4 = "SystemChrome.restoreSystemUIOverlays"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 7
                    goto L_0x00da
                L_0x0085:
                    java.lang.String r4 = "SystemSound.play"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 0
                    goto L_0x00da
                L_0x008f:
                    java.lang.String r4 = "HapticFeedback.vibrate"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 1
                    goto L_0x00da
                L_0x0099:
                    java.lang.String r4 = "SystemChrome.setApplicationSwitcherDescription"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 3
                    goto L_0x00da
                L_0x00a3:
                    java.lang.String r4 = "SystemChrome.setSystemUIChangeListener"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 6
                    goto L_0x00da
                L_0x00ad:
                    java.lang.String r4 = "Clipboard.setData"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 12
                    goto L_0x00da
                L_0x00b8:
                    java.lang.String r4 = "SystemNavigator.pop"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 10
                    goto L_0x00da
                L_0x00c3:
                    java.lang.String r4 = "Share.invoke"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 14
                    goto L_0x00da
                L_0x00ce:
                    java.lang.String r4 = "SystemNavigator.setFrameworkHandlesBack"
                    boolean r2 = r2.equals(r4)     // Catch:{ JSONException -> 0x003f }
                    if (r2 == 0) goto L_0x00d9
                    r2 = 9
                    goto L_0x00da
                L_0x00d9:
                    r2 = -1
                L_0x00da:
                    java.lang.String r4 = "text"
                    switch(r2) {
                        case 0: goto L_0x024f;
                        case 1: goto L_0x0233;
                        case 2: goto L_0x0213;
                        case 3: goto L_0x01f4;
                        case 4: goto L_0x01d2;
                        case 5: goto L_0x01b0;
                        case 6: goto L_0x01a2;
                        case 7: goto L_0x0194;
                        case 8: goto L_0x0172;
                        case 9: goto L_0x015e;
                        case 10: goto L_0x0150;
                        case 11: goto L_0x0121;
                        case 12: goto L_0x010d;
                        case 13: goto L_0x00f4;
                        case 14: goto L_0x00e4;
                        default: goto L_0x00df;
                    }
                L_0x00df:
                    r7.notImplemented()     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x00e4:
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ JSONException -> 0x003f }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x003f }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r1 = r1.platformMessageHandler     // Catch:{ JSONException -> 0x003f }
                    r1.share(r6)     // Catch:{ JSONException -> 0x003f }
                    r7.success(r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x00f4:
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r6 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x003f }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r6 = r6.platformMessageHandler     // Catch:{ JSONException -> 0x003f }
                    boolean r6 = r6.clipboardHasStrings()     // Catch:{ JSONException -> 0x003f }
                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x003f }
                    r1.<init>()     // Catch:{ JSONException -> 0x003f }
                    java.lang.String r2 = "value"
                    r1.put(r2, r6)     // Catch:{ JSONException -> 0x003f }
                    r7.success(r1)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x010d:
                    org.json.JSONObject r6 = (org.json.JSONObject) r6     // Catch:{ JSONException -> 0x003f }
                    java.lang.String r6 = r6.getString(r4)     // Catch:{ JSONException -> 0x003f }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x003f }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r1 = r1.platformMessageHandler     // Catch:{ JSONException -> 0x003f }
                    r1.setClipboardData(r6)     // Catch:{ JSONException -> 0x003f }
                    r7.success(r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x0121:
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ JSONException -> 0x003f }
                    if (r6 == 0) goto L_0x0131
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$ClipboardContentFormat r6 = io.flutter.embedding.engine.systemchannels.PlatformChannel.ClipboardContentFormat.fromValue(r6)     // Catch:{ NoSuchFieldException -> 0x012a }
                    goto L_0x0132
                L_0x012a:
                    java.lang.String r6 = r1.concat(r6)     // Catch:{ JSONException -> 0x003f }
                    r7.error(r0, r6, r3)     // Catch:{ JSONException -> 0x003f }
                L_0x0131:
                    r6 = r3
                L_0x0132:
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x003f }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r1 = r1.platformMessageHandler     // Catch:{ JSONException -> 0x003f }
                    java.lang.CharSequence r6 = r1.getClipboardData(r6)     // Catch:{ JSONException -> 0x003f }
                    if (r6 == 0) goto L_0x014b
                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x003f }
                    r1.<init>()     // Catch:{ JSONException -> 0x003f }
                    r1.put(r4, r6)     // Catch:{ JSONException -> 0x003f }
                    r7.success(r1)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x014b:
                    r7.success(r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x0150:
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r6 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x003f }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r6 = r6.platformMessageHandler     // Catch:{ JSONException -> 0x003f }
                    r6.popSystemNavigator()     // Catch:{ JSONException -> 0x003f }
                    r7.success(r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x015e:
                    java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ JSONException -> 0x003f }
                    boolean r6 = r6.booleanValue()     // Catch:{ JSONException -> 0x003f }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x003f }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r1 = r1.platformMessageHandler     // Catch:{ JSONException -> 0x003f }
                    r1.setFrameworkHandlesBack(r6)     // Catch:{ JSONException -> 0x003f }
                    r7.success(r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x0172:
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x018a, NoSuchFieldException -> 0x0188 }
                    org.json.JSONObject r6 = (org.json.JSONObject) r6     // Catch:{ JSONException -> 0x018a, NoSuchFieldException -> 0x0188 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$SystemChromeStyle r6 = r1.decodeSystemChromeStyle(r6)     // Catch:{ JSONException -> 0x018a, NoSuchFieldException -> 0x0188 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x018a, NoSuchFieldException -> 0x0188 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r1 = r1.platformMessageHandler     // Catch:{ JSONException -> 0x018a, NoSuchFieldException -> 0x0188 }
                    r1.setSystemUiOverlayStyle(r6)     // Catch:{ JSONException -> 0x018a, NoSuchFieldException -> 0x0188 }
                    r7.success(r3)     // Catch:{ JSONException -> 0x018a, NoSuchFieldException -> 0x0188 }
                    goto L_0x0280
                L_0x0188:
                    r6 = move-exception
                    goto L_0x018b
                L_0x018a:
                    r6 = move-exception
                L_0x018b:
                    java.lang.String r6 = r6.getMessage()     // Catch:{ JSONException -> 0x003f }
                    r7.error(r0, r6, r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x0194:
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r6 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x003f }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r6 = r6.platformMessageHandler     // Catch:{ JSONException -> 0x003f }
                    r6.restoreSystemUiOverlays()     // Catch:{ JSONException -> 0x003f }
                    r7.success(r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x01a2:
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r6 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x003f }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r6 = r6.platformMessageHandler     // Catch:{ JSONException -> 0x003f }
                    r6.setSystemUiChangeListener()     // Catch:{ JSONException -> 0x003f }
                    r7.success(r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x01b0:
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x01c8, NoSuchFieldException -> 0x01c6 }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ JSONException -> 0x01c8, NoSuchFieldException -> 0x01c6 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$SystemUiMode r6 = r1.decodeSystemUiMode(r6)     // Catch:{ JSONException -> 0x01c8, NoSuchFieldException -> 0x01c6 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x01c8, NoSuchFieldException -> 0x01c6 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r1 = r1.platformMessageHandler     // Catch:{ JSONException -> 0x01c8, NoSuchFieldException -> 0x01c6 }
                    r1.showSystemUiMode(r6)     // Catch:{ JSONException -> 0x01c8, NoSuchFieldException -> 0x01c6 }
                    r7.success(r3)     // Catch:{ JSONException -> 0x01c8, NoSuchFieldException -> 0x01c6 }
                    goto L_0x0280
                L_0x01c6:
                    r6 = move-exception
                    goto L_0x01c9
                L_0x01c8:
                    r6 = move-exception
                L_0x01c9:
                    java.lang.String r6 = r6.getMessage()     // Catch:{ JSONException -> 0x003f }
                    r7.error(r0, r6, r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x01d2:
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x01ea, NoSuchFieldException -> 0x01e8 }
                    org.json.JSONArray r6 = (org.json.JSONArray) r6     // Catch:{ JSONException -> 0x01ea, NoSuchFieldException -> 0x01e8 }
                    java.util.List r6 = r1.decodeSystemUiOverlays(r6)     // Catch:{ JSONException -> 0x01ea, NoSuchFieldException -> 0x01e8 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x01ea, NoSuchFieldException -> 0x01e8 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r1 = r1.platformMessageHandler     // Catch:{ JSONException -> 0x01ea, NoSuchFieldException -> 0x01e8 }
                    r1.showSystemOverlays(r6)     // Catch:{ JSONException -> 0x01ea, NoSuchFieldException -> 0x01e8 }
                    r7.success(r3)     // Catch:{ JSONException -> 0x01ea, NoSuchFieldException -> 0x01e8 }
                    goto L_0x0280
                L_0x01e8:
                    r6 = move-exception
                    goto L_0x01eb
                L_0x01ea:
                    r6 = move-exception
                L_0x01eb:
                    java.lang.String r6 = r6.getMessage()     // Catch:{ JSONException -> 0x003f }
                    r7.error(r0, r6, r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x01f4:
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x020a }
                    org.json.JSONObject r6 = (org.json.JSONObject) r6     // Catch:{ JSONException -> 0x020a }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$AppSwitcherDescription r6 = r1.decodeAppSwitcherDescription(r6)     // Catch:{ JSONException -> 0x020a }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x020a }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r1 = r1.platformMessageHandler     // Catch:{ JSONException -> 0x020a }
                    r1.setApplicationSwitcherDescription(r6)     // Catch:{ JSONException -> 0x020a }
                    r7.success(r3)     // Catch:{ JSONException -> 0x020a }
                    goto L_0x0280
                L_0x020a:
                    r6 = move-exception
                    java.lang.String r6 = r6.getMessage()     // Catch:{ JSONException -> 0x003f }
                    r7.error(r0, r6, r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x0213:
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x022a, NoSuchFieldException -> 0x0228 }
                    org.json.JSONArray r6 = (org.json.JSONArray) r6     // Catch:{ JSONException -> 0x022a, NoSuchFieldException -> 0x0228 }
                    int r6 = r1.decodeOrientations(r6)     // Catch:{ JSONException -> 0x022a, NoSuchFieldException -> 0x0228 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ JSONException -> 0x022a, NoSuchFieldException -> 0x0228 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r1 = r1.platformMessageHandler     // Catch:{ JSONException -> 0x022a, NoSuchFieldException -> 0x0228 }
                    r1.setPreferredOrientations(r6)     // Catch:{ JSONException -> 0x022a, NoSuchFieldException -> 0x0228 }
                    r7.success(r3)     // Catch:{ JSONException -> 0x022a, NoSuchFieldException -> 0x0228 }
                    goto L_0x0280
                L_0x0228:
                    r6 = move-exception
                    goto L_0x022b
                L_0x022a:
                    r6 = move-exception
                L_0x022b:
                    java.lang.String r6 = r6.getMessage()     // Catch:{ JSONException -> 0x003f }
                    r7.error(r0, r6, r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x0233:
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ NoSuchFieldException -> 0x0246 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$HapticFeedbackType r6 = io.flutter.embedding.engine.systemchannels.PlatformChannel.HapticFeedbackType.fromValue(r6)     // Catch:{ NoSuchFieldException -> 0x0246 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ NoSuchFieldException -> 0x0246 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r1 = r1.platformMessageHandler     // Catch:{ NoSuchFieldException -> 0x0246 }
                    r1.vibrateHapticFeedback(r6)     // Catch:{ NoSuchFieldException -> 0x0246 }
                    r7.success(r3)     // Catch:{ NoSuchFieldException -> 0x0246 }
                    goto L_0x0280
                L_0x0246:
                    r6 = move-exception
                    java.lang.String r6 = r6.getMessage()     // Catch:{ JSONException -> 0x003f }
                    r7.error(r0, r6, r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x024f:
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ NoSuchFieldException -> 0x0262 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$SoundType r6 = io.flutter.embedding.engine.systemchannels.PlatformChannel.SoundType.fromValue(r6)     // Catch:{ NoSuchFieldException -> 0x0262 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.this     // Catch:{ NoSuchFieldException -> 0x0262 }
                    io.flutter.embedding.engine.systemchannels.PlatformChannel$PlatformMessageHandler r1 = r1.platformMessageHandler     // Catch:{ NoSuchFieldException -> 0x0262 }
                    r1.playSystemSound(r6)     // Catch:{ NoSuchFieldException -> 0x0262 }
                    r7.success(r3)     // Catch:{ NoSuchFieldException -> 0x0262 }
                    goto L_0x0280
                L_0x0262:
                    r6 = move-exception
                    java.lang.String r6 = r6.getMessage()     // Catch:{ JSONException -> 0x003f }
                    r7.error(r0, r6, r3)     // Catch:{ JSONException -> 0x003f }
                    goto L_0x0280
                L_0x026b:
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r2 = "JSON error: "
                    r1.<init>(r2)
                    java.lang.String r6 = r6.getMessage()
                    r1.append(r6)
                    java.lang.String r6 = r1.toString()
                    r7.error(r0, r6, r3)
                L_0x0280:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.systemchannels.PlatformChannel.AnonymousClass1.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
            }
        };
        this.parsingMethodCallHandler = r02;
        MethodChannel methodChannel = new MethodChannel(dartExecutor, "flutter/platform", JSONMethodCodec.INSTANCE);
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(r02);
    }

    /* access modifiers changed from: private */
    public AppSwitcherDescription decodeAppSwitcherDescription(JSONObject jSONObject) {
        int i6 = jSONObject.getInt("primaryColor");
        if (i6 != 0) {
            i6 |= -16777216;
        }
        return new AppSwitcherDescription(i6, jSONObject.getString("label"));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0052, code lost:
        return 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int decodeOrientations(org.json.JSONArray r8) {
        /*
            r7 = this;
            r0 = 0
            r1 = r0
            r2 = r1
            r3 = r2
        L_0x0004:
            int r4 = r8.length()
            r5 = 2
            r6 = 1
            if (r1 >= r4) goto L_0x0033
            java.lang.String r4 = r8.getString(r1)
            io.flutter.embedding.engine.systemchannels.PlatformChannel$DeviceOrientation r4 = io.flutter.embedding.engine.systemchannels.PlatformChannel.DeviceOrientation.fromValue(r4)
            int r4 = r4.ordinal()
            if (r4 == 0) goto L_0x002b
            if (r4 == r6) goto L_0x0028
            if (r4 == r5) goto L_0x0025
            r5 = 3
            if (r4 == r5) goto L_0x0022
            goto L_0x002d
        L_0x0022:
            r2 = r2 | 8
            goto L_0x002d
        L_0x0025:
            r2 = r2 | 2
            goto L_0x002d
        L_0x0028:
            r2 = r2 | 4
            goto L_0x002d
        L_0x002b:
            r2 = r2 | 1
        L_0x002d:
            if (r3 != 0) goto L_0x0030
            r3 = r2
        L_0x0030:
            int r1 = r1 + 1
            goto L_0x0004
        L_0x0033:
            if (r2 == 0) goto L_0x0053
            r8 = 9
            r1 = 8
            switch(r2) {
                case 2: goto L_0x0052;
                case 3: goto L_0x0048;
                case 4: goto L_0x0047;
                case 5: goto L_0x0045;
                case 6: goto L_0x0048;
                case 7: goto L_0x0048;
                case 8: goto L_0x0044;
                case 9: goto L_0x0048;
                case 10: goto L_0x0041;
                case 11: goto L_0x0040;
                case 12: goto L_0x0048;
                case 13: goto L_0x0048;
                case 14: goto L_0x0048;
                case 15: goto L_0x003d;
                default: goto L_0x003c;
            }
        L_0x003c:
            goto L_0x004f
        L_0x003d:
            r8 = 13
            return r8
        L_0x0040:
            return r5
        L_0x0041:
            r8 = 11
            return r8
        L_0x0044:
            return r1
        L_0x0045:
            r8 = 12
        L_0x0047:
            return r8
        L_0x0048:
            if (r3 == r5) goto L_0x0052
            r0 = 4
            if (r3 == r0) goto L_0x0051
            if (r3 == r1) goto L_0x0050
        L_0x004f:
            return r6
        L_0x0050:
            return r1
        L_0x0051:
            return r8
        L_0x0052:
            return r0
        L_0x0053:
            r8 = -1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.systemchannels.PlatformChannel.decodeOrientations(org.json.JSONArray):int");
    }

    /* access modifiers changed from: private */
    public SystemChromeStyle decodeSystemChromeStyle(JSONObject jSONObject) {
        Integer num;
        Brightness brightness;
        Boolean bool;
        Integer num2;
        Brightness brightness2;
        Integer num3;
        Boolean bool2 = null;
        if (!jSONObject.isNull("statusBarColor")) {
            num = Integer.valueOf(jSONObject.getInt("statusBarColor"));
        } else {
            num = null;
        }
        if (!jSONObject.isNull("statusBarIconBrightness")) {
            brightness = Brightness.fromValue(jSONObject.getString("statusBarIconBrightness"));
        } else {
            brightness = null;
        }
        if (!jSONObject.isNull("systemStatusBarContrastEnforced")) {
            bool = Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced"));
        } else {
            bool = null;
        }
        if (!jSONObject.isNull("systemNavigationBarColor")) {
            num2 = Integer.valueOf(jSONObject.getInt("systemNavigationBarColor"));
        } else {
            num2 = null;
        }
        if (!jSONObject.isNull("systemNavigationBarIconBrightness")) {
            brightness2 = Brightness.fromValue(jSONObject.getString("systemNavigationBarIconBrightness"));
        } else {
            brightness2 = null;
        }
        if (!jSONObject.isNull("systemNavigationBarDividerColor")) {
            num3 = Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor"));
        } else {
            num3 = null;
        }
        if (!jSONObject.isNull("systemNavigationBarContrastEnforced")) {
            bool2 = Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced"));
        }
        return new SystemChromeStyle(num, brightness, bool, num2, brightness2, num3, bool2);
    }

    /* access modifiers changed from: private */
    public SystemUiMode decodeSystemUiMode(String str) {
        int ordinal = SystemUiMode.fromValue(str).ordinal();
        if (ordinal == 0) {
            return SystemUiMode.LEAN_BACK;
        }
        if (ordinal == 1) {
            return SystemUiMode.IMMERSIVE;
        }
        if (ordinal == 2) {
            return SystemUiMode.IMMERSIVE_STICKY;
        }
        if (ordinal != 3) {
            return SystemUiMode.EDGE_TO_EDGE;
        }
        return SystemUiMode.EDGE_TO_EDGE;
    }

    /* access modifiers changed from: private */
    public List<SystemUiOverlay> decodeSystemUiOverlays(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
            int ordinal = SystemUiOverlay.fromValue(jSONArray.getString(i6)).ordinal();
            if (ordinal == 0) {
                arrayList.add(SystemUiOverlay.TOP_OVERLAYS);
            } else if (ordinal == 1) {
                arrayList.add(SystemUiOverlay.BOTTOM_OVERLAYS);
            }
        }
        return arrayList;
    }

    public void setPlatformMessageHandler(PlatformMessageHandler platformMessageHandler2) {
        this.platformMessageHandler = platformMessageHandler2;
    }

    public void systemChromeChanged(boolean z3) {
        Log.v(TAG, "Sending 'systemUIChange' message.");
        this.channel.invokeMethod("SystemChrome.systemUIChange", Arrays.asList(new Boolean[]{Boolean.valueOf(z3)}));
    }
}
