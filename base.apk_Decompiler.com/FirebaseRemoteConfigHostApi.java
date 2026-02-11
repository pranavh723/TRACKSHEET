package io.flutter.plugins.firebase.firebaseremoteconfig;

import F0.c;
import Y4.d;
import Y4.i;
import Y4.j;
import Y4.l;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.analytics.b;
import java.util.List;
import java.util.Map;
import n5.h;

public interface FirebaseRemoteConfigHostApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final d codec$delegate = new j(new c(4));

        private Companion() {
        }

        /* access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseRemoteConfigPigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseRemoteConfigPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, FirebaseRemoteConfigHostApi firebaseRemoteConfigHostApi, String str, int i6, Object obj) {
            if ((i6 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, firebaseRemoteConfigHostApi, str);
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$12$lambda$11(FirebaseRemoteConfigHostApi firebaseRemoteConfigHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list = (List) obj;
            Object obj2 = list.get(0);
            h.c("null cannot be cast to non-null type kotlin.String", obj2);
            Object obj3 = list.get(1);
            h.c("null cannot be cast to non-null type io.flutter.plugins.firebase.firebaseremoteconfig.RemoteConfigPigeonSettings", obj3);
            firebaseRemoteConfigHostApi.setConfigSettings((String) obj2, (RemoteConfigPigeonSettings) obj3, new b(reply, 15));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$12$lambda$11$lambda$10(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$15$lambda$14(FirebaseRemoteConfigHostApi firebaseRemoteConfigHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list = (List) obj;
            Object obj2 = list.get(0);
            h.c("null cannot be cast to non-null type kotlin.String", obj2);
            Object obj3 = list.get(1);
            h.c("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>", obj3);
            firebaseRemoteConfigHostApi.setDefaults((String) obj2, (Map) obj3, new b(reply, 11));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$15$lambda$14$lambda$13(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$18$lambda$17(FirebaseRemoteConfigHostApi firebaseRemoteConfigHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.String", obj2);
            firebaseRemoteConfigHostApi.ensureInitialized((String) obj2, new b(reply, 14));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$18$lambda$17$lambda$16(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$21$lambda$20(FirebaseRemoteConfigHostApi firebaseRemoteConfigHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list = (List) obj;
            Object obj2 = list.get(0);
            h.c("null cannot be cast to non-null type kotlin.String", obj2);
            Object obj3 = list.get(1);
            h.c("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>", obj3);
            firebaseRemoteConfigHostApi.setCustomSignals((String) obj2, (Map) obj3, new b(reply, 17));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$21$lambda$20$lambda$19(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$24$lambda$23(FirebaseRemoteConfigHostApi firebaseRemoteConfigHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.String", obj2);
            firebaseRemoteConfigHostApi.getAll((String) obj2, new b(reply, 16));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$24$lambda$23$lambda$22(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                Object obj = iVar.f6966r;
                if (obj instanceof Y4.h) {
                    obj = null;
                }
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapResult((Map) obj));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$27$lambda$26(FirebaseRemoteConfigHostApi firebaseRemoteConfigHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.String", obj2);
            firebaseRemoteConfigHostApi.getProperties((String) obj2, new b(reply, 13));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$27$lambda$26$lambda$25(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                Object obj = iVar.f6966r;
                if (obj instanceof Y4.h) {
                    obj = null;
                }
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapResult((Map) obj));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$3$lambda$2(FirebaseRemoteConfigHostApi firebaseRemoteConfigHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.String", obj2);
            firebaseRemoteConfigHostApi.fetch((String) obj2, new b(reply, 18));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$3$lambda$2$lambda$1(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapResult((Object) null));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$6$lambda$5(FirebaseRemoteConfigHostApi firebaseRemoteConfigHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.String", obj2);
            firebaseRemoteConfigHostApi.fetchAndActivate((String) obj2, new b(reply, 12));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$6$lambda$5$lambda$4(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                Object obj = iVar.f6966r;
                if (obj instanceof Y4.h) {
                    obj = null;
                }
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUp$lambda$9$lambda$8(FirebaseRemoteConfigHostApi firebaseRemoteConfigHostApi, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.String", obj2);
            firebaseRemoteConfigHostApi.activate((String) obj2, new b(reply, 19));
        }

        /* access modifiers changed from: private */
        public static final l setUp$lambda$9$lambda$8$lambda$7(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                Object obj = iVar.f6966r;
                if (obj instanceof Y4.h) {
                    obj = null;
                }
                reply.reply(GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return l.f6971a;
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, FirebaseRemoteConfigHostApi firebaseRemoteConfigHostApi) {
            h.e("binaryMessenger", binaryMessenger);
            setUp$default(this, binaryMessenger, firebaseRemoteConfigHostApi, (String) null, 4, (Object) null);
        }

        public final void setUp(BinaryMessenger binaryMessenger, FirebaseRemoteConfigHostApi firebaseRemoteConfigHostApi, String str) {
            h.e("binaryMessenger", binaryMessenger);
            h.e("messageChannelSuffix", str);
            String concat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_remote_config_platform_interface.FirebaseRemoteConfigHostApi.fetch", concat), getCodec());
            if (firebaseRemoteConfigHostApi != null) {
                basicMessageChannel.setMessageHandler(new a(firebaseRemoteConfigHostApi, 0));
            } else {
                basicMessageChannel.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_remote_config_platform_interface.FirebaseRemoteConfigHostApi.fetchAndActivate", concat), getCodec());
            if (firebaseRemoteConfigHostApi != null) {
                basicMessageChannel2.setMessageHandler(new a(firebaseRemoteConfigHostApi, 1));
            } else {
                basicMessageChannel2.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_remote_config_platform_interface.FirebaseRemoteConfigHostApi.activate", concat), getCodec());
            if (firebaseRemoteConfigHostApi != null) {
                basicMessageChannel3.setMessageHandler(new a(firebaseRemoteConfigHostApi, 2));
            } else {
                basicMessageChannel3.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_remote_config_platform_interface.FirebaseRemoteConfigHostApi.setConfigSettings", concat), getCodec());
            if (firebaseRemoteConfigHostApi != null) {
                basicMessageChannel4.setMessageHandler(new a(firebaseRemoteConfigHostApi, 3));
            } else {
                basicMessageChannel4.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_remote_config_platform_interface.FirebaseRemoteConfigHostApi.setDefaults", concat), getCodec());
            if (firebaseRemoteConfigHostApi != null) {
                basicMessageChannel5.setMessageHandler(new a(firebaseRemoteConfigHostApi, 4));
            } else {
                basicMessageChannel5.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_remote_config_platform_interface.FirebaseRemoteConfigHostApi.ensureInitialized", concat), getCodec());
            if (firebaseRemoteConfigHostApi != null) {
                basicMessageChannel6.setMessageHandler(new a(firebaseRemoteConfigHostApi, 5));
            } else {
                basicMessageChannel6.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_remote_config_platform_interface.FirebaseRemoteConfigHostApi.setCustomSignals", concat), getCodec());
            if (firebaseRemoteConfigHostApi != null) {
                basicMessageChannel7.setMessageHandler(new a(firebaseRemoteConfigHostApi, 6));
            } else {
                basicMessageChannel7.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_remote_config_platform_interface.FirebaseRemoteConfigHostApi.getAll", concat), getCodec());
            if (firebaseRemoteConfigHostApi != null) {
                basicMessageChannel8.setMessageHandler(new a(firebaseRemoteConfigHostApi, 7));
            } else {
                basicMessageChannel8.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, A.d.j("dev.flutter.pigeon.firebase_remote_config_platform_interface.FirebaseRemoteConfigHostApi.getProperties", concat), getCodec());
            if (firebaseRemoteConfigHostApi != null) {
                basicMessageChannel9.setMessageHandler(new a(firebaseRemoteConfigHostApi, 8));
            } else {
                basicMessageChannel9.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
        }
    }

    void activate(String str, m5.l lVar);

    void ensureInitialized(String str, m5.l lVar);

    void fetch(String str, m5.l lVar);

    void fetchAndActivate(String str, m5.l lVar);

    void getAll(String str, m5.l lVar);

    void getProperties(String str, m5.l lVar);

    void setConfigSettings(String str, RemoteConfigPigeonSettings remoteConfigPigeonSettings, m5.l lVar);

    void setCustomSignals(String str, Map<String, ? extends Object> map, m5.l lVar);

    void setDefaults(String str, Map<String, ? extends Object> map, m5.l lVar);
}
