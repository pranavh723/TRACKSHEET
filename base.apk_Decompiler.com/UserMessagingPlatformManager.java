package io.flutter.plugins.googlemobileads.usermessagingplatform;

import H2.g;
import android.app.Activity;
import android.content.Context;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import w2.C2770b;
import w2.H;
import w2.M;

public class UserMessagingPlatformManager implements MethodChannel.MethodCallHandler {
    private static final String INTERNAL_ERROR_CODE = "0";
    private static final String METHOD_CHANNEL_NAME = "plugins.flutter.io/google_mobile_ads/ump";
    private Activity activity;
    private g consentInformation;
    private final Context context;
    private final MethodChannel methodChannel;
    /* access modifiers changed from: private */
    public final UserMessagingCodec userMessagingCodec;

    /* renamed from: io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager$6  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$ump$ConsentInformation$PrivacyOptionsRequirementStatus;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x000d */
        static {
            /*
                r0 = 3
                int[] r0 = v.C2717e.e(r0)
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$google$android$ump$ConsentInformation$PrivacyOptionsRequirementStatus = r0
                r1 = 1
                r0[r1] = r1     // Catch:{ NoSuchFieldError -> 0x000d }
            L_0x000d:
                int[] r0 = $SwitchMap$com$google$android$ump$ConsentInformation$PrivacyOptionsRequirementStatus     // Catch:{ NoSuchFieldError -> 0x0012 }
                r1 = 2
                r0[r1] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager.AnonymousClass6.<clinit>():void");
        }
    }

    public UserMessagingPlatformManager(BinaryMessenger binaryMessenger, Context context2) {
        UserMessagingCodec userMessagingCodec2 = new UserMessagingCodec();
        this.userMessagingCodec = userMessagingCodec2;
        MethodChannel methodChannel2 = new MethodChannel(binaryMessenger, METHOD_CHANNEL_NAME, new StandardMethodCodec(userMessagingCodec2));
        this.methodChannel = methodChannel2;
        methodChannel2.setMethodCallHandler(this);
        this.context = context2;
    }

    private g getConsentInformation() {
        g gVar = this.consentInformation;
        if (gVar != null) {
            return gVar;
        }
        M m6 = (M) ((H) C2770b.c(this.context).f22187x).a();
        this.consentInformation = m6;
        return m6;
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r13v14, types: [H2.h, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r13, final io.flutter.plugin.common.MethodChannel.Result r14) {
        /*
            r12 = this;
            r0 = 3
            java.lang.String r1 = r13.method
            r1.getClass()
            r2 = 2
            r3 = 0
            r4 = 1
            r5 = 0
            r6 = -1
            int r7 = r1.hashCode()
            switch(r7) {
                case -2068759970: goto L_0x008b;
                case -1987766237: goto L_0x0080;
                case -1310145901: goto L_0x0075;
                case -971145086: goto L_0x006a;
                case -878979462: goto L_0x005f;
                case -689237714: goto L_0x0054;
                case -585732218: goto L_0x0049;
                case -497439839: goto L_0x003e;
                case -309829158: goto L_0x0030;
                case 504907168: goto L_0x0022;
                case 665104519: goto L_0x0014;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0095
        L_0x0014:
            java.lang.String r7 = "ConsentInformation#getConsentStatus"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L_0x001e
            goto L_0x0095
        L_0x001e:
            r6 = 10
            goto L_0x0095
        L_0x0022:
            java.lang.String r7 = "ConsentInformation#canRequestAds"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L_0x002c
            goto L_0x0095
        L_0x002c:
            r6 = 9
            goto L_0x0095
        L_0x0030:
            java.lang.String r7 = "ConsentInformation#getPrivacyOptionsRequirementStatus"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L_0x003a
            goto L_0x0095
        L_0x003a:
            r6 = 8
            goto L_0x0095
        L_0x003e:
            java.lang.String r7 = "UserMessagingPlatform#loadConsentForm"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L_0x0047
            goto L_0x0095
        L_0x0047:
            r6 = 7
            goto L_0x0095
        L_0x0049:
            java.lang.String r7 = "ConsentInformation#isConsentFormAvailable"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L_0x0052
            goto L_0x0095
        L_0x0052:
            r6 = 6
            goto L_0x0095
        L_0x0054:
            java.lang.String r7 = "UserMessagingPlatform#showPrivacyOptionsForm"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L_0x005d
            goto L_0x0095
        L_0x005d:
            r6 = 5
            goto L_0x0095
        L_0x005f:
            java.lang.String r7 = "ConsentForm#dispose"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L_0x0068
            goto L_0x0095
        L_0x0068:
            r6 = 4
            goto L_0x0095
        L_0x006a:
            java.lang.String r7 = "ConsentForm#show"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L_0x0073
            goto L_0x0095
        L_0x0073:
            r6 = r0
            goto L_0x0095
        L_0x0075:
            java.lang.String r7 = "ConsentInformation#requestConsentInfoUpdate"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L_0x007e
            goto L_0x0095
        L_0x007e:
            r6 = r2
            goto L_0x0095
        L_0x0080:
            java.lang.String r7 = "UserMessagingPlatform#loadAndShowConsentFormIfRequired"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L_0x0089
            goto L_0x0095
        L_0x0089:
            r6 = r4
            goto L_0x0095
        L_0x008b:
            java.lang.String r7 = "ConsentInformation#reset"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L_0x0094
            goto L_0x0095
        L_0x0094:
            r6 = r3
        L_0x0095:
            switch(r6) {
                case 0: goto L_0x0314;
                case 1: goto L_0x02c8;
                case 2: goto L_0x026e;
                case 3: goto L_0x024f;
                case 4: goto L_0x0234;
                case 5: goto L_0x012e;
                case 6: goto L_0x0115;
                case 7: goto L_0x00f7;
                case 8: goto L_0x00cd;
                case 9: goto L_0x00bb;
                case 10: goto L_0x009c;
                default: goto L_0x0098;
            }
        L_0x0098:
            r14.notImplemented()
            return
        L_0x009c:
            H2.g r13 = r12.getConsentInformation()
            w2.M r13 = (w2.M) r13
            boolean r0 = r13.c()
            if (r0 != 0) goto L_0x00a9
            goto L_0x00b3
        L_0x00a9:
            w2.e r13 = r13.f22164a
            java.lang.String r0 = "consent_status"
            android.content.SharedPreferences r13 = r13.f22199b
            int r3 = r13.getInt(r0, r3)
        L_0x00b3:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r3)
            r14.success(r13)
            return
        L_0x00bb:
            H2.g r13 = r12.getConsentInformation()
            w2.M r13 = (w2.M) r13
            boolean r13 = r13.a()
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            r14.success(r13)
            return
        L_0x00cd:
            H2.g r13 = r12.getConsentInformation()
            w2.M r13 = (w2.M) r13
            int r13 = r13.b()
            int r13 = v.C2717e.d(r13)
            if (r13 == r4) goto L_0x00ef
            if (r13 == r2) goto L_0x00e7
            java.lang.Integer r13 = java.lang.Integer.valueOf(r2)
            r14.success(r13)
            return
        L_0x00e7:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)
            r14.success(r13)
            return
        L_0x00ef:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r3)
            r14.success(r13)
            return
        L_0x00f7:
            android.content.Context r13 = r12.context
            io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager$3 r0 = new io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager$3
            r0.<init>(r14)
            io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager$4 r1 = new io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager$4
            r1.<init>(r14)
            w2.b r13 = w2.C2770b.c(r13)
            java.lang.Object r13 = r13.f22185v
            w2.H r13 = (w2.H) r13
            java.lang.Object r13 = r13.a()
            w2.k r13 = (w2.C2779k) r13
            r13.a(r0, r1)
            return
        L_0x0115:
            H2.g r13 = r12.getConsentInformation()
            w2.M r13 = (w2.M) r13
            w2.k r13 = r13.f22166c
            java.util.concurrent.atomic.AtomicReference r13 = r13.f22222c
            java.lang.Object r13 = r13.get()
            if (r13 == 0) goto L_0x0126
            r3 = r4
        L_0x0126:
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r3)
            r14.success(r13)
            return
        L_0x012e:
            r13 = r2
            android.app.Activity r2 = r12.activity
            if (r2 != 0) goto L_0x013b
            java.lang.String r13 = "0"
            java.lang.String r0 = "UserMessagingPlatform#showPrivacyOptionsForm called before plugin has been registered to an activity."
            r14.error(r13, r0, r5)
            return
        L_0x013b:
            io.flutter.plugins.googlemobileads.usermessagingplatform.a r1 = new io.flutter.plugins.googlemobileads.usermessagingplatform.a
            r1.<init>(r14, r4)
            w2.b r14 = w2.C2770b.c(r2)
            java.lang.Object r14 = r14.f22185v
            w2.H r14 = (w2.H) r14
            java.lang.Object r14 = r14.a()
            w2.k r14 = (w2.C2779k) r14
            r14.getClass()
            w2.u.a()
            w2.b r5 = w2.C2770b.c(r2)
            java.lang.Object r5 = r5.f22187x
            w2.H r5 = (w2.H) r5
            java.lang.Object r5 = r5.a()
            w2.M r5 = (w2.M) r5
            if (r5 != 0) goto L_0x016f
            android.os.Handler r13 = w2.u.f22251a
            w2.j r14 = new w2.j
            r14.<init>(r1, r3)
            r13.post(r14)
            return
        L_0x016f:
            w2.k r6 = r5.f22166c
            java.util.concurrent.atomic.AtomicReference r6 = r6.f22222c
            java.lang.Object r6 = r6.get()
            if (r6 == 0) goto L_0x017a
            r3 = r4
        L_0x017a:
            if (r3 != 0) goto L_0x0182
            int r3 = r5.b()
            if (r3 != r13) goto L_0x0186
        L_0x0182:
            r3 = r2
            r6 = r5
            goto L_0x01fc
        L_0x0186:
            android.os.Handler r13 = w2.u.f22251a
            w2.j r14 = new w2.j
            r14.<init>(r1, r4)
            r13.post(r14)
            boolean r13 = r5.c()
            if (r13 == 0) goto L_0x019e
            java.lang.Object r13 = r5.f22168e
            monitor-enter(r13)
            boolean r14 = r5.f22170g     // Catch:{ all -> 0x01ce }
            monitor-exit(r13)     // Catch:{ all -> 0x01ce }
            if (r14 == 0) goto L_0x01a0
        L_0x019e:
            r6 = r5
            goto L_0x01d2
        L_0x01a0:
            java.lang.Object r14 = r5.f22168e
            monitor-enter(r14)
            r5.f22170g = r4     // Catch:{ all -> 0x01ca }
            monitor-exit(r14)     // Catch:{ all -> 0x01ca }
            H2.i r3 = r5.f22171h
            Q3.A r4 = new Q3.A
            r13 = 29
            r4.<init>((int) r13, (java.lang.Object) r5)
            r6 = r5
            W1.l r5 = new W1.l
            r13 = 23
            r5.<init>((int) r13, (java.lang.Object) r6)
            w2.b r1 = r6.f22165b
            r1.getClass()
            B2.G0 r0 = new B2.G0
            r6 = 7
            r0.<init>((java.lang.Object) r1, (java.lang.Object) r2, (java.lang.Object) r3, (java.lang.Object) r4, (java.lang.Object) r5, (int) r6)
            java.lang.Object r13 = r1.f22183t
            M4.p0 r13 = (M4.p0) r13
            r13.execute(r0)
            return
        L_0x01ca:
            r0 = move-exception
            r13 = r0
            monitor-exit(r14)     // Catch:{ all -> 0x01ca }
            throw r13
        L_0x01ce:
            r0 = move-exception
            r14 = r0
            monitor-exit(r13)     // Catch:{ all -> 0x01ce }
            throw r14
        L_0x01d2:
            boolean r13 = r6.c()
            java.lang.Object r2 = r6.f22168e
            monitor-enter(r2)
            boolean r14 = r6.f22170g     // Catch:{ all -> 0x01f8 }
            monitor-exit(r2)     // Catch:{ all -> 0x01f8 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Retry request is not executed. consentInfoUpdateHasBeenCalled="
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r13 = ", retryRequestIsInProgress="
            r0.append(r13)
            r0.append(r14)
            java.lang.String r13 = r0.toString()
            java.lang.String r14 = "UserMessagingPlatform"
            android.util.Log.w(r14, r13)
            return
        L_0x01f8:
            r0 = move-exception
            r13 = r0
            monitor-exit(r2)     // Catch:{ all -> 0x01f8 }
            throw r13
        L_0x01fc:
            int r2 = r6.b()
            if (r2 != r13) goto L_0x020d
            android.os.Handler r14 = w2.u.f22251a
            w2.j r0 = new w2.j
            r0.<init>(r1, r13)
            r14.post(r0)
            return
        L_0x020d:
            java.util.concurrent.atomic.AtomicReference r13 = r14.f22223d
            java.lang.Object r13 = r13.get()
            H2.d r13 = (H2.d) r13
            if (r13 != 0) goto L_0x0222
            android.os.Handler r13 = w2.u.f22251a
            w2.j r14 = new w2.j
            r14.<init>(r1, r0)
            r13.post(r14)
            return
        L_0x0222:
            w2.i r13 = (w2.C2777i) r13
            r13.a(r3, r1)
            P4.f r13 = new P4.f
            r0 = 17
            r13.<init>((int) r0, (java.lang.Object) r14)
            M4.p0 r14 = r14.f22221b
            r14.execute(r13)
            return
        L_0x0234:
            java.lang.String r0 = "consentForm"
            java.lang.Object r13 = r13.argument(r0)
            H2.d r13 = (H2.d) r13
            if (r13 != 0) goto L_0x0246
            java.lang.String r13 = "0"
            java.lang.String r0 = "Called dispose on ad that has been freed"
            android.util.Log.w(r13, r0)
            goto L_0x024b
        L_0x0246:
            io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingCodec r0 = r12.userMessagingCodec
            r0.disposeConsentForm(r13)
        L_0x024b:
            r14.success(r5)
            return
        L_0x024f:
            java.lang.String r0 = "consentForm"
            java.lang.Object r13 = r13.argument(r0)
            H2.d r13 = (H2.d) r13
            if (r13 != 0) goto L_0x0261
            java.lang.String r13 = "0"
            java.lang.String r0 = "ConsentForm#show"
            r14.error(r13, r0, r5)
            return
        L_0x0261:
            android.app.Activity r0 = r12.activity
            io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager$5 r1 = new io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager$5
            r1.<init>(r14)
            w2.i r13 = (w2.C2777i) r13
            r13.a(r0, r1)
            return
        L_0x026e:
            android.app.Activity r0 = r12.activity
            if (r0 != 0) goto L_0x027a
            java.lang.String r13 = "0"
            java.lang.String r0 = "ConsentInformation#requestConsentInfoUpdate called before plugin has been registered to an activity."
            r14.error(r13, r0, r5)
            return
        L_0x027a:
            java.lang.String r0 = "params"
            java.lang.Object r13 = r13.argument(r0)
            io.flutter.plugins.googlemobileads.usermessagingplatform.ConsentRequestParametersWrapper r13 = (io.flutter.plugins.googlemobileads.usermessagingplatform.ConsentRequestParametersWrapper) r13
            if (r13 != 0) goto L_0x0290
            H2.h r13 = new H2.h
            r13.<init>()
            H2.i r0 = new H2.i
            r0.<init>(r13)
        L_0x028e:
            r8 = r0
            goto L_0x0297
        L_0x0290:
            android.app.Activity r0 = r12.activity
            H2.i r0 = r13.getAsConsentRequestParameters(r0)
            goto L_0x028e
        L_0x0297:
            H2.g r13 = r12.getConsentInformation()
            android.app.Activity r7 = r12.activity
            io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager$1 r9 = new io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager$1
            r9.<init>(r14)
            io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager$2 r10 = new io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager$2
            r10.<init>(r14)
            w2.M r13 = (w2.M) r13
            java.lang.Object r1 = r13.f22167d
            monitor-enter(r1)
            r13.f22169f = r4     // Catch:{ all -> 0x02c4 }
            monitor-exit(r1)     // Catch:{ all -> 0x02c4 }
            r13.f22171h = r8
            w2.b r6 = r13.f22165b
            r6.getClass()
            B2.G0 r5 = new B2.G0
            r11 = 7
            r5.<init>((java.lang.Object) r6, (java.lang.Object) r7, (java.lang.Object) r8, (java.lang.Object) r9, (java.lang.Object) r10, (int) r11)
            java.lang.Object r13 = r6.f22183t
            M4.p0 r13 = (M4.p0) r13
            r13.execute(r5)
            return
        L_0x02c4:
            r0 = move-exception
            r13 = r0
            monitor-exit(r1)     // Catch:{ all -> 0x02c4 }
            throw r13
        L_0x02c8:
            android.app.Activity r13 = r12.activity
            if (r13 != 0) goto L_0x02d4
            java.lang.String r13 = "0"
            java.lang.String r0 = "UserMessagingPlatform#loadAndShowConsentFormIfRequired called before plugin has been registered to an activity."
            r14.error(r13, r0, r5)
            return
        L_0x02d4:
            io.flutter.plugins.googlemobileads.usermessagingplatform.a r0 = new io.flutter.plugins.googlemobileads.usermessagingplatform.a
            r0.<init>(r14, r3)
            w2.b r14 = w2.C2770b.c(r13)
            java.lang.Object r14 = r14.f22187x
            w2.H r14 = (w2.H) r14
            java.lang.Object r14 = r14.a()
            w2.M r14 = (w2.M) r14
            boolean r14 = r14.a()
            if (r14 == 0) goto L_0x02f1
            r0.onConsentFormDismissed(r5)
            return
        L_0x02f1:
            w2.b r14 = w2.C2770b.c(r13)
            java.lang.Object r14 = r14.f22185v
            w2.H r14 = (w2.H) r14
            java.lang.Object r14 = r14.a()
            w2.k r14 = (w2.C2779k) r14
            w2.u.a()
            u3.i r1 = new u3.i
            r2 = 12
            r1.<init>(r13, r0, r2, r3)
            W1.l r13 = new W1.l
            r2 = 21
            r13.<init>((int) r2, (java.lang.Object) r0)
            r14.a(r1, r13)
            return
        L_0x0314:
            H2.g r13 = r12.getConsentInformation()
            w2.M r13 = (w2.M) r13
            w2.k r0 = r13.f22166c
            java.util.concurrent.atomic.AtomicReference r0 = r0.f22222c
            r0.set(r5)
            w2.e r0 = r13.f22164a
            java.util.HashSet r1 = r0.f22200c
            android.app.Application r2 = r0.f22198a
            w2.v.d(r2, r1)
            r1.clear()
            android.content.SharedPreferences r0 = r0.f22199b
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = "stored_info"
            android.content.SharedPreferences$Editor r0 = r0.remove(r1)
            java.lang.String r1 = "consent_status"
            android.content.SharedPreferences$Editor r0 = r0.remove(r1)
            java.lang.String r1 = "consent_type"
            android.content.SharedPreferences$Editor r0 = r0.remove(r1)
            java.lang.String r1 = "privacy_options_requirement_status"
            android.content.SharedPreferences$Editor r0 = r0.remove(r1)
            java.lang.String r1 = "is_pub_misconfigured"
            android.content.SharedPreferences$Editor r0 = r0.remove(r1)
            java.lang.String r1 = "written_values"
            android.content.SharedPreferences$Editor r0 = r0.remove(r1)
            r0.commit()
            java.lang.Object r1 = r13.f22167d
            monitor-enter(r1)
            r13.f22169f = r3     // Catch:{ all -> 0x0364 }
            monitor-exit(r1)     // Catch:{ all -> 0x0364 }
            r14.success(r5)
            return
        L_0x0364:
            r0 = move-exception
            r13 = r0
            monitor-exit(r1)     // Catch:{ all -> 0x0364 }
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    public void setActivity(Activity activity2) {
        this.activity = activity2;
    }

    public UserMessagingPlatformManager(BinaryMessenger binaryMessenger, Context context2, UserMessagingCodec userMessagingCodec2) {
        this.userMessagingCodec = userMessagingCodec2;
        MethodChannel methodChannel2 = new MethodChannel(binaryMessenger, METHOD_CHANNEL_NAME, new StandardMethodCodec(userMessagingCodec2));
        this.methodChannel = methodChannel2;
        methodChannel2.setMethodCallHandler(this);
        this.context = context2;
    }
}
