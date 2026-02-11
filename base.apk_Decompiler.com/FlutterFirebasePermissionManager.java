package io.flutter.plugins.firebase.messaging;

import C.C0092b;
import android.app.Activity;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;

class FlutterFirebasePermissionManager implements PluginRegistry.RequestPermissionsResultListener {
    private final int permissionCode = 240;
    private boolean requestInProgress = false;
    private RequestPermissionsSuccessCallback successCallback;

    @FunctionalInterface
    public interface RequestPermissionsSuccessCallback {
        void onSuccess(int i6);
    }

    public boolean onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        RequestPermissionsSuccessCallback requestPermissionsSuccessCallback;
        int i7 = 0;
        if (!this.requestInProgress || i6 != 240 || (requestPermissionsSuccessCallback = this.successCallback) == null) {
            return false;
        }
        this.requestInProgress = false;
        if (iArr.length > 0 && iArr[0] == 0) {
            i7 = 1;
        }
        requestPermissionsSuccessCallback.onSuccess(i7);
        return true;
    }

    public void requestPermissions(Activity activity, RequestPermissionsSuccessCallback requestPermissionsSuccessCallback, ErrorCallback errorCallback) {
        if (this.requestInProgress) {
            errorCallback.onError("A request for permissions is already running, please wait for it to finish before doing another request.");
        } else if (activity == null) {
            errorCallback.onError("Unable to detect current Android Activity.");
        } else {
            this.successCallback = requestPermissionsSuccessCallback;
            ArrayList arrayList = new ArrayList();
            arrayList.add("android.permission.POST_NOTIFICATIONS");
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            if (!this.requestInProgress) {
                C0092b.d(activity, strArr, 240);
                this.requestInProgress = true;
            }
        }
    }
}
