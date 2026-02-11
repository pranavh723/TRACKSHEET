package com.dexterous.flutterlocalnotifications;

import A.d;
import C.B;
import C.C;
import C.C0092b;
import C.C0097g;
import C.C0102l;
import C.C0104n;
import C.C0111v;
import C.I;
import C.J;
import C.T;
import C.W;
import C.Y;
import D.c;
import a.C0491a;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.dexterous.flutterlocalnotifications.models.BitmapSource;
import com.dexterous.flutterlocalnotifications.models.DateTimeComponents;
import com.dexterous.flutterlocalnotifications.models.IconSource;
import com.dexterous.flutterlocalnotifications.models.MessageDetails;
import com.dexterous.flutterlocalnotifications.models.NotificationAction;
import com.dexterous.flutterlocalnotifications.models.NotificationChannelAction;
import com.dexterous.flutterlocalnotifications.models.NotificationChannelDetails;
import com.dexterous.flutterlocalnotifications.models.NotificationChannelGroupDetails;
import com.dexterous.flutterlocalnotifications.models.NotificationDetails;
import com.dexterous.flutterlocalnotifications.models.NotificationStyle;
import com.dexterous.flutterlocalnotifications.models.PersonDetails;
import com.dexterous.flutterlocalnotifications.models.ScheduleMode;
import com.dexterous.flutterlocalnotifications.models.ScheduledNotificationRepeatFrequency;
import com.dexterous.flutterlocalnotifications.models.SoundSource;
import com.dexterous.flutterlocalnotifications.models.styles.BigPictureStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.BigTextStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.DefaultStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.InboxStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.MessagingStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.StyleInformation;
import com.dexterous.flutterlocalnotifications.utils.BooleanUtils;
import com.dexterous.flutterlocalnotifications.utils.StringUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import io.flutter.Build;
import io.flutter.FlutterInjector;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.flutter.plugins.firebase.crashlytics.Constants;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZonedDateTime;
import j$.time.format.DateTimeFormatter;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n1.C2487a;
import x3.u0;

public class FlutterLocalNotificationsPlugin implements MethodChannel.MethodCallHandler, PluginRegistry.NewIntentListener, PluginRegistry.RequestPermissionsResultListener, PluginRegistry.ActivityResultListener, FlutterPlugin, ActivityAware {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String ACTION_ID = "actionId";
    private static final String ARE_NOTIFICATIONS_ENABLED_METHOD = "areNotificationsEnabled";
    private static final String CALLBACK_HANDLE = "callback_handle";
    private static final String CANCEL_ALL_METHOD = "cancelAll";
    private static final String CANCEL_ALL_PENDING_NOTIFICATIONS_METHOD = "cancelAllPendingNotifications";
    private static final String CANCEL_ID = "id";
    private static final String CANCEL_METHOD = "cancel";
    static final String CANCEL_NOTIFICATION = "cancelNotification";
    private static final String CANCEL_TAG = "tag";
    private static final String CAN_SCHEDULE_EXACT_NOTIFICATIONS_METHOD = "canScheduleExactNotifications";
    private static final String CREATE_NOTIFICATION_CHANNEL_GROUP_METHOD = "createNotificationChannelGroup";
    private static final String CREATE_NOTIFICATION_CHANNEL_METHOD = "createNotificationChannel";
    private static final String DEFAULT_ICON = "defaultIcon";
    private static final String DELETE_NOTIFICATION_CHANNEL_GROUP_METHOD = "deleteNotificationChannelGroup";
    private static final String DELETE_NOTIFICATION_CHANNEL_METHOD = "deleteNotificationChannel";
    private static final String DISPATCHER_HANDLE = "dispatcher_handle";
    private static final String DRAWABLE = "drawable";
    private static final String EXACT_ALARMS_PERMISSION_ERROR_CODE = "exact_alarms_not_permitted";
    static final int EXACT_ALARM_PERMISSION_REQUEST_CODE = 2;
    static final int FULL_SCREEN_INTENT_PERMISSION_REQUEST_CODE = 3;
    private static final String GET_ACTIVE_NOTIFICATIONS_ERROR_MESSAGE = "Android version must be 6.0 or newer to use getActiveNotifications";
    private static final String GET_ACTIVE_NOTIFICATIONS_METHOD = "getActiveNotifications";
    private static final String GET_ACTIVE_NOTIFICATION_MESSAGING_STYLE_ERROR_CODE = "getActiveNotificationMessagingStyleError";
    private static final String GET_ACTIVE_NOTIFICATION_MESSAGING_STYLE_METHOD = "getActiveNotificationMessagingStyle";
    private static final String GET_CALLBACK_HANDLE_METHOD = "getCallbackHandle";
    private static final String GET_NOTIFICATION_APP_LAUNCH_DETAILS_METHOD = "getNotificationAppLaunchDetails";
    private static final String GET_NOTIFICATION_CHANNELS_ERROR_CODE = "getNotificationChannelsError";
    private static final String GET_NOTIFICATION_CHANNELS_METHOD = "getNotificationChannels";
    private static final String HAS_NOTIFICATION_POLICY_ACCESS_METHOD = "hasNotificationPolicyAccess";
    private static final String INITIALIZE_METHOD = "initialize";
    private static final String INPUT = "input";
    private static final String INPUT_RESULT = "FlutterLocalNotificationsPluginInputResult";
    private static final String INVALID_BIG_PICTURE_ERROR_CODE = "invalid_big_picture";
    private static final String INVALID_DRAWABLE_RESOURCE_ERROR_MESSAGE = "The resource %s could not be found. Please make sure it has been added as a drawable resource to your Android head project.";
    private static final String INVALID_ICON_ERROR_CODE = "invalid_icon";
    private static final String INVALID_LARGE_ICON_ERROR_CODE = "invalid_large_icon";
    private static final String INVALID_LED_DETAILS_ERROR_CODE = "invalid_led_details";
    private static final String INVALID_LED_DETAILS_ERROR_MESSAGE = "Must specify both ledOnMs and ledOffMs to configure the blink cycle on older versions of Android before Oreo";
    private static final String INVALID_RAW_RESOURCE_ERROR_MESSAGE = "The resource %s could not be found. Please make sure it has been added as a raw resource to your Android head project.";
    private static final String INVALID_SOUND_ERROR_CODE = "invalid_sound";
    private static final String METHOD_CHANNEL = "dexterous.com/flutter/local_notifications";
    static String NOTIFICATION_DETAILS = "notificationDetails";
    static final String NOTIFICATION_ID = "notificationId";
    private static final String NOTIFICATION_LAUNCHED_APP = "notificationLaunchedApp";
    static final int NOTIFICATION_PERMISSION_REQUEST_CODE = 1;
    static final int NOTIFICATION_POLICY_ACCESS_REQUEST_CODE = 4;
    private static final String NOTIFICATION_RESPONSE_TYPE = "notificationResponseType";
    static final String NOTIFICATION_TAG = "notificationTag";
    static final String PAYLOAD = "payload";
    private static final String PENDING_NOTIFICATION_REQUESTS_METHOD = "pendingNotificationRequests";
    private static final String PERIODICALLY_SHOW_METHOD = "periodicallyShow";
    private static final String PERIODICALLY_SHOW_WITH_DURATION_METHOD = "periodicallyShowWithDuration";
    private static final String PERMISSION_REQUEST_IN_PROGRESS_ERROR_CODE = "permissionRequestInProgress";
    private static final String PERMISSION_REQUEST_IN_PROGRESS_ERROR_MESSAGE = "Another permission request is already in progress";
    private static final String REQUEST_EXACT_ALARMS_PERMISSION_METHOD = "requestExactAlarmsPermission";
    private static final String REQUEST_FULL_SCREEN_INTENT_PERMISSION_METHOD = "requestFullScreenIntentPermission";
    private static final String REQUEST_NOTIFICATIONS_PERMISSION_METHOD = "requestNotificationsPermission";
    private static final String REQUEST_NOTIFICATION_POLICY_ACCESS_METHOD = "requestNotificationPolicyAccess";
    private static final String SCHEDULED_NOTIFICATIONS = "scheduled_notifications";
    private static final String SELECT_FOREGROUND_NOTIFICATION_ACTION = "SELECT_FOREGROUND_NOTIFICATION";
    private static final String SELECT_NOTIFICATION = "SELECT_NOTIFICATION";
    private static final String SHARED_PREFERENCES_KEY = "notification_plugin_cache";
    private static final String SHOW_METHOD = "show";
    private static final String START_FOREGROUND_SERVICE = "startForegroundService";
    private static final String STOP_FOREGROUND_SERVICE = "stopForegroundService";
    private static final String TAG = "FLTLocalNotifPlugin";
    private static final String UNSUPPORTED_OS_VERSION_ERROR_CODE = "unsupported_os_version";
    private static final String ZONED_SCHEDULE_METHOD = "zonedSchedule";
    static Gson gson;
    private Context applicationContext;
    private l callback;
    private MethodChannel channel;
    private Activity mainActivity;
    private i permissionRequestProgress = i.f8583r;

    public class a extends TypeToken<ArrayList<NotificationDetails>> {
    }

    private static void applyGrouping(NotificationDetails notificationDetails, C0104n nVar) {
        if (!StringUtils.isNullOrEmpty(notificationDetails.groupKey).booleanValue()) {
            nVar.f1631s = notificationDetails.groupKey;
            if (BooleanUtils.getValue(notificationDetails.setAsGroupSummary)) {
                nVar.f1632t = true;
            }
            nVar.E = notificationDetails.groupAlertBehavior.intValue();
        }
    }

    private void areNotificationsEnabled(MethodChannel.Result result) {
        result.success(Boolean.valueOf(getNotificationManager(this.applicationContext).f1569b.areNotificationsEnabled()));
    }

    public static Gson buildGson() {
        if (gson == null) {
            gson = new GsonBuilder().registerTypeAdapter(ScheduleMode.class, new ScheduleMode.a()).registerTypeAdapterFactory(RuntimeTypeAdapterFactory.of(StyleInformation.class).registerSubtype(DefaultStyleInformation.class).registerSubtype(BigTextStyleInformation.class).registerSubtype(BigPictureStyleInformation.class).registerSubtype(InboxStyleInformation.class).registerSubtype(MessagingStyleInformation.class)).create();
        }
        return gson;
    }

    /* JADX WARNING: type inference failed for: r6v2, types: [java.lang.Object, C.W] */
    private static W buildPerson(Context context, PersonDetails personDetails) {
        IconCompat iconCompat;
        IconSource iconSource;
        String str = null;
        if (personDetails == null) {
            return null;
        }
        boolean value = BooleanUtils.getValue(personDetails.bot);
        Object obj = personDetails.icon;
        if (obj == null || (iconSource = personDetails.iconBitmapSource) == null) {
            iconCompat = null;
        } else {
            iconCompat = getIconFromSource(context, obj, iconSource);
        }
        boolean value2 = BooleanUtils.getValue(personDetails.important);
        String str2 = personDetails.key;
        if (str2 == null) {
            str2 = null;
        }
        String str3 = personDetails.name;
        if (str3 == null) {
            str3 = null;
        }
        String str4 = personDetails.uri;
        if (str4 != null) {
            str = str4;
        }
        ? obj2 = new Object();
        obj2.f1570a = str3;
        obj2.f1571b = iconCompat;
        obj2.f1572c = str;
        obj2.f1573d = str2;
        obj2.f1574e = value;
        obj2.f1575f = value2;
        return obj2;
    }

    private static long calculateNextNotificationTrigger(long j, long j5) {
        while (j < System.currentTimeMillis()) {
            j += j5;
        }
        return j;
    }

    private static long calculateRepeatIntervalMilliseconds(NotificationDetails notificationDetails) {
        Integer num = notificationDetails.repeatIntervalMilliseconds;
        if (num != null) {
            return (long) num.intValue();
        }
        int i6 = g.f8579a[notificationDetails.repeatInterval.ordinal()];
        if (i6 == 1) {
            return 60000;
        }
        if (i6 == 2) {
            return 3600000;
        }
        if (i6 == 3) {
            return 86400000;
        }
        if (i6 != 4) {
            return 0;
        }
        return 604800000;
    }

    private static Boolean canCreateNotificationChannel(Context context, NotificationChannelDetails notificationChannelDetails) {
        boolean z3;
        NotificationChannelAction notificationChannelAction;
        if (Build.VERSION.SDK_INT < 26) {
            return Boolean.FALSE;
        }
        NotificationChannel d6 = ((NotificationManager) context.getSystemService("notification")).getNotificationChannel(notificationChannelDetails.id);
        if (!(d6 == null && ((notificationChannelAction = notificationChannelDetails.channelAction) == null || notificationChannelAction == NotificationChannelAction.CreateIfNotExists)) && (d6 == null || notificationChannelDetails.channelAction != NotificationChannelAction.Update)) {
            z3 = false;
        } else {
            z3 = true;
        }
        return Boolean.valueOf(z3);
    }

    private void cancel(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        cancelNotification((Integer) map.get(CANCEL_ID), (String) map.get(CANCEL_TAG));
        result.success((Object) null);
    }

    private void cancelAllNotifications(MethodChannel.Result result) {
        getNotificationManager(this.applicationContext).f1569b.cancelAll();
        ArrayList<NotificationDetails> loadScheduledNotifications = loadScheduledNotifications(this.applicationContext);
        if (loadScheduledNotifications == null || loadScheduledNotifications.isEmpty()) {
            result.success((Object) null);
            return;
        }
        Intent intent = new Intent(this.applicationContext, ScheduledNotificationReceiver.class);
        Iterator<NotificationDetails> it = loadScheduledNotifications.iterator();
        while (it.hasNext()) {
            getAlarmManager(this.applicationContext).cancel(getBroadcastPendingIntent(this.applicationContext, it.next().id.intValue(), intent));
        }
        saveScheduledNotifications(this.applicationContext, new ArrayList());
        result.success((Object) null);
    }

    private void cancelAllPendingNotifications(MethodChannel.Result result) {
        ArrayList<NotificationDetails> loadScheduledNotifications = loadScheduledNotifications(this.applicationContext);
        if (loadScheduledNotifications == null || loadScheduledNotifications.isEmpty()) {
            result.success((Object) null);
            return;
        }
        AlarmManager alarmManager = getAlarmManager(this.applicationContext);
        Intent intent = new Intent(this.applicationContext, ScheduledNotificationReceiver.class);
        Iterator<NotificationDetails> it = loadScheduledNotifications.iterator();
        while (it.hasNext()) {
            alarmManager.cancel(getBroadcastPendingIntent(this.applicationContext, it.next().id.intValue(), intent));
        }
        saveScheduledNotifications(this.applicationContext, new ArrayList());
        result.success((Object) null);
    }

    private void cancelNotification(Integer num, String str) {
        getAlarmManager(this.applicationContext).cancel(getBroadcastPendingIntent(this.applicationContext, num.intValue(), new Intent(this.applicationContext, ScheduledNotificationReceiver.class)));
        T notificationManager = getNotificationManager(this.applicationContext);
        if (str == null) {
            notificationManager.a(num.intValue(), (String) null);
        } else {
            notificationManager.a(num.intValue(), str);
        }
        removeNotificationFromCache(this.applicationContext, num);
    }

    private static byte[] castObjectToByteArray(Object obj) {
        if (!(obj instanceof ArrayList)) {
            return (byte[]) obj;
        }
        ArrayList arrayList = (ArrayList) obj;
        byte[] bArr = new byte[arrayList.size()];
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            bArr[i6] = (byte) ((Double) arrayList.get(i6)).intValue();
        }
        return bArr;
    }

    private static void checkCanScheduleExactAlarms(AlarmManager alarmManager) {
        if (Build.VERSION.SDK_INT >= 31 && !alarmManager.canScheduleExactAlarms()) {
            throw new h();
        }
    }

    private static B createMessage(Context context, MessageDetails messageDetails) {
        String str;
        B b6 = new B(messageDetails.text, messageDetails.timestamp.longValue(), buildPerson(context, messageDetails.person));
        String str2 = messageDetails.dataUri;
        if (!(str2 == null || (str = messageDetails.dataMimeType) == null)) {
            Uri parse = Uri.parse(str2);
            b6.f1519e = str;
            b6.f1520f = parse;
        }
        return b6;
    }

    public static Notification createNotification(Context context, NotificationDetails notificationDetails) {
        CharSequence charSequence;
        CharSequence charSequence2;
        IconCompat iconCompat;
        Intent intent;
        int i6;
        int i7;
        PendingIntent pendingIntent;
        boolean z3;
        CharSequence[] charSequenceArr;
        IconSource iconSource;
        Context context2 = context;
        NotificationDetails notificationDetails2 = notificationDetails;
        NotificationChannelDetails fromNotificationDetails = NotificationChannelDetails.fromNotificationDetails(notificationDetails2);
        if (canCreateNotificationChannel(context2, fromNotificationDetails).booleanValue()) {
            setupNotificationChannel(context2, fromNotificationDetails);
        }
        Intent launchIntent = getLaunchIntent(context2);
        launchIntent.setAction(SELECT_NOTIFICATION);
        launchIntent.putExtra(NOTIFICATION_ID, notificationDetails2.id);
        launchIntent.putExtra(PAYLOAD, notificationDetails2.payload);
        PendingIntent activity = PendingIntent.getActivity(context2, notificationDetails2.id.intValue(), launchIntent, 201326592);
        DefaultStyleInformation defaultStyleInformation = (DefaultStyleInformation) notificationDetails2.styleInformation;
        C0104n nVar = new C0104n(context2, notificationDetails2.channelId);
        if (defaultStyleInformation.htmlFormatTitle.booleanValue()) {
            charSequence = fromHtml(notificationDetails2.title);
        } else {
            charSequence = notificationDetails2.title;
        }
        nVar.f1618e = C0104n.b(charSequence);
        if (defaultStyleInformation.htmlFormatBody.booleanValue()) {
            charSequence2 = fromHtml(notificationDetails2.body);
        } else {
            charSequence2 = notificationDetails2.body;
        }
        nVar.f1619f = C0104n.b(charSequence2);
        nVar.f1612G.tickerText = C0104n.b(notificationDetails2.ticker);
        nVar.c(16, BooleanUtils.getValue(notificationDetails2.autoCancel));
        nVar.f1620g = activity;
        nVar.f1623k = notificationDetails2.priority.intValue();
        nVar.c(2, BooleanUtils.getValue(notificationDetails2.ongoing));
        nVar.f1613H = BooleanUtils.getValue(notificationDetails2.silent);
        nVar.c(8, BooleanUtils.getValue(notificationDetails2.onlyAlertOnce));
        int i8 = 0;
        if (notificationDetails2.actions != null) {
            int intValue = notificationDetails2.id.intValue() * 16;
            for (NotificationAction next : notificationDetails2.actions) {
                if (TextUtils.isEmpty(next.icon) || (iconSource = next.iconSource) == null) {
                    iconCompat = null;
                } else {
                    iconCompat = getIconFromSource(context2, next.icon, iconSource);
                }
                Boolean bool = next.showsUserInterface;
                if (bool == null || !bool.booleanValue()) {
                    intent = new Intent(context2, ActionBroadcastReceiver.class);
                    intent.setAction("com.dexterous.flutterlocalnotifications.ActionBroadcastReceiver.ACTION_TAPPED");
                } else {
                    intent = getLaunchIntent(context2);
                    intent.setAction(SELECT_FOREGROUND_NOTIFICATION_ACTION);
                }
                intent.putExtra(NOTIFICATION_ID, notificationDetails2.id).putExtra(NOTIFICATION_TAG, notificationDetails2.tag).putExtra(ACTION_ID, next.id).putExtra(CANCEL_NOTIFICATION, next.cancelNotification).putExtra(PAYLOAD, notificationDetails2.payload);
                List<C2487a> list = next.actionInputs;
                if (list == null || list.isEmpty()) {
                    i6 = 201326592;
                } else if (Build.VERSION.SDK_INT >= 31) {
                    i6 = 167772160;
                } else {
                    i6 = 134217728;
                }
                Boolean bool2 = next.showsUserInterface;
                if (bool2 == null || !bool2.booleanValue()) {
                    i7 = intValue + 1;
                    pendingIntent = PendingIntent.getBroadcast(context2, intValue, intent, i6);
                } else {
                    i7 = intValue + 1;
                    pendingIntent = PendingIntent.getActivity(context2, intValue, intent, i6);
                }
                SpannableString spannableString = new SpannableString(next.title);
                if (next.titleColor != null) {
                    spannableString.setSpan(new ForegroundColorSpan(next.titleColor.intValue()), i8, spannableString.length(), i8);
                }
                C0097g gVar = new C0097g(iconCompat, spannableString, pendingIntent);
                Boolean bool3 = next.contextual;
                if (bool3 != null) {
                    gVar.f1591i = bool3.booleanValue();
                }
                Boolean bool4 = next.showsUserInterface;
                if (bool4 != null) {
                    gVar.f1590h = bool4.booleanValue();
                }
                Boolean bool5 = next.allowGeneratedReplies;
                if (bool5 != null) {
                    gVar.f1586d = bool5.booleanValue();
                }
                Integer num = next.semanticAction;
                if (num != null) {
                    gVar.f1589g = num.intValue();
                }
                List<C2487a> list2 = next.actionInputs;
                if (list2 != null) {
                    for (C2487a next2 : list2) {
                        HashSet hashSet = new HashSet();
                        Bundle bundle = new Bundle();
                        String str = next2.f20800t;
                        Boolean bool6 = next2.f20799s;
                        if (bool6 != null) {
                            z3 = bool6.booleanValue();
                        } else {
                            z3 = true;
                        }
                        List<String> list3 = next2.f20801u;
                        if (list3 != null) {
                            for (String add : list3) {
                                hashSet.add(add);
                            }
                        }
                        List list4 = next2.f20798r;
                        if (list4 != null) {
                            charSequenceArr = (CharSequence[]) list4.toArray(new CharSequence[0]);
                        } else {
                            charSequenceArr = null;
                        }
                        Y y2 = new Y(str, charSequenceArr, z3, bundle, hashSet);
                        if (gVar.f1588f == null) {
                            gVar.f1588f = new ArrayList();
                        }
                        gVar.f1588f.add(y2);
                        i8 = 0;
                    }
                }
                int i9 = i8;
                if (BooleanUtils.getValue(next.invisible)) {
                    nVar.f1617d.add(gVar.a());
                } else {
                    nVar.f1615b.add(gVar.a());
                }
                i8 = i9;
                intValue = i7;
            }
        }
        int i10 = i8;
        setSmallIcon(context2, notificationDetails2, nVar);
        nVar.d(getBitmapFromSource(context2, notificationDetails2.largeIcon, notificationDetails2.largeIconBitmapSource));
        Integer num2 = notificationDetails2.color;
        if (num2 != null) {
            nVar.f1638z = num2.intValue();
        }
        Boolean bool7 = notificationDetails2.colorized;
        if (bool7 != null) {
            nVar.f1634v = bool7.booleanValue();
            nVar.f1635w = true;
        }
        Boolean bool8 = notificationDetails2.showWhen;
        if (bool8 != null) {
            nVar.f1624l = BooleanUtils.getValue(bool8);
        }
        Long l5 = notificationDetails2.when;
        if (l5 != null) {
            nVar.f1612G.when = l5.longValue();
        }
        Boolean bool9 = notificationDetails2.usesChronometer;
        if (bool9 != null) {
            nVar.f1625m = bool9.booleanValue();
        }
        Boolean bool10 = notificationDetails2.chronometerCountDown;
        if (bool10 != null) {
            boolean booleanValue = bool10.booleanValue();
            if (nVar.f1637y == null) {
                nVar.f1637y = new Bundle();
            }
            nVar.f1637y.putBoolean("android.chronometerCountDown", booleanValue);
        }
        if (BooleanUtils.getValue(notificationDetails2.fullScreenIntent)) {
            nVar.f1621h = activity;
            nVar.c(128, true);
        }
        if (!StringUtils.isNullOrEmpty(notificationDetails2.shortcutId).booleanValue()) {
            nVar.f1609C = notificationDetails2.shortcutId;
        }
        if (!StringUtils.isNullOrEmpty(notificationDetails2.subText).booleanValue()) {
            nVar.f1627o = C0104n.b(notificationDetails2.subText);
        }
        Integer num3 = notificationDetails2.number;
        if (num3 != null) {
            nVar.j = num3.intValue();
        }
        setVisibility(notificationDetails2, nVar);
        applyGrouping(notificationDetails2, nVar);
        setSound(context2, notificationDetails2, nVar);
        setVibrationPattern(notificationDetails2, nVar);
        setLights(notificationDetails2, nVar);
        setStyle(context2, notificationDetails2, nVar);
        setProgress(notificationDetails2, nVar);
        setCategory(notificationDetails2, nVar);
        setTimeoutAfter(notificationDetails2, nVar);
        Notification a6 = nVar.a();
        int[] iArr = notificationDetails2.additionalFlags;
        if (iArr != null && iArr.length > 0) {
            int length = iArr.length;
            for (int i11 = i10; i11 < length; i11++) {
                a6.flags = iArr[i11] | a6.flags;
            }
        }
        return a6;
    }

    private void createNotificationChannel(MethodCall methodCall, MethodChannel.Result result) {
        setupNotificationChannel(this.applicationContext, NotificationChannelDetails.from((Map) methodCall.arguments()));
        result.success((Object) null);
    }

    private void createNotificationChannelGroup(MethodCall methodCall, MethodChannel.Result result) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            NotificationChannelGroupDetails from = NotificationChannelGroupDetails.from((Map) methodCall.arguments());
            NotificationManager notificationManager = (NotificationManager) this.applicationContext.getSystemService("notification");
            b.y();
            NotificationChannelGroup f6 = b.f(from.id, from.name);
            if (i6 >= 28) {
                f6.setDescription(from.description);
            }
            notificationManager.createNotificationChannelGroup(f6);
        }
        result.success((Object) null);
    }

    private void deleteNotificationChannel(MethodCall methodCall, MethodChannel.Result result) {
        if (Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager) this.applicationContext.getSystemService("notification")).deleteNotificationChannel((String) methodCall.arguments());
        }
        result.success((Object) null);
    }

    private void deleteNotificationChannelGroup(MethodCall methodCall, MethodChannel.Result result) {
        if (Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager) this.applicationContext.getSystemService("notification")).deleteNotificationChannelGroup((String) methodCall.arguments());
        }
        result.success((Object) null);
    }

    private Map<String, Object> describeIcon(IconCompat iconCompat) {
        String str;
        IconSource iconSource;
        if (iconCompat == null) {
            return null;
        }
        int i6 = iconCompat.f7572a;
        if (i6 == -1) {
            i6 = C0491a.r(iconCompat.f7573b);
        }
        if (i6 == 2) {
            iconSource = IconSource.DrawableResource;
            str = this.applicationContext.getResources().getResourceEntryName(iconCompat.f());
        } else if (i6 != 4) {
            return null;
        } else {
            iconSource = IconSource.ContentUri;
            str = iconCompat.g().toString();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("source", Integer.valueOf(iconSource.ordinal()));
        hashMap.put("data", str);
        return hashMap;
    }

    private Map<String, Object> describePerson(W w6) {
        if (w6 == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(Constants.KEY, w6.f1573d);
        hashMap.put(io.flutter.plugins.firebase.analytics.Constants.NAME, w6.f1570a);
        hashMap.put("uri", w6.f1572c);
        hashMap.put("bot", Boolean.valueOf(w6.f1574e));
        hashMap.put("important", Boolean.valueOf(w6.f1575f));
        hashMap.put("icon", describeIcon(w6.f1571b));
        return hashMap;
    }

    private NotificationDetails extractNotificationDetails(MethodChannel.Result result, Map<String, Object> map) {
        NotificationDetails from = NotificationDetails.from(map);
        if (hasInvalidIcon(result, from.icon) || hasInvalidLargeIcon(result, from.largeIcon, from.largeIconBitmapSource) || hasInvalidBigPictureResources(result, from) || hasInvalidRawSoundResource(result, from) || hasInvalidLedDetails(result, from)) {
            return null;
        }
        return from;
    }

    public static Map<String, Object> extractNotificationResponseMap(Intent intent) {
        int intExtra = intent.getIntExtra(NOTIFICATION_ID, 0);
        HashMap hashMap = new HashMap();
        hashMap.put(NOTIFICATION_ID, Integer.valueOf(intExtra));
        hashMap.put(NOTIFICATION_TAG, intent.getStringExtra(NOTIFICATION_TAG));
        hashMap.put(ACTION_ID, intent.getStringExtra(ACTION_ID));
        hashMap.put(PAYLOAD, intent.getStringExtra(PAYLOAD));
        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
        if (resultsFromIntent != null) {
            hashMap.put(INPUT, resultsFromIntent.getString(INPUT_RESULT));
        }
        if (SELECT_NOTIFICATION.equals(intent.getAction())) {
            hashMap.put(NOTIFICATION_RESPONSE_TYPE, 0);
        }
        if (SELECT_FOREGROUND_NOTIFICATION_ACTION.equals(intent.getAction())) {
            hashMap.put(NOTIFICATION_RESPONSE_TYPE, 1);
        }
        return hashMap;
    }

    private static Spanned fromHtml(String str) {
        if (str == null) {
            return null;
        }
        return Html.fromHtml(str, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0047, code lost:
        r9 = r6.getNotification();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void getActiveNotificationMessagingStyle(io.flutter.plugin.common.MethodCall r9, io.flutter.plugin.common.MethodChannel.Result r10) {
        /*
            r8 = this;
            java.lang.String r0 = "person"
            android.content.Context r1 = r8.applicationContext
            java.lang.String r2 = "notification"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.app.NotificationManager r1 = (android.app.NotificationManager) r1
            java.lang.Object r9 = r9.arguments()     // Catch:{ all -> 0x0044 }
            java.util.Map r9 = (java.util.Map) r9     // Catch:{ all -> 0x0044 }
            java.lang.String r2 = "id"
            java.lang.Object r2 = r9.get(r2)     // Catch:{ all -> 0x0044 }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0044 }
            int r2 = r2.intValue()     // Catch:{ all -> 0x0044 }
            java.lang.String r3 = "tag"
            java.lang.Object r9 = r9.get(r3)     // Catch:{ all -> 0x0044 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0044 }
            android.service.notification.StatusBarNotification[] r1 = r1.getActiveNotifications()     // Catch:{ all -> 0x0044 }
            int r3 = r1.length     // Catch:{ all -> 0x0044 }
            r4 = 0
        L_0x002c:
            r5 = 0
            if (r4 >= r3) goto L_0x004f
            r6 = r1[r4]     // Catch:{ all -> 0x0044 }
            int r7 = r6.getId()     // Catch:{ all -> 0x0044 }
            if (r7 != r2) goto L_0x004c
            if (r9 == 0) goto L_0x0047
            java.lang.String r7 = r6.getTag()     // Catch:{ all -> 0x0044 }
            boolean r7 = r9.equals(r7)     // Catch:{ all -> 0x0044 }
            if (r7 == 0) goto L_0x004c
            goto L_0x0047
        L_0x0044:
            r9 = move-exception
            goto L_0x00dc
        L_0x0047:
            android.app.Notification r9 = r6.getNotification()     // Catch:{ all -> 0x0044 }
            goto L_0x0050
        L_0x004c:
            int r4 = r4 + 1
            goto L_0x002c
        L_0x004f:
            r9 = r5
        L_0x0050:
            if (r9 != 0) goto L_0x0056
            r10.success(r5)     // Catch:{ all -> 0x0044 }
            return
        L_0x0056:
            C.C r9 = C.C.k(r9)     // Catch:{ all -> 0x0044 }
            if (r9 != 0) goto L_0x0060
            r10.success(r5)     // Catch:{ all -> 0x0044 }
            return
        L_0x0060:
            java.util.HashMap r1 = new java.util.HashMap     // Catch:{ all -> 0x0044 }
            r1.<init>()     // Catch:{ all -> 0x0044 }
            java.lang.String r2 = "groupConversation"
            boolean r3 = r9.l()     // Catch:{ all -> 0x0044 }
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch:{ all -> 0x0044 }
            r1.put(r2, r3)     // Catch:{ all -> 0x0044 }
            C.W r2 = r9.f1523g     // Catch:{ all -> 0x0044 }
            java.util.Map r2 = r8.describePerson(r2)     // Catch:{ all -> 0x0044 }
            r1.put(r0, r2)     // Catch:{ all -> 0x0044 }
            java.lang.String r2 = "conversationTitle"
            java.lang.CharSequence r3 = r9.f1524h     // Catch:{ all -> 0x0044 }
            r1.put(r2, r3)     // Catch:{ all -> 0x0044 }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0044 }
            r2.<init>()     // Catch:{ all -> 0x0044 }
            java.util.ArrayList r9 = r9.f1521e     // Catch:{ all -> 0x0044 }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ all -> 0x0044 }
        L_0x008d:
            boolean r3 = r9.hasNext()     // Catch:{ all -> 0x0044 }
            if (r3 == 0) goto L_0x00d3
            java.lang.Object r3 = r9.next()     // Catch:{ all -> 0x0044 }
            C.B r3 = (C.B) r3     // Catch:{ all -> 0x0044 }
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ all -> 0x0044 }
            r4.<init>()     // Catch:{ all -> 0x0044 }
            java.lang.String r5 = "text"
            java.lang.CharSequence r6 = r3.f1515a     // Catch:{ all -> 0x0044 }
            r4.put(r5, r6)     // Catch:{ all -> 0x0044 }
            java.lang.String r5 = "timestamp"
            long r6 = r3.f1516b     // Catch:{ all -> 0x0044 }
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x0044 }
            r4.put(r5, r6)     // Catch:{ all -> 0x0044 }
            C.W r5 = r3.f1517c     // Catch:{ all -> 0x0044 }
            java.util.Map r5 = r8.describePerson(r5)     // Catch:{ all -> 0x0044 }
            r4.put(r0, r5)     // Catch:{ all -> 0x0044 }
            android.net.Uri r5 = r3.f1520f     // Catch:{ all -> 0x0044 }
            if (r5 == 0) goto L_0x00c6
            java.lang.String r6 = "dataUri"
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0044 }
            r4.put(r6, r5)     // Catch:{ all -> 0x0044 }
        L_0x00c6:
            java.lang.String r3 = r3.f1519e     // Catch:{ all -> 0x0044 }
            if (r3 == 0) goto L_0x00cf
            java.lang.String r5 = "dataMimeType"
            r4.put(r5, r3)     // Catch:{ all -> 0x0044 }
        L_0x00cf:
            r2.add(r4)     // Catch:{ all -> 0x0044 }
            goto L_0x008d
        L_0x00d3:
            java.lang.String r9 = "messages"
            r1.put(r9, r2)     // Catch:{ all -> 0x0044 }
            r10.success(r1)     // Catch:{ all -> 0x0044 }
            return
        L_0x00dc:
            java.lang.String r0 = r9.getMessage()
            java.lang.String r9 = android.util.Log.getStackTraceString(r9)
            java.lang.String r1 = "getActiveNotificationMessagingStyleError"
            r10.error(r1, r0, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dexterous.flutterlocalnotifications.FlutterLocalNotificationsPlugin.getActiveNotificationMessagingStyle(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    private void getActiveNotifications(MethodChannel.Result result) {
        try {
            StatusBarNotification[] activeNotifications = ((NotificationManager) this.applicationContext.getSystemService("notification")).getActiveNotifications();
            ArrayList arrayList = new ArrayList();
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                HashMap hashMap = new HashMap();
                hashMap.put(CANCEL_ID, Integer.valueOf(statusBarNotification.getId()));
                Notification notification = statusBarNotification.getNotification();
                if (Build.VERSION.SDK_INT >= 26) {
                    hashMap.put("channelId", notification.getChannelId());
                }
                hashMap.put(CANCEL_TAG, statusBarNotification.getTag());
                hashMap.put("groupKey", notification.getGroup());
                hashMap.put("title", notification.extras.getCharSequence("android.title"));
                hashMap.put("body", notification.extras.getCharSequence("android.text"));
                hashMap.put("bigText", notification.extras.getCharSequence("android.bigText"));
                arrayList.add(hashMap);
            }
            result.success(arrayList);
        } catch (Throwable th) {
            result.error(UNSUPPORTED_OS_VERSION_ERROR_CODE, th.getMessage(), Log.getStackTraceString(th));
        }
    }

    private static AlarmManager getAlarmManager(Context context) {
        return (AlarmManager) context.getSystemService("alarm");
    }

    private static Bitmap getBitmapFromSource(Context context, Object obj, BitmapSource bitmapSource) {
        if (bitmapSource == BitmapSource.DrawableResource) {
            return BitmapFactory.decodeResource(context.getResources(), getDrawableResourceId(context, (String) obj));
        }
        if (bitmapSource == BitmapSource.FilePath) {
            return BitmapFactory.decodeFile((String) obj);
        }
        if (bitmapSource != BitmapSource.ByteArray) {
            return null;
        }
        byte[] castObjectToByteArray = castObjectToByteArray(obj);
        return BitmapFactory.decodeByteArray(castObjectToByteArray, 0, castObjectToByteArray.length);
    }

    private static PendingIntent getBroadcastPendingIntent(Context context, int i6, Intent intent) {
        return PendingIntent.getBroadcast(context, i6, intent, 201326592);
    }

    private void getCallbackHandle(MethodChannel.Result result) {
        result.success(Long.valueOf(this.applicationContext.getSharedPreferences("flutter_local_notifications_plugin", 0).getLong("com.dexterous.flutterlocalnotifications.CALLBACK_HANDLE_KEY", -1)));
    }

    private static int getDrawableResourceId(Context context, String str) {
        return context.getResources().getIdentifier(str, DRAWABLE, context.getPackageName());
    }

    private static IconCompat getIconFromSource(Context context, Object obj, IconSource iconSource) {
        int i6 = g.f8580b[iconSource.ordinal()];
        if (i6 == 1) {
            int drawableResourceId = getDrawableResourceId(context, (String) obj);
            PorterDuff.Mode mode = IconCompat.f7571k;
            context.getClass();
            return IconCompat.e(context.getResources(), context.getPackageName(), drawableResourceId);
        } else if (i6 == 2) {
            return IconCompat.d(BitmapFactory.decodeFile((String) obj));
        } else {
            if (i6 == 3) {
                String str = (String) obj;
                PorterDuff.Mode mode2 = IconCompat.f7571k;
                str.getClass();
                IconCompat iconCompat = new IconCompat(4);
                iconCompat.f7573b = str;
                return iconCompat;
            } else if (i6 == 4) {
                try {
                    AssetFileDescriptor openFd = context.getAssets().openFd(FlutterInjector.instance().flutterLoader().getLookupKeyForAsset((String) obj));
                    FileInputStream createInputStream = openFd.createInputStream();
                    IconCompat d6 = IconCompat.d(BitmapFactory.decodeStream(createInputStream));
                    createInputStream.close();
                    openFd.close();
                    return d6;
                } catch (IOException e4) {
                    throw new RuntimeException(e4);
                }
            } else if (i6 != 5) {
                return null;
            } else {
                byte[] castObjectToByteArray = castObjectToByteArray(obj);
                int length = castObjectToByteArray.length;
                IconCompat iconCompat2 = new IconCompat(3);
                iconCompat2.f7573b = castObjectToByteArray;
                iconCompat2.f7576e = 0;
                iconCompat2.f7577f = length;
                return iconCompat2;
            }
        }
    }

    private static Intent getLaunchIntent(Context context) {
        return context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
    }

    private HashMap<String, Object> getMappedNotificationChannel(NotificationChannel notificationChannel) {
        int i6;
        HashMap<String, Object> hashMap = new HashMap<>();
        if (Build.VERSION.SDK_INT >= 26) {
            hashMap.put(CANCEL_ID, notificationChannel.getId());
            hashMap.put(io.flutter.plugins.firebase.analytics.Constants.NAME, notificationChannel.getName());
            hashMap.put("description", notificationChannel.getDescription());
            hashMap.put("groupId", notificationChannel.getGroup());
            hashMap.put("showBadge", Boolean.valueOf(notificationChannel.canShowBadge()));
            hashMap.put("importance", Integer.valueOf(notificationChannel.getImportance()));
            Uri i7 = notificationChannel.getSound();
            if (i7 == null) {
                hashMap.put("sound", (Object) null);
                hashMap.put("playSound", Boolean.FALSE);
            } else {
                hashMap.put("playSound", Boolean.TRUE);
                List asList = Arrays.asList(SoundSource.values());
                if (i7.getScheme().equals("android.resource")) {
                    String[] split = i7.toString().split("/");
                    String str = split[split.length - 1];
                    Integer tryParseInt = tryParseInt(str);
                    if (tryParseInt == null) {
                        hashMap.put("soundSource", Integer.valueOf(asList.indexOf(SoundSource.RawResource)));
                        hashMap.put("sound", str);
                    } else {
                        try {
                            String resourceEntryName = this.applicationContext.getResources().getResourceEntryName(tryParseInt.intValue());
                            if (resourceEntryName != null) {
                                hashMap.put("soundSource", Integer.valueOf(asList.indexOf(SoundSource.RawResource)));
                                hashMap.put("sound", resourceEntryName);
                            }
                        } catch (Exception unused) {
                            hashMap.put("sound", (Object) null);
                            hashMap.put("playSound", Boolean.FALSE);
                        }
                    }
                } else {
                    hashMap.put("soundSource", Integer.valueOf(asList.indexOf(SoundSource.Uri)));
                    hashMap.put("sound", i7.toString());
                }
            }
            hashMap.put("bypassDnd", Boolean.valueOf(notificationChannel.canBypassDnd()));
            hashMap.put("enableVibration", Boolean.valueOf(notificationChannel.shouldVibrate()));
            hashMap.put("vibrationPattern", notificationChannel.getVibrationPattern());
            hashMap.put("enableLights", Boolean.valueOf(notificationChannel.shouldShowLights()));
            hashMap.put("ledColor", Integer.valueOf(notificationChannel.getLightColor()));
            AudioAttributes h6 = notificationChannel.getAudioAttributes();
            if (h6 == null) {
                i6 = 5;
            } else {
                i6 = h6.getUsage();
            }
            hashMap.put("audioAttributesUsage", Integer.valueOf(i6));
        }
        return hashMap;
    }

    private static String getNextFireDate(NotificationDetails notificationDetails) {
        ScheduledNotificationRepeatFrequency scheduledNotificationRepeatFrequency = notificationDetails.scheduledNotificationRepeatFrequency;
        if (scheduledNotificationRepeatFrequency == ScheduledNotificationRepeatFrequency.Daily) {
            return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(LocalDateTime.parse(notificationDetails.scheduledDateTime).plusDays(1));
        } else if (scheduledNotificationRepeatFrequency != ScheduledNotificationRepeatFrequency.Weekly) {
            return null;
        } else {
            return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(LocalDateTime.parse(notificationDetails.scheduledDateTime).plusWeeks(1));
        }
    }

    private static String getNextFireDateMatchingDateTimeComponents(NotificationDetails notificationDetails) {
        ZoneId of = ZoneId.of(notificationDetails.timeZoneName);
        ZonedDateTime of2 = ZonedDateTime.of(LocalDateTime.parse(notificationDetails.scheduledDateTime), of);
        ZonedDateTime now = ZonedDateTime.now(of);
        ZonedDateTime of3 = ZonedDateTime.of(now.getYear(), now.getMonthValue(), now.getDayOfMonth(), of2.getHour(), of2.getMinute(), of2.getSecond(), of2.getNano(), of);
        while (of3.isBefore(now)) {
            of3 = of3.plusDays(1);
        }
        DateTimeComponents dateTimeComponents = notificationDetails.matchDateTimeComponents;
        if (dateTimeComponents == DateTimeComponents.Time) {
            return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(of3);
        }
        if (dateTimeComponents == DateTimeComponents.DayOfWeekAndTime) {
            while (of3.getDayOfWeek() != of2.getDayOfWeek()) {
                of3 = of3.plusDays(1);
            }
            return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(of3);
        } else if (dateTimeComponents == DateTimeComponents.DayOfMonthAndTime) {
            while (of3.getDayOfMonth() != of2.getDayOfMonth()) {
                of3 = of3.plusDays(1);
            }
            return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(of3);
        } else if (dateTimeComponents != DateTimeComponents.DateAndTime) {
            return null;
        } else {
            while (true) {
                if (of3.getMonthValue() == of2.getMonthValue() && of3.getDayOfMonth() == of2.getDayOfMonth()) {
                    return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(of3);
                }
                of3 = of3.plusDays(1);
            }
        }
    }

    private void getNotificationAppLaunchDetails(MethodChannel.Result result) {
        boolean z3;
        HashMap hashMap = new HashMap();
        Boolean bool = Boolean.FALSE;
        Activity activity = this.mainActivity;
        if (activity != null) {
            Intent intent = activity.getIntent();
            if (intent == null || ((!SELECT_NOTIFICATION.equals(intent.getAction()) && !SELECT_FOREGROUND_NOTIFICATION_ACTION.equals(intent.getAction())) || launchedActivityFromHistory(intent))) {
                z3 = false;
            } else {
                z3 = true;
            }
            Boolean valueOf = Boolean.valueOf(z3);
            if (z3) {
                hashMap.put("notificationResponse", extractNotificationResponseMap(intent));
            }
            bool = valueOf;
        }
        hashMap.put(NOTIFICATION_LAUNCHED_APP, bool);
        result.success(hashMap);
    }

    private void getNotificationChannels(MethodChannel.Result result) {
        List<Object> list;
        try {
            T notificationManager = getNotificationManager(this.applicationContext);
            if (Build.VERSION.SDK_INT >= 26) {
                list = J.c(notificationManager.f1569b);
            } else {
                notificationManager.getClass();
                list = Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            for (Object e4 : list) {
                arrayList.add(getMappedNotificationChannel(b.e(e4)));
            }
            result.success(arrayList);
        } catch (Throwable th) {
            result.error(GET_NOTIFICATION_CHANNELS_ERROR_CODE, th.getMessage(), Log.getStackTraceString(th));
        }
    }

    private static T getNotificationManager(Context context) {
        return new T(context);
    }

    private boolean hasInvalidBigPictureResources(MethodChannel.Result result, NotificationDetails notificationDetails) {
        if (notificationDetails.style == NotificationStyle.BigPicture) {
            BigPictureStyleInformation bigPictureStyleInformation = (BigPictureStyleInformation) notificationDetails.styleInformation;
            if (hasInvalidLargeIcon(result, bigPictureStyleInformation.largeIcon, bigPictureStyleInformation.largeIconBitmapSource)) {
                return true;
            }
            BitmapSource bitmapSource = bigPictureStyleInformation.bigPictureBitmapSource;
            if (bitmapSource == BitmapSource.DrawableResource) {
                String str = (String) bigPictureStyleInformation.bigPicture;
                if (!StringUtils.isNullOrEmpty(str).booleanValue() || isValidDrawableResource(this.applicationContext, str, result, INVALID_BIG_PICTURE_ERROR_CODE)) {
                    return false;
                }
                return true;
            } else if (bitmapSource == BitmapSource.FilePath) {
                return StringUtils.isNullOrEmpty((String) bigPictureStyleInformation.bigPicture).booleanValue();
            } else {
                if (bitmapSource == BitmapSource.ByteArray) {
                    byte[] bArr = (byte[]) bigPictureStyleInformation.bigPicture;
                    if (bArr == null || bArr.length == 0) {
                        return true;
                    }
                    return false;
                }
            }
        }
        return false;
    }

    private boolean hasInvalidIcon(MethodChannel.Result result, String str) {
        if (StringUtils.isNullOrEmpty(str).booleanValue() || isValidDrawableResource(this.applicationContext, str, result, INVALID_ICON_ERROR_CODE)) {
            return false;
        }
        return true;
    }

    private boolean hasInvalidLargeIcon(MethodChannel.Result result, Object obj, BitmapSource bitmapSource) {
        BitmapSource bitmapSource2 = BitmapSource.DrawableResource;
        if (bitmapSource == bitmapSource2 || bitmapSource == BitmapSource.FilePath) {
            String str = (String) obj;
            if (StringUtils.isNullOrEmpty(str).booleanValue() || bitmapSource != bitmapSource2 || isValidDrawableResource(this.applicationContext, str, result, INVALID_LARGE_ICON_ERROR_CODE)) {
                return false;
            }
            return true;
        } else if (bitmapSource == BitmapSource.ByteArray && ((byte[]) obj).length == 0) {
            return true;
        } else {
            return false;
        }
    }

    private boolean hasInvalidLedDetails(MethodChannel.Result result, NotificationDetails notificationDetails) {
        if (notificationDetails.ledColor == null) {
            return false;
        }
        if (notificationDetails.ledOnMs != null && notificationDetails.ledOffMs != null) {
            return false;
        }
        result.error(INVALID_LED_DETAILS_ERROR_CODE, INVALID_LED_DETAILS_ERROR_MESSAGE, (Object) null);
        return true;
    }

    private boolean hasInvalidRawSoundResource(MethodChannel.Result result, NotificationDetails notificationDetails) {
        if (StringUtils.isNullOrEmpty(notificationDetails.sound).booleanValue()) {
            return false;
        }
        SoundSource soundSource = notificationDetails.soundSource;
        if ((soundSource != null && soundSource != SoundSource.RawResource) || this.applicationContext.getResources().getIdentifier(notificationDetails.sound, "raw", this.applicationContext.getPackageName()) != 0) {
            return false;
        }
        result.error(INVALID_SOUND_ERROR_CODE, d.k("The resource ", notificationDetails.sound, " could not be found. Please make sure it has been added as a raw resource to your Android head project."), (Object) null);
        return true;
    }

    private void initialize(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) ((Map) methodCall.arguments()).get(DEFAULT_ICON);
        if (isValidDrawableResource(this.applicationContext, str, result, INVALID_ICON_ERROR_CODE)) {
            Long y2 = u0.y(methodCall.argument(DISPATCHER_HANDLE));
            Long y6 = u0.y(methodCall.argument(CALLBACK_HANDLE));
            if (!(y2 == null || y6 == null)) {
                Context context = this.applicationContext;
                context.getSharedPreferences("flutter_local_notifications_plugin", 0).edit().putLong("com.dexterous.flutterlocalnotifications.CALLBACK_DISPATCHER_HANDLE_KEY", y2.longValue()).apply();
                context.getSharedPreferences("flutter_local_notifications_plugin", 0).edit().putLong("com.dexterous.flutterlocalnotifications.CALLBACK_HANDLE_KEY", y6.longValue()).apply();
            }
            this.applicationContext.getSharedPreferences(SHARED_PREFERENCES_KEY, 0).edit().putString(DEFAULT_ICON, str).apply();
            result.success(Boolean.TRUE);
        }
    }

    private static boolean isValidDrawableResource(Context context, String str, MethodChannel.Result result, String str2) {
        if (context.getResources().getIdentifier(str, DRAWABLE, context.getPackageName()) != 0) {
            return true;
        }
        result.error(str2, d.k("The resource ", str, " could not be found. Please make sure it has been added as a drawable resource to your Android head project."), (Object) null);
        return false;
    }

    private static boolean launchedActivityFromHistory(Intent intent) {
        if (intent == null || (intent.getFlags() & 1048576) != 1048576) {
            return false;
        }
        return true;
    }

    private static ArrayList<NotificationDetails> loadScheduledNotifications(Context context) {
        ArrayList<NotificationDetails> arrayList = new ArrayList<>();
        String string = context.getSharedPreferences(SCHEDULED_NOTIFICATIONS, 0).getString(SCHEDULED_NOTIFICATIONS, (String) null);
        if (string != null) {
            return (ArrayList) buildGson().fromJson(string, new a().getType());
        }
        return arrayList;
    }

    private void pendingNotificationRequests(MethodChannel.Result result) {
        ArrayList<NotificationDetails> loadScheduledNotifications = loadScheduledNotifications(this.applicationContext);
        ArrayList arrayList = new ArrayList();
        Iterator<NotificationDetails> it = loadScheduledNotifications.iterator();
        while (it.hasNext()) {
            NotificationDetails next = it.next();
            HashMap hashMap = new HashMap();
            hashMap.put(CANCEL_ID, next.id);
            hashMap.put("title", next.title);
            hashMap.put("body", next.body);
            hashMap.put(PAYLOAD, next.payload);
            arrayList.add(hashMap);
        }
        result.success(arrayList);
    }

    private void processForegroundNotificationAction(Intent intent, Map<String, Object> map) {
        if (intent.getBooleanExtra(CANCEL_NOTIFICATION, false)) {
            new T(this.applicationContext).a(((Integer) map.get(NOTIFICATION_ID)).intValue(), (String) null);
        }
    }

    public static void removeNotificationFromCache(Context context, Integer num) {
        ArrayList<NotificationDetails> loadScheduledNotifications = loadScheduledNotifications(context);
        Iterator<NotificationDetails> it = loadScheduledNotifications.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().id.equals(num)) {
                    it.remove();
                    break;
                }
            } else {
                break;
            }
        }
        saveScheduledNotifications(context, loadScheduledNotifications);
    }

    private void repeat(MethodCall methodCall, MethodChannel.Result result) {
        NotificationDetails extractNotificationDetails = extractNotificationDetails(result, (Map) methodCall.arguments());
        if (extractNotificationDetails != null) {
            try {
                repeatNotification(this.applicationContext, extractNotificationDetails, Boolean.TRUE);
                result.success((Object) null);
            } catch (h e4) {
                result.error(e4.f8582r, e4.getMessage(), (Object) null);
            }
        }
    }

    private static void repeatNotification(Context context, NotificationDetails notificationDetails, Boolean bool) {
        long calculateRepeatIntervalMilliseconds = calculateRepeatIntervalMilliseconds(notificationDetails);
        long longValue = notificationDetails.calledAt.longValue();
        if (notificationDetails.repeatTime != null) {
            Calendar instance = Calendar.getInstance();
            instance.setTimeInMillis(System.currentTimeMillis());
            instance.set(11, notificationDetails.repeatTime.hour.intValue());
            instance.set(12, notificationDetails.repeatTime.minute.intValue());
            instance.set(13, notificationDetails.repeatTime.second.intValue());
            Integer num = notificationDetails.day;
            if (num != null) {
                instance.set(7, num.intValue());
            }
            longValue = instance.getTimeInMillis();
        }
        long calculateNextNotificationTrigger = calculateNextNotificationTrigger(longValue, calculateRepeatIntervalMilliseconds);
        String json = buildGson().toJson((Object) notificationDetails);
        Intent intent = new Intent(context, ScheduledNotificationReceiver.class);
        intent.putExtra(NOTIFICATION_DETAILS, json);
        PendingIntent broadcastPendingIntent = getBroadcastPendingIntent(context, notificationDetails.id.intValue(), intent);
        AlarmManager alarmManager = getAlarmManager(context);
        if (notificationDetails.scheduleMode == null) {
            notificationDetails.scheduleMode = ScheduleMode.inexact;
        }
        if (notificationDetails.scheduleMode.useAllowWhileIdle()) {
            setupAllowWhileIdleAlarm(notificationDetails, alarmManager, calculateNextNotificationTrigger, broadcastPendingIntent);
        } else {
            alarmManager.setInexactRepeating(0, calculateNextNotificationTrigger, calculateRepeatIntervalMilliseconds, broadcastPendingIntent);
        }
        if (bool.booleanValue()) {
            saveScheduledNotification(context, notificationDetails);
        }
    }

    public static void rescheduleNotifications(Context context) {
        Iterator<NotificationDetails> it = loadScheduledNotifications(context).iterator();
        while (it.hasNext()) {
            NotificationDetails next = it.next();
            try {
                if (next.repeatInterval == null) {
                    if (next.repeatIntervalMilliseconds == null) {
                        if (next.timeZoneName != null) {
                            zonedScheduleNotification(context, next, Boolean.FALSE);
                        } else {
                            scheduleNotification(context, next, Boolean.FALSE);
                        }
                    }
                }
                repeatNotification(context, next, Boolean.FALSE);
            } catch (h e4) {
                Log.e(TAG, e4.getMessage());
                removeNotificationFromCache(context, next.id);
            }
        }
    }

    private static Uri retrieveSoundResourceUri(Context context, String str, SoundSource soundSource) {
        if (StringUtils.isNullOrEmpty(str).booleanValue()) {
            return RingtoneManager.getDefaultUri(2);
        }
        if (soundSource == null || soundSource == SoundSource.RawResource) {
            return Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + str);
        } else if (soundSource == SoundSource.Uri) {
            return Uri.parse(str);
        } else {
            return null;
        }
    }

    private static void saveScheduledNotification(Context context, NotificationDetails notificationDetails) {
        ArrayList<NotificationDetails> loadScheduledNotifications = loadScheduledNotifications(context);
        ArrayList arrayList = new ArrayList();
        Iterator<NotificationDetails> it = loadScheduledNotifications.iterator();
        while (it.hasNext()) {
            NotificationDetails next = it.next();
            if (!next.id.equals(notificationDetails.id)) {
                arrayList.add(next);
            }
        }
        arrayList.add(notificationDetails);
        saveScheduledNotifications(context, arrayList);
    }

    private static void saveScheduledNotifications(Context context, ArrayList<NotificationDetails> arrayList) {
        context.getSharedPreferences(SCHEDULED_NOTIFICATIONS, 0).edit().putString(SCHEDULED_NOTIFICATIONS, buildGson().toJson((Object) arrayList)).apply();
    }

    public static void scheduleNextNotification(Context context, NotificationDetails notificationDetails) {
        try {
            if (notificationDetails.scheduledNotificationRepeatFrequency != null) {
                zonedScheduleNextNotification(context, notificationDetails);
            } else if (notificationDetails.matchDateTimeComponents != null) {
                zonedScheduleNextNotificationMatchingDateComponents(context, notificationDetails);
            } else {
                if (notificationDetails.repeatInterval == null) {
                    if (notificationDetails.repeatIntervalMilliseconds == null) {
                        removeNotificationFromCache(context, notificationDetails.id);
                        return;
                    }
                }
                scheduleNextRepeatingNotification(context, notificationDetails);
            }
        } catch (h e4) {
            Log.e(TAG, e4.getMessage());
            removeNotificationFromCache(context, notificationDetails.id);
        }
    }

    private static void scheduleNextRepeatingNotification(Context context, NotificationDetails notificationDetails) {
        long calculateNextNotificationTrigger = calculateNextNotificationTrigger(notificationDetails.calledAt.longValue(), calculateRepeatIntervalMilliseconds(notificationDetails));
        String json = buildGson().toJson((Object) notificationDetails);
        Intent intent = new Intent(context, ScheduledNotificationReceiver.class);
        intent.putExtra(NOTIFICATION_DETAILS, json);
        PendingIntent broadcastPendingIntent = getBroadcastPendingIntent(context, notificationDetails.id.intValue(), intent);
        AlarmManager alarmManager = getAlarmManager(context);
        if (notificationDetails.scheduleMode == null) {
            notificationDetails.scheduleMode = ScheduleMode.exactAllowWhileIdle;
        }
        setupAllowWhileIdleAlarm(notificationDetails, alarmManager, calculateNextNotificationTrigger, broadcastPendingIntent);
        saveScheduledNotification(context, notificationDetails);
    }

    private static void scheduleNotification(Context context, NotificationDetails notificationDetails, Boolean bool) {
        String json = buildGson().toJson((Object) notificationDetails);
        Intent intent = new Intent(context, ScheduledNotificationReceiver.class);
        intent.putExtra(NOTIFICATION_DETAILS, json);
        setupAlarm(notificationDetails, getAlarmManager(context), notificationDetails.millisecondsSinceEpoch.longValue(), getBroadcastPendingIntent(context, notificationDetails.id.intValue(), intent));
        if (bool.booleanValue()) {
            saveScheduledNotification(context, notificationDetails);
        }
    }

    private Boolean sendNotificationPayloadMessage(Intent intent) {
        if (!SELECT_NOTIFICATION.equals(intent.getAction()) && !SELECT_FOREGROUND_NOTIFICATION_ACTION.equals(intent.getAction())) {
            return Boolean.FALSE;
        }
        Map<String, Object> extractNotificationResponseMap = extractNotificationResponseMap(intent);
        if (SELECT_FOREGROUND_NOTIFICATION_ACTION.equals(intent.getAction())) {
            processForegroundNotificationAction(intent, extractNotificationResponseMap);
        }
        this.channel.invokeMethod("didReceiveNotificationResponse", extractNotificationResponseMap);
        return Boolean.TRUE;
    }

    private void setActivity(Activity activity) {
        this.mainActivity = activity;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [C.k, C.I] */
    private static void setBigPictureStyle(Context context, NotificationDetails notificationDetails, C0104n nVar) {
        CharSequence charSequence;
        CharSequence charSequence2;
        BigPictureStyleInformation bigPictureStyleInformation = (BigPictureStyleInformation) notificationDetails.styleInformation;
        ? i6 = new I();
        if (bigPictureStyleInformation.contentTitle != null) {
            if (bigPictureStyleInformation.htmlFormatContentTitle.booleanValue()) {
                charSequence2 = fromHtml(bigPictureStyleInformation.contentTitle);
            } else {
                charSequence2 = bigPictureStyleInformation.contentTitle;
            }
            i6.f1541c = C0104n.b(charSequence2);
        }
        if (bigPictureStyleInformation.summaryText != null) {
            if (bigPictureStyleInformation.htmlFormatSummaryText.booleanValue()) {
                charSequence = fromHtml(bigPictureStyleInformation.summaryText);
            } else {
                charSequence = bigPictureStyleInformation.summaryText;
            }
            i6.f1542d = C0104n.b(charSequence);
            i6.f1539a = true;
        }
        IconCompat iconCompat = null;
        if (bigPictureStyleInformation.hideExpandedLargeIcon.booleanValue()) {
            i6.l((Bitmap) null);
        } else {
            Object obj = bigPictureStyleInformation.largeIcon;
            if (obj != null) {
                i6.l(getBitmapFromSource(context, obj, bigPictureStyleInformation.largeIconBitmapSource));
            }
        }
        Bitmap bitmapFromSource = getBitmapFromSource(context, bigPictureStyleInformation.bigPicture, bigPictureStyleInformation.bigPictureBitmapSource);
        if (bitmapFromSource != null) {
            iconCompat = IconCompat.d(bitmapFromSource);
        }
        i6.f1601e = iconCompat;
        nVar.f(i6);
    }

    private static void setBigTextStyle(NotificationDetails notificationDetails, C0104n nVar) {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        BigTextStyleInformation bigTextStyleInformation = (BigTextStyleInformation) notificationDetails.styleInformation;
        C0102l lVar = new C0102l(0);
        if (bigTextStyleInformation.bigText != null) {
            if (bigTextStyleInformation.htmlFormatBigText.booleanValue()) {
                charSequence3 = fromHtml(bigTextStyleInformation.bigText);
            } else {
                charSequence3 = bigTextStyleInformation.bigText;
            }
            lVar.f1606f = C0104n.b(charSequence3);
        }
        if (bigTextStyleInformation.contentTitle != null) {
            if (bigTextStyleInformation.htmlFormatContentTitle.booleanValue()) {
                charSequence2 = fromHtml(bigTextStyleInformation.contentTitle);
            } else {
                charSequence2 = bigTextStyleInformation.contentTitle;
            }
            lVar.f1541c = C0104n.b(charSequence2);
        }
        if (bigTextStyleInformation.summaryText != null) {
            if (bigTextStyleInformation.htmlFormatSummaryText.booleanValue()) {
                charSequence = fromHtml(bigTextStyleInformation.summaryText);
            } else {
                charSequence = bigTextStyleInformation.summaryText;
            }
            lVar.f1542d = C0104n.b(charSequence);
            lVar.f1539a = true;
        }
        nVar.f(lVar);
    }

    private void setCanScheduleExactNotifications(MethodChannel.Result result) {
        if (Build.VERSION.SDK_INT < 31) {
            result.success(Boolean.TRUE);
        } else {
            result.success(Boolean.valueOf(getAlarmManager(this.applicationContext).canScheduleExactAlarms()));
        }
    }

    private static void setCategory(NotificationDetails notificationDetails, C0104n nVar) {
        String str = notificationDetails.category;
        if (str != null) {
            nVar.f1636x = str;
        }
    }

    private static void setInboxStyle(NotificationDetails notificationDetails, C0104n nVar) {
        CharSequence charSequence;
        CharSequence charSequence2;
        InboxStyleInformation inboxStyleInformation = (InboxStyleInformation) notificationDetails.styleInformation;
        C0102l lVar = new C0102l(1);
        if (inboxStyleInformation.contentTitle != null) {
            if (inboxStyleInformation.htmlFormatContentTitle.booleanValue()) {
                charSequence2 = fromHtml(inboxStyleInformation.contentTitle);
            } else {
                charSequence2 = inboxStyleInformation.contentTitle;
            }
            lVar.f1541c = C0104n.b(charSequence2);
        }
        if (inboxStyleInformation.summaryText != null) {
            if (inboxStyleInformation.htmlFormatSummaryText.booleanValue()) {
                charSequence = fromHtml(inboxStyleInformation.summaryText);
            } else {
                charSequence = inboxStyleInformation.summaryText;
            }
            lVar.f1542d = C0104n.b(charSequence);
            lVar.f1539a = true;
        }
        ArrayList<String> arrayList = inboxStyleInformation.lines;
        if (arrayList != null) {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                CharSequence charSequence3 = next;
                if (inboxStyleInformation.htmlFormatLines.booleanValue()) {
                    charSequence3 = fromHtml(next);
                }
                if (charSequence3 != null) {
                    ((ArrayList) lVar.f1606f).add(C0104n.b(charSequence3));
                }
            }
        }
        nVar.f(lVar);
    }

    private static void setLights(NotificationDetails notificationDetails, C0104n nVar) {
        int i6;
        if (BooleanUtils.getValue(notificationDetails.enableLights) && notificationDetails.ledOnMs != null && notificationDetails.ledOffMs != null) {
            int intValue = notificationDetails.ledColor.intValue();
            int intValue2 = notificationDetails.ledOnMs.intValue();
            int intValue3 = notificationDetails.ledOffMs.intValue();
            Notification notification = nVar.f1612G;
            notification.ledARGB = intValue;
            notification.ledOnMS = intValue2;
            notification.ledOffMS = intValue3;
            if (intValue2 == 0 || intValue3 == 0) {
                i6 = 0;
            } else {
                i6 = 1;
            }
            notification.flags = i6 | (notification.flags & -2);
        }
    }

    private static void setMediaStyle(C0104n nVar) {
        nVar.f(new C0111v(1));
    }

    private static void setMessagingStyle(Context context, NotificationDetails notificationDetails, C0104n nVar) {
        MessagingStyleInformation messagingStyleInformation = (MessagingStyleInformation) notificationDetails.styleInformation;
        C c2 = new C(buildPerson(context, messagingStyleInformation.person));
        c2.f1525i = Boolean.valueOf(BooleanUtils.getValue(messagingStyleInformation.groupConversation));
        String str = messagingStyleInformation.conversationTitle;
        if (str != null) {
            c2.f1524h = str;
        }
        ArrayList<MessageDetails> arrayList = messagingStyleInformation.messages;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<MessageDetails> it = messagingStyleInformation.messages.iterator();
            while (it.hasNext()) {
                B createMessage = createMessage(context, it.next());
                if (createMessage != null) {
                    ArrayList arrayList2 = c2.f1521e;
                    arrayList2.add(createMessage);
                    if (arrayList2.size() > 25) {
                        arrayList2.remove(0);
                    }
                }
            }
        }
        nVar.f(c2);
    }

    private static void setProgress(NotificationDetails notificationDetails, C0104n nVar) {
        if (BooleanUtils.getValue(notificationDetails.showProgress)) {
            int intValue = notificationDetails.maxProgress.intValue();
            int intValue2 = notificationDetails.progress.intValue();
            boolean booleanValue = notificationDetails.indeterminate.booleanValue();
            nVar.f1628p = intValue;
            nVar.f1629q = intValue2;
            nVar.f1630r = booleanValue;
        }
    }

    private static void setSmallIcon(Context context, NotificationDetails notificationDetails, C0104n nVar) {
        if (!StringUtils.isNullOrEmpty(notificationDetails.icon).booleanValue()) {
            nVar.f1612G.icon = getDrawableResourceId(context, notificationDetails.icon);
            return;
        }
        String string = context.getSharedPreferences(SHARED_PREFERENCES_KEY, 0).getString(DEFAULT_ICON, (String) null);
        if (StringUtils.isNullOrEmpty(string).booleanValue()) {
            nVar.f1612G.icon = notificationDetails.iconResourceId.intValue();
        } else {
            nVar.f1612G.icon = getDrawableResourceId(context, string);
        }
    }

    private static void setSound(Context context, NotificationDetails notificationDetails, C0104n nVar) {
        if (BooleanUtils.getValue(notificationDetails.playSound)) {
            nVar.e(retrieveSoundResourceUri(context, notificationDetails.sound, notificationDetails.soundSource));
        } else {
            nVar.e((Uri) null);
        }
    }

    private static void setStyle(Context context, NotificationDetails notificationDetails, C0104n nVar) {
        int i6 = g.f8581c[notificationDetails.style.ordinal()];
        if (i6 == 1) {
            setBigPictureStyle(context, notificationDetails, nVar);
        } else if (i6 == 2) {
            setBigTextStyle(notificationDetails, nVar);
        } else if (i6 == 3) {
            setInboxStyle(notificationDetails, nVar);
        } else if (i6 == 4) {
            setMessagingStyle(context, notificationDetails, nVar);
        } else if (i6 == 5) {
            setMediaStyle(nVar);
        }
    }

    private static void setTimeoutAfter(NotificationDetails notificationDetails, C0104n nVar) {
        Long l5 = notificationDetails.timeoutAfter;
        if (l5 != null) {
            nVar.f1610D = l5.longValue();
        }
    }

    private static void setVibrationPattern(NotificationDetails notificationDetails, C0104n nVar) {
        if (BooleanUtils.getValue(notificationDetails.enableVibration)) {
            long[] jArr = notificationDetails.vibrationPattern;
            if (jArr != null && jArr.length > 0) {
                nVar.f1612G.vibrate = jArr;
                return;
            }
            return;
        }
        nVar.f1612G.vibrate = new long[]{0};
    }

    private static void setVisibility(NotificationDetails notificationDetails, C0104n nVar) {
        int i6;
        Integer num = notificationDetails.visibility;
        if (num != null) {
            int intValue = num.intValue();
            if (intValue != 0) {
                i6 = 1;
                if (intValue != 1) {
                    if (intValue == 2) {
                        i6 = -1;
                    } else {
                        throw new IllegalArgumentException("Unknown index: " + notificationDetails.visibility);
                    }
                }
            } else {
                i6 = 0;
            }
            nVar.f1607A = i6;
        }
    }

    private static void setupAlarm(NotificationDetails notificationDetails, AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        if (notificationDetails.scheduleMode == null) {
            notificationDetails.scheduleMode = ScheduleMode.exact;
        }
        if (notificationDetails.scheduleMode.useAllowWhileIdle()) {
            setupAllowWhileIdleAlarm(notificationDetails, alarmManager, j, pendingIntent);
        } else if (notificationDetails.scheduleMode.useExactAlarm()) {
            checkCanScheduleExactAlarms(alarmManager);
            alarmManager.setExact(0, j, pendingIntent);
        } else if (notificationDetails.scheduleMode.useAlarmClock()) {
            checkCanScheduleExactAlarms(alarmManager);
            alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j, pendingIntent), pendingIntent);
        } else {
            alarmManager.set(0, j, pendingIntent);
        }
    }

    private static void setupAllowWhileIdleAlarm(NotificationDetails notificationDetails, AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        if (notificationDetails.scheduleMode.useExactAlarm()) {
            checkCanScheduleExactAlarms(alarmManager);
            alarmManager.setExactAndAllowWhileIdle(0, j, pendingIntent);
        } else if (notificationDetails.scheduleMode.useAlarmClock()) {
            checkCanScheduleExactAlarms(alarmManager);
            alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j, pendingIntent), pendingIntent);
        } else {
            alarmManager.setAndAllowWhileIdle(0, j, pendingIntent);
        }
    }

    private static void setupNotificationChannel(Context context, NotificationChannelDetails notificationChannelDetails) {
        Integer num;
        int i6;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            b.m();
            String str = notificationChannelDetails.id;
            NotificationChannel c2 = b.c(notificationChannelDetails.importance.intValue(), notificationChannelDetails.name, str);
            c2.setDescription(notificationChannelDetails.description);
            c2.setGroup(notificationChannelDetails.groupId);
            if (notificationChannelDetails.playSound.booleanValue()) {
                Integer num2 = notificationChannelDetails.audioAttributesUsage;
                if (num2 != null) {
                    i6 = num2.intValue();
                } else {
                    i6 = 5;
                }
                c2.setSound(retrieveSoundResourceUri(context, notificationChannelDetails.sound, notificationChannelDetails.soundSource), new AudioAttributes.Builder().setUsage(i6).build());
            } else {
                c2.setSound((Uri) null, (AudioAttributes) null);
            }
            if (BooleanUtils.getValue(notificationChannelDetails.bypassDnd)) {
                if (notificationManager.isNotificationPolicyAccessGranted()) {
                    c2.setBypassDnd(true);
                } else {
                    Log.w(TAG, "Channel '" + notificationChannelDetails.name + "' was set to bypass Do Not Disturb but the OS prevents it.");
                }
            }
            c2.enableVibration(BooleanUtils.getValue(notificationChannelDetails.enableVibration));
            long[] jArr = notificationChannelDetails.vibrationPattern;
            if (jArr != null && jArr.length > 0) {
                c2.setVibrationPattern(jArr);
            }
            boolean value = BooleanUtils.getValue(notificationChannelDetails.enableLights);
            c2.enableLights(value);
            if (value && (num = notificationChannelDetails.ledColor) != null) {
                c2.setLightColor(num.intValue());
            }
            c2.setShowBadge(BooleanUtils.getValue(notificationChannelDetails.showBadge));
            notificationManager.createNotificationChannel(c2);
        }
    }

    private void show(MethodCall methodCall, MethodChannel.Result result) {
        NotificationDetails extractNotificationDetails = extractNotificationDetails(result, (Map) methodCall.arguments());
        if (extractNotificationDetails != null) {
            showNotification(this.applicationContext, extractNotificationDetails);
            result.success((Object) null);
        }
    }

    public static void showNotification(Context context, NotificationDetails notificationDetails) {
        Notification createNotification = createNotification(context, notificationDetails);
        T notificationManager = getNotificationManager(context);
        String str = notificationDetails.tag;
        if (str != null) {
            notificationManager.b(str, notificationDetails.id.intValue(), createNotification);
        } else {
            notificationManager.b((String) null, notificationDetails.id.intValue(), createNotification);
        }
    }

    private void startForegroundService(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.argument("notificationData");
        Integer num = (Integer) methodCall.argument("startType");
        ArrayList arrayList = (ArrayList) methodCall.argument("foregroundServiceTypes");
        if (arrayList != null && arrayList.size() == 0) {
            result.error("ARGUMENT_ERROR", "If foregroundServiceTypes is non-null it must not be empty!", (Object) null);
        } else if (map == null || num == null) {
            result.error("ARGUMENT_ERROR", "An argument passed to startForegroundService was null!", (Object) null);
        } else {
            NotificationDetails extractNotificationDetails = extractNotificationDetails(result, map);
            if (extractNotificationDetails == null) {
                return;
            }
            if (extractNotificationDetails.id.intValue() != 0) {
                k kVar = new k(extractNotificationDetails, num.intValue(), arrayList);
                Intent intent = new Intent(this.applicationContext, j.class);
                intent.putExtra("com.dexterous.flutterlocalnotifications.ForegroundServiceStartParameter", kVar);
                Context context = this.applicationContext;
                if (Build.VERSION.SDK_INT >= 26) {
                    D.a.c(context, intent);
                } else {
                    context.startService(intent);
                }
                result.success((Object) null);
                return;
            }
            result.error("ARGUMENT_ERROR", "The id of the notification for a foreground service must not be 0!", (Object) null);
        }
    }

    private void stopForegroundService(MethodChannel.Result result) {
        this.applicationContext.stopService(new Intent(this.applicationContext, j.class));
        result.success((Object) null);
    }

    private Integer tryParseInt(String str) {
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private void zonedSchedule(MethodCall methodCall, MethodChannel.Result result) {
        NotificationDetails extractNotificationDetails = extractNotificationDetails(result, (Map) methodCall.arguments());
        if (extractNotificationDetails != null) {
            if (extractNotificationDetails.matchDateTimeComponents != null) {
                extractNotificationDetails.scheduledDateTime = getNextFireDateMatchingDateTimeComponents(extractNotificationDetails);
            }
            try {
                zonedScheduleNotification(this.applicationContext, extractNotificationDetails, Boolean.TRUE);
                result.success((Object) null);
            } catch (h e4) {
                result.error(e4.f8582r, e4.getMessage(), (Object) null);
            }
        }
    }

    private static void zonedScheduleNextNotification(Context context, NotificationDetails notificationDetails) {
        String nextFireDate = getNextFireDate(notificationDetails);
        if (nextFireDate != null) {
            notificationDetails.scheduledDateTime = nextFireDate;
            zonedScheduleNotification(context, notificationDetails, Boolean.TRUE);
        }
    }

    private static void zonedScheduleNextNotificationMatchingDateComponents(Context context, NotificationDetails notificationDetails) {
        String nextFireDateMatchingDateTimeComponents = getNextFireDateMatchingDateTimeComponents(notificationDetails);
        if (nextFireDateMatchingDateTimeComponents != null) {
            notificationDetails.scheduledDateTime = nextFireDateMatchingDateTimeComponents;
            zonedScheduleNotification(context, notificationDetails, Boolean.TRUE);
        }
    }

    private static void zonedScheduleNotification(Context context, NotificationDetails notificationDetails, Boolean bool) {
        String json = buildGson().toJson((Object) notificationDetails);
        Intent intent = new Intent(context, ScheduledNotificationReceiver.class);
        intent.putExtra(NOTIFICATION_DETAILS, json);
        setupAlarm(notificationDetails, getAlarmManager(context), ZonedDateTime.of(LocalDateTime.parse(notificationDetails.scheduledDateTime), ZoneId.of(notificationDetails.timeZoneName)).toInstant().toEpochMilli(), getBroadcastPendingIntent(context, notificationDetails.id.intValue(), intent));
        if (bool.booleanValue()) {
            saveScheduledNotification(context, notificationDetails);
        }
    }

    public void hasNotificationPolicyAccess(MethodChannel.Result result) {
        result.success(Boolean.valueOf(((NotificationManager) this.applicationContext.getSystemService("notification")).isNotificationPolicyAccessGranted()));
    }

    public boolean onActivityResult(int i6, int i7, Intent intent) {
        if (i6 != 1 && i6 != 2 && i6 != 3 && i6 != 4) {
            return false;
        }
        i iVar = this.permissionRequestProgress;
        i iVar2 = i.f8586u;
        i iVar3 = i.f8583r;
        if (iVar == iVar2 && i6 == 2 && Build.VERSION.SDK_INT >= 31) {
            this.callback.a(getAlarmManager(this.applicationContext).canScheduleExactAlarms());
            this.permissionRequestProgress = iVar3;
        }
        if (this.permissionRequestProgress == i.f8587v && i6 == 3 && Build.VERSION.SDK_INT >= 34) {
            this.callback.a(((NotificationManager) this.applicationContext.getSystemService("notification")).canUseFullScreenIntent());
            this.permissionRequestProgress = iVar3;
        }
        if (this.permissionRequestProgress == i.f8585t && i6 == 4) {
            this.callback.a(((NotificationManager) this.applicationContext.getSystemService("notification")).isNotificationPolicyAccessGranted());
            this.permissionRequestProgress = iVar3;
        }
        return true;
    }

    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.addOnNewIntentListener(this);
        activityPluginBinding.addRequestPermissionsResultListener(this);
        activityPluginBinding.addActivityResultListener(this);
        Activity activity = activityPluginBinding.getActivity();
        this.mainActivity = activity;
        Intent intent = activity.getIntent();
        if (!launchedActivityFromHistory(intent) && SELECT_FOREGROUND_NOTIFICATION_ACTION.equals(intent.getAction())) {
            processForegroundNotificationAction(intent, extractNotificationResponseMap(intent));
        }
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.applicationContext = flutterPluginBinding.getApplicationContext();
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), METHOD_CHANNEL);
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    public void onDetachedFromActivity() {
        this.mainActivity = null;
    }

    public void onDetachedFromActivityForConfigChanges() {
        this.mainActivity = null;
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.channel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        this.channel = null;
        this.applicationContext = null;
    }

    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -2096263152:
                if (str.equals(STOP_FOREGROUND_SERVICE)) {
                    c2 = 0;
                    break;
                }
                break;
            case -2041662895:
                if (str.equals(GET_NOTIFICATION_CHANNELS_METHOD)) {
                    c2 = 1;
                    break;
                }
                break;
            case -1873731438:
                if (str.equals(DELETE_NOTIFICATION_CHANNEL_GROUP_METHOD)) {
                    c2 = 2;
                    break;
                }
                break;
            case -1785484984:
                if (str.equals(REQUEST_NOTIFICATIONS_PERMISSION_METHOD)) {
                    c2 = 3;
                    break;
                }
                break;
            case -1624574341:
                if (str.equals(HAS_NOTIFICATION_POLICY_ACCESS_METHOD)) {
                    c2 = 4;
                    break;
                }
                break;
            case -1367724422:
                if (str.equals(CANCEL_METHOD)) {
                    c2 = 5;
                    break;
                }
                break;
            case -1108601471:
                if (str.equals(REQUEST_EXACT_ALARMS_PERMISSION_METHOD)) {
                    c2 = 6;
                    break;
                }
                break;
            case -950516363:
                if (str.equals(REQUEST_FULL_SCREEN_INTENT_PERMISSION_METHOD)) {
                    c2 = 7;
                    break;
                }
                break;
            case -799130106:
                if (str.equals(PENDING_NOTIFICATION_REQUESTS_METHOD)) {
                    c2 = 8;
                    break;
                }
                break;
            case -321037320:
                if (str.equals(CANCEL_ALL_PENDING_NOTIFICATIONS_METHOD)) {
                    c2 = 9;
                    break;
                }
                break;
            case -208611345:
                if (str.equals(GET_NOTIFICATION_APP_LAUNCH_DETAILS_METHOD)) {
                    c2 = 10;
                    break;
                }
                break;
            case 3529469:
                if (str.equals(SHOW_METHOD)) {
                    c2 = 11;
                    break;
                }
                break;
            case 6625712:
                if (str.equals(PERIODICALLY_SHOW_METHOD)) {
                    c2 = 12;
                    break;
                }
                break;
            case 116003316:
                if (str.equals(GET_ACTIVE_NOTIFICATION_MESSAGING_STYLE_METHOD)) {
                    c2 = 13;
                    break;
                }
                break;
            case 476547271:
                if (str.equals(CANCEL_ALL_METHOD)) {
                    c2 = 14;
                    break;
                }
                break;
            case 548573423:
                if (str.equals(ZONED_SCHEDULE_METHOD)) {
                    c2 = 15;
                    break;
                }
                break;
            case 767006947:
                if (str.equals(CREATE_NOTIFICATION_CHANNEL_GROUP_METHOD)) {
                    c2 = 16;
                    break;
                }
                break;
            case 825311171:
                if (str.equals(GET_CALLBACK_HANDLE_METHOD)) {
                    c2 = 17;
                    break;
                }
                break;
            case 871091088:
                if (str.equals(INITIALIZE_METHOD)) {
                    c2 = 18;
                    break;
                }
                break;
            case 891942317:
                if (str.equals(ARE_NOTIFICATIONS_ENABLED_METHOD)) {
                    c2 = 19;
                    break;
                }
                break;
            case 972029712:
                if (str.equals(CAN_SCHEDULE_EXACT_NOTIFICATIONS_METHOD)) {
                    c2 = 20;
                    break;
                }
                break;
            case 1008472557:
                if (str.equals(DELETE_NOTIFICATION_CHANNEL_METHOD)) {
                    c2 = 21;
                    break;
                }
                break;
            case 1207771056:
                if (str.equals(START_FOREGROUND_SERVICE)) {
                    c2 = 22;
                    break;
                }
                break;
            case 1594833996:
                if (str.equals(GET_ACTIVE_NOTIFICATIONS_METHOD)) {
                    c2 = 23;
                    break;
                }
                break;
            case 1653467900:
                if (str.equals(CREATE_NOTIFICATION_CHANNEL_METHOD)) {
                    c2 = 24;
                    break;
                }
                break;
            case 2017789808:
                if (str.equals(REQUEST_NOTIFICATION_POLICY_ACCESS_METHOD)) {
                    c2 = 25;
                    break;
                }
                break;
            case 2147197514:
                if (str.equals(PERIODICALLY_SHOW_WITH_DURATION_METHOD)) {
                    c2 = 26;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                stopForegroundService(result);
                return;
            case 1:
                getNotificationChannels(result);
                return;
            case 2:
                deleteNotificationChannelGroup(methodCall, result);
                return;
            case 3:
                requestNotificationsPermission(new c(result));
                return;
            case 4:
                hasNotificationPolicyAccess(result);
                return;
            case 5:
                cancel(methodCall, result);
                return;
            case 6:
                requestExactAlarmsPermission(new d(result));
                return;
            case 7:
                requestFullScreenIntentPermission(new e(result));
                return;
            case 8:
                pendingNotificationRequests(result);
                return;
            case 9:
                cancelAllPendingNotifications(result);
                return;
            case 10:
                getNotificationAppLaunchDetails(result);
                return;
            case 11:
                show(methodCall, result);
                return;
            case 12:
                repeat(methodCall, result);
                return;
            case 13:
                getActiveNotificationMessagingStyle(methodCall, result);
                return;
            case 14:
                cancelAllNotifications(result);
                return;
            case 15:
                zonedSchedule(methodCall, result);
                return;
            case 16:
                createNotificationChannelGroup(methodCall, result);
                return;
            case 17:
                getCallbackHandle(result);
                return;
            case 18:
                initialize(methodCall, result);
                return;
            case 19:
                areNotificationsEnabled(result);
                return;
            case 20:
                setCanScheduleExactNotifications(result);
                return;
            case 21:
                deleteNotificationChannel(methodCall, result);
                return;
            case Build.API_LEVELS.API_22 /*22*/:
                startForegroundService(methodCall, result);
                return;
            case Build.API_LEVELS.API_23 /*23*/:
                getActiveNotifications(result);
                return;
            case 24:
                createNotificationChannel(methodCall, result);
                return;
            case Build.API_LEVELS.API_25 /*25*/:
                requestNotificationPolicyAccess(new f(result));
                return;
            case Build.API_LEVELS.API_26 /*26*/:
                repeat(methodCall, result);
                return;
            default:
                result.notImplemented();
                return;
        }
    }

    public boolean onNewIntent(Intent intent) {
        Activity activity;
        boolean booleanValue = sendNotificationPayloadMessage(intent).booleanValue();
        if (booleanValue && (activity = this.mainActivity) != null) {
            activity.setIntent(intent);
        }
        return booleanValue;
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.addOnNewIntentListener(this);
        activityPluginBinding.addRequestPermissionsResultListener(this);
        activityPluginBinding.addActivityResultListener(this);
        this.mainActivity = activityPluginBinding.getActivity();
    }

    public boolean onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        boolean z3 = false;
        if (this.permissionRequestProgress == i.f8584s && i6 == 1) {
            if (iArr.length > 0 && iArr[0] == 0) {
                z3 = true;
            }
            this.callback.a(z3);
            this.permissionRequestProgress = i.f8583r;
        }
        return z3;
    }

    public void requestExactAlarmsPermission(l lVar) {
        i iVar = this.permissionRequestProgress;
        i iVar2 = i.f8583r;
        if (iVar != iVar2) {
            lVar.b();
            return;
        }
        this.callback = lVar;
        if (Build.VERSION.SDK_INT < 31) {
            lVar.a(true);
        } else if (!getAlarmManager(this.applicationContext).canScheduleExactAlarms()) {
            this.permissionRequestProgress = i.f8586u;
            Activity activity = this.mainActivity;
            activity.startActivityForResult(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse("package:" + this.applicationContext.getPackageName())), 2);
        } else {
            this.callback.a(true);
            this.permissionRequestProgress = iVar2;
        }
    }

    public void requestFullScreenIntentPermission(l lVar) {
        i iVar = this.permissionRequestProgress;
        i iVar2 = i.f8583r;
        if (iVar != iVar2) {
            lVar.b();
            return;
        }
        this.callback = lVar;
        if (Build.VERSION.SDK_INT >= 34) {
            getAlarmManager(this.applicationContext);
            if (!((NotificationManager) this.applicationContext.getSystemService("notification")).canUseFullScreenIntent()) {
                this.permissionRequestProgress = i.f8587v;
                Activity activity = this.mainActivity;
                activity.startActivityForResult(new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT", Uri.parse("package:" + this.applicationContext.getPackageName())), 3);
                return;
            }
            this.callback.a(true);
            this.permissionRequestProgress = iVar2;
            return;
        }
        lVar.a(true);
    }

    public void requestNotificationPolicyAccess(l lVar) {
        i iVar = this.permissionRequestProgress;
        i iVar2 = i.f8583r;
        if (iVar != iVar2) {
            lVar.b();
            return;
        }
        this.callback = lVar;
        if (((NotificationManager) this.applicationContext.getSystemService("notification")).isNotificationPolicyAccessGranted()) {
            this.callback.a(true);
            this.permissionRequestProgress = iVar2;
            return;
        }
        this.permissionRequestProgress = i.f8585t;
        this.mainActivity.startActivityForResult(new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS"), 4);
    }

    public void requestNotificationsPermission(l lVar) {
        i iVar = this.permissionRequestProgress;
        i iVar2 = i.f8583r;
        if (iVar != iVar2) {
            lVar.b();
            return;
        }
        this.callback = lVar;
        if (Build.VERSION.SDK_INT < 33) {
            this.callback.a(new T(this.mainActivity).f1569b.areNotificationsEnabled());
        } else if (c.a(this.mainActivity, "android.permission.POST_NOTIFICATIONS") == 0) {
            this.callback.a(true);
            this.permissionRequestProgress = iVar2;
        } else {
            this.permissionRequestProgress = i.f8584s;
            C0092b.d(this.mainActivity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 1);
        }
    }
}
