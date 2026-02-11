package io.flutter.plugins.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.datastore.preferences.protobuf.b0;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.s;
import com.google.firebase.messaging.t;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import s.C2631c;
import s.e;
import s.j;

class FlutterFirebaseMessagingUtils {
    static final String EXTRA_REMOTE_MESSAGE = "notification";
    static final String IS_AUTO_INIT_ENABLED = "isAutoInitEnabled";
    static final int JOB_ID = 2020;
    private static final String KEY_COLLAPSE_KEY = "collapseKey";
    private static final String KEY_DATA = "data";
    private static final String KEY_FROM = "from";
    private static final String KEY_MESSAGE_ID = "messageId";
    private static final String KEY_MESSAGE_TYPE = "messageType";
    private static final String KEY_SENT_TIME = "sentTime";
    private static final String KEY_TO = "to";
    private static final String KEY_TTL = "ttl";
    static final String SHARED_PREFERENCES_KEY = "io.flutter.firebase.messaging.callback";

    public static FirebaseMessaging getFirebaseMessagingForArguments(Map<String, Object> map) {
        return FirebaseMessaging.c();
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [s.e, s.j] */
    public static t getRemoteMessageForArguments(Map<String, Object> map) {
        Object obj = map.get(Constants.MESSAGE);
        Objects.requireNonNull(obj);
        Map map2 = (Map) obj;
        Object obj2 = map2.get(KEY_TO);
        Objects.requireNonNull(obj2);
        String str = (String) obj2;
        Bundle bundle = new Bundle();
        ? jVar = new j(0);
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("google.to", str);
            String str2 = (String) map2.get(KEY_COLLAPSE_KEY);
            String str3 = (String) map2.get(KEY_MESSAGE_ID);
            String str4 = (String) map2.get(KEY_MESSAGE_TYPE);
            Integer num = (Integer) map2.get(KEY_TTL);
            Map map3 = (Map) map2.get(KEY_DATA);
            if (str2 != null) {
                bundle.putString("collapse_key", str2);
            }
            if (str4 != null) {
                bundle.putString("message_type", str4);
            }
            if (str3 != null) {
                bundle.putString("google.message_id", str3);
            }
            if (num != null) {
                bundle.putString("google.ttl", String.valueOf(num.intValue()));
            }
            if (map3 != null) {
                jVar.clear();
                jVar.putAll(map3);
            }
            Bundle bundle2 = new Bundle();
            Iterator it = ((b0) jVar.entrySet()).iterator();
            while (true) {
                C2631c cVar = (C2631c) it;
                if (cVar.hasNext()) {
                    cVar.next();
                    Map.Entry entry = cVar;
                    bundle2.putString((String) entry.getKey(), (String) entry.getValue());
                } else {
                    bundle2.putAll(bundle);
                    bundle.remove(KEY_FROM);
                    return new t(bundle2);
                }
            }
        } else {
            throw new IllegalArgumentException("Invalid to: ".concat(str));
        }
    }

    public static Map<String, Object> getRemoteMessageNotificationForArguments(Map<String, Object> map) {
        Object obj = map.get(Constants.MESSAGE);
        Objects.requireNonNull(obj);
        Map map2 = (Map) obj;
        if (map2.get(EXTRA_REMOTE_MESSAGE) == null) {
            return null;
        }
        return (Map) map2.get(EXTRA_REMOTE_MESSAGE);
    }

    public static boolean isApplicationForeground(Context context) {
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if ((keyguardManager != null && keyguardManager.isKeyguardLocked()) || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return false;
        }
        String packageName = context.getPackageName();
        for (ActivityManager.RunningAppProcessInfo next : runningAppProcesses) {
            if (next.importance == 100 && next.processName.equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    private static Map<String, Object> remoteMessageNotificationToMap(s sVar) {
        Uri uri;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        String str = sVar.f18886a;
        if (str != null) {
            hashMap.put("title", str);
        }
        String str2 = sVar.f18887b;
        if (str2 != null) {
            hashMap.put("titleLocKey", str2);
        }
        String[] strArr = sVar.f18888c;
        if (strArr != null) {
            hashMap.put("titleLocArgs", Arrays.asList(strArr));
        }
        String str3 = sVar.f18889d;
        if (str3 != null) {
            hashMap.put("body", str3);
        }
        String str4 = sVar.f18890e;
        if (str4 != null) {
            hashMap.put("bodyLocKey", str4);
        }
        String[] strArr2 = sVar.f18891f;
        if (strArr2 != null) {
            hashMap.put("bodyLocArgs", Arrays.asList(strArr2));
        }
        String str5 = sVar.f18897m;
        if (str5 != null) {
            hashMap2.put("channelId", str5);
        }
        String str6 = sVar.f18896l;
        if (str6 != null) {
            hashMap2.put("clickAction", str6);
        }
        String str7 = sVar.f18895k;
        if (str7 != null) {
            hashMap2.put("color", str7);
        }
        String str8 = sVar.f18892g;
        if (str8 != null) {
            hashMap2.put("smallIcon", str8);
        }
        Uri uri2 = null;
        String str9 = sVar.f18893h;
        if (str9 != null) {
            uri = Uri.parse(str9);
        } else {
            uri = null;
        }
        if (uri != null) {
            if (str9 != null) {
                uri2 = Uri.parse(str9);
            }
            hashMap2.put("imageUrl", uri2.toString());
        }
        Uri uri3 = sVar.f18898n;
        if (uri3 != null) {
            hashMap2.put("link", uri3.toString());
        }
        Integer num = sVar.f18902r;
        if (num != null) {
            hashMap2.put("count", num);
        }
        Integer num2 = sVar.f18900p;
        if (num2 != null) {
            hashMap2.put("priority", num2);
        }
        String str10 = sVar.f18894i;
        if (str10 != null) {
            hashMap2.put("sound", str10);
        }
        String str11 = sVar.f18899o;
        if (str11 != null) {
            hashMap2.put("ticker", str11);
        }
        Integer num3 = sVar.f18901q;
        if (num3 != null) {
            hashMap2.put("visibility", num3);
        }
        String str12 = sVar.j;
        if (str12 != null) {
            hashMap2.put("tag", str12);
        }
        hashMap.put("android", hashMap2);
        return hashMap;
    }

    public static Map<String, Object> remoteMessageToMap(t tVar) {
        int i6;
        long j;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (tVar.f18903r.getString("collapse_key") != null) {
            hashMap.put(KEY_COLLAPSE_KEY, tVar.f18903r.getString("collapse_key"));
        }
        if (tVar.f18903r.getString(KEY_FROM) != null) {
            hashMap.put(KEY_FROM, tVar.f18903r.getString(KEY_FROM));
        }
        if (tVar.f18903r.getString("google.to") != null) {
            hashMap.put(KEY_TO, tVar.f18903r.getString("google.to"));
        }
        if (tVar.c() != null) {
            hashMap.put(KEY_MESSAGE_ID, tVar.c());
        }
        if (tVar.f18903r.getString("message_type") != null) {
            hashMap.put(KEY_MESSAGE_TYPE, tVar.f18903r.getString("message_type"));
        }
        if (!((j) tVar.b()).isEmpty()) {
            for (Map.Entry entry : ((e) tVar.b()).entrySet()) {
                hashMap2.put((String) entry.getKey(), entry.getValue());
            }
        }
        hashMap.put(KEY_DATA, hashMap2);
        Bundle bundle = tVar.f18903r;
        Object obj = bundle.get("google.ttl");
        if (obj instanceof Integer) {
            i6 = ((Integer) obj).intValue();
        } else {
            if (obj instanceof String) {
                try {
                    i6 = Integer.parseInt((String) obj);
                } catch (NumberFormatException unused) {
                    Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                }
            }
            i6 = 0;
        }
        hashMap.put(KEY_TTL, Integer.valueOf(i6));
        Object obj2 = bundle.get("google.sent_time");
        if (obj2 instanceof Long) {
            j = ((Long) obj2).longValue();
        } else {
            if (obj2 instanceof String) {
                try {
                    j = Long.parseLong((String) obj2);
                } catch (NumberFormatException unused2) {
                    Log.w("FirebaseMessaging", "Invalid sent time: " + obj2);
                }
            }
            j = 0;
        }
        hashMap.put(KEY_SENT_TIME, Long.valueOf(j));
        if (tVar.f() != null) {
            hashMap.put(EXTRA_REMOTE_MESSAGE, remoteMessageNotificationToMap(tVar.f()));
        }
        return hashMap;
    }
}
