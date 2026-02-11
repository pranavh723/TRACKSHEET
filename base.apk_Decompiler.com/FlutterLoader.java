package io.flutter.embedding.engine.loader;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import io.flutter.FlutterInjector;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.FlutterShellArgs;
import io.flutter.util.HandlerCompat;
import io.flutter.util.TraceSection;
import io.flutter.view.VsyncWaiter;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import n.C2477s;
import v.C2717e;

public class FlutterLoader {
    static final String AOT_SHARED_LIBRARY_NAME = "aot-shared-library-name";
    static final String AOT_VMSERVICE_SHARED_LIBRARY_NAME = "aot-vmservice-shared-library-name";
    static final String AUTOMATICALLY_REGISTER_PLUGINS_KEY = "automatically-register-plugins";
    private static final String DEFAULT_KERNEL_BLOB = "kernel_blob.bin";
    private static final String DEFAULT_LIBRARY = "libflutter.so";
    private static final String DISABLE_MERGED_PLATFORM_UI_THREAD_KEY = "io.flutter.embedding.android.DisableMergedPlatformUIThread";
    private static final String ENABLE_FLUTTER_GPU = "io.flutter.embedding.android.EnableFlutterGPU";
    private static final String ENABLE_IMPELLER_META_DATA_KEY = "io.flutter.embedding.android.EnableImpeller";
    private static final String ENABLE_SURFACE_CONTROL = "io.flutter.embedding.android.EnableSurfaceControl";
    private static final String ENABLE_VULKAN_VALIDATION_META_DATA_KEY = "io.flutter.embedding.android.EnableVulkanValidation";
    static final String FLUTTER_ASSETS_DIR_KEY = "flutter-assets-dir";
    private static final String IMPELLER_ANTIALIAS_LINES = "io.flutter.embedding.android.ImpellerAntialiasLines";
    private static final String IMPELLER_BACKEND_META_DATA_KEY = "io.flutter.embedding.android.ImpellerBackend";
    private static final String IMPELLER_LAZY_SHADER_MODE = "io.flutter.embedding.android.ImpellerLazyShaderInitialization";
    private static final String IMPELLER_OPENGL_GPU_TRACING_DATA_KEY = "io.flutter.embedding.android.EnableOpenGLGPUTracing";
    private static final String IMPELLER_VULKAN_GPU_TRACING_DATA_KEY = "io.flutter.embedding.android.EnableVulkanGPUTracing";
    static final String ISOLATE_SNAPSHOT_DATA_KEY = "isolate-snapshot-data";
    private static final String LEAK_VM_META_DATA_KEY = "io.flutter.embedding.android.LeakVM";
    private static final String OLD_GEN_HEAP_SIZE_META_DATA_KEY = "io.flutter.embedding.android.OldGenHeapSize";
    static final String SNAPSHOT_ASSET_PATH_KEY = "snapshot-asset-path";
    private static final String TAG = "FlutterLoader";
    private static final String VMSERVICE_SNAPSHOT_LIBRARY = "libvmservice_snapshot.so";
    static final String VM_SNAPSHOT_DATA_KEY = "vm-snapshot-data";
    static final String aotSharedLibraryNameFlag = "--aot-shared-library-name=";
    private static FlutterLoader instance;
    /* access modifiers changed from: private */
    public ExecutorService executorService;
    /* access modifiers changed from: private */
    public FlutterApplicationInfo flutterApplicationInfo;
    /* access modifiers changed from: private */
    public FlutterJNI flutterJNI;
    Future<InitResult> initResultFuture;
    private long initStartTimestampMillis;
    boolean initialized;
    private Settings settings;

    public static class InitResult {
        final String appStoragePath;
        final String dataDirPath;
        final String engineCachesPath;

        private InitResult(String str, String str2, String str3) {
            this.appStoragePath = str;
            this.engineCachesPath = str2;
            this.dataDirPath = str3;
        }
    }

    public static class Settings {
        private String logTag;

        public String getLogTag() {
            return this.logTag;
        }

        public void setLogTag(String str) {
            this.logTag = str;
        }
    }

    public FlutterLoader() {
        this(FlutterInjector.instance().getFlutterJNIFactory().provideFlutterJNI());
    }

    private String fullAssetPathFrom(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.flutterApplicationInfo.flutterAssetsDir);
        return C2477s.h(sb, File.separator, str);
    }

    private String getSafeAotSharedLibraryNameFlag(Context context, String str) {
        if (str.startsWith(aotSharedLibraryNameFlag)) {
            File fileFromPath = getFileFromPath(str.substring(26));
            try {
                String canonicalPath = fileFromPath.getCanonicalPath();
                StringBuilder c2 = C2717e.c(context.getApplicationContext().getFilesDir().getCanonicalPath());
                c2.append(File.separator);
                boolean startsWith = canonicalPath.startsWith(c2.toString());
                boolean endsWith = canonicalPath.endsWith(".so");
                if (startsWith && endsWith) {
                    return aotSharedLibraryNameFlag.concat(canonicalPath);
                }
                Log.e(TAG, "External path " + canonicalPath + " rejected; not overriding aot-shared-library-name.");
                return null;
            } catch (IOException unused) {
                Log.e(TAG, "External path " + fileFromPath.getPath() + " is not a valid path. Please ensure this shared AOT library exists.");
                return null;
            }
        } else {
            throw new IllegalArgumentException("AOT shared library name flag was not specified correctly; please use --aot-shared-library-name=<path>.");
        }
    }

    /* access modifiers changed from: private */
    public ResourceExtractor initResources(Context context) {
        return null;
    }

    private static boolean isLeakVM(Bundle bundle) {
        if (bundle == null) {
            return true;
        }
        return bundle.getBoolean(LEAK_VM_META_DATA_KEY, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureInitializationCompleteAsync$0(Context context, String[] strArr, Handler handler, Runnable runnable) {
        ensureInitializationComplete(context.getApplicationContext(), strArr);
        handler.post(runnable);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureInitializationCompleteAsync$1(Context context, String[] strArr, Handler handler, Runnable runnable) {
        try {
            InitResult initResult = this.initResultFuture.get();
            HandlerCompat.createAsyncHandler(Looper.getMainLooper()).post(new a(this, context, strArr, handler, runnable, 1));
        } catch (Exception e4) {
            Exception exc = e4;
            Log.e(TAG, "Flutter initialization failed.", exc);
            throw new RuntimeException(exc);
        }
    }

    public boolean automaticallyRegisterPlugins() {
        return this.flutterApplicationInfo.automaticallyRegisterPlugins;
    }

    public void ensureInitializationComplete(Context context, String[] strArr) {
        TraceSection scoped;
        Throwable th;
        int i6;
        String str;
        Context context2 = context;
        String[] strArr2 = strArr;
        if (!this.initialized) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
            } else if (this.settings != null) {
                try {
                    scoped = TraceSection.scoped("FlutterLoader#ensureInitializationComplete");
                    InitResult initResult = this.initResultFuture.get();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("--icu-symbol-prefix=_binary_icudtl_dat");
                    arrayList.add("--icu-native-lib-path=" + this.flutterApplicationInfo.nativeLibraryDir + File.separator + DEFAULT_LIBRARY);
                    if (strArr2 != null) {
                        for (String str2 : strArr2) {
                            if (str2.startsWith(aotSharedLibraryNameFlag)) {
                                String safeAotSharedLibraryNameFlag = getSafeAotSharedLibraryNameFlag(context, str2);
                                if (safeAotSharedLibraryNameFlag != null) {
                                    str2 = safeAotSharedLibraryNameFlag;
                                } else {
                                    Log.w(TAG, "Skipping unsafe AOT shared library name flag: " + str2 + ". Please ensure that the library is vetted and placed in your application's internal storage.");
                                }
                            }
                            arrayList.add(str2);
                        }
                    }
                    arrayList.add(aotSharedLibraryNameFlag + this.flutterApplicationInfo.aotSharedLibraryName);
                    arrayList.add(aotSharedLibraryNameFlag + this.flutterApplicationInfo.nativeLibraryDir + File.separator + this.flutterApplicationInfo.aotSharedLibraryName);
                    StringBuilder sb = new StringBuilder();
                    sb.append("--cache-dir-path=");
                    sb.append(initResult.engineCachesPath);
                    arrayList.add(sb.toString());
                    if (this.flutterApplicationInfo.domainNetworkPolicy != null) {
                        arrayList.add("--domain-network-policy=" + this.flutterApplicationInfo.domainNetworkPolicy);
                    }
                    if (this.settings.getLogTag() != null) {
                        arrayList.add("--log-tag=" + this.settings.getLogTag());
                    }
                    Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle != null) {
                        i6 = bundle.getInt(OLD_GEN_HEAP_SIZE_META_DATA_KEY);
                    } else {
                        i6 = 0;
                    }
                    if (i6 == 0) {
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                        i6 = (int) ((((double) memoryInfo.totalMem) / 1000000.0d) / 2.0d);
                    }
                    arrayList.add("--old-gen-heap-size=" + i6);
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    arrayList.add("--resource-cache-max-bytes-threshold=" + (displayMetrics.widthPixels * displayMetrics.heightPixels * 48));
                    arrayList.add("--prefetched-default-font-manager");
                    if (bundle != null) {
                        if (bundle.containsKey(ENABLE_IMPELLER_META_DATA_KEY)) {
                            if (bundle.getBoolean(ENABLE_IMPELLER_META_DATA_KEY)) {
                                arrayList.add(FlutterShellArgs.ARG_ENABLE_IMPELLER);
                            } else {
                                arrayList.add(FlutterShellArgs.ARG_DISABLE_IMPELLER);
                            }
                        }
                        if (bundle.getBoolean(ENABLE_VULKAN_VALIDATION_META_DATA_KEY, false)) {
                            arrayList.add(FlutterShellArgs.ARG_ENABLE_VULKAN_VALIDATION);
                        }
                        if (bundle.getBoolean(IMPELLER_OPENGL_GPU_TRACING_DATA_KEY, false)) {
                            arrayList.add("--enable-opengl-gpu-tracing");
                        }
                        if (bundle.getBoolean(IMPELLER_VULKAN_GPU_TRACING_DATA_KEY, false)) {
                            arrayList.add("--enable-vulkan-gpu-tracing");
                        }
                        if (!bundle.getBoolean(DISABLE_MERGED_PLATFORM_UI_THREAD_KEY, false)) {
                            if (bundle.getBoolean(ENABLE_FLUTTER_GPU, false)) {
                                arrayList.add("--enable-flutter-gpu");
                            }
                            if (bundle.getBoolean(ENABLE_SURFACE_CONTROL, false)) {
                                arrayList.add("--enable-surface-control");
                            }
                            String string = bundle.getString(IMPELLER_BACKEND_META_DATA_KEY);
                            if (string != null) {
                                arrayList.add("--impeller-backend=" + string);
                            }
                            if (bundle.getBoolean(IMPELLER_LAZY_SHADER_MODE)) {
                                arrayList.add("--impeller-lazy-shader-mode");
                            }
                            if (bundle.getBoolean(IMPELLER_ANTIALIAS_LINES)) {
                                arrayList.add("--impeller-antialias-lines");
                            }
                        } else {
                            throw new IllegalArgumentException("io.flutter.embedding.android.DisableMergedPlatformUIThread is no longer allowed.");
                        }
                    }
                    if (isLeakVM(bundle)) {
                        str = "true";
                    } else {
                        str = "false";
                    }
                    arrayList.add("--leak-vm=" + str);
                    this.flutterJNI.init(context2, (String[]) arrayList.toArray(new String[0]), (String) null, initResult.appStoragePath, initResult.engineCachesPath, SystemClock.uptimeMillis() - this.initStartTimestampMillis, Build.VERSION.SDK_INT);
                    this.initialized = true;
                    if (scoped != null) {
                        scoped.close();
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    Log.e(TAG, "Flutter initialization failed.", e4);
                    throw new RuntimeException(e4);
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            } else {
                throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
            }
        } else {
            return;
        }
        throw th;
    }

    public void ensureInitializationCompleteAsync(Context context, String[] strArr, Handler handler, Runnable runnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
        } else if (this.settings == null) {
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        } else if (this.initialized) {
            handler.post(runnable);
        } else {
            this.executorService.execute(new a(this, context, strArr, handler, runnable, 0));
        }
    }

    public String findAppBundlePath() {
        return this.flutterApplicationInfo.flutterAssetsDir;
    }

    public File getFileFromPath(String str) {
        return new File(str);
    }

    public String getLookupKeyForAsset(String str) {
        return fullAssetPathFrom(str);
    }

    public boolean initialized() {
        return this.initialized;
    }

    public void startInitialization(Context context) {
        startInitialization(context, new Settings());
    }

    public FlutterLoader(FlutterJNI flutterJNI2) {
        this(flutterJNI2, FlutterInjector.instance().executorService());
    }

    public String getLookupKeyForAsset(String str, String str2) {
        StringBuilder sb = new StringBuilder("packages");
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str2);
        sb.append(str3);
        sb.append(str);
        return getLookupKeyForAsset(sb.toString());
    }

    public void startInitialization(Context context, Settings settings2) {
        if (this.settings == null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                TraceSection scoped = TraceSection.scoped("FlutterLoader#startInitialization");
                try {
                    final Context applicationContext = context.getApplicationContext();
                    this.settings = settings2;
                    this.initStartTimestampMillis = SystemClock.uptimeMillis();
                    this.flutterApplicationInfo = ApplicationInfoLoader.load(applicationContext);
                    VsyncWaiter.getInstance((DisplayManager) applicationContext.getSystemService("display"), this.flutterJNI).init();
                    this.initResultFuture = this.executorService.submit(new Callable<InitResult>() {
                        /* access modifiers changed from: private */
                        public /* synthetic */ void lambda$call$0() {
                            FlutterLoader.this.flutterJNI.prefetchDefaultFontManager();
                        }

                        /* JADX WARNING: Removed duplicated region for block: B:56:0x018d A[SYNTHETIC, Splitter:B:56:0x018d] */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public io.flutter.embedding.engine.loader.FlutterLoader.InitResult call() {
                            /*
                                r17 = this;
                                r1 = r17
                                java.lang.String r0 = "FlutterLoader initTask"
                                io.flutter.util.TraceSection r2 = io.flutter.util.TraceSection.scoped(r0)
                                io.flutter.embedding.engine.loader.FlutterLoader r0 = io.flutter.embedding.engine.loader.FlutterLoader.this     // Catch:{ all -> 0x0038 }
                                android.content.Context r3 = r4     // Catch:{ all -> 0x0038 }
                                io.flutter.embedding.engine.loader.ResourceExtractor r0 = r0.initResources(r3)     // Catch:{ all -> 0x0038 }
                                io.flutter.embedding.engine.loader.FlutterLoader r3 = io.flutter.embedding.engine.loader.FlutterLoader.this     // Catch:{ UnsatisfiedLinkError -> 0x005c }
                                io.flutter.embedding.engine.FlutterJNI r3 = r3.flutterJNI     // Catch:{ UnsatisfiedLinkError -> 0x005c }
                                android.content.Context r4 = r4     // Catch:{ UnsatisfiedLinkError -> 0x005c }
                                r3.loadLibrary(r4)     // Catch:{ UnsatisfiedLinkError -> 0x005c }
                                io.flutter.embedding.engine.loader.FlutterLoader r3 = io.flutter.embedding.engine.loader.FlutterLoader.this     // Catch:{ all -> 0x0038 }
                                io.flutter.embedding.engine.FlutterJNI r3 = r3.flutterJNI     // Catch:{ all -> 0x0038 }
                                r3.updateRefreshRate()     // Catch:{ all -> 0x0038 }
                                io.flutter.embedding.engine.loader.FlutterLoader r3 = io.flutter.embedding.engine.loader.FlutterLoader.this     // Catch:{ all -> 0x0038 }
                                java.util.concurrent.ExecutorService r3 = r3.executorService     // Catch:{ all -> 0x0038 }
                                io.flutter.embedding.engine.loader.b r4 = new io.flutter.embedding.engine.loader.b     // Catch:{ all -> 0x0038 }
                                r4.<init>(r1)     // Catch:{ all -> 0x0038 }
                                r3.execute(r4)     // Catch:{ all -> 0x0038 }
                                if (r0 == 0) goto L_0x003e
                                r0.waitForCompletion()     // Catch:{ all -> 0x0038 }
                                goto L_0x003e
                            L_0x0038:
                                r0 = move-exception
                                r16 = r2
                            L_0x003b:
                                r2 = r0
                                goto L_0x018b
                            L_0x003e:
                                io.flutter.embedding.engine.loader.FlutterLoader$InitResult r0 = new io.flutter.embedding.engine.loader.FlutterLoader$InitResult     // Catch:{ all -> 0x0038 }
                                android.content.Context r3 = r4     // Catch:{ all -> 0x0038 }
                                java.lang.String r3 = io.flutter.util.PathUtils.getFilesDir(r3)     // Catch:{ all -> 0x0038 }
                                android.content.Context r4 = r4     // Catch:{ all -> 0x0038 }
                                java.lang.String r4 = io.flutter.util.PathUtils.getCacheDirectory(r4)     // Catch:{ all -> 0x0038 }
                                android.content.Context r5 = r4     // Catch:{ all -> 0x0038 }
                                java.lang.String r5 = io.flutter.util.PathUtils.getDataDirectory(r5)     // Catch:{ all -> 0x0038 }
                                r6 = 0
                                r0.<init>(r3, r4, r5)     // Catch:{ all -> 0x0038 }
                                if (r2 == 0) goto L_0x005b
                                r2.close()
                            L_0x005b:
                                return r0
                            L_0x005c:
                                r0 = move-exception
                                java.lang.String r3 = "couldn't find \"libflutter.so\""
                                java.lang.String r4 = "dlopen failed: library \"libflutter.so\" not found"
                                java.lang.String r5 = r0.toString()     // Catch:{ all -> 0x0038 }
                                boolean r3 = r5.contains(r3)     // Catch:{ all -> 0x0038 }
                                if (r3 != 0) goto L_0x0077
                                java.lang.String r3 = r0.toString()     // Catch:{ all -> 0x0038 }
                                boolean r3 = r3.contains(r4)     // Catch:{ all -> 0x0038 }
                                if (r3 == 0) goto L_0x0076
                                goto L_0x0077
                            L_0x0076:
                                throw r0     // Catch:{ all -> 0x0038 }
                            L_0x0077:
                                java.lang.String r3 = "os.arch"
                                java.lang.String r3 = java.lang.System.getProperty(r3)     // Catch:{ all -> 0x0038 }
                                io.flutter.embedding.engine.loader.FlutterLoader r4 = io.flutter.embedding.engine.loader.FlutterLoader.this     // Catch:{ all -> 0x0038 }
                                io.flutter.embedding.engine.loader.FlutterApplicationInfo r5 = r4.flutterApplicationInfo     // Catch:{ all -> 0x0038 }
                                java.lang.String r5 = r5.nativeLibraryDir     // Catch:{ all -> 0x0038 }
                                java.io.File r4 = r4.getFileFromPath(r5)     // Catch:{ all -> 0x0038 }
                                java.lang.String[] r5 = r4.list()     // Catch:{ all -> 0x0038 }
                                java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ all -> 0x0038 }
                                r6.<init>()     // Catch:{ all -> 0x0038 }
                                java.lang.String[] r7 = android.os.Build.SUPPORTED_ABIS     // Catch:{ all -> 0x0038 }
                                int r8 = r7.length     // Catch:{ all -> 0x0038 }
                                r10 = 0
                            L_0x0096:
                                if (r10 >= r8) goto L_0x0119
                                r11 = r7[r10]     // Catch:{ all -> 0x0038 }
                                java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x0038 }
                                r12.<init>()     // Catch:{ all -> 0x0038 }
                                java.lang.String r13 = "!"
                                r12.append(r13)     // Catch:{ all -> 0x0038 }
                                java.lang.String r13 = java.io.File.separator     // Catch:{ all -> 0x0038 }
                                r12.append(r13)     // Catch:{ all -> 0x0038 }
                                java.lang.String r14 = "lib"
                                r12.append(r14)     // Catch:{ all -> 0x0038 }
                                r12.append(r13)     // Catch:{ all -> 0x0038 }
                                r12.append(r11)     // Catch:{ all -> 0x0038 }
                                java.lang.String r11 = r12.toString()     // Catch:{ all -> 0x0038 }
                                android.content.Context r12 = r4     // Catch:{ all -> 0x0038 }
                                android.content.pm.ApplicationInfo r12 = r12.getApplicationInfo()     // Catch:{ all -> 0x0038 }
                                java.lang.String[] r12 = r12.splitSourceDirs     // Catch:{ all -> 0x0038 }
                                java.util.ArrayList r13 = new java.util.ArrayList     // Catch:{ all -> 0x0038 }
                                r13.<init>()     // Catch:{ all -> 0x0038 }
                                if (r12 == 0) goto L_0x00ef
                                int r14 = r12.length     // Catch:{ all -> 0x0038 }
                                r15 = 0
                            L_0x00c9:
                                if (r15 >= r14) goto L_0x00e9
                                r9 = r12[r15]     // Catch:{ all -> 0x0038 }
                                r16 = r2
                                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e6 }
                                r2.<init>()     // Catch:{ all -> 0x00e6 }
                                r2.append(r9)     // Catch:{ all -> 0x00e6 }
                                r2.append(r11)     // Catch:{ all -> 0x00e6 }
                                java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x00e6 }
                                r13.add(r2)     // Catch:{ all -> 0x00e6 }
                                int r15 = r15 + 1
                                r2 = r16
                                goto L_0x00c9
                            L_0x00e6:
                                r0 = move-exception
                                goto L_0x003b
                            L_0x00e9:
                                r16 = r2
                                r6.addAll(r13)     // Catch:{ all -> 0x00e6 }
                                goto L_0x00f1
                            L_0x00ef:
                                r16 = r2
                            L_0x00f1:
                                android.content.Context r2 = r4     // Catch:{ all -> 0x00e6 }
                                android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo()     // Catch:{ all -> 0x00e6 }
                                java.lang.String r2 = r2.sourceDir     // Catch:{ all -> 0x00e6 }
                                if (r2 == 0) goto L_0x0113
                                boolean r9 = r2.isEmpty()     // Catch:{ all -> 0x00e6 }
                                if (r9 != 0) goto L_0x0113
                                java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e6 }
                                r9.<init>()     // Catch:{ all -> 0x00e6 }
                                r9.append(r2)     // Catch:{ all -> 0x00e6 }
                                r9.append(r11)     // Catch:{ all -> 0x00e6 }
                                java.lang.String r2 = r9.toString()     // Catch:{ all -> 0x00e6 }
                                r6.add(r2)     // Catch:{ all -> 0x00e6 }
                            L_0x0113:
                                int r10 = r10 + 1
                                r2 = r16
                                goto L_0x0096
                            L_0x0119:
                                r16 = r2
                                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException     // Catch:{ all -> 0x00e6 }
                                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e6 }
                                r7.<init>()     // Catch:{ all -> 0x00e6 }
                                java.lang.String r8 = "Could not load libflutter.so this is possibly because the application is running on an architecture that Flutter Android does not support (e.g. x86) see https://docs.flutter.dev/deployment/android#what-are-the-supported-target-architectures for more detail.\nApp is using cpu architecture: "
                                r7.append(r8)     // Catch:{ all -> 0x00e6 }
                                r7.append(r3)     // Catch:{ all -> 0x00e6 }
                                java.lang.String r3 = ", and the native libraries directory (with path "
                                r7.append(r3)     // Catch:{ all -> 0x00e6 }
                                java.lang.String r3 = r4.getAbsolutePath()     // Catch:{ all -> 0x00e6 }
                                r7.append(r3)     // Catch:{ all -> 0x00e6 }
                                java.lang.String r3 = ") "
                                r7.append(r3)     // Catch:{ all -> 0x00e6 }
                                boolean r3 = r4.exists()     // Catch:{ all -> 0x00e6 }
                                if (r3 == 0) goto L_0x0157
                                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e6 }
                                r3.<init>()     // Catch:{ all -> 0x00e6 }
                                java.lang.String r4 = "contains the following files: "
                                r3.append(r4)     // Catch:{ all -> 0x00e6 }
                                java.lang.String r4 = java.util.Arrays.toString(r5)     // Catch:{ all -> 0x00e6 }
                                r3.append(r4)     // Catch:{ all -> 0x00e6 }
                                java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00e6 }
                                goto L_0x0159
                            L_0x0157:
                                java.lang.String r3 = "does not exist"
                            L_0x0159:
                                r7.append(r3)     // Catch:{ all -> 0x00e6 }
                                boolean r3 = r6.isEmpty()     // Catch:{ all -> 0x00e6 }
                                if (r3 == 0) goto L_0x0165
                                java.lang.String r3 = ""
                                goto L_0x017b
                            L_0x0165:
                                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e6 }
                                r3.<init>()     // Catch:{ all -> 0x00e6 }
                                java.lang.String r4 = ", and the split and source libraries directory (with path(s) "
                                r3.append(r4)     // Catch:{ all -> 0x00e6 }
                                r3.append(r6)     // Catch:{ all -> 0x00e6 }
                                java.lang.String r4 = ")"
                                r3.append(r4)     // Catch:{ all -> 0x00e6 }
                                java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00e6 }
                            L_0x017b:
                                r7.append(r3)     // Catch:{ all -> 0x00e6 }
                                java.lang.String r3 = "."
                                r7.append(r3)     // Catch:{ all -> 0x00e6 }
                                java.lang.String r3 = r7.toString()     // Catch:{ all -> 0x00e6 }
                                r2.<init>(r3, r0)     // Catch:{ all -> 0x00e6 }
                                throw r2     // Catch:{ all -> 0x00e6 }
                            L_0x018b:
                                if (r16 == 0) goto L_0x0195
                                r16.close()     // Catch:{ all -> 0x0191 }
                                goto L_0x0195
                            L_0x0191:
                                r0 = move-exception
                                r2.addSuppressed(r0)
                            L_0x0195:
                                throw r2
                            */
                            throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.loader.FlutterLoader.AnonymousClass1.call():io.flutter.embedding.engine.loader.FlutterLoader$InitResult");
                        }
                    });
                    if (scoped != null) {
                        scoped.close();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            } else {
                throw new IllegalStateException("startInitialization must be called on the main thread");
            }
        } else {
            return;
        }
        throw th;
    }

    public FlutterLoader(FlutterJNI flutterJNI2, ExecutorService executorService2) {
        this.initialized = false;
        this.flutterJNI = flutterJNI2;
        this.executorService = executorService2;
    }
}
