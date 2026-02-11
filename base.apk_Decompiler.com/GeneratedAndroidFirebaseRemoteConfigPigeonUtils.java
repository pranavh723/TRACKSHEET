package io.flutter.plugins.firebase.firebaseremoteconfig;

import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n5.h;
import s5.a;
import s5.b;
import s5.c;

final class GeneratedAndroidFirebaseRemoteConfigPigeonUtils {
    public static final GeneratedAndroidFirebaseRemoteConfigPigeonUtils INSTANCE = new GeneratedAndroidFirebaseRemoteConfigPigeonUtils();

    private GeneratedAndroidFirebaseRemoteConfigPigeonUtils() {
    }

    public final boolean deepEquals(Object obj, Object obj2) {
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            return Arrays.equals((double[]) obj, (double[]) obj2);
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) obj2;
            if (objArr.length == objArr2.length) {
                a aVar = new a(0, objArr.length - 1, 1);
                if (!(aVar instanceof Collection) || !((Collection) aVar).isEmpty()) {
                    Iterator it = aVar.iterator();
                    while (((b) it).f21424t) {
                        int a6 = ((b) it).a();
                        if (!INSTANCE.deepEquals(objArr[a6], objArr2[a6])) {
                        }
                    }
                }
            }
            return false;
        } else if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() == list2.size()) {
                c t4 = android.support.v4.media.session.b.t((Collection) obj);
                if (!(t4 instanceof Collection) || !((Collection) t4).isEmpty()) {
                    Iterator it2 = t4.iterator();
                    while (((b) it2).f21424t) {
                        int a7 = ((b) it2).a();
                        if (!INSTANCE.deepEquals(list.get(a7), list2.get(a7))) {
                        }
                    }
                }
            }
            return false;
        } else if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
            return h.a(obj, obj2);
        } else {
            Map map = (Map) obj;
            Map map2 = (Map) obj2;
            if (map.size() == map2.size()) {
                if (!map.isEmpty()) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (map2.containsKey(entry.getKey())) {
                            if (!INSTANCE.deepEquals(entry.getValue(), map2.get(entry.getKey()))) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final List<Object> wrapError(Throwable th) {
        h.e(Constants.EXCEPTION, th);
        if (th instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) th;
            return android.support.v4.media.session.b.z(flutterError.getCode(), flutterError.getMessage(), flutterError.getDetails());
        }
        String simpleName = th.getClass().getSimpleName();
        String th2 = th.toString();
        Throwable cause = th.getCause();
        String stackTraceString = Log.getStackTraceString(th);
        return android.support.v4.media.session.b.z(simpleName, th2, "Cause: " + cause + ", Stacktrace: " + stackTraceString);
    }

    public final List<Object> wrapResult(Object obj) {
        return android.support.v4.media.session.b.y(obj);
    }
}
