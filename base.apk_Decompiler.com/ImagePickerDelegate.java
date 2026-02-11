package io.flutter.plugins.imagepicker;

import C.C0092b;
import D.c;
import D.f;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import androidx.fragment.app.C0541c0;
import h.C2317c;
import h.d;
import h.e;
import h.g;
import io.flutter.plugin.common.PluginRegistry;
import io.flutter.plugins.imagepicker.Messages;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ImagePickerDelegate implements PluginRegistry.ActivityResultListener, PluginRegistry.RequestPermissionsResultListener {
    static final int REQUEST_CAMERA_IMAGE_PERMISSION = 2345;
    static final int REQUEST_CAMERA_VIDEO_PERMISSION = 2355;
    static final int REQUEST_CODE_CHOOSE_IMAGE_FROM_GALLERY = 2342;
    static final int REQUEST_CODE_CHOOSE_MEDIA_FROM_GALLERY = 2347;
    static final int REQUEST_CODE_CHOOSE_MULTI_IMAGE_FROM_GALLERY = 2346;
    static final int REQUEST_CODE_CHOOSE_MULTI_VIDEO_FROM_GALLERY = 2348;
    static final int REQUEST_CODE_CHOOSE_VIDEO_FROM_GALLERY = 2352;
    static final int REQUEST_CODE_TAKE_IMAGE_WITH_CAMERA = 2343;
    static final int REQUEST_CODE_TAKE_VIDEO_WITH_CAMERA = 2353;
    private final Activity activity;
    private final ImagePickerCache cache;
    private CameraDevice cameraDevice;
    private final ExecutorService executor;
    final String fileProviderName;
    private final FileUriResolver fileUriResolver;
    private final FileUtils fileUtils;
    private final ImageResizer imageResizer;
    private PendingCallState pendingCallState;
    private final Object pendingCallStateLock;
    private Uri pendingCameraMediaUri;
    private final PermissionManager permissionManager;

    public enum CameraDevice {
        REAR,
        FRONT
    }

    public interface FileUriResolver {
        void getFullImagePath(Uri uri, OnPathReadyListener onPathReadyListener);

        Uri resolveFileProviderUriForFile(String str, File file);
    }

    public class MediaPath {
        final String mimeType;
        final String path;

        public MediaPath(String str, String str2) {
            this.path = str;
            this.mimeType = str2;
        }

        public String getMimeType() {
            return this.mimeType;
        }

        public String getPath() {
            return this.path;
        }
    }

    public interface OnPathReadyListener {
        void onPathReady(String str);
    }

    public static class PendingCallState {
        public final Messages.ImageSelectionOptions imageOptions;
        public final Messages.Result<List<String>> result;
        public final Messages.VideoSelectionOptions videoOptions;

        public PendingCallState(Messages.ImageSelectionOptions imageSelectionOptions, Messages.VideoSelectionOptions videoSelectionOptions, Messages.Result<List<String>> result2) {
            this.imageOptions = imageSelectionOptions;
            this.videoOptions = videoSelectionOptions;
            this.result = result2;
        }
    }

    public interface PermissionManager {
        void askForPermission(String str, int i6);

        boolean isPermissionGranted(String str);

        boolean needRequestCameraPermission();
    }

    public ImagePickerDelegate(final Activity activity2, ImageResizer imageResizer2, ImagePickerCache imagePickerCache) {
        this(activity2, imageResizer2, (Messages.ImageSelectionOptions) null, (Messages.VideoSelectionOptions) null, (Messages.Result<List<String>>) null, imagePickerCache, new PermissionManager() {
            public void askForPermission(String str, int i6) {
                C0092b.d(activity2, new String[]{str}, i6);
            }

            public boolean isPermissionGranted(String str) {
                if (c.a(activity2, str) == 0) {
                    return true;
                }
                return false;
            }

            public boolean needRequestCameraPermission() {
                return ImagePickerUtils.needRequestCameraPermission(activity2);
            }
        }, new FileUriResolver() {
            public void getFullImagePath(Uri uri, OnPathReadyListener onPathReadyListener) {
                String str;
                Activity activity = activity2;
                if (uri != null) {
                    str = uri.getPath();
                } else {
                    str = "";
                }
                MediaScannerConnection.scanFile(activity, new String[]{str}, (String[]) null, new d(onPathReadyListener));
            }

            public Uri resolveFileProviderUriForFile(String str, File file) {
                return f.getUriForFile(activity2, str, file);
            }
        }, new FileUtils(), Executors.newSingleThreadExecutor());
    }

    private File createTemporaryWritableFile(String str) {
        String uuid = UUID.randomUUID().toString();
        File cacheDir = this.activity.getCacheDir();
        try {
            cacheDir.mkdirs();
            return File.createTempFile(uuid, str, cacheDir);
        } catch (IOException e4) {
            throw new RuntimeException(e4);
        }
    }

    private File createTemporaryWritableImageFile() {
        return createTemporaryWritableFile(".jpg");
    }

    private File createTemporaryWritableVideoFile() {
        return createTemporaryWritableFile(".mp4");
    }

    private void finishWithAlreadyActiveError(Messages.Result<List<String>> result) {
        result.error(new Messages.FlutterError("already_active", "Image picker is already active", (Object) null));
    }

    private void finishWithError(String str, String str2) {
        Messages.Result<List<String>> result;
        synchronized (this.pendingCallStateLock) {
            try {
                PendingCallState pendingCallState2 = this.pendingCallState;
                if (pendingCallState2 != null) {
                    result = pendingCallState2.result;
                } else {
                    result = null;
                }
                this.pendingCallState = null;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (result == null) {
            this.cache.saveResult((ArrayList<String>) null, str, str2);
        } else {
            result.error(new Messages.FlutterError(str, str2, (Object) null));
        }
    }

    private void finishWithListSuccess(ArrayList<String> arrayList) {
        Messages.Result<List<String>> result;
        synchronized (this.pendingCallStateLock) {
            try {
                PendingCallState pendingCallState2 = this.pendingCallState;
                if (pendingCallState2 != null) {
                    result = pendingCallState2.result;
                } else {
                    result = null;
                }
                this.pendingCallState = null;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (result == null) {
            this.cache.saveResult(arrayList, (String) null, (String) null);
        } else {
            result.success(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public void finishWithSuccess(String str) {
        Messages.Result<List<String>> result;
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        synchronized (this.pendingCallStateLock) {
            try {
                PendingCallState pendingCallState2 = this.pendingCallState;
                if (pendingCallState2 != null) {
                    result = pendingCallState2.result;
                } else {
                    result = null;
                }
                this.pendingCallState = null;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (result != null) {
            result.success(arrayList);
        } else if (!arrayList.isEmpty()) {
            this.cache.saveResult(arrayList, (String) null, (String) null);
        }
    }

    private ArrayList<MediaPath> getPathsFromIntent(Intent intent, boolean z3) {
        String pathFromUri;
        String str;
        ArrayList<MediaPath> arrayList = new ArrayList<>();
        Uri data = intent.getData();
        if (data != null) {
            String pathFromUri2 = this.fileUtils.getPathFromUri(this.activity, data);
            if (pathFromUri2 == null) {
                return null;
            }
            arrayList.add(new MediaPath(pathFromUri2, (String) null));
            return arrayList;
        } else if (intent.getClipData() == null) {
            return null;
        } else {
            for (int i6 = 0; i6 < intent.getClipData().getItemCount(); i6++) {
                Uri uri = intent.getClipData().getItemAt(i6).getUri();
                if (uri == null || (pathFromUri = this.fileUtils.getPathFromUri(this.activity, uri)) == null) {
                    return null;
                }
                if (z3) {
                    str = this.activity.getContentResolver().getType(uri);
                } else {
                    str = null;
                }
                arrayList.add(new MediaPath(pathFromUri, str));
            }
            return arrayList;
        }
    }

    private String getResizedImagePath(String str, Messages.ImageSelectionOptions imageSelectionOptions) {
        return this.imageResizer.resizeImageIfNeeded(str, imageSelectionOptions.getMaxWidth(), imageSelectionOptions.getMaxHeight(), imageSelectionOptions.getQuality().intValue());
    }

    private void grantUriPermissions(Intent intent, Uri uri) {
        List<ResolveInfo> list;
        PackageManager packageManager = this.activity.getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            list = packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(65536));
        } else {
            list = queryIntentActivitiesPreApi33(packageManager, intent);
        }
        for (ResolveInfo resolveInfo : list) {
            this.activity.grantUriPermission(resolveInfo.activityInfo.packageName, uri, 3);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: handleCaptureImageResult */
    public void lambda$onActivityResult$3(int i6) {
        if (i6 == -1) {
            Uri uri = this.pendingCameraMediaUri;
            FileUriResolver fileUriResolver2 = this.fileUriResolver;
            if (uri == null) {
                uri = Uri.parse(this.cache.retrievePendingCameraMediaUriPath());
            }
            fileUriResolver2.getFullImagePath(uri, new c(this, 0));
            return;
        }
        finishWithSuccess((String) null);
    }

    /* access modifiers changed from: private */
    /* renamed from: handleCaptureVideoResult */
    public void lambda$onActivityResult$6(int i6) {
        if (i6 == -1) {
            Uri uri = this.pendingCameraMediaUri;
            FileUriResolver fileUriResolver2 = this.fileUriResolver;
            if (uri == null) {
                uri = Uri.parse(this.cache.retrievePendingCameraMediaUriPath());
            }
            fileUriResolver2.getFullImagePath(uri, new c(this, 1));
            return;
        }
        finishWithSuccess((String) null);
    }

    /* access modifiers changed from: private */
    /* renamed from: handleChooseImageResult */
    public void lambda$onActivityResult$0(int i6, Intent intent) {
        if (i6 != -1 || intent == null) {
            finishWithSuccess((String) null);
            return;
        }
        ArrayList<MediaPath> pathsFromIntent = getPathsFromIntent(intent, false);
        if (pathsFromIntent == null) {
            finishWithError("no_valid_image_uri", "Cannot find the selected image.");
        } else {
            handleMediaResult(pathsFromIntent);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: handleChooseMediaResult */
    public void lambda$onActivityResult$4(int i6, Intent intent) {
        if (i6 != -1 || intent == null) {
            finishWithSuccess((String) null);
            return;
        }
        ArrayList<MediaPath> pathsFromIntent = getPathsFromIntent(intent, true);
        if (pathsFromIntent == null) {
            finishWithError("no_valid_media_uri", "Cannot find the selected media.");
        } else {
            handleMediaResult(pathsFromIntent);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: handleChooseMultiImageResult */
    public void lambda$onActivityResult$1(int i6, Intent intent) {
        if (i6 != -1 || intent == null) {
            finishWithSuccess((String) null);
            return;
        }
        ArrayList<MediaPath> pathsFromIntent = getPathsFromIntent(intent, false);
        if (pathsFromIntent == null) {
            finishWithError("missing_valid_image_uri", "Cannot find at least one of the selected images.");
        } else {
            handleMediaResult(pathsFromIntent);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: handleChooseMultiVideoResult */
    public void lambda$onActivityResult$2(int i6, Intent intent) {
        if (i6 != -1 || intent == null) {
            finishWithSuccess((String) null);
            return;
        }
        ArrayList<MediaPath> pathsFromIntent = getPathsFromIntent(intent, false);
        if (pathsFromIntent == null) {
            finishWithError("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
        } else {
            handleMediaResult(pathsFromIntent);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: handleChooseVideoResult */
    public void lambda$onActivityResult$5(int i6, Intent intent) {
        if (i6 != -1 || intent == null) {
            finishWithSuccess((String) null);
            return;
        }
        ArrayList<MediaPath> pathsFromIntent = getPathsFromIntent(intent, false);
        if (pathsFromIntent == null || pathsFromIntent.size() < 1) {
            finishWithError("no_valid_video_uri", "Cannot find the selected video.");
        } else {
            finishWithSuccess(pathsFromIntent.get(0).path);
        }
    }

    private void handleMediaResult(ArrayList<MediaPath> arrayList) {
        Messages.ImageSelectionOptions imageSelectionOptions;
        synchronized (this.pendingCallStateLock) {
            try {
                PendingCallState pendingCallState2 = this.pendingCallState;
                if (pendingCallState2 != null) {
                    imageSelectionOptions = pendingCallState2.imageOptions;
                } else {
                    imageSelectionOptions = null;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int i6 = 0;
        if (imageSelectionOptions != null) {
            while (i6 < arrayList.size()) {
                MediaPath mediaPath = arrayList.get(i6);
                String str = mediaPath.path;
                String str2 = mediaPath.mimeType;
                if (str2 == null || !str2.startsWith("video/")) {
                    str = getResizedImagePath(mediaPath.path, imageSelectionOptions);
                }
                arrayList2.add(str);
                i6++;
            }
            finishWithListSuccess(arrayList2);
            return;
        }
        while (i6 < arrayList.size()) {
            arrayList2.add(arrayList.get(i6).path);
            i6++;
        }
        finishWithListSuccess(arrayList2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$handleCaptureImageResult$7(String str) {
        handleImageResult(str, true);
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [g.k, java.lang.Object] */
    private void launchMultiPickImageFromGalleryIntent(Boolean bool, int i6) {
        Intent intent;
        int i7;
        boolean z3 = true;
        if (bool.booleanValue()) {
            C2317c cVar = new C2317c(i6);
            Activity activity2 = this.activity;
            e eVar = e.f19640a;
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 33 && (i8 < 30 || SdkExtensions.getExtensionVersion(30) < 2)) {
                z3 = false;
            }
            if (z3) {
                i7 = MediaStore.getPickImagesMaxLimit();
            } else {
                i7 = Integer.MAX_VALUE;
            }
            d dVar = d.f19639a;
            h.f fVar = h.f.f19641a;
            ? obj = new Object();
            obj.f19517a = eVar;
            if (i8 >= 33 || (i8 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                int unused = MediaStore.getPickImagesMaxLimit();
            }
            obj.f19517a = fVar;
            obj.f19518b = i7;
            obj.f19519c = dVar;
            intent = cVar.a(activity2, obj);
        } else {
            intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        this.activity.startActivityForResult(intent, REQUEST_CODE_CHOOSE_MULTI_IMAGE_FROM_GALLERY);
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [g.k, java.lang.Object] */
    private void launchMultiPickVideoFromGalleryIntent(Boolean bool, int i6) {
        Intent intent;
        int i7;
        boolean z3 = true;
        if (bool.booleanValue()) {
            C2317c cVar = new C2317c(i6);
            Activity activity2 = this.activity;
            e eVar = e.f19640a;
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 33 && (i8 < 30 || SdkExtensions.getExtensionVersion(30) < 2)) {
                z3 = false;
            }
            if (z3) {
                i7 = MediaStore.getPickImagesMaxLimit();
            } else {
                i7 = Integer.MAX_VALUE;
            }
            d dVar = d.f19639a;
            g gVar = g.f19642a;
            ? obj = new Object();
            obj.f19517a = eVar;
            if (i8 >= 33 || (i8 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                int unused = MediaStore.getPickImagesMaxLimit();
            }
            obj.f19517a = gVar;
            obj.f19518b = i7;
            obj.f19519c = dVar;
            intent = cVar.a(activity2, obj);
        } else {
            intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("video/*");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        this.activity.startActivityForResult(intent, REQUEST_CODE_CHOOSE_MULTI_VIDEO_FROM_GALLERY);
    }

    /* JADX WARNING: type inference failed for: r9v0, types: [g.k, java.lang.Object] */
    private void launchPickImageFromGalleryIntent(Boolean bool) {
        Intent intent;
        int i6;
        if (bool.booleanValue()) {
            C0541c0 c0Var = new C0541c0(1);
            Activity activity2 = this.activity;
            e eVar = e.f19640a;
            int i7 = Build.VERSION.SDK_INT;
            boolean z3 = true;
            if (i7 < 33 && (i7 < 30 || SdkExtensions.getExtensionVersion(30) < 2)) {
                z3 = false;
            }
            if (z3) {
                i6 = MediaStore.getPickImagesMaxLimit();
            } else {
                i6 = Integer.MAX_VALUE;
            }
            d dVar = d.f19639a;
            h.f fVar = h.f.f19641a;
            ? obj = new Object();
            obj.f19517a = eVar;
            if (i7 >= 33 || (i7 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                int unused = MediaStore.getPickImagesMaxLimit();
            }
            obj.f19517a = fVar;
            obj.f19518b = i6;
            obj.f19519c = dVar;
            intent = c0Var.d(activity2, obj);
        } else {
            intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
        }
        this.activity.startActivityForResult(intent, REQUEST_CODE_CHOOSE_IMAGE_FROM_GALLERY);
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [g.k, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r8v2, types: [g.k, java.lang.Object] */
    private void launchPickMediaFromGalleryIntent(Messages.GeneralOptions generalOptions) {
        Intent intent;
        if (generalOptions.getUsePhotoPicker().booleanValue()) {
            boolean booleanValue = generalOptions.getAllowMultiple().booleanValue();
            d dVar = d.f19639a;
            e eVar = e.f19640a;
            int i6 = Integer.MAX_VALUE;
            if (booleanValue) {
                C2317c cVar = new C2317c(ImagePickerUtils.getLimitFromOption(generalOptions));
                Activity activity2 = this.activity;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 33 || (i7 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                    i6 = MediaStore.getPickImagesMaxLimit();
                }
                ? obj = new Object();
                obj.f19517a = eVar;
                if (i7 >= 33 || (i7 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                    int unused = MediaStore.getPickImagesMaxLimit();
                }
                obj.f19517a = eVar;
                obj.f19518b = i6;
                obj.f19519c = dVar;
                intent = cVar.a(activity2, obj);
            } else {
                C0541c0 c0Var = new C0541c0(1);
                Activity activity3 = this.activity;
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 33 || (i8 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                    i6 = MediaStore.getPickImagesMaxLimit();
                }
                ? obj2 = new Object();
                obj2.f19517a = eVar;
                if (i8 >= 33 || (i8 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                    int unused2 = MediaStore.getPickImagesMaxLimit();
                }
                obj2.f19517a = eVar;
                obj2.f19518b = i6;
                obj2.f19519c = dVar;
                intent = c0Var.d(activity3, obj2);
            }
        } else {
            Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
            intent2.setType("*/*");
            intent2.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", generalOptions.getAllowMultiple());
            intent = intent2;
        }
        this.activity.startActivityForResult(intent, REQUEST_CODE_CHOOSE_MEDIA_FROM_GALLERY);
    }

    /* JADX WARNING: type inference failed for: r9v0, types: [g.k, java.lang.Object] */
    private void launchPickVideoFromGalleryIntent(Boolean bool) {
        Intent intent;
        int i6;
        if (bool.booleanValue()) {
            C0541c0 c0Var = new C0541c0(1);
            Activity activity2 = this.activity;
            e eVar = e.f19640a;
            int i7 = Build.VERSION.SDK_INT;
            boolean z3 = true;
            if (i7 < 33 && (i7 < 30 || SdkExtensions.getExtensionVersion(30) < 2)) {
                z3 = false;
            }
            if (z3) {
                i6 = MediaStore.getPickImagesMaxLimit();
            } else {
                i6 = Integer.MAX_VALUE;
            }
            d dVar = d.f19639a;
            g gVar = g.f19642a;
            ? obj = new Object();
            obj.f19517a = eVar;
            if (i7 >= 33 || (i7 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                int unused = MediaStore.getPickImagesMaxLimit();
            }
            obj.f19517a = gVar;
            obj.f19518b = i6;
            obj.f19519c = dVar;
            intent = c0Var.d(activity2, obj);
        } else {
            intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("video/*");
        }
        this.activity.startActivityForResult(intent, REQUEST_CODE_CHOOSE_VIDEO_FROM_GALLERY);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:7|8|11|12) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0049, code lost:
        r0.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004c, code lost:
        finishWithError("no_available_camera", "No cameras available for taking pictures.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0053, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        r1.delete();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0048, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0044 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void launchTakeImageWithCameraIntent() {
        /*
            r4 = this;
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.media.action.IMAGE_CAPTURE"
            r0.<init>(r1)
            io.flutter.plugins.imagepicker.ImagePickerDelegate$CameraDevice r1 = r4.cameraDevice
            io.flutter.plugins.imagepicker.ImagePickerDelegate$CameraDevice r2 = io.flutter.plugins.imagepicker.ImagePickerDelegate.CameraDevice.FRONT
            if (r1 != r2) goto L_0x0010
            r4.useFrontCamera(r0)
        L_0x0010:
            java.io.File r1 = r4.createTemporaryWritableImageFile()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "file:"
            r2.<init>(r3)
            java.lang.String r3 = r1.getAbsolutePath()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.net.Uri r2 = android.net.Uri.parse(r2)
            r4.pendingCameraMediaUri = r2
            io.flutter.plugins.imagepicker.ImagePickerDelegate$FileUriResolver r2 = r4.fileUriResolver
            java.lang.String r3 = r4.fileProviderName
            android.net.Uri r2 = r2.resolveFileProviderUriForFile(r3, r1)
            java.lang.String r3 = "output"
            r0.putExtra(r3, r2)
            r4.grantUriPermissions(r0, r2)
            android.app.Activity r2 = r4.activity     // Catch:{ ActivityNotFoundException -> 0x0044 }
            r3 = 2343(0x927, float:3.283E-42)
            r2.startActivityForResult(r0, r3)     // Catch:{ ActivityNotFoundException -> 0x0044 }
            return
        L_0x0044:
            r1.delete()     // Catch:{ SecurityException -> 0x0048 }
            goto L_0x004c
        L_0x0048:
            r0 = move-exception
            r0.printStackTrace()
        L_0x004c:
            java.lang.String r0 = "no_available_camera"
            java.lang.String r1 = "No cameras available for taking pictures."
            r4.finishWithError(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.imagepicker.ImagePickerDelegate.launchTakeImageWithCameraIntent():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r1.delete();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006c, code lost:
        r0.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006f, code lost:
        finishWithError("no_available_camera", "No cameras available for taking pictures.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0076, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0067 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void launchTakeVideoWithCameraIntent() {
        /*
            r4 = this;
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.media.action.VIDEO_CAPTURE"
            r0.<init>(r1)
            java.lang.Object r1 = r4.pendingCallStateLock
            monitor-enter(r1)
            io.flutter.plugins.imagepicker.ImagePickerDelegate$PendingCallState r2 = r4.pendingCallState     // Catch:{ all -> 0x0011 }
            if (r2 == 0) goto L_0x0013
            io.flutter.plugins.imagepicker.Messages$VideoSelectionOptions r2 = r2.videoOptions     // Catch:{ all -> 0x0011 }
            goto L_0x0014
        L_0x0011:
            r0 = move-exception
            goto L_0x0077
        L_0x0013:
            r2 = 0
        L_0x0014:
            monitor-exit(r1)     // Catch:{ all -> 0x0011 }
            if (r2 == 0) goto L_0x002a
            java.lang.Long r1 = r2.getMaxDurationSeconds()
            if (r1 == 0) goto L_0x002a
            java.lang.Long r1 = r2.getMaxDurationSeconds()
            int r1 = r1.intValue()
            java.lang.String r2 = "android.intent.extra.durationLimit"
            r0.putExtra(r2, r1)
        L_0x002a:
            io.flutter.plugins.imagepicker.ImagePickerDelegate$CameraDevice r1 = r4.cameraDevice
            io.flutter.plugins.imagepicker.ImagePickerDelegate$CameraDevice r2 = io.flutter.plugins.imagepicker.ImagePickerDelegate.CameraDevice.FRONT
            if (r1 != r2) goto L_0x0033
            r4.useFrontCamera(r0)
        L_0x0033:
            java.io.File r1 = r4.createTemporaryWritableVideoFile()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "file:"
            r2.<init>(r3)
            java.lang.String r3 = r1.getAbsolutePath()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.net.Uri r2 = android.net.Uri.parse(r2)
            r4.pendingCameraMediaUri = r2
            io.flutter.plugins.imagepicker.ImagePickerDelegate$FileUriResolver r2 = r4.fileUriResolver
            java.lang.String r3 = r4.fileProviderName
            android.net.Uri r2 = r2.resolveFileProviderUriForFile(r3, r1)
            java.lang.String r3 = "output"
            r0.putExtra(r3, r2)
            r4.grantUriPermissions(r0, r2)
            android.app.Activity r2 = r4.activity     // Catch:{ ActivityNotFoundException -> 0x0067 }
            r3 = 2353(0x931, float:3.297E-42)
            r2.startActivityForResult(r0, r3)     // Catch:{ ActivityNotFoundException -> 0x0067 }
            return
        L_0x0067:
            r1.delete()     // Catch:{ SecurityException -> 0x006b }
            goto L_0x006f
        L_0x006b:
            r0 = move-exception
            r0.printStackTrace()
        L_0x006f:
            java.lang.String r0 = "no_available_camera"
            java.lang.String r1 = "No cameras available for taking pictures."
            r4.finishWithError(r0, r1)
            return
        L_0x0077:
            monitor-exit(r1)     // Catch:{ all -> 0x0011 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.imagepicker.ImagePickerDelegate.launchTakeVideoWithCameraIntent():void");
    }

    private boolean needRequestCameraPermission() {
        PermissionManager permissionManager2 = this.permissionManager;
        if (permissionManager2 == null) {
            return false;
        }
        return permissionManager2.needRequestCameraPermission();
    }

    private static List<ResolveInfo> queryIntentActivitiesPreApi33(PackageManager packageManager, Intent intent) {
        return packageManager.queryIntentActivities(intent, 65536);
    }

    private boolean setPendingOptionsAndResult(Messages.ImageSelectionOptions imageSelectionOptions, Messages.VideoSelectionOptions videoSelectionOptions, Messages.Result<List<String>> result) {
        synchronized (this.pendingCallStateLock) {
            try {
                if (this.pendingCallState != null) {
                    return false;
                }
                this.pendingCallState = new PendingCallState(imageSelectionOptions, videoSelectionOptions, result);
                this.cache.clear();
                return true;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    private void useFrontCamera(Intent intent) {
        intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
        if (Build.VERSION.SDK_INT >= 26) {
            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
        }
    }

    public void chooseImageFromGallery(Messages.ImageSelectionOptions imageSelectionOptions, boolean z3, Messages.Result<List<String>> result) {
        if (!setPendingOptionsAndResult(imageSelectionOptions, (Messages.VideoSelectionOptions) null, result)) {
            finishWithAlreadyActiveError(result);
        } else {
            launchPickImageFromGalleryIntent(Boolean.valueOf(z3));
        }
    }

    public void chooseMediaFromGallery(Messages.MediaSelectionOptions mediaSelectionOptions, Messages.GeneralOptions generalOptions, Messages.Result<List<String>> result) {
        if (!setPendingOptionsAndResult(mediaSelectionOptions.getImageSelectionOptions(), (Messages.VideoSelectionOptions) null, result)) {
            finishWithAlreadyActiveError(result);
        } else {
            launchPickMediaFromGalleryIntent(generalOptions);
        }
    }

    public void chooseMultiImageFromGallery(Messages.ImageSelectionOptions imageSelectionOptions, boolean z3, int i6, Messages.Result<List<String>> result) {
        if (!setPendingOptionsAndResult(imageSelectionOptions, (Messages.VideoSelectionOptions) null, result)) {
            finishWithAlreadyActiveError(result);
        } else {
            launchMultiPickImageFromGalleryIntent(Boolean.valueOf(z3), i6);
        }
    }

    public void chooseMultiVideoFromGallery(Messages.VideoSelectionOptions videoSelectionOptions, boolean z3, int i6, Messages.Result<List<String>> result) {
        if (!setPendingOptionsAndResult((Messages.ImageSelectionOptions) null, videoSelectionOptions, result)) {
            finishWithAlreadyActiveError(result);
        } else {
            launchMultiPickVideoFromGalleryIntent(Boolean.valueOf(z3), i6);
        }
    }

    public void chooseVideoFromGallery(Messages.VideoSelectionOptions videoSelectionOptions, boolean z3, Messages.Result<List<String>> result) {
        if (!setPendingOptionsAndResult((Messages.ImageSelectionOptions) null, videoSelectionOptions, result)) {
            finishWithAlreadyActiveError(result);
        } else {
            launchPickVideoFromGalleryIntent(Boolean.valueOf(z3));
        }
    }

    public void handleImageResult(String str, boolean z3) {
        Messages.ImageSelectionOptions imageSelectionOptions;
        synchronized (this.pendingCallStateLock) {
            try {
                PendingCallState pendingCallState2 = this.pendingCallState;
                if (pendingCallState2 != null) {
                    imageSelectionOptions = pendingCallState2.imageOptions;
                } else {
                    imageSelectionOptions = null;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (imageSelectionOptions != null) {
            String resizedImagePath = getResizedImagePath(str, imageSelectionOptions);
            if (resizedImagePath != null && !resizedImagePath.equals(str) && z3) {
                new File(str).delete();
            }
            finishWithSuccess(resizedImagePath);
            return;
        }
        finishWithSuccess(str);
    }

    public boolean onActivityResult(int i6, int i7, Intent intent) {
        Runnable runnable;
        if (i6 == REQUEST_CODE_CHOOSE_IMAGE_FROM_GALLERY) {
            runnable = new a(this, i7, intent, 0);
        } else if (i6 == REQUEST_CODE_TAKE_IMAGE_WITH_CAMERA) {
            runnable = new b(this, i7, 0);
        } else if (i6 == REQUEST_CODE_CHOOSE_VIDEO_FROM_GALLERY) {
            runnable = new a(this, i7, intent, 4);
        } else if (i6 != REQUEST_CODE_TAKE_VIDEO_WITH_CAMERA) {
            switch (i6) {
                case REQUEST_CODE_CHOOSE_MULTI_IMAGE_FROM_GALLERY /*2346*/:
                    runnable = new a(this, i7, intent, 1);
                    break;
                case REQUEST_CODE_CHOOSE_MEDIA_FROM_GALLERY /*2347*/:
                    runnable = new a(this, i7, intent, 3);
                    break;
                case REQUEST_CODE_CHOOSE_MULTI_VIDEO_FROM_GALLERY /*2348*/:
                    runnable = new a(this, i7, intent, 2);
                    break;
                default:
                    return false;
            }
        } else {
            runnable = new b(this, i7, 1);
        }
        this.executor.execute(runnable);
        return true;
    }

    public boolean onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        boolean z3;
        if (iArr.length <= 0 || iArr[0] != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (i6 != REQUEST_CAMERA_IMAGE_PERMISSION) {
            if (i6 != REQUEST_CAMERA_VIDEO_PERMISSION) {
                return false;
            }
            if (z3) {
                launchTakeVideoWithCameraIntent();
            }
        } else if (z3) {
            launchTakeImageWithCameraIntent();
        }
        if (!z3 && (i6 == REQUEST_CAMERA_IMAGE_PERMISSION || i6 == REQUEST_CAMERA_VIDEO_PERMISSION)) {
            finishWithError("camera_access_denied", "The user did not allow camera access.");
        }
        return true;
    }

    public Messages.CacheRetrievalResult retrieveLostImage() {
        int i6;
        Map<String, Object> cacheMap = this.cache.getCacheMap();
        if (cacheMap.isEmpty()) {
            return null;
        }
        Messages.CacheRetrievalResult.Builder builder = new Messages.CacheRetrievalResult.Builder();
        Messages.CacheRetrievalType cacheRetrievalType = (Messages.CacheRetrievalType) cacheMap.get("type");
        if (cacheRetrievalType != null) {
            builder.setType(cacheRetrievalType);
        }
        builder.setError((Messages.CacheRetrievalError) cacheMap.get("error"));
        ArrayList arrayList = (ArrayList) cacheMap.get("pathList");
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Double d6 = (Double) cacheMap.get("maxWidth");
                Double d7 = (Double) cacheMap.get("maxHeight");
                Integer num = (Integer) cacheMap.get("imageQuality");
                if (num == null) {
                    i6 = 100;
                } else {
                    i6 = num.intValue();
                }
                arrayList2.add(this.imageResizer.resizeImageIfNeeded(str, d6, d7, i6));
            }
            builder.setPaths(arrayList2);
        }
        this.cache.clear();
        return builder.build();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x000e, code lost:
        r0 = r3.cache;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0010, code lost:
        if (r1 == null) goto L_0x0015;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0012, code lost:
        r2 = io.flutter.plugins.imagepicker.ImagePickerCache.CacheType.IMAGE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0015, code lost:
        r2 = io.flutter.plugins.imagepicker.ImagePickerCache.CacheType.VIDEO;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0017, code lost:
        r0.saveType(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001a, code lost:
        if (r1 == null) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x001c, code lost:
        r3.cache.saveDimensionWithOutputOptions(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0021, code lost:
        r0 = r3.pendingCameraMediaUri;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0023, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0025, code lost:
        r3.cache.savePendingCameraMediaUriPath(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void saveStateBeforeResult() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.pendingCallStateLock
            monitor-enter(r0)
            io.flutter.plugins.imagepicker.ImagePickerDelegate$PendingCallState r1 = r3.pendingCallState     // Catch:{ all -> 0x0009 }
            if (r1 != 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return
        L_0x0009:
            r1 = move-exception
            goto L_0x002b
        L_0x000b:
            io.flutter.plugins.imagepicker.Messages$ImageSelectionOptions r1 = r1.imageOptions     // Catch:{ all -> 0x0009 }
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            io.flutter.plugins.imagepicker.ImagePickerCache r0 = r3.cache
            if (r1 == 0) goto L_0x0015
            io.flutter.plugins.imagepicker.ImagePickerCache$CacheType r2 = io.flutter.plugins.imagepicker.ImagePickerCache.CacheType.IMAGE
            goto L_0x0017
        L_0x0015:
            io.flutter.plugins.imagepicker.ImagePickerCache$CacheType r2 = io.flutter.plugins.imagepicker.ImagePickerCache.CacheType.VIDEO
        L_0x0017:
            r0.saveType(r2)
            if (r1 == 0) goto L_0x0021
            io.flutter.plugins.imagepicker.ImagePickerCache r0 = r3.cache
            r0.saveDimensionWithOutputOptions(r1)
        L_0x0021:
            android.net.Uri r0 = r3.pendingCameraMediaUri
            if (r0 == 0) goto L_0x002a
            io.flutter.plugins.imagepicker.ImagePickerCache r1 = r3.cache
            r1.savePendingCameraMediaUriPath(r0)
        L_0x002a:
            return
        L_0x002b:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.imagepicker.ImagePickerDelegate.saveStateBeforeResult():void");
    }

    public void setCameraDevice(CameraDevice cameraDevice2) {
        this.cameraDevice = cameraDevice2;
    }

    public void takeImageWithCamera(Messages.ImageSelectionOptions imageSelectionOptions, Messages.Result<List<String>> result) {
        if (!setPendingOptionsAndResult(imageSelectionOptions, (Messages.VideoSelectionOptions) null, result)) {
            finishWithAlreadyActiveError(result);
        } else if (!needRequestCameraPermission() || this.permissionManager.isPermissionGranted("android.permission.CAMERA")) {
            launchTakeImageWithCameraIntent();
        } else {
            this.permissionManager.askForPermission("android.permission.CAMERA", REQUEST_CAMERA_IMAGE_PERMISSION);
        }
    }

    public void takeVideoWithCamera(Messages.VideoSelectionOptions videoSelectionOptions, Messages.Result<List<String>> result) {
        if (!setPendingOptionsAndResult((Messages.ImageSelectionOptions) null, videoSelectionOptions, result)) {
            finishWithAlreadyActiveError(result);
        } else if (!needRequestCameraPermission() || this.permissionManager.isPermissionGranted("android.permission.CAMERA")) {
            launchTakeVideoWithCameraIntent();
        } else {
            this.permissionManager.askForPermission("android.permission.CAMERA", REQUEST_CAMERA_VIDEO_PERMISSION);
        }
    }

    public ImagePickerDelegate(Activity activity2, ImageResizer imageResizer2, Messages.ImageSelectionOptions imageSelectionOptions, Messages.VideoSelectionOptions videoSelectionOptions, Messages.Result<List<String>> result, ImagePickerCache imagePickerCache, PermissionManager permissionManager2, FileUriResolver fileUriResolver2, FileUtils fileUtils2, ExecutorService executorService) {
        this.pendingCallStateLock = new Object();
        this.activity = activity2;
        this.imageResizer = imageResizer2;
        this.fileProviderName = activity2.getPackageName() + ".flutter.image_provider";
        if (result != null) {
            this.pendingCallState = new PendingCallState(imageSelectionOptions, videoSelectionOptions, result);
        }
        this.permissionManager = permissionManager2;
        this.fileUriResolver = fileUriResolver2;
        this.fileUtils = fileUtils2;
        this.cache = imagePickerCache;
        this.executor = executorService;
    }
}
