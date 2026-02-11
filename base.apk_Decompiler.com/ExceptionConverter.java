package io.flutter.plugins.firebase.firestore.utils;

import N3.J;
import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreException;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ExceptionConverter {
    public static Map<String, String> createDetails(Exception exc) {
        FlutterFirebaseFirestoreException flutterFirebaseFirestoreException;
        Throwable th;
        HashMap hashMap = new HashMap();
        if (exc != null) {
            if (exc instanceof J) {
                flutterFirebaseFirestoreException = new FlutterFirebaseFirestoreException((J) exc, exc.getCause());
            } else if (exc.getCause() == null || !(exc.getCause() instanceof J)) {
                flutterFirebaseFirestoreException = null;
            } else {
                J j = (J) exc.getCause();
                if (exc.getCause().getCause() != null) {
                    th = exc.getCause().getCause();
                } else {
                    th = exc.getCause();
                }
                flutterFirebaseFirestoreException = new FlutterFirebaseFirestoreException(j, th);
            }
            if (flutterFirebaseFirestoreException != null) {
                hashMap.put("code", flutterFirebaseFirestoreException.getCode());
                hashMap.put(Constants.MESSAGE, flutterFirebaseFirestoreException.getMessage());
            }
            if (hashMap.containsKey("code")) {
                String str = (String) hashMap.get("code");
                Objects.requireNonNull(str);
                if (str.equals("unknown")) {
                    Log.e("FLTFirebaseFirestore", "An unknown error occurred", exc);
                }
            }
        }
        return hashMap;
    }

    public static void sendErrorToFlutter(GeneratedAndroidFirebaseFirestore.Result result, Exception exc) {
        String str;
        Map<String, String> createDetails = createDetails(exc);
        if (exc != null) {
            str = exc.getMessage();
        } else {
            str = null;
        }
        result.error(new GeneratedAndroidFirebaseFirestore.FlutterError(FlutterFirebaseFirestorePlugin.DEFAULT_ERROR_CODE, str, createDetails));
    }
}
