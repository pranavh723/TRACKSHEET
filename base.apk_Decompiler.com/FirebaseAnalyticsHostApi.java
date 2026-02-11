package io.flutter.plugins.firebase.analytics;

import F0.c;
import Y4.d;
import Y4.i;
import Y4.j;
import Y4.l;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import java.util.Map;
import n5.h;

public interface FirebaseAnalyticsHostApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final d codec$delegate = new j(new c(3));

        private Companion() {
        }

        /* access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseAnalyticsPigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseAnalyticsPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, String str, int i6, Object obj) {
            if ((i6 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, firebaseAnalyticsHostApi, str);
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$12$lambda$11(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.Boolean", obj2);
            firebaseAnalyticsHostApi.setAnalyticsCollectionEnabled(((Boolean) obj2).booleanValue(), new b(reply, 4));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$12$lambda$11$lambda$10(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$15$lambda$14(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            firebaseAnalyticsHostApi.resetAnalyticsData(new b(reply, 2));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$15$lambda$14$lambda$13(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$18$lambda$17(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.Long", obj2);
            firebaseAnalyticsHostApi.setSessionTimeoutDuration(((Long) obj2).longValue(), new b(reply, 10));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$18$lambda$17$lambda$16(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$21$lambda$20(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>", obj2);
            firebaseAnalyticsHostApi.setConsent((Map) obj2, new b(reply, 7));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$21$lambda$20$lambda$19(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$24$lambda$23(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            firebaseAnalyticsHostApi.setDefaultEventParameters((Map) ((List) obj).get(0), new b(reply, 3));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$24$lambda$23$lambda$22(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$27$lambda$26(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            firebaseAnalyticsHostApi.getAppInstanceId(new b(reply, 9));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$27$lambda$26$lambda$25(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                Object obj = iVar.f6966r;
                if (obj instanceof Y4.h) {
                    obj = null;
                }
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((String) obj));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$3$lambda$2(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>", obj2);
            firebaseAnalyticsHostApi.logEvent((Map) obj2, new b(reply, 5));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$3$lambda$2$lambda$1(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$30$lambda$29(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            firebaseAnalyticsHostApi.getSessionId(new b(reply, 0));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$30$lambda$29$lambda$28(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                Object obj = iVar.f6966r;
                if (obj instanceof Y4.h) {
                    obj = null;
                }
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((Long) obj));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$33$lambda$32(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>", obj2);
            firebaseAnalyticsHostApi.initiateOnDeviceConversionMeasurement((Map) obj2, new b(reply, 1));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$33$lambda$32$lambda$31(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$6$lambda$5(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            firebaseAnalyticsHostApi.setUserId((String) ((List) obj).get(0), new b(reply, 8));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$6$lambda$5$lambda$4(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$9$lambda$8(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list = (List) obj;
            Object obj2 = list.get(0);
            h.c("null cannot be cast to non-null type kotlin.String", obj2);
            firebaseAnalyticsHostApi.setUserProperty((String) obj2, (String) list.get(1), new b(reply, 6));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$9$lambda$8$lambda$7(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, FirebaseAnalyticsHostApi firebaseAnalyticsHostApi) {
            h.e("binaryMessenger", binaryMessenger);
            setUp$default(this, binaryMessenger, firebaseAnalyticsHostApi, (String) null, 4, (Object) null);
        }

        public final void setUp(BinaryMessenger binaryMessenger, FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, String str) {
            h.e("binaryMessenger", binaryMessenger);
            h.e("messageChannelSuffix", str);
            String concat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.logEvent", concat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                basicMessageChannel.setMessageHandler(new a(firebaseAnalyticsHostApi, 0));
            } else {
                basicMessageChannel.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setUserId", concat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                basicMessageChannel2.setMessageHandler(new a(firebaseAnalyticsHostApi, 3));
            } else {
                basicMessageChannel2.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setUserProperty", concat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                basicMessageChannel3.setMessageHandler(new a(firebaseAnalyticsHostApi, 4));
            } else {
                basicMessageChannel3.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setAnalyticsCollectionEnabled", concat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                basicMessageChannel4.setMessageHandler(new a(firebaseAnalyticsHostApi, 5));
            } else {
                basicMessageChannel4.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.resetAnalyticsData", concat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                basicMessageChannel5.setMessageHandler(new a(firebaseAnalyticsHostApi, 6));
            } else {
                basicMessageChannel5.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setSessionTimeoutDuration", concat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                basicMessageChannel6.setMessageHandler(new a(firebaseAnalyticsHostApi, 7));
            } else {
                basicMessageChannel6.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setConsent", concat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                basicMessageChannel7.setMessageHandler(new a(firebaseAnalyticsHostApi, 8));
            } else {
                basicMessageChannel7.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setDefaultEventParameters", concat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                basicMessageChannel8.setMessageHandler(new a(firebaseAnalyticsHostApi, 9));
            } else {
                basicMessageChannel8.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.getAppInstanceId", concat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                basicMessageChannel9.setMessageHandler(new a(firebaseAnalyticsHostApi, 10));
            } else {
                basicMessageChannel9.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.getSessionId", concat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                basicMessageChannel10.setMessageHandler(new a(firebaseAnalyticsHostApi, 1));
            } else {
                basicMessageChannel10.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.initiateOnDeviceConversionMeasurement", concat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                basicMessageChannel11.setMessageHandler(new a(firebaseAnalyticsHostApi, 2));
            } else {
                basicMessageChannel11.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
        }
    }

    void getAppInstanceId(m5.l lVar);

    void getSessionId(m5.l lVar);

    void initiateOnDeviceConversionMeasurement(Map<String, String> map, m5.l lVar);

    void logEvent(Map<String, ? extends Object> map, m5.l lVar);

    void resetAnalyticsData(m5.l lVar);

    void setAnalyticsCollectionEnabled(boolean z3, m5.l lVar);

    void setConsent(Map<String, Boolean> map, m5.l lVar);

    void setDefaultEventParameters(Map<String, ? extends Object> map, m5.l lVar);

    void setSessionTimeoutDuration(long j, m5.l lVar);

    void setUserId(String str, m5.l lVar);

    void setUserProperty(String str, String str2, m5.l lVar);
}
