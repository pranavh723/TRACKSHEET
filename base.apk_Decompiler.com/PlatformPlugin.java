package io.flutter.plugin.platform;

import N.c0;
import N.e0;
import P1.N;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import android.view.Window;
import e.x;
import io.flutter.embedding.engine.systemchannels.PlatformChannel;
import java.util.List;
import o2.C2502a;

public class PlatformPlugin {
    public static final int DEFAULT_SYSTEM_UI = 1280;
    private static final String TAG = "PlatformPlugin";
    private final Activity activity;
    private PlatformChannel.SystemChromeStyle currentTheme;
    private int mEnabledOverlays;
    final PlatformChannel.PlatformMessageHandler mPlatformMessageHandler;
    /* access modifiers changed from: private */
    public final PlatformChannel platformChannel;
    private final PlatformPluginDelegate platformPluginDelegate;

    /* renamed from: io.flutter.plugin.platform.PlatformPlugin$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$Brightness;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$HapticFeedbackType;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$SystemUiOverlay;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|(2:1|2)|3|(2:5|6)|7|9|10|(2:11|12)|13|15|16|17|18|19|20|21|22|(3:23|24|26)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|(2:5|6)|7|9|10|11|12|13|15|16|17|18|19|20|21|22|23|24|26) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0053 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x005e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0069 */
        static {
            /*
                io.flutter.embedding.engine.systemchannels.PlatformChannel$Brightness[] r0 = io.flutter.embedding.engine.systemchannels.PlatformChannel.Brightness.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$Brightness = r0
                r1 = 1
                io.flutter.embedding.engine.systemchannels.PlatformChannel$Brightness r2 = io.flutter.embedding.engine.systemchannels.PlatformChannel.Brightness.DARK     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$Brightness     // Catch:{ NoSuchFieldError -> 0x001d }
                io.flutter.embedding.engine.systemchannels.PlatformChannel$Brightness r3 = io.flutter.embedding.engine.systemchannels.PlatformChannel.Brightness.LIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                io.flutter.embedding.engine.systemchannels.PlatformChannel$SystemUiOverlay[] r2 = io.flutter.embedding.engine.systemchannels.PlatformChannel.SystemUiOverlay.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$SystemUiOverlay = r2
                io.flutter.embedding.engine.systemchannels.PlatformChannel$SystemUiOverlay r3 = io.flutter.embedding.engine.systemchannels.PlatformChannel.SystemUiOverlay.TOP_OVERLAYS     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r2 = $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$SystemUiOverlay     // Catch:{ NoSuchFieldError -> 0x0038 }
                io.flutter.embedding.engine.systemchannels.PlatformChannel$SystemUiOverlay r3 = io.flutter.embedding.engine.systemchannels.PlatformChannel.SystemUiOverlay.BOTTOM_OVERLAYS     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                io.flutter.embedding.engine.systemchannels.PlatformChannel$HapticFeedbackType[] r2 = io.flutter.embedding.engine.systemchannels.PlatformChannel.HapticFeedbackType.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$HapticFeedbackType = r2
                io.flutter.embedding.engine.systemchannels.PlatformChannel$HapticFeedbackType r3 = io.flutter.embedding.engine.systemchannels.PlatformChannel.HapticFeedbackType.STANDARD     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r1 = $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$HapticFeedbackType     // Catch:{ NoSuchFieldError -> 0x0053 }
                io.flutter.embedding.engine.systemchannels.PlatformChannel$HapticFeedbackType r2 = io.flutter.embedding.engine.systemchannels.PlatformChannel.HapticFeedbackType.LIGHT_IMPACT     // Catch:{ NoSuchFieldError -> 0x0053 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0053 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0053 }
            L_0x0053:
                int[] r0 = $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$HapticFeedbackType     // Catch:{ NoSuchFieldError -> 0x005e }
                io.flutter.embedding.engine.systemchannels.PlatformChannel$HapticFeedbackType r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.HapticFeedbackType.MEDIUM_IMPACT     // Catch:{ NoSuchFieldError -> 0x005e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005e }
            L_0x005e:
                int[] r0 = $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$HapticFeedbackType     // Catch:{ NoSuchFieldError -> 0x0069 }
                io.flutter.embedding.engine.systemchannels.PlatformChannel$HapticFeedbackType r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.HapticFeedbackType.HEAVY_IMPACT     // Catch:{ NoSuchFieldError -> 0x0069 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0069 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0069 }
            L_0x0069:
                int[] r0 = $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$HapticFeedbackType     // Catch:{ NoSuchFieldError -> 0x0074 }
                io.flutter.embedding.engine.systemchannels.PlatformChannel$HapticFeedbackType r1 = io.flutter.embedding.engine.systemchannels.PlatformChannel.HapticFeedbackType.SELECTION_CLICK     // Catch:{ NoSuchFieldError -> 0x0074 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0074 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0074 }
            L_0x0074:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.platform.PlatformPlugin.AnonymousClass3.<clinit>():void");
        }
    }

    public interface PlatformPluginDelegate {
        boolean popSystemNavigator();

        void setFrameworkHandlesBack(boolean z3) {
        }
    }

    public PlatformPlugin(Activity activity2, PlatformChannel platformChannel2) {
        this(activity2, platformChannel2, (PlatformPluginDelegate) null);
    }

    /* access modifiers changed from: private */
    public boolean clipboardHasStrings() {
        ClipDescription primaryClipDescription;
        ClipboardManager clipboardManager = (ClipboardManager) this.activity.getSystemService("clipboard");
        if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null) {
            return primaryClipDescription.hasMimeType("text/*");
        }
        return false;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0027, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0040, code lost:
        r8 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0041, code lost:
        r4 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007c, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x007d, code lost:
        r4 = r8;
        r8 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0088, code lost:
        io.flutter.Log.w(TAG, "Clipboard text was unable to be received from content URI.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x008d, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x008e, code lost:
        io.flutter.Log.w(TAG, "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0093, code lost:
        return null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0027 A[Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0025 }, ExcHandler: SecurityException (r8v3 'e' java.lang.SecurityException A[CUSTOM_DECLARE, Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0025 }]), Splitter:B:3:0x0016] */
    /* JADX WARNING: Removed duplicated region for block: B:41:? A[ExcHandler: FileNotFoundException (unused java.io.FileNotFoundException), SYNTHETIC, Splitter:B:3:0x0016] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.CharSequence getClipboardData(io.flutter.embedding.engine.systemchannels.PlatformChannel.ClipboardContentFormat r8) {
        /*
            r7 = this;
            java.lang.String r0 = "PlatformPlugin"
            java.lang.String r1 = "Clipboard item contains a Uri with scheme '"
            android.app.Activity r2 = r7.activity
            java.lang.String r3 = "clipboard"
            java.lang.Object r2 = r2.getSystemService(r3)
            android.content.ClipboardManager r2 = (android.content.ClipboardManager) r2
            boolean r3 = r2.hasPrimaryClip()
            r4 = 0
            if (r3 != 0) goto L_0x0016
            return r4
        L_0x0016:
            android.content.ClipData r2 = r2.getPrimaryClip()     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0025 }
            if (r2 != 0) goto L_0x001d
            return r4
        L_0x001d:
            if (r8 == 0) goto L_0x0029
            io.flutter.embedding.engine.systemchannels.PlatformChannel$ClipboardContentFormat r3 = io.flutter.embedding.engine.systemchannels.PlatformChannel.ClipboardContentFormat.PLAIN_TEXT     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0025 }
            if (r8 != r3) goto L_0x0024
            goto L_0x0029
        L_0x0024:
            return r4
        L_0x0025:
            r8 = move-exception
            goto L_0x0082
        L_0x0027:
            r8 = move-exception
            goto L_0x008e
        L_0x0029:
            r8 = 0
            android.content.ClipData$Item r8 = r2.getItemAt(r8)     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0025 }
            java.lang.CharSequence r2 = r8.getText()     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0025 }
            if (r2 != 0) goto L_0x0081
            android.net.Uri r3 = r8.getUri()     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            if (r3 != 0) goto L_0x0043
            java.lang.String r8 = "Clipboard item contained no textual content nor a URI to retrieve it from."
            io.flutter.Log.w(r0, r8)     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            return r4
        L_0x0040:
            r8 = move-exception
            r4 = r2
            goto L_0x0082
        L_0x0043:
            java.lang.String r5 = r3.getScheme()     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            java.lang.String r6 = "content"
            boolean r6 = r5.equals(r6)     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            if (r6 != 0) goto L_0x0064
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            r8.<init>(r1)     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            r8.append(r5)     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            java.lang.String r1 = "'that is unhandled."
            r8.append(r1)     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            java.lang.String r8 = r8.toString()     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            io.flutter.Log.w(r0, r8)     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            return r4
        L_0x0064:
            android.app.Activity r1 = r7.activity     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            java.lang.String r5 = "text/*"
            android.content.res.AssetFileDescriptor r1 = r1.openTypedAssetFileDescriptor(r3, r5, r4)     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            android.app.Activity r3 = r7.activity     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            java.lang.CharSequence r8 = r8.coerceToText(r3)     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x0040 }
            if (r1 == 0) goto L_0x0080
            r1.close()     // Catch:{ SecurityException -> 0x0027, FileNotFoundException -> 0x0088, IOException -> 0x007c }
            return r8
        L_0x007c:
            r1 = move-exception
            r4 = r8
            r8 = r1
            goto L_0x0082
        L_0x0080:
            return r8
        L_0x0081:
            return r2
        L_0x0082:
            java.lang.String r1 = "Failed to close AssetFileDescriptor while trying to read text from URI."
            io.flutter.Log.w(r0, r1, r8)
            return r4
        L_0x0088:
            java.lang.String r8 = "Clipboard text was unable to be received from content URI."
            io.flutter.Log.w(r0, r8)
            return r4
        L_0x008e:
            java.lang.String r1 = "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview"
            io.flutter.Log.w(r0, r1, r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.platform.PlatformPlugin.getClipboardData(io.flutter.embedding.engine.systemchannels.PlatformChannel$ClipboardContentFormat):java.lang.CharSequence");
    }

    /* access modifiers changed from: private */
    public void playSystemSound(PlatformChannel.SoundType soundType) {
        if (soundType == PlatformChannel.SoundType.CLICK) {
            this.activity.getWindow().getDecorView().playSoundEffect(0);
        }
    }

    /* access modifiers changed from: private */
    public void popSystemNavigator() {
        PlatformPluginDelegate platformPluginDelegate2 = this.platformPluginDelegate;
        if (platformPluginDelegate2 == null || !platformPluginDelegate2.popSystemNavigator()) {
            Activity activity2 = this.activity;
            if (activity2 instanceof x) {
                ((x) activity2).getOnBackPressedDispatcher().c();
            } else {
                activity2.finish();
            }
        }
    }

    /* access modifiers changed from: private */
    public void restoreSystemChromeSystemUIOverlays() {
        updateSystemUiOverlays();
    }

    /* access modifiers changed from: private */
    public void setClipboardData(String str) {
        ((ClipboardManager) this.activity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", str));
    }

    /* access modifiers changed from: private */
    public void setFrameworkHandlesBack(boolean z3) {
        PlatformPluginDelegate platformPluginDelegate2 = this.platformPluginDelegate;
        if (platformPluginDelegate2 != null) {
            platformPluginDelegate2.setFrameworkHandlesBack(z3);
        }
    }

    /* access modifiers changed from: private */
    public void setSystemChromeApplicationSwitcherDescription(PlatformChannel.AppSwitcherDescription appSwitcherDescription) {
        if (Build.VERSION.SDK_INT < 28) {
            this.activity.setTaskDescription(new ActivityManager.TaskDescription(appSwitcherDescription.label, (Bitmap) null, appSwitcherDescription.color));
            return;
        }
        this.activity.setTaskDescription(N.d(appSwitcherDescription.color, appSwitcherDescription.label));
    }

    /* access modifiers changed from: private */
    public void setSystemChromeChangeListener() {
        final View decorView = this.activity.getWindow().getDecorView();
        decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
            /* access modifiers changed from: private */
            public /* synthetic */ void lambda$onSystemUiVisibilityChange$0(int i6) {
                if ((i6 & 4) == 0) {
                    PlatformPlugin.this.platformChannel.systemChromeChanged(true);
                } else {
                    PlatformPlugin.this.platformChannel.systemChromeChanged(false);
                }
            }

            public void onSystemUiVisibilityChange(int i6) {
                decorView.post(new a(this, i6));
            }
        });
    }

    /* access modifiers changed from: private */
    public void setSystemChromeEnabledSystemUIMode(PlatformChannel.SystemUiMode systemUiMode) {
        int i6;
        if (systemUiMode == PlatformChannel.SystemUiMode.LEAN_BACK) {
            i6 = 1798;
        } else if (systemUiMode == PlatformChannel.SystemUiMode.IMMERSIVE) {
            i6 = 3846;
        } else if (systemUiMode == PlatformChannel.SystemUiMode.IMMERSIVE_STICKY) {
            i6 = 5894;
        } else if (systemUiMode == PlatformChannel.SystemUiMode.EDGE_TO_EDGE && Build.VERSION.SDK_INT >= 29) {
            i6 = 1792;
        } else {
            return;
        }
        this.mEnabledOverlays = i6;
        updateSystemUiOverlays();
    }

    /* access modifiers changed from: private */
    public void setSystemChromeEnabledSystemUIOverlays(List<PlatformChannel.SystemUiOverlay> list) {
        int i6;
        if (list.isEmpty()) {
            i6 = 5894;
        } else {
            i6 = 1798;
        }
        for (int i7 = 0; i7 < list.size(); i7++) {
            int i8 = AnonymousClass3.$SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$SystemUiOverlay[list.get(i7).ordinal()];
            if (i8 == 1) {
                i6 &= -5;
            } else if (i8 == 2) {
                i6 &= -515;
            }
        }
        this.mEnabledOverlays = i6;
        updateSystemUiOverlays();
    }

    /* access modifiers changed from: private */
    public void setSystemChromePreferredOrientations(int i6) {
        this.activity.setRequestedOrientation(i6);
    }

    /* access modifiers changed from: private */
    @Deprecated
    public void setSystemChromeSystemUIOverlayStyle(PlatformChannel.SystemChromeStyle systemChromeStyle) {
        C2502a aVar;
        Window window = this.activity.getWindow();
        window.getDecorView();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 35) {
            aVar = new e0(window);
        } else if (i6 >= 30) {
            aVar = new e0(window);
        } else if (i6 >= 26) {
            aVar = new c0(window);
        } else {
            aVar = new c0(window);
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        PlatformChannel.Brightness brightness = systemChromeStyle.statusBarIconBrightness;
        if (brightness != null) {
            int i8 = AnonymousClass3.$SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$Brightness[brightness.ordinal()];
            if (i8 == 1) {
                aVar.p(true);
            } else if (i8 == 2) {
                aVar.p(false);
            }
        }
        Integer num = systemChromeStyle.statusBarColor;
        if (num != null) {
            window.setStatusBarColor(num.intValue());
        }
        Boolean bool = systemChromeStyle.systemStatusBarContrastEnforced;
        if (bool != null && i7 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i7 >= 26) {
            PlatformChannel.Brightness brightness2 = systemChromeStyle.systemNavigationBarIconBrightness;
            if (brightness2 != null) {
                int i9 = AnonymousClass3.$SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$Brightness[brightness2.ordinal()];
                if (i9 == 1) {
                    aVar.o(true);
                } else if (i9 == 2) {
                    aVar.o(false);
                }
            }
            Integer num2 = systemChromeStyle.systemNavigationBarColor;
            if (num2 != null) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        Integer num3 = systemChromeStyle.systemNavigationBarDividerColor;
        if (num3 != null && i7 >= 28) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = systemChromeStyle.systemNavigationBarContrastEnforced;
        if (bool2 != null && i7 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.currentTheme = systemChromeStyle;
    }

    /* access modifiers changed from: private */
    public void share(String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        this.activity.startActivity(Intent.createChooser(intent, (CharSequence) null));
    }

    public void destroy() {
        this.platformChannel.setPlatformMessageHandler((PlatformChannel.PlatformMessageHandler) null);
    }

    public void updateSystemUiOverlays() {
        this.activity.getWindow().getDecorView().setSystemUiVisibility(this.mEnabledOverlays);
        PlatformChannel.SystemChromeStyle systemChromeStyle = this.currentTheme;
        if (systemChromeStyle != null) {
            setSystemChromeSystemUIOverlayStyle(systemChromeStyle);
        }
    }

    public void vibrateHapticFeedback(PlatformChannel.HapticFeedbackType hapticFeedbackType) {
        View decorView = this.activity.getWindow().getDecorView();
        int i6 = AnonymousClass3.$SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$HapticFeedbackType[hapticFeedbackType.ordinal()];
        if (i6 == 1) {
            decorView.performHapticFeedback(0);
        } else if (i6 == 2) {
            decorView.performHapticFeedback(1);
        } else if (i6 == 3) {
            decorView.performHapticFeedback(3);
        } else if (i6 == 4) {
            decorView.performHapticFeedback(6);
        } else if (i6 == 5) {
            decorView.performHapticFeedback(4);
        }
    }

    public PlatformPlugin(Activity activity2, PlatformChannel platformChannel2, PlatformPluginDelegate platformPluginDelegate2) {
        AnonymousClass1 r02 = new PlatformChannel.PlatformMessageHandler() {
            public boolean clipboardHasStrings() {
                return PlatformPlugin.this.clipboardHasStrings();
            }

            public CharSequence getClipboardData(PlatformChannel.ClipboardContentFormat clipboardContentFormat) {
                return PlatformPlugin.this.getClipboardData(clipboardContentFormat);
            }

            public void playSystemSound(PlatformChannel.SoundType soundType) {
                PlatformPlugin.this.playSystemSound(soundType);
            }

            public void popSystemNavigator() {
                PlatformPlugin.this.popSystemNavigator();
            }

            public void restoreSystemUiOverlays() {
                PlatformPlugin.this.restoreSystemChromeSystemUIOverlays();
            }

            public void setApplicationSwitcherDescription(PlatformChannel.AppSwitcherDescription appSwitcherDescription) {
                PlatformPlugin.this.setSystemChromeApplicationSwitcherDescription(appSwitcherDescription);
            }

            public void setClipboardData(String str) {
                PlatformPlugin.this.setClipboardData(str);
            }

            public void setFrameworkHandlesBack(boolean z3) {
                PlatformPlugin.this.setFrameworkHandlesBack(z3);
            }

            public void setPreferredOrientations(int i6) {
                PlatformPlugin.this.setSystemChromePreferredOrientations(i6);
            }

            public void setSystemUiChangeListener() {
                PlatformPlugin.this.setSystemChromeChangeListener();
            }

            public void setSystemUiOverlayStyle(PlatformChannel.SystemChromeStyle systemChromeStyle) {
                PlatformPlugin.this.setSystemChromeSystemUIOverlayStyle(systemChromeStyle);
            }

            public void share(String str) {
                PlatformPlugin.this.share(str);
            }

            public void showSystemOverlays(List<PlatformChannel.SystemUiOverlay> list) {
                PlatformPlugin.this.setSystemChromeEnabledSystemUIOverlays(list);
            }

            public void showSystemUiMode(PlatformChannel.SystemUiMode systemUiMode) {
                PlatformPlugin.this.setSystemChromeEnabledSystemUIMode(systemUiMode);
            }

            public void vibrateHapticFeedback(PlatformChannel.HapticFeedbackType hapticFeedbackType) {
                PlatformPlugin.this.vibrateHapticFeedback(hapticFeedbackType);
            }
        };
        this.mPlatformMessageHandler = r02;
        this.activity = activity2;
        this.platformChannel = platformChannel2;
        platformChannel2.setPlatformMessageHandler(r02);
        this.platformPluginDelegate = platformPluginDelegate2;
        this.mEnabledOverlays = DEFAULT_SYSTEM_UI;
    }
}
