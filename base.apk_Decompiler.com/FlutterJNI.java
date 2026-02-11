package io.flutter.embedding.engine;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Size;
import android.util.TypedValue;
import android.view.Surface;
import android.view.SurfaceControl;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.PlatformMessageHandler;
import io.flutter.embedding.engine.deferredcomponents.DeferredComponentManager;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;
import io.flutter.embedding.engine.renderer.SurfaceTextureWrapper;
import io.flutter.embedding.engine.systemchannels.SettingsChannel;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.localization.LocalizationPlugin;
import io.flutter.plugin.platform.PlatformViewsController;
import io.flutter.plugin.platform.PlatformViewsController2;
import io.flutter.util.Preconditions;
import io.flutter.view.AccessibilityBridge;
import io.flutter.view.FlutterCallbackInformation;
import io.flutter.view.TextureRegistry;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class FlutterJNI {
    private static final String TAG = "FlutterJNI";
    private static AsyncWaitForVsyncDelegate asyncWaitForVsyncDelegate = null;
    private static float displayDensity = -1.0f;
    private static float displayHeight = -1.0f;
    private static float displayWidth = -1.0f;
    private static boolean initCalled = false;
    private static boolean loadLibraryCalled = false;
    private static boolean prefetchDefaultFontManagerCalled = false;
    private static float refreshRateFPS = 60.0f;
    private static String vmServiceUri;
    private AccessibilityDelegate accessibilityDelegate;
    private DeferredComponentManager deferredComponentManager;
    private final Set<FlutterEngine.EngineLifecycleListener> engineLifecycleListeners = new CopyOnWriteArraySet();
    private final Set<FlutterUiDisplayListener> flutterUiDisplayListeners = new CopyOnWriteArraySet();
    private LocalizationPlugin localizationPlugin;
    private final Looper mainLooper = Looper.getMainLooper();
    private Long nativeShellHolderId;
    private PlatformMessageHandler platformMessageHandler;
    private PlatformViewsController platformViewsController;
    private PlatformViewsController2 platformViewsController2;
    private ReentrantReadWriteLock shellHolderLock = new ReentrantReadWriteLock();

    public interface AccessibilityDelegate {
        void setLocale(String str);

        void updateCustomAccessibilityActions(ByteBuffer byteBuffer, String[] strArr);

        void updateSemantics(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr);
    }

    public interface AsyncWaitForVsyncDelegate {
        void asyncWaitForVsync(long j);
    }

    public static class Factory {
        public FlutterJNI provideFlutterJNI() {
            return new FlutterJNI();
        }
    }

    private static void asyncWaitForVsync(long j) {
        AsyncWaitForVsyncDelegate asyncWaitForVsyncDelegate2 = asyncWaitForVsyncDelegate;
        if (asyncWaitForVsyncDelegate2 != null) {
            asyncWaitForVsyncDelegate2.asyncWaitForVsync(j);
            return;
        }
        throw new IllegalStateException("An AsyncWaitForVsyncDelegate must be registered with FlutterJNI before asyncWaitForVsync() is invoked.");
    }

    public static Bitmap decodeImage(ByteBuffer byteBuffer, long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                return ImageDecoder.decodeBitmap(ImageDecoder.createSource(byteBuffer), new a(j));
            } catch (IOException e4) {
                Log.e(TAG, "Failed to decode image", e4);
            }
        }
        return null;
    }

    private void ensureAttachedToNative() {
        if (this.nativeShellHolderId == null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is not attached to native.");
        }
    }

    private void ensureNotAttachedToNative() {
        if (this.nativeShellHolderId != null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is attached to native.");
        }
    }

    private void ensureRunningOnMainThread() {
        if (Looper.myLooper() != this.mainLooper) {
            throw new RuntimeException("Methods marked with @UiThread must be executed on the main thread. Current thread: " + Thread.currentThread().getName());
        }
    }

    public static String getVMServiceUri() {
        return vmServiceUri;
    }

    private void handlePlatformMessageResponse(int i6, ByteBuffer byteBuffer) {
        PlatformMessageHandler platformMessageHandler2 = this.platformMessageHandler;
        if (platformMessageHandler2 != null) {
            platformMessageHandler2.handlePlatformMessageResponse(i6, byteBuffer);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$decodeImage$1(long j, ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        ColorSpace.Named unused = ColorSpace.Named.SRGB;
        imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
        imageDecoder.setAllocator(1);
        Size i6 = imageInfo.getSize();
        nativeImageHeaderCallback(j, i6.getWidth(), i6.getHeight());
    }

    private native long nativeAttach(FlutterJNI flutterJNI);

    private native void nativeCleanupMessageData(long j);

    private native void nativeDeferredComponentInstallFailure(int i6, String str, boolean z3);

    private native void nativeDestroy(long j);

    private native void nativeDispatchEmptyPlatformMessage(long j, String str, int i6);

    private native void nativeDispatchPlatformMessage(long j, String str, ByteBuffer byteBuffer, int i6, int i7);

    private native void nativeDispatchPointerDataPacket(long j, ByteBuffer byteBuffer, int i6);

    private native void nativeDispatchSemanticsAction(long j, int i6, int i7, ByteBuffer byteBuffer, int i8);

    private native boolean nativeFlutterTextUtilsIsEmoji(int i6);

    private native boolean nativeFlutterTextUtilsIsEmojiModifier(int i6);

    private native boolean nativeFlutterTextUtilsIsEmojiModifierBase(int i6);

    private native boolean nativeFlutterTextUtilsIsRegionalIndicator(int i6);

    private native boolean nativeFlutterTextUtilsIsVariationSelector(int i6);

    private native Bitmap nativeGetBitmap(long j);

    private native boolean nativeGetIsSoftwareRenderingEnabled();

    public static native void nativeImageHeaderCallback(long j, int i6, int i7);

    private static native void nativeInit(Context context, String[] strArr, String str, String str2, String str3, String str4, String str5, String str6, long j, int i6);

    private native void nativeInvokePlatformMessageEmptyResponseCallback(long j, int i6);

    private native void nativeInvokePlatformMessageResponseCallback(long j, int i6, ByteBuffer byteBuffer, int i7);

    private native boolean nativeIsSurfaceControlEnabled(long j);

    private native void nativeLoadDartDeferredLibrary(long j, int i6, String[] strArr);

    @Deprecated
    public static native FlutterCallbackInformation nativeLookupCallbackInformation(long j);

    private native void nativeMarkTextureFrameAvailable(long j, long j5);

    private native void nativeNotifyLowMemoryWarning(long j);

    private native void nativeOnVsync(long j, long j5, long j6);

    private static native void nativePrefetchDefaultFontManager();

    private native void nativeRegisterImageTexture(long j, long j5, WeakReference<TextureRegistry.ImageConsumer> weakReference, boolean z3);

    private native void nativeRegisterTexture(long j, long j5, WeakReference<SurfaceTextureWrapper> weakReference);

    private native void nativeRunBundleAndSnapshotFromLibrary(long j, String str, String str2, String str3, AssetManager assetManager, List<String> list, long j5);

    private native void nativeScheduleFrame(long j);

    private native void nativeSetAccessibilityFeatures(long j, int i6);

    private native void nativeSetSemanticsEnabled(long j, boolean z3);

    private native void nativeSetViewportMetrics(long j, float f6, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int[] iArr, int[] iArr2, int[] iArr3);

    private native FlutterJNI nativeSpawn(long j, String str, String str2, String str3, List<String> list, long j5);

    private native void nativeSurfaceChanged(long j, int i6, int i7);

    private native void nativeSurfaceCreated(long j, Surface surface);

    private native void nativeSurfaceDestroyed(long j);

    private native void nativeSurfaceWindowChanged(long j, Surface surface);

    private native void nativeUnregisterTexture(long j, long j5);

    private native void nativeUpdateDisplayMetrics(long j);

    private native void nativeUpdateJavaAssetManager(long j, AssetManager assetManager, String str);

    private native void nativeUpdateRefreshRate(float f6);

    private void onPreEngineRestart() {
        for (FlutterEngine.EngineLifecycleListener onPreEngineRestart : this.engineLifecycleListeners) {
            onPreEngineRestart.onPreEngineRestart();
        }
    }

    private void setApplicationLocale(String str) {
        ensureRunningOnMainThread();
        AccessibilityDelegate accessibilityDelegate2 = this.accessibilityDelegate;
        if (accessibilityDelegate2 != null) {
            accessibilityDelegate2.setLocale(str);
        }
    }

    private void updateCustomAccessibilityActions(ByteBuffer byteBuffer, String[] strArr) {
        ensureRunningOnMainThread();
        AccessibilityDelegate accessibilityDelegate2 = this.accessibilityDelegate;
        if (accessibilityDelegate2 != null) {
            accessibilityDelegate2.updateCustomAccessibilityActions(byteBuffer, strArr);
        }
    }

    private void updateSemantics(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        ensureRunningOnMainThread();
        AccessibilityDelegate accessibilityDelegate2 = this.accessibilityDelegate;
        if (accessibilityDelegate2 != null) {
            accessibilityDelegate2.updateSemantics(byteBuffer, strArr, byteBufferArr);
        }
    }

    public boolean IsSurfaceControlEnabled() {
        return nativeIsSurfaceControlEnabled(this.nativeShellHolderId.longValue());
    }

    public void addEngineLifecycleListener(FlutterEngine.EngineLifecycleListener engineLifecycleListener) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.add(engineLifecycleListener);
    }

    public void addIsDisplayingFlutterUiListener(FlutterUiDisplayListener flutterUiDisplayListener) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.add(flutterUiDisplayListener);
    }

    public void applyTransactions() {
        PlatformViewsController2 platformViewsController22 = this.platformViewsController2;
        if (platformViewsController22 != null) {
            platformViewsController22.applyTransactions();
            return;
        }
        throw new RuntimeException("");
    }

    public void attachToNative() {
        ensureRunningOnMainThread();
        ensureNotAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeShellHolderId = Long.valueOf(performNativeAttach(this));
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void cleanupMessageData(long j) {
        nativeCleanupMessageData(j);
    }

    public String[] computePlatformResolvedLocale(String[] strArr) {
        if (this.localizationPlugin == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < strArr.length; i6 += 3) {
            String str = strArr[i6];
            String str2 = strArr[i6 + 1];
            String str3 = strArr[i6 + 2];
            Locale.Builder builder = new Locale.Builder();
            if (!str.isEmpty()) {
                builder.setLanguage(str);
            }
            if (!str2.isEmpty()) {
                builder.setRegion(str2);
            }
            if (!str3.isEmpty()) {
                builder.setScript(str3);
            }
            arrayList.add(builder.build());
        }
        Locale resolveNativeLocale = this.localizationPlugin.resolveNativeLocale(arrayList);
        if (resolveNativeLocale == null) {
            return new String[0];
        }
        return new String[]{resolveNativeLocale.getLanguage(), resolveNativeLocale.getCountry(), resolveNativeLocale.getScript()};
    }

    public FlutterOverlaySurface createOverlaySurface() {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController3 = this.platformViewsController;
        if (platformViewsController3 != null) {
            return platformViewsController3.createOverlaySurface();
        }
        throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
    }

    public FlutterOverlaySurface createOverlaySurface2() {
        PlatformViewsController2 platformViewsController22 = this.platformViewsController2;
        if (platformViewsController22 != null) {
            return platformViewsController22.createOverlaySurface();
        }
        throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
    }

    public SurfaceControl.Transaction createTransaction() {
        PlatformViewsController2 platformViewsController22 = this.platformViewsController2;
        if (platformViewsController22 != null) {
            return platformViewsController22.createTransaction();
        }
        throw new RuntimeException("");
    }

    public void deferredComponentInstallFailure(int i6, String str, boolean z3) {
        ensureRunningOnMainThread();
        nativeDeferredComponentInstallFailure(i6, str, z3);
    }

    public void destroyOverlaySurface2() {
        ensureRunningOnMainThread();
        PlatformViewsController2 platformViewsController22 = this.platformViewsController2;
        if (platformViewsController22 != null) {
            platformViewsController22.destroyOverlaySurface();
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
    }

    public void destroyOverlaySurfaces() {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController3 = this.platformViewsController;
        if (platformViewsController3 != null) {
            platformViewsController3.destroyOverlaySurfaces();
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
    }

    public void detachFromNativeAndReleaseResources() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            nativeDestroy(this.nativeShellHolderId.longValue());
            this.nativeShellHolderId = null;
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void dispatchEmptyPlatformMessage(String str, int i6) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchEmptyPlatformMessage(this.nativeShellHolderId.longValue(), str, i6);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i6);
    }

    public void dispatchPlatformMessage(String str, ByteBuffer byteBuffer, int i6, int i7) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchPlatformMessage(this.nativeShellHolderId.longValue(), str, byteBuffer, i6, i7);
            return;
        }
        String str2 = str;
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str2 + ". Response ID: " + i7);
    }

    public void dispatchPointerDataPacket(ByteBuffer byteBuffer, int i6) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchPointerDataPacket(this.nativeShellHolderId.longValue(), byteBuffer, i6);
    }

    public void dispatchSemanticsAction(int i6, AccessibilityBridge.Action action) {
        dispatchSemanticsAction(i6, action, (Object) null);
    }

    public void endFrame2() {
        PlatformViewsController2 platformViewsController22 = this.platformViewsController2;
        if (platformViewsController22 != null) {
            platformViewsController22.onEndFrame();
            return;
        }
        throw new RuntimeException("");
    }

    public Bitmap getBitmap() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        return nativeGetBitmap(this.nativeShellHolderId.longValue());
    }

    public boolean getIsSoftwareRenderingEnabled() {
        return nativeGetIsSoftwareRenderingEnabled();
    }

    public float getScaledFontSize(float f6, int i6) {
        DisplayMetrics pastDisplayMetrics = SettingsChannel.getPastDisplayMetrics(i6);
        if (pastDisplayMetrics != null) {
            return TypedValue.applyDimension(2, f6, pastDisplayMetrics) / pastDisplayMetrics.density;
        }
        Log.e(TAG, "getScaledFontSize called with configurationId " + String.valueOf(i6) + ", which can't be found.");
        return -1.0f;
    }

    public void handlePlatformMessage(String str, ByteBuffer byteBuffer, int i6, long j) {
        PlatformMessageHandler platformMessageHandler2 = this.platformMessageHandler;
        if (platformMessageHandler2 != null) {
            platformMessageHandler2.handleMessageFromDart(str, byteBuffer, i6, j);
        } else {
            nativeCleanupMessageData(j);
        }
    }

    public void hideOverlaySurface2() {
        PlatformViewsController2 platformViewsController22 = this.platformViewsController2;
        if (platformViewsController22 != null) {
            platformViewsController22.hideOverlaySurface();
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x005d A[Catch:{ IOException -> 0x0066 }, LOOP:0: B:20:0x0057->B:22:0x005d, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0068 A[EDGE_INSN: B:30:0x0068->B:25:0x0068 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void init(android.content.Context r17, java.lang.String[] r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, long r22, int r24) {
        /*
            r16 = this;
            boolean r0 = initCalled
            java.lang.String r1 = "FlutterJNI"
            if (r0 == 0) goto L_0x000b
            java.lang.String r0 = "FlutterJNI.init called more than once"
            io.flutter.Log.w(r1, r0)
        L_0x000b:
            r2 = 0
            android.content.pm.PackageManager r0 = r17.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0035 }
            java.lang.String r3 = r17.getPackageName()     // Catch:{ NameNotFoundException -> 0x0035 }
            r4 = 0
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r3, r4)     // Catch:{ NameNotFoundException -> 0x0035 }
            java.lang.String r3 = r0.versionName     // Catch:{ NameNotFoundException -> 0x0035 }
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch:{ NameNotFoundException -> 0x002a }
            r5 = 28
            if (r4 < r5) goto L_0x002c
            long r4 = r0.getLongVersionCode()     // Catch:{ NameNotFoundException -> 0x002a }
            java.lang.String r0 = java.lang.String.valueOf(r4)     // Catch:{ NameNotFoundException -> 0x002a }
            goto L_0x0032
        L_0x002a:
            r0 = move-exception
            goto L_0x0037
        L_0x002c:
            int r0 = r0.versionCode     // Catch:{ NameNotFoundException -> 0x002a }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ NameNotFoundException -> 0x002a }
        L_0x0032:
            r12 = r0
        L_0x0033:
            r11 = r3
            goto L_0x003e
        L_0x0035:
            r0 = move-exception
            r3 = r2
        L_0x0037:
            java.lang.String r4 = "Failed to read app version.  Shorebird updater can't run."
            io.flutter.Log.e(r1, r4, r0)
            r12 = r2
            goto L_0x0033
        L_0x003e:
            android.content.res.AssetManager r0 = r17.getAssets()     // Catch:{ IOException -> 0x0066 }
            java.lang.String r3 = "flutter_assets/shorebird.yaml"
            java.io.InputStream r0 = r0.open(r3)     // Catch:{ IOException -> 0x0066 }
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0066 }
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0066 }
            r4.<init>(r0)     // Catch:{ IOException -> 0x0066 }
            r3.<init>(r4)     // Catch:{ IOException -> 0x0066 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0066 }
            r0.<init>()     // Catch:{ IOException -> 0x0066 }
        L_0x0057:
            java.lang.String r4 = r3.readLine()     // Catch:{ IOException -> 0x0066 }
            if (r4 == 0) goto L_0x0068
            r0.append(r4)     // Catch:{ IOException -> 0x0066 }
            r4 = 10
            r0.append(r4)     // Catch:{ IOException -> 0x0066 }
            goto L_0x0057
        L_0x0066:
            r0 = move-exception
            goto L_0x0090
        L_0x0068:
            java.lang.String r2 = r0.toString()     // Catch:{ IOException -> 0x0066 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0066 }
            r0.<init>()     // Catch:{ IOException -> 0x0066 }
            java.lang.String r3 = "shorebird.yaml: "
            r0.append(r3)     // Catch:{ IOException -> 0x0066 }
            r0.append(r2)     // Catch:{ IOException -> 0x0066 }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x0066 }
            io.flutter.Log.d(r1, r0)     // Catch:{ IOException -> 0x0066 }
        L_0x0080:
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r13 = r22
            r15 = r24
            r10 = r2
            goto L_0x009b
        L_0x0090:
            java.lang.String r3 = "Failed to load shorebird.yaml"
            io.flutter.Log.e(r1, r3, r0)
            java.lang.String r0 = "Did you remember to include shorebird.yaml in your pubspec.yaml's assets?"
            io.flutter.Log.e(r1, r0)
            goto L_0x0080
        L_0x009b:
            nativeInit(r5, r6, r7, r8, r9, r10, r11, r12, r13, r15)
            r0 = 1
            initCalled = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.FlutterJNI.init(android.content.Context, java.lang.String[], java.lang.String, java.lang.String, java.lang.String, long, int):void");
    }

    public void invokePlatformMessageEmptyResponseCallback(int i6) {
        this.shellHolderLock.readLock().lock();
        try {
            if (isAttached()) {
                nativeInvokePlatformMessageEmptyResponseCallback(this.nativeShellHolderId.longValue(), i6);
            } else {
                Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i6);
            }
        } finally {
            this.shellHolderLock.readLock().unlock();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: io.flutter.embedding.engine.FlutterJNI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: io.flutter.embedding.engine.FlutterJNI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: io.flutter.embedding.engine.FlutterJNI} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void invokePlatformMessageResponseCallback(int r8, java.nio.ByteBuffer r9, int r10) {
        /*
            r7 = this;
            java.lang.String r0 = "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: "
            boolean r1 = r9.isDirect()
            if (r1 == 0) goto L_0x0052
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r7.shellHolderLock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r1.readLock()
            r1.lock()
            boolean r1 = r7.isAttached()     // Catch:{ all -> 0x0028 }
            if (r1 == 0) goto L_0x002b
            java.lang.Long r0 = r7.nativeShellHolderId     // Catch:{ all -> 0x0028 }
            long r2 = r0.longValue()     // Catch:{ all -> 0x0028 }
            r1 = r7
            r4 = r8
            r5 = r9
            r6 = r10
            r1.nativeInvokePlatformMessageResponseCallback(r2, r4, r5, r6)     // Catch:{ all -> 0x0025 }
            goto L_0x003e
        L_0x0025:
            r0 = move-exception
        L_0x0026:
            r8 = r0
            goto L_0x0048
        L_0x0028:
            r0 = move-exception
            r1 = r7
            goto L_0x0026
        L_0x002b:
            r1 = r7
            r4 = r8
            java.lang.String r8 = "FlutterJNI"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0025 }
            r9.<init>(r0)     // Catch:{ all -> 0x0025 }
            r9.append(r4)     // Catch:{ all -> 0x0025 }
            java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x0025 }
            io.flutter.Log.w(r8, r9)     // Catch:{ all -> 0x0025 }
        L_0x003e:
            java.util.concurrent.locks.ReentrantReadWriteLock r8 = r1.shellHolderLock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r8 = r8.readLock()
            r8.unlock()
            return
        L_0x0048:
            java.util.concurrent.locks.ReentrantReadWriteLock r9 = r1.shellHolderLock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r9 = r9.readLock()
            r9.unlock()
            throw r8
        L_0x0052:
            r1 = r7
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Expected a direct ByteBuffer."
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.FlutterJNI.invokePlatformMessageResponseCallback(int, java.nio.ByteBuffer, int):void");
    }

    public boolean isAttached() {
        if (this.nativeShellHolderId != null) {
            return true;
        }
        return false;
    }

    public boolean isCodePointEmoji(int i6) {
        return nativeFlutterTextUtilsIsEmoji(i6);
    }

    public boolean isCodePointEmojiModifier(int i6) {
        return nativeFlutterTextUtilsIsEmojiModifier(i6);
    }

    public boolean isCodePointEmojiModifierBase(int i6) {
        return nativeFlutterTextUtilsIsEmojiModifierBase(i6);
    }

    public boolean isCodePointRegionalIndicator(int i6) {
        return nativeFlutterTextUtilsIsRegionalIndicator(i6);
    }

    public boolean isCodePointVariantSelector(int i6) {
        return nativeFlutterTextUtilsIsVariationSelector(i6);
    }

    public void loadDartDeferredLibrary(int i6, String[] strArr) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeLoadDartDeferredLibrary(this.nativeShellHolderId.longValue(), i6, strArr);
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [o4.z, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x01f7 A[SYNTHETIC, Splitter:B:109:0x01f7] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void loadLibrary(android.content.Context r20) {
        /*
            r19 = this;
            r1 = r20
            boolean r0 = loadLibraryCalled
            if (r0 == 0) goto L_0x000d
            java.lang.String r0 = "FlutterJNI"
            java.lang.String r2 = "FlutterJNI.loadLibrary called more than once"
            io.flutter.Log.w(r0, r2)
        L_0x000d:
            Z2.c r0 = new Z2.c
            r2 = 21
            r0.<init>(r2)
            o4.z r2 = new o4.z
            p1.c r3 = new p1.c
            r3.<init>()
            p1.a r4 = new p1.a
            r5 = 0
            r4.<init>(r5)
            r2.<init>()
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r2.f21091r = r5
            r2.f21092s = r3
            r2.f21093t = r4
            r2.f21094u = r0
            if (r1 == 0) goto L_0x01ff
            java.lang.String r0 = "Beginning load of %s..."
            java.lang.String r3 = "flutter"
            java.lang.Object[] r4 = new java.lang.Object[]{r3}
            r2.d(r0, r4)
            java.lang.Object r0 = r2.f21092s
            r4 = r0
            p1.c r4 = (p1.C2572c) r4
            java.lang.Object r0 = r2.f21091r
            r5 = r0
            java.util.HashSet r5 = (java.util.HashSet) r5
            boolean r0 = r5.contains(r3)
            if (r0 == 0) goto L_0x005b
            java.lang.String r0 = "%s already loaded previously!"
            java.lang.Object[] r1 = new java.lang.Object[]{r3}
            r2.d(r0, r1)
        L_0x0057:
            r18 = 1
            goto L_0x01bd
        L_0x005b:
            r7 = 0
            r4.getClass()     // Catch:{ UnsatisfiedLinkError -> 0x006f }
            java.lang.System.loadLibrary(r3)     // Catch:{ UnsatisfiedLinkError -> 0x006f }
            r5.add(r3)     // Catch:{ UnsatisfiedLinkError -> 0x006f }
            java.lang.String r0 = "%s (%s) was loaded normally!"
            java.lang.Object[] r8 = new java.lang.Object[]{r3, r7}     // Catch:{ UnsatisfiedLinkError -> 0x006f }
            r2.d(r0, r8)     // Catch:{ UnsatisfiedLinkError -> 0x006f }
            goto L_0x0057
        L_0x006f:
            r0 = move-exception
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r8 = "Loading the library normally failed: %s"
            r2.d(r8, r0)
            java.lang.String r0 = "%s (%s) was not loaded normally, re-linking..."
            java.lang.Object[] r8 = new java.lang.Object[]{r3, r7}
            r2.d(r0, r8)
            java.io.File r0 = r2.c(r1)
            boolean r8 = r0.exists()
            if (r8 == 0) goto L_0x0092
            goto L_0x01a4
        L_0x0092:
            java.lang.String r8 = "lib"
            r9 = 0
            java.io.File r8 = r1.getDir(r8, r9)
            java.io.File r10 = r2.c(r1)
            r4.getClass()
            java.lang.String r11 = java.lang.System.mapLibraryName(r3)
            p1.b r12 = new p1.b
            r12.<init>(r11)
            java.io.File[] r8 = r8.listFiles(r12)
            if (r8 != 0) goto L_0x00b0
            goto L_0x00ca
        L_0x00b0:
            int r11 = r8.length
            r12 = r9
        L_0x00b2:
            if (r12 >= r11) goto L_0x00ca
            r13 = r8[r12]
            java.lang.String r14 = r13.getAbsolutePath()
            java.lang.String r15 = r10.getAbsolutePath()
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L_0x00c7
            r13.delete()
        L_0x00c7:
            int r12 = r12 + 1
            goto L_0x00b2
        L_0x00ca:
            java.lang.String[] r8 = android.os.Build.SUPPORTED_ABIS
            int r10 = r8.length
            if (r10 <= 0) goto L_0x00d0
            goto L_0x00e8
        L_0x00d0:
            java.lang.String r8 = android.os.Build.CPU_ABI2
            if (r8 == 0) goto L_0x00e2
            int r10 = r8.length()
            if (r10 != 0) goto L_0x00db
            goto L_0x00e2
        L_0x00db:
            java.lang.String r10 = android.os.Build.CPU_ABI
            java.lang.String[] r8 = new java.lang.String[]{r10, r8}
            goto L_0x00e8
        L_0x00e2:
            java.lang.String r8 = android.os.Build.CPU_ABI
            java.lang.String[] r8 = new java.lang.String[]{r8}
        L_0x00e8:
            java.lang.String r10 = java.lang.System.mapLibraryName(r3)
            java.lang.Object r11 = r2.f21093t
            p1.a r11 = (p1.C2570a) r11
            r11.getClass()
            V4.i r11 = p1.C2570a.g(r1, r8, r10, r2)     // Catch:{ all -> 0x01f2 }
            if (r11 == 0) goto L_0x01c0
            r1 = r9
        L_0x00fa:
            int r8 = r1 + 1
            java.lang.Object r12 = r11.f6147s
            java.util.zip.ZipFile r12 = (java.util.zip.ZipFile) r12
            r13 = 5
            if (r1 >= r13) goto L_0x0198
            java.lang.String r1 = "Found %s! Extracting..."
            java.lang.Object[] r13 = new java.lang.Object[]{r10}     // Catch:{ all -> 0x011a }
            r2.d(r1, r13)     // Catch:{ all -> 0x011a }
            boolean r1 = r0.exists()     // Catch:{ IOException -> 0x0194 }
            if (r1 != 0) goto L_0x011e
            boolean r1 = r0.createNewFile()     // Catch:{ IOException -> 0x0194 }
            if (r1 != 0) goto L_0x011e
            goto L_0x0194
        L_0x011a:
            r0 = move-exception
            r7 = r11
            goto L_0x01f5
        L_0x011e:
            java.lang.Object r1 = r11.f6148t     // Catch:{ FileNotFoundException -> 0x017e, IOException -> 0x017c, all -> 0x0179 }
            java.util.zip.ZipEntry r1 = (java.util.zip.ZipEntry) r1     // Catch:{ FileNotFoundException -> 0x017e, IOException -> 0x017c, all -> 0x0179 }
            java.io.InputStream r1 = r12.getInputStream(r1)     // Catch:{ FileNotFoundException -> 0x017e, IOException -> 0x017c, all -> 0x0179 }
            java.io.FileOutputStream r13 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x0177, IOException -> 0x0175, all -> 0x0170 }
            r13.<init>(r0)     // Catch:{ FileNotFoundException -> 0x0177, IOException -> 0x0175, all -> 0x0170 }
            r14 = 4096(0x1000, float:5.74E-42)
            byte[] r14 = new byte[r14]     // Catch:{ FileNotFoundException -> 0x018e, IOException -> 0x0187, all -> 0x0165 }
            r15 = 0
        L_0x0131:
            int r7 = r1.read(r14)     // Catch:{ FileNotFoundException -> 0x018e, IOException -> 0x0187, all -> 0x0165 }
            r6 = -1
            if (r7 != r6) goto L_0x016a
            r13.flush()     // Catch:{ FileNotFoundException -> 0x018e, IOException -> 0x0187, all -> 0x0165 }
            java.io.FileDescriptor r6 = r13.getFD()     // Catch:{ FileNotFoundException -> 0x018e, IOException -> 0x0187, all -> 0x0165 }
            r6.sync()     // Catch:{ FileNotFoundException -> 0x018e, IOException -> 0x0187, all -> 0x0165 }
            long r6 = r0.length()     // Catch:{ FileNotFoundException -> 0x018e, IOException -> 0x0187, all -> 0x0165 }
            int r6 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            if (r6 == 0) goto L_0x0151
            p1.C2570a.f(r1)     // Catch:{ all -> 0x011a }
            p1.C2570a.f(r13)     // Catch:{ all -> 0x011a }
            goto L_0x0194
        L_0x0151:
            p1.C2570a.f(r1)     // Catch:{ all -> 0x011a }
            p1.C2570a.f(r13)     // Catch:{ all -> 0x011a }
            r1 = 1
            r0.setReadable(r1, r9)     // Catch:{ all -> 0x011a }
            r0.setExecutable(r1, r9)     // Catch:{ all -> 0x011a }
            r0.setWritable(r1)     // Catch:{ all -> 0x011a }
        L_0x0161:
            r12.close()     // Catch:{ IOException -> 0x01a4 }
            goto L_0x01a4
        L_0x0165:
            r0 = move-exception
            r7 = r1
            r17 = r13
            goto L_0x0180
        L_0x016a:
            r13.write(r14, r9, r7)     // Catch:{ FileNotFoundException -> 0x018e, IOException -> 0x0187, all -> 0x0165 }
            long r6 = (long) r7
            long r15 = r15 + r6
            goto L_0x0131
        L_0x0170:
            r0 = move-exception
            r7 = r1
        L_0x0172:
            r17 = 0
            goto L_0x0180
        L_0x0175:
            r13 = 0
            goto L_0x0187
        L_0x0177:
            r13 = 0
            goto L_0x018e
        L_0x0179:
            r0 = move-exception
            r7 = 0
            goto L_0x0172
        L_0x017c:
            r1 = 0
            goto L_0x0175
        L_0x017e:
            r1 = 0
            goto L_0x0177
        L_0x0180:
            p1.C2570a.f(r7)     // Catch:{ all -> 0x011a }
            p1.C2570a.f(r17)     // Catch:{ all -> 0x011a }
            throw r0     // Catch:{ all -> 0x011a }
        L_0x0187:
            p1.C2570a.f(r1)     // Catch:{ all -> 0x011a }
            p1.C2570a.f(r13)     // Catch:{ all -> 0x011a }
            goto L_0x0194
        L_0x018e:
            p1.C2570a.f(r1)     // Catch:{ all -> 0x011a }
            p1.C2570a.f(r13)     // Catch:{ all -> 0x011a }
        L_0x0194:
            r1 = r8
            r7 = 0
            goto L_0x00fa
        L_0x0198:
            java.lang.String r1 = "FATAL! Couldn't extract the library from the APK!"
            java.lang.Object r6 = r2.f21094u     // Catch:{ all -> 0x011a }
            Z2.c r6 = (Z2.c) r6     // Catch:{ all -> 0x011a }
            if (r6 == 0) goto L_0x0161
            io.flutter.Log.d(TAG, r1)     // Catch:{ all -> 0x011a }
            goto L_0x0161
        L_0x01a4:
            java.lang.String r0 = r0.getAbsolutePath()
            r4.getClass()
            java.lang.System.load(r0)
            r5.add(r3)
            java.lang.String r0 = "%s (%s) was re-linked!"
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r1}
            r2.d(r0, r1)
            goto L_0x0057
        L_0x01bd:
            loadLibraryCalled = r18
            return
        L_0x01c0:
            java.lang.String[] r0 = p1.C2570a.h(r1, r10)     // Catch:{ Exception -> 0x01c5 }
            goto L_0x01ce
        L_0x01c5:
            r0 = move-exception
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x011a }
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch:{ all -> 0x011a }
        L_0x01ce:
            H0.c r1 = new H0.c     // Catch:{ all -> 0x011a }
            java.lang.String r2 = "Could not find '"
            java.lang.String r3 = "'. Looked for: "
            java.lang.StringBuilder r2 = androidx.fragment.app.C0564w.n(r2, r10, r3)     // Catch:{ all -> 0x011a }
            java.lang.String r3 = java.util.Arrays.toString(r8)     // Catch:{ all -> 0x011a }
            r2.append(r3)     // Catch:{ all -> 0x011a }
            java.lang.String r3 = ", but only found: "
            r2.append(r3)     // Catch:{ all -> 0x011a }
            java.lang.String r0 = java.util.Arrays.toString(r0)     // Catch:{ all -> 0x011a }
            java.lang.String r3 = "."
            java.lang.String r0 = n.C2477s.h(r2, r0, r3)     // Catch:{ all -> 0x011a }
            r1.<init>(r0)     // Catch:{ all -> 0x011a }
            throw r1     // Catch:{ all -> 0x011a }
        L_0x01f2:
            r0 = move-exception
            r1 = r7
            r7 = r1
        L_0x01f5:
            if (r7 == 0) goto L_0x01fe
            java.lang.Object r1 = r7.f6147s     // Catch:{ IOException -> 0x01fe }
            java.util.zip.ZipFile r1 = (java.util.zip.ZipFile) r1     // Catch:{ IOException -> 0x01fe }
            r1.close()     // Catch:{ IOException -> 0x01fe }
        L_0x01fe:
            throw r0
        L_0x01ff:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Given context is null"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.FlutterJNI.loadLibrary(android.content.Context):void");
    }

    public void markTextureFrameAvailable(long j) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeMarkTextureFrameAvailable(this.nativeShellHolderId.longValue(), j);
    }

    public void notifyLowMemoryWarning() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeNotifyLowMemoryWarning(this.nativeShellHolderId.longValue());
    }

    public void onBeginFrame() {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController3 = this.platformViewsController;
        if (platformViewsController3 != null) {
            platformViewsController3.onBeginFrame();
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to begin the frame");
    }

    public void onDisplayOverlaySurface(int i6, int i7, int i8, int i9, int i10) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController3 = this.platformViewsController;
        if (platformViewsController3 != null) {
            platformViewsController3.onDisplayOverlaySurface(i6, i7, i8, i9, i10);
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
    }

    public void onDisplayPlatformView(int i6, int i7, int i8, int i9, int i10, int i11, int i12, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController3 = this.platformViewsController;
        if (platformViewsController3 != null) {
            platformViewsController3.onDisplayPlatformView(i6, i7, i8, i9, i10, i11, i12, flutterMutatorsStack);
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
    }

    public void onDisplayPlatformView2(int i6, int i7, int i8, int i9, int i10, int i11, int i12, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        PlatformViewsController2 platformViewsController22 = this.platformViewsController2;
        if (platformViewsController22 != null) {
            platformViewsController22.onDisplayPlatformView(i6, i7, i8, i9, i10, i11, i12, flutterMutatorsStack);
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
    }

    public void onEndFrame() {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController3 = this.platformViewsController;
        if (platformViewsController3 != null) {
            platformViewsController3.onEndFrame();
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to end the frame");
    }

    public void onFirstFrame() {
        ensureRunningOnMainThread();
        for (FlutterUiDisplayListener onFlutterUiDisplayed : this.flutterUiDisplayListeners) {
            onFlutterUiDisplayed.onFlutterUiDisplayed();
        }
    }

    public void onRenderingStopped() {
        ensureRunningOnMainThread();
        for (FlutterUiDisplayListener onFlutterUiNoLongerDisplayed : this.flutterUiDisplayListeners) {
            onFlutterUiNoLongerDisplayed.onFlutterUiNoLongerDisplayed();
        }
    }

    public void onSurfaceChanged(int i6, int i7) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceChanged(this.nativeShellHolderId.longValue(), i6, i7);
    }

    public void onSurfaceCreated(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceCreated(this.nativeShellHolderId.longValue(), surface);
    }

    public void onSurfaceDestroyed() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        onRenderingStopped();
        nativeSurfaceDestroyed(this.nativeShellHolderId.longValue());
    }

    public void onSurfaceWindowChanged(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceWindowChanged(this.nativeShellHolderId.longValue(), surface);
    }

    public void onVsync(long j, long j5, long j6) {
        nativeOnVsync(j, j5, j6);
    }

    public long performNativeAttach(FlutterJNI flutterJNI) {
        return nativeAttach(flutterJNI);
    }

    public void prefetchDefaultFontManager() {
        if (prefetchDefaultFontManagerCalled) {
            Log.w(TAG, "FlutterJNI.prefetchDefaultFontManager called more than once");
        }
        nativePrefetchDefaultFontManager();
        prefetchDefaultFontManagerCalled = true;
    }

    public void registerImageTexture(long j, TextureRegistry.ImageConsumer imageConsumer, boolean z3) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterImageTexture(this.nativeShellHolderId.longValue(), j, new WeakReference(imageConsumer), z3);
    }

    public void registerTexture(long j, SurfaceTextureWrapper surfaceTextureWrapper) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterTexture(this.nativeShellHolderId.longValue(), j, new WeakReference(surfaceTextureWrapper));
    }

    public void removeEngineLifecycleListener(FlutterEngine.EngineLifecycleListener engineLifecycleListener) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.remove(engineLifecycleListener);
    }

    public void removeIsDisplayingFlutterUiListener(FlutterUiDisplayListener flutterUiDisplayListener) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.remove(flutterUiDisplayListener);
    }

    public void requestDartDeferredLibrary(int i6) {
        DeferredComponentManager deferredComponentManager2 = this.deferredComponentManager;
        if (deferredComponentManager2 != null) {
            deferredComponentManager2.installDeferredComponent(i6, (String) null);
        } else {
            Log.e(TAG, "No DeferredComponentManager found. Android setup must be completed before using split AOT deferred components.");
        }
    }

    public void runBundleAndSnapshotFromLibrary(String str, String str2, String str3, AssetManager assetManager, List<String> list, long j) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRunBundleAndSnapshotFromLibrary(this.nativeShellHolderId.longValue(), str, str2, str3, assetManager, list, j);
    }

    public void scheduleFrame() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeScheduleFrame(this.nativeShellHolderId.longValue());
    }

    public void setAccessibilityDelegate(AccessibilityDelegate accessibilityDelegate2) {
        ensureRunningOnMainThread();
        this.accessibilityDelegate = accessibilityDelegate2;
    }

    public void setAccessibilityFeatures(int i6) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setAccessibilityFeaturesInNative(i6);
        }
    }

    public void setAccessibilityFeaturesInNative(int i6) {
        nativeSetAccessibilityFeatures(this.nativeShellHolderId.longValue(), i6);
    }

    public void setAsyncWaitForVsyncDelegate(AsyncWaitForVsyncDelegate asyncWaitForVsyncDelegate2) {
        asyncWaitForVsyncDelegate = asyncWaitForVsyncDelegate2;
    }

    public void setDeferredComponentManager(DeferredComponentManager deferredComponentManager2) {
        ensureRunningOnMainThread();
        this.deferredComponentManager = deferredComponentManager2;
        if (deferredComponentManager2 != null) {
            deferredComponentManager2.setJNI(this);
        }
    }

    public void setLocalizationPlugin(LocalizationPlugin localizationPlugin2) {
        ensureRunningOnMainThread();
        this.localizationPlugin = localizationPlugin2;
    }

    public void setPlatformMessageHandler(PlatformMessageHandler platformMessageHandler2) {
        ensureRunningOnMainThread();
        this.platformMessageHandler = platformMessageHandler2;
    }

    public void setPlatformViewsController(PlatformViewsController platformViewsController3) {
        ensureRunningOnMainThread();
        this.platformViewsController = platformViewsController3;
    }

    public void setPlatformViewsController2(PlatformViewsController2 platformViewsController22) {
        ensureRunningOnMainThread();
        this.platformViewsController2 = platformViewsController22;
    }

    public void setRefreshRateFPS(float f6) {
        refreshRateFPS = f6;
        updateRefreshRate();
    }

    public void setSemanticsEnabled(boolean z3) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setSemanticsEnabledInNative(z3);
        }
    }

    public void setSemanticsEnabledInNative(boolean z3) {
        nativeSetSemanticsEnabled(this.nativeShellHolderId.longValue(), z3);
    }

    public void setViewportMetrics(float f6, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int[] iArr, int[] iArr2, int[] iArr3) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetViewportMetrics(this.nativeShellHolderId.longValue(), f6, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, iArr, iArr2, iArr3);
    }

    public void showOverlaySurface2() {
        PlatformViewsController2 platformViewsController22 = this.platformViewsController2;
        if (platformViewsController22 != null) {
            platformViewsController22.showOverlaySurface();
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
    }

    public FlutterJNI spawn(String str, String str2, String str3, List<String> list, long j) {
        boolean z3;
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        FlutterJNI nativeSpawn = nativeSpawn(this.nativeShellHolderId.longValue(), str, str2, str3, list, j);
        Long l5 = nativeSpawn.nativeShellHolderId;
        if (l5 == null || l5.longValue() == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        Preconditions.checkState(z3, "Failed to spawn new JNI connected shell from existing shell.");
        return nativeSpawn;
    }

    public void swapTransactions() {
        PlatformViewsController2 platformViewsController22 = this.platformViewsController2;
        if (platformViewsController22 != null) {
            platformViewsController22.swapTransactions();
            return;
        }
        throw new RuntimeException("");
    }

    public void unregisterTexture(long j) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUnregisterTexture(this.nativeShellHolderId.longValue(), j);
    }

    public void updateDisplayMetrics(int i6, float f6, float f7, float f8) {
        displayWidth = f6;
        displayHeight = f7;
        displayDensity = f8;
        if (loadLibraryCalled) {
            nativeUpdateDisplayMetrics(this.nativeShellHolderId.longValue());
        }
    }

    public void updateJavaAssetManager(AssetManager assetManager, String str) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUpdateJavaAssetManager(this.nativeShellHolderId.longValue(), assetManager, str);
    }

    public void updateRefreshRate() {
        if (loadLibraryCalled) {
            nativeUpdateRefreshRate(refreshRateFPS);
        }
    }

    public void dispatchSemanticsAction(int i6, AccessibilityBridge.Action action, Object obj) {
        ByteBuffer byteBuffer;
        int i7;
        ensureAttachedToNative();
        if (obj != null) {
            byteBuffer = StandardMessageCodec.INSTANCE.encodeMessage(obj);
            i7 = byteBuffer.position();
        } else {
            byteBuffer = null;
            i7 = 0;
        }
        dispatchSemanticsAction(i6, action.value, byteBuffer, i7);
    }

    public void dispatchSemanticsAction(int i6, int i7, ByteBuffer byteBuffer, int i8) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchSemanticsAction(this.nativeShellHolderId.longValue(), i6, i7, byteBuffer, i8);
    }
}
