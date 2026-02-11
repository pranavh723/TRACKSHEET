package io.flutter.plugins.firebase.messaging;

import C.T;
import G2.i;
import G2.j;
import G2.r;
import P5.d;
import Q3.C0364b;
import W5.b;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import androidx.lifecycle.D;
import androidx.lifecycle.F;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.k;
import com.google.firebase.messaging.t;
import f3.C2274g;
import io.flutter.embedding.engine.FlutterShellArgs;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executors;

public class FlutterFirebaseMessagingPlugin implements FlutterFirebasePlugin, MethodChannel.MethodCallHandler, PluginRegistry.NewIntentListener, FlutterPlugin, ActivityAware {
    private MethodChannel channel;
    private final HashMap<String, Boolean> consumedInitialMessages = new HashMap<>();
    private t initialMessage;
    private Map<String, Object> initialMessageNotification;
    private final D liveDataRemoteMessage = FlutterFirebaseRemoteMessageLiveData.getInstance();
    private final D liveDataToken = FlutterFirebaseTokenLiveData.getInstance();
    private Activity mainActivity;
    FlutterFirebasePermissionManager permissionManager;
    private F remoteMessageObserver;
    private F tokenObserver;

    private Boolean checkPermissions() {
        boolean z3;
        if (ContextHolder.getApplicationContext().checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        return Boolean.valueOf(z3);
    }

    private i deleteToken() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new f(jVar, 1));
        return jVar.f2110a;
    }

    private Map<String, Object> getExceptionDetails(Exception exc) {
        HashMap hashMap = new HashMap();
        hashMap.put("code", "unknown");
        if (exc != null) {
            hashMap.put(Constants.MESSAGE, exc.getMessage());
            return hashMap;
        }
        hashMap.put(Constants.MESSAGE, "An unknown error has occurred.");
        return hashMap;
    }

    private i getInitialMessage() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new g(this, jVar, 3));
        return jVar.f2110a;
    }

    private i getPermissions() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new g(this, jVar, 2));
        return jVar.f2110a;
    }

    private i getToken() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new g(this, jVar, 1));
        return jVar.f2110a;
    }

    private void initInstance(BinaryMessenger binaryMessenger) {
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "plugins.flutter.io/firebase_messaging");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.permissionManager = new FlutterFirebasePermissionManager();
        h hVar = new h(this, 0);
        this.remoteMessageObserver = hVar;
        this.tokenObserver = new h(this, 1);
        this.liveDataRemoteMessage.observeForever(hVar);
        this.liveDataToken.observeForever(this.tokenObserver);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_messaging", this);
    }

    /* access modifiers changed from: private */
    public static void lambda$deleteToken$2(j jVar) {
        r rVar;
        try {
            FirebaseMessaging c2 = FirebaseMessaging.c();
            if (c2.f() == null) {
                rVar = b.p((Object) null);
            } else {
                j jVar2 = new j();
                Executors.newSingleThreadExecutor(new Q1.b("Firebase-Messaging-Network-Io", 1)).execute(new k(c2, jVar2, 1));
                rVar = jVar2.f2110a;
            }
            b.e(rVar);
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$getInitialMessage$9(j jVar) {
        Map<String, Object> map;
        try {
            t tVar = this.initialMessage;
            if (tVar != null) {
                Map<String, Object> remoteMessageToMap = FlutterFirebaseMessagingUtils.remoteMessageToMap(tVar);
                Map<String, Object> map2 = this.initialMessageNotification;
                if (map2 != null) {
                    remoteMessageToMap.put("notification", map2);
                }
                jVar.b(remoteMessageToMap);
                this.initialMessage = null;
                this.initialMessageNotification = null;
                return;
            }
            Activity activity = this.mainActivity;
            if (activity == null) {
                jVar.b((Object) null);
                return;
            }
            Intent intent = activity.getIntent();
            if (intent != null) {
                if (intent.getExtras() != null) {
                    String string = intent.getExtras().getString("google.message_id");
                    if (string == null) {
                        string = intent.getExtras().getString("message_id");
                    }
                    if (string != null) {
                        if (this.consumedInitialMessages.get(string) == null) {
                            t tVar2 = FlutterFirebaseMessagingReceiver.notifications.get(string);
                            if (tVar2 == null) {
                                Map<String, Object> firebaseMessageMap = FlutterFirebaseMessagingStore.getInstance().getFirebaseMessageMap(string);
                                if (firebaseMessageMap != null) {
                                    tVar2 = FlutterFirebaseMessagingUtils.getRemoteMessageForArguments(firebaseMessageMap);
                                    if (firebaseMessageMap.get("notification") != null) {
                                        map = uncheckedCastToMap(firebaseMessageMap.get("notification"));
                                        FlutterFirebaseMessagingStore.getInstance().removeFirebaseMessage(string);
                                    }
                                }
                                map = null;
                                FlutterFirebaseMessagingStore.getInstance().removeFirebaseMessage(string);
                            } else {
                                map = null;
                            }
                            if (tVar2 == null) {
                                jVar.b((Object) null);
                                return;
                            }
                            this.consumedInitialMessages.put(string, Boolean.TRUE);
                            Map<String, Object> remoteMessageToMap2 = FlutterFirebaseMessagingUtils.remoteMessageToMap(tVar2);
                            if (tVar2.f() == null && map != null) {
                                remoteMessageToMap2.put("notification", map);
                            }
                            jVar.b(remoteMessageToMap2);
                            return;
                        }
                    }
                    jVar.b((Object) null);
                    return;
                }
            }
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public void lambda$getPermissions$13(j jVar) {
        boolean z3;
        try {
            HashMap hashMap = new HashMap();
            if (Build.VERSION.SDK_INT >= 33) {
                z3 = checkPermissions().booleanValue();
            } else {
                z3 = new T(this.mainActivity).f1569b.areNotificationsEnabled();
            }
            hashMap.put("authorizationStatus", Integer.valueOf(z3 ? 1 : 0));
            jVar.b(hashMap);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$getPluginConstantsForFirebaseApp$15(C2274g gVar, j jVar) {
        try {
            HashMap hashMap = new HashMap();
            gVar.a();
            if (gVar.f19464b.equals("[DEFAULT]")) {
                hashMap.put("AUTO_INIT_ENABLED", Boolean.valueOf(FirebaseMessaging.c().f18829e.i()));
            }
            jVar.b(hashMap);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public void lambda$getToken$3(j jVar) {
        try {
            FirebaseMessaging c2 = FirebaseMessaging.c();
            c2.getClass();
            j jVar2 = new j();
            c2.f18830f.execute(new k(c2, jVar2, 0));
            jVar.b(new HashMap<String, Object>((String) b.e(jVar2.f2110a)) {
                final /* synthetic */ String val$token;

                {
                    this.val$token = r2;
                    put("token", r2);
                }
            });
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initInstance$0(t tVar) {
        this.channel.invokeMethod("Messaging#onMessage", FlutterFirebaseMessagingUtils.remoteMessageToMap(tVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initInstance$1(String str) {
        this.channel.invokeMethod("Messaging#onTokenRefresh", str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onMethodCall$14(MethodChannel.Result result, i iVar) {
        String str;
        if (iVar.m()) {
            result.success(iVar.i());
            return;
        }
        Exception h6 = iVar.h();
        if (h6 != null) {
            str = h6.getMessage();
        } else {
            str = null;
        }
        result.error("firebase_messaging", str, getExceptionDetails(h6));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$requestPermissions$10(Map map, j jVar, int i6) {
        map.put("authorizationStatus", Integer.valueOf(i6));
        jVar.b(map);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$requestPermissions$12(j jVar) {
        HashMap hashMap = new HashMap();
        try {
            if (!checkPermissions().booleanValue()) {
                this.permissionManager.requestPermissions(this.mainActivity, new d(hashMap, jVar), new e(jVar));
                return;
            }
            hashMap.put("authorizationStatus", 1);
            jVar.b(hashMap);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendMessage$6(Map map, j jVar) {
        try {
            FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map).h(FlutterFirebaseMessagingUtils.getRemoteMessageForArguments(map));
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setAutoInitEnabled$7(Map map, j jVar) {
        try {
            FirebaseMessaging firebaseMessagingForArguments = FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map);
            Object obj = map.get("enabled");
            Objects.requireNonNull(obj);
            firebaseMessagingForArguments.i(((Boolean) obj).booleanValue());
            jVar.b(new HashMap<String, Object>(firebaseMessagingForArguments) {
                final /* synthetic */ FirebaseMessaging val$firebaseMessaging;

                {
                    this.val$firebaseMessaging = r2;
                    put("isAutoInitEnabled", Boolean.valueOf(r2.f18829e.i()));
                }
            });
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$setDeliveryMetricsExportToBigQuery$8(Map map, j jVar) {
        try {
            FirebaseMessaging firebaseMessagingForArguments = FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map);
            Object obj = map.get("enabled");
            Objects.requireNonNull(obj);
            boolean booleanValue = ((Boolean) obj).booleanValue();
            firebaseMessagingForArguments.getClass();
            C2274g e4 = C2274g.e();
            e4.a();
            e4.f19463a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", booleanValue).apply();
            d.B(firebaseMessagingForArguments.f18826b, firebaseMessagingForArguments.f18827c, firebaseMessagingForArguments.j());
            jVar.b((Object) null);
        } catch (Exception e6) {
            jVar.a(e6);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$subscribeToTopic$4(Map map, j jVar) {
        try {
            FirebaseMessaging firebaseMessagingForArguments = FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map);
            Object obj = map.get("topic");
            Objects.requireNonNull(obj);
            b.e(firebaseMessagingForArguments.f18832h.p(new S3.F((String) obj, 1)));
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$unsubscribeFromTopic$5(Map map, j jVar) {
        try {
            FirebaseMessaging firebaseMessagingForArguments = FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map);
            Object obj = map.get("topic");
            Objects.requireNonNull(obj);
            b.e(firebaseMessagingForArguments.f18832h.p(new S3.F((String) obj, 2)));
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    private i requestPermissions() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new g(this, jVar, 0));
        return jVar.f2110a;
    }

    private i sendMessage(Map<String, Object> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(map, jVar, 3));
        return jVar.f2110a;
    }

    private i setAutoInitEnabled(Map<String, Object> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new C0364b(this, map, jVar, 20));
        return jVar.f2110a;
    }

    private i setDeliveryMetricsExportToBigQuery(Map<String, Object> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(map, jVar, 1));
        return jVar.f2110a;
    }

    private i subscribeToTopic(Map<String, Object> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(map, jVar, 2));
        return jVar.f2110a;
    }

    private Map<String, Object> uncheckedCastToMap(Object obj) {
        return (Map) obj;
    }

    private i unsubscribeFromTopic(Map<String, Object> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(map, jVar, 0));
        return jVar.f2110a;
    }

    public i didReinitializeFirebaseCore() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new f(jVar, 0));
        return jVar.f2110a;
    }

    public i getPluginConstantsForFirebaseApp(C2274g gVar) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(1, gVar, jVar));
        return jVar.f2110a;
    }

    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.addOnNewIntentListener(this);
        activityPluginBinding.addRequestPermissionsResultListener(this.permissionManager);
        Activity activity = activityPluginBinding.getActivity();
        this.mainActivity = activity;
        if (activity.getIntent() != null && this.mainActivity.getIntent().getExtras() != null && (this.mainActivity.getIntent().getFlags() & 1048576) != 1048576) {
            onNewIntent(this.mainActivity.getIntent());
        }
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        ContextHolder.setApplicationContext(flutterPluginBinding.getApplicationContext());
        initInstance(flutterPluginBinding.getBinaryMessenger());
    }

    public void onDetachedFromActivity() {
        this.mainActivity = null;
    }

    public void onDetachedFromActivityForConfigChanges() {
        this.mainActivity = null;
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.liveDataToken.removeObserver(this.tokenObserver);
        this.liveDataRemoteMessage.removeObserver(this.remoteMessageObserver);
    }

    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        i iVar;
        long j;
        long j5;
        FlutterShellArgs flutterShellArgs;
        String str = methodCall.method;
        str.getClass();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1704007366:
                if (str.equals("Messaging#getInitialMessage")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1661255137:
                if (str.equals("Messaging#setAutoInitEnabled")) {
                    c2 = 1;
                    break;
                }
                break;
            case -657665041:
                if (str.equals("Messaging#deleteToken")) {
                    c2 = 2;
                    break;
                }
                break;
            case 421314579:
                if (str.equals("Messaging#unsubscribeFromTopic")) {
                    c2 = 3;
                    break;
                }
                break;
            case 506322569:
                if (str.equals("Messaging#subscribeToTopic")) {
                    c2 = 4;
                    break;
                }
                break;
            case 607887267:
                if (str.equals("Messaging#setDeliveryMetricsExportToBigQuery")) {
                    c2 = 5;
                    break;
                }
                break;
            case 928431066:
                if (str.equals("Messaging#startBackgroundIsolate")) {
                    c2 = 6;
                    break;
                }
                break;
            case 1165917248:
                if (str.equals("Messaging#sendMessage")) {
                    c2 = 7;
                    break;
                }
                break;
            case 1231338975:
                if (str.equals("Messaging#requestPermission")) {
                    c2 = 8;
                    break;
                }
                break;
            case 1243856389:
                if (str.equals("Messaging#getNotificationSettings")) {
                    c2 = 9;
                    break;
                }
                break;
            case 1459336962:
                if (str.equals("Messaging#getToken")) {
                    c2 = 10;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                iVar = getInitialMessage();
                break;
            case 1:
                iVar = setAutoInitEnabled((Map) methodCall.arguments());
                break;
            case 2:
                iVar = deleteToken();
                break;
            case 3:
                iVar = unsubscribeFromTopic((Map) methodCall.arguments());
                break;
            case 4:
                iVar = subscribeToTopic((Map) methodCall.arguments());
                break;
            case 5:
                iVar = setDeliveryMetricsExportToBigQuery((Map) methodCall.arguments());
                break;
            case 6:
                Map map = (Map) methodCall.arguments;
                Object obj = map.get("pluginCallbackHandle");
                Object obj2 = map.get("userCallbackHandle");
                if (obj instanceof Long) {
                    j = ((Long) obj).longValue();
                } else if (obj instanceof Integer) {
                    j = (long) ((Integer) obj).intValue();
                } else {
                    throw new IllegalArgumentException("Expected 'Long' or 'Integer' type for 'pluginCallbackHandle'.");
                }
                if (obj2 instanceof Long) {
                    j5 = ((Long) obj2).longValue();
                } else if (obj2 instanceof Integer) {
                    j5 = (long) ((Integer) obj2).intValue();
                } else {
                    throw new IllegalArgumentException("Expected 'Long' or 'Integer' type for 'userCallbackHandle'.");
                }
                Activity activity = this.mainActivity;
                if (activity != null) {
                    flutterShellArgs = FlutterShellArgs.fromIntent(activity.getIntent());
                } else {
                    flutterShellArgs = null;
                }
                FlutterFirebaseMessagingBackgroundService.setCallbackDispatcher(j);
                FlutterFirebaseMessagingBackgroundService.setUserCallbackHandle(j5);
                FlutterFirebaseMessagingBackgroundService.startBackgroundIsolate(j, flutterShellArgs);
                iVar = b.p((Object) null);
                break;
            case 7:
                iVar = sendMessage((Map) methodCall.arguments());
                break;
            case 8:
                if (Build.VERSION.SDK_INT < 33) {
                    iVar = getPermissions();
                    break;
                } else {
                    iVar = requestPermissions();
                    break;
                }
            case 9:
                iVar = getPermissions();
                break;
            case 10:
                iVar = getToken();
                break;
            default:
                result.notImplemented();
                return;
        }
        iVar.b(new d(this, result));
    }

    public boolean onNewIntent(Intent intent) {
        Map<String, Object> map;
        Map<String, Object> map2;
        Map<String, Object> firebaseMessageMap;
        if (intent.getExtras() == null) {
            return false;
        }
        String string = intent.getExtras().getString("google.message_id");
        if (string == null) {
            string = intent.getExtras().getString("message_id");
        }
        if (string == null) {
            return false;
        }
        t tVar = FlutterFirebaseMessagingReceiver.notifications.get(string);
        if (tVar != null || (firebaseMessageMap = FlutterFirebaseMessagingStore.getInstance().getFirebaseMessageMap(string)) == null) {
            map = null;
        } else {
            tVar = FlutterFirebaseMessagingUtils.getRemoteMessageForArguments(firebaseMessageMap);
            map = FlutterFirebaseMessagingUtils.getRemoteMessageNotificationForArguments(firebaseMessageMap);
        }
        if (tVar == null) {
            return false;
        }
        this.initialMessage = tVar;
        this.initialMessageNotification = map;
        FlutterFirebaseMessagingReceiver.notifications.remove(string);
        Map<String, Object> remoteMessageToMap = FlutterFirebaseMessagingUtils.remoteMessageToMap(tVar);
        if (tVar.f() == null && (map2 = this.initialMessageNotification) != null) {
            remoteMessageToMap.put("notification", map2);
        }
        this.channel.invokeMethod("Messaging#onMessageOpenedApp", remoteMessageToMap);
        this.mainActivity.setIntent(intent);
        return true;
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.addOnNewIntentListener(this);
        this.mainActivity = activityPluginBinding.getActivity();
    }
}
