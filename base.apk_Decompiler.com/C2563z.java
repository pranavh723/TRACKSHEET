package o4;

import M4.p0;
import X4.a;
import Z2.c;
import android.content.Context;
import c5.C0691h;
import f3.C2274g;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.Executor;
import p1.C2572c;
import r4.C2626b;
import r4.C2627c;
import s4.j;
import w2.w;

/* renamed from: o4.z  reason: case insensitive filesystem */
public final class C2563z implements C2626b, w {

    /* renamed from: r  reason: collision with root package name */
    public Object f21091r;

    /* renamed from: s  reason: collision with root package name */
    public Object f21092s;

    /* renamed from: t  reason: collision with root package name */
    public Object f21093t;

    /* renamed from: u  reason: collision with root package name */
    public Object f21094u;

    public Executor a() {
        return (p0) this.f21094u;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0318  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x031e  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0089  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(java.lang.String r22, org.json.JSONObject r23) {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            r2 = r23
            int r3 = r0.hashCode()
            r4 = 1
            r5 = 0
            r6 = 94746189(0x5a5b64d, float:1.5583492E-35)
            if (r3 == r6) goto L_0x0021
            r6 = 113399775(0x6c257df, float:7.3103804E-35)
            if (r3 == r6) goto L_0x0017
            goto L_0x002b
        L_0x0017:
            java.lang.String r3 = "write"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x002b
            r0 = r5
            goto L_0x002c
        L_0x0021:
            java.lang.String r3 = "clear"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x002b
            r0 = r4
            goto L_0x002c
        L_0x002b:
            r0 = -1
        L_0x002c:
            java.lang.Object r3 = r1.f21091r
            android.app.Application r3 = (android.app.Application) r3
            java.lang.String r6 = "UserMessagingPlatform"
            if (r0 == 0) goto L_0x0089
            if (r0 == r4) goto L_0x0037
            return r5
        L_0x0037:
            java.lang.String r0 = "keys"
            org.json.JSONArray r0 = r2.optJSONArray(r0)
            if (r0 == 0) goto L_0x0077
            int r7 = r0.length()
            if (r7 != 0) goto L_0x0046
            goto L_0x0077
        L_0x0046:
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            int r7 = r0.length()
        L_0x004f:
            if (r5 >= r7) goto L_0x0073
            java.lang.String r8 = r0.optString(r5)
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 == 0) goto L_0x006d
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Action[clear]: empty key at index: "
            r8.<init>(r9)
            r8.append(r5)
            java.lang.String r8 = r8.toString()
            android.util.Log.d(r6, r8)
            goto L_0x0070
        L_0x006d:
            r2.add(r8)
        L_0x0070:
            int r5 = r5 + 1
            goto L_0x004f
        L_0x0073:
            w2.v.d(r3, r2)
            return r4
        L_0x0077:
            java.lang.String r0 = r2.toString()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r2 = "Action[clear]: wrong args."
            java.lang.String r0 = r2.concat(r0)
            android.util.Log.d(r6, r0)
            return r4
        L_0x0089:
            w2.t r0 = new w2.t
            r0.<init>(r3)
            java.util.Iterator r3 = r2.keys()
        L_0x0092:
            boolean r8 = r3.hasNext()
            java.util.HashMap r9 = r0.f22248a
            java.util.HashMap r10 = r0.f22250c
            java.lang.Object r11 = r1.f21092s
            w2.e r11 = (w2.C2773e) r11
            if (r8 == 0) goto L_0x015c
            java.lang.Object r8 = r3.next()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r12 = r2.opt(r8)
            java.lang.String r13 = java.lang.String.valueOf(r12)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "Writing to storage: ["
            r14.<init>(r15)
            r14.append(r8)
            java.lang.String r15 = "] "
            r14.append(r15)
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            android.util.Log.d(r6, r13)
            android.content.Context r13 = r0.f22249b
            Z1.e r14 = w2.v.a(r13, r8)
            if (r14 != 0) goto L_0x00d1
            goto L_0x014d
        L_0x00d1:
            java.lang.String r15 = r14.f7115a
            boolean r16 = r10.containsKey(r15)
            if (r16 != 0) goto L_0x00e4
            android.content.SharedPreferences r13 = r13.getSharedPreferences(r15, r5)
            android.content.SharedPreferences$Editor r13 = r13.edit()
            r10.put(r15, r13)
        L_0x00e4:
            java.lang.Object r10 = r10.get(r15)
            android.content.SharedPreferences$Editor r10 = (android.content.SharedPreferences.Editor) r10
            boolean r13 = r12 instanceof java.lang.Integer
            java.lang.String r14 = r14.f7116b
            if (r13 == 0) goto L_0x0105
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r13 = r12.intValue()
            r10.putInt(r14, r13)
            w2.B r10 = w2.t.f22247d
            boolean r10 = r10.contains(r14)
            if (r10 == 0) goto L_0x0146
            r9.put(r14, r12)
            goto L_0x0146
        L_0x0105:
            boolean r9 = r12 instanceof java.lang.Long
            if (r9 == 0) goto L_0x0113
            java.lang.Long r12 = (java.lang.Long) r12
            long r12 = r12.longValue()
            r10.putLong(r14, r12)
            goto L_0x0146
        L_0x0113:
            boolean r9 = r12 instanceof java.lang.Double
            if (r9 == 0) goto L_0x0121
            java.lang.Double r12 = (java.lang.Double) r12
            float r9 = r12.floatValue()
            r10.putFloat(r14, r9)
            goto L_0x0146
        L_0x0121:
            boolean r9 = r12 instanceof java.lang.Float
            if (r9 == 0) goto L_0x012f
            java.lang.Float r12 = (java.lang.Float) r12
            float r9 = r12.floatValue()
            r10.putFloat(r14, r9)
            goto L_0x0146
        L_0x012f:
            boolean r9 = r12 instanceof java.lang.Boolean
            if (r9 == 0) goto L_0x013d
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r9 = r12.booleanValue()
            r10.putBoolean(r14, r9)
            goto L_0x0146
        L_0x013d:
            boolean r9 = r12 instanceof java.lang.String
            if (r9 == 0) goto L_0x014d
            java.lang.String r12 = (java.lang.String) r12
            r10.putString(r14, r12)
        L_0x0146:
            java.util.HashSet r9 = r11.f22200c
            r9.add(r8)
            goto L_0x0092
        L_0x014d:
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r9 = "Failed writing key: "
            java.lang.String r8 = r9.concat(r8)
            android.util.Log.d(r6, r8)
            goto L_0x0092
        L_0x015c:
            android.content.SharedPreferences r0 = r11.f22199b
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.util.HashSet r2 = r11.f22200c
            java.lang.String r3 = "written_values"
            android.content.SharedPreferences$Editor r0 = r0.putStringSet(r3, r2)
            r0.commit()
            java.util.Collection r0 = r10.values()
            java.util.Iterator r0 = r0.iterator()
        L_0x0175:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0185
            java.lang.Object r2 = r0.next()
            android.content.SharedPreferences$Editor r2 = (android.content.SharedPreferences.Editor) r2
            r2.commit()
            goto L_0x0175
        L_0x0185:
            int r0 = r9.size()
            if (r0 <= r4) goto L_0x03f8
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r2 = "valueOf"
            java.lang.Object r3 = r1.f21093t
            w2.N r3 = (w2.N) r3
            w2.d r8 = r3.f22172a
            java.util.concurrent.atomic.AtomicReference r10 = r8.f22196g
            java.lang.Object r11 = r10.get()
            java.util.concurrent.atomic.AtomicReference r12 = r8.f22194e
            java.util.concurrent.atomic.AtomicReference r13 = r8.f22193d
            java.util.concurrent.atomic.AtomicReference r14 = r8.f22192c
            java.util.concurrent.atomic.AtomicReference r15 = r8.f22191b
            if (r11 == 0) goto L_0x01b0
            java.lang.Object r0 = r10.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L_0x0211
        L_0x01b0:
            android.content.Context r11 = r8.f22190a
            if (r11 != 0) goto L_0x01bb
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r10.set(r0)
        L_0x01b9:
            r0 = 0
            goto L_0x0211
        L_0x01bb:
            java.lang.Class<com.google.firebase.analytics.FirebaseAnalytics> r7 = com.google.firebase.analytics.FirebaseAnalytics.class
            java.lang.String r4 = "getInstance"
            java.lang.Class<android.content.Context> r18 = android.content.Context.class
            java.lang.Class[] r5 = new java.lang.Class[]{r18}     // Catch:{ Exception -> 0x0205 }
            java.lang.reflect.Method r4 = r7.getDeclaredMethod(r4, r5)     // Catch:{ Exception -> 0x0205 }
            java.lang.Object[] r5 = new java.lang.Object[]{r11}     // Catch:{ Exception -> 0x0205 }
            r11 = 0
            java.lang.Object r4 = r4.invoke(r11, r5)     // Catch:{ Exception -> 0x0205 }
            r15.set(r4)     // Catch:{ Exception -> 0x0205 }
            java.lang.String r4 = "setConsent"
            java.lang.Class<java.util.Map> r5 = java.util.Map.class
            java.lang.Class[] r5 = new java.lang.Class[]{r5}     // Catch:{ Exception -> 0x0205 }
            java.lang.reflect.Method r4 = r7.getDeclaredMethod(r4, r5)     // Catch:{ Exception -> 0x0205 }
            r14.set(r4)     // Catch:{ Exception -> 0x0205 }
            java.lang.Class<i3.a> r4 = i3.C2350a.class
            java.lang.Class<i3.b> r5 = i3.C2351b.class
            java.lang.Class[] r7 = new java.lang.Class[]{r0}     // Catch:{ Exception -> 0x0205 }
            java.lang.reflect.Method r4 = r4.getDeclaredMethod(r2, r7)     // Catch:{ Exception -> 0x0205 }
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch:{ Exception -> 0x0205 }
            java.lang.reflect.Method r0 = r5.getDeclaredMethod(r2, r0)     // Catch:{ Exception -> 0x0205 }
            r13.set(r4)     // Catch:{ Exception -> 0x0205 }
            r12.set(r0)     // Catch:{ Exception -> 0x0205 }
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r10.set(r0)
            r0 = 1
            goto L_0x0211
        L_0x0205:
            r0 = move-exception
            java.lang.String r2 = "No Firebase class found. "
            android.util.Log.w(r6, r2, r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r10.set(r0)
            goto L_0x01b9
        L_0x0211:
            if (r0 != 0) goto L_0x0215
            goto L_0x03f2
        L_0x0215:
            android.content.Context r0 = r3.f22173b
            java.util.concurrent.atomic.AtomicReference r2 = r8.f22195f
            java.lang.Object r3 = r2.get()
            if (r3 != 0) goto L_0x023b
            B2.a2 r3 = o2.C2503b.a(r0)     // Catch:{ NameNotFoundException -> 0x0235, NullPointerException -> 0x0233 }
            java.lang.String r0 = r0.getPackageName()     // Catch:{ NameNotFoundException -> 0x0235, NullPointerException -> 0x0233 }
            r4 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r0 = r3.b(r4, r0)     // Catch:{ NameNotFoundException -> 0x0235, NullPointerException -> 0x0233 }
            android.os.Bundle r0 = r0.metaData     // Catch:{ NameNotFoundException -> 0x0235, NullPointerException -> 0x0233 }
            r2.set(r0)     // Catch:{ NameNotFoundException -> 0x0235, NullPointerException -> 0x0233 }
            goto L_0x023b
        L_0x0233:
            r0 = move-exception
            goto L_0x0236
        L_0x0235:
            r0 = move-exception
        L_0x0236:
            java.lang.String r3 = "Failed to get metadata. "
            android.util.Log.w(r6, r3, r0)
        L_0x023b:
            java.lang.String r0 = "IABTCF_gdprApplies"
            java.lang.Object r3 = r9.get(r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.Set r5 = r9.keySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x0250:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0373
            java.lang.Object r7 = r5.next()
            java.lang.String r7 = (java.lang.String) r7
            boolean r8 = r7.equals(r0)
            if (r8 != 0) goto L_0x02a2
            int r8 = r7.hashCode()
            switch(r8) {
                case -1926457382: goto L_0x0288;
                case -142866440: goto L_0x027e;
                case 1068702385: goto L_0x0274;
                case 1479307131: goto L_0x026a;
                default: goto L_0x0269;
            }
        L_0x0269:
            goto L_0x0292
        L_0x026a:
            java.lang.String r8 = "UMP_CoMoAdUserDataPurposeConsentStatus"
            boolean r8 = r7.equals(r8)
            if (r8 == 0) goto L_0x0292
            r8 = 1
            goto L_0x0293
        L_0x0274:
            java.lang.String r8 = "UMP_CoMoAdStoragePurposeConsentStatus"
            boolean r8 = r7.equals(r8)
            if (r8 == 0) goto L_0x0292
            r8 = 0
            goto L_0x0293
        L_0x027e:
            java.lang.String r8 = "UMP_CoMoAnalyticsStoragePurposeConsentStatus"
            boolean r8 = r7.equals(r8)
            if (r8 == 0) goto L_0x0292
            r8 = 3
            goto L_0x0293
        L_0x0288:
            java.lang.String r8 = "UMP_CoMoAdPersonalizationPurposeConsentStatus"
            boolean r8 = r7.equals(r8)
            if (r8 == 0) goto L_0x0292
            r8 = 2
            goto L_0x0293
        L_0x0292:
            r8 = -1
        L_0x0293:
            java.lang.String r10 = "AD_USER_DATA"
            java.lang.String r11 = "AD_PERSONALIZATION"
            if (r8 == 0) goto L_0x02b2
            r1 = 1
            if (r8 == r1) goto L_0x02ae
            r1 = 2
            if (r8 == r1) goto L_0x02aa
            r1 = 3
            if (r8 == r1) goto L_0x02a5
        L_0x02a2:
            r1 = r21
            goto L_0x0250
        L_0x02a5:
            java.lang.String r1 = "google_analytics_default_allow_analytics_storage"
            java.lang.String r8 = "ANALYTICS_STORAGE"
            goto L_0x02b6
        L_0x02aa:
            java.lang.String r1 = "google_analytics_default_allow_ad_personalization_signals"
            r8 = r11
            goto L_0x02b6
        L_0x02ae:
            java.lang.String r1 = "google_analytics_default_allow_ad_user_data"
            r8 = r10
            goto L_0x02b6
        L_0x02b2:
            java.lang.String r1 = "google_analytics_default_allow_ad_storage"
            java.lang.String r8 = "AD_STORAGE"
        L_0x02b6:
            java.lang.Object r7 = r9.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r23 = r2
            r2 = -1
            if (r7 == r2) goto L_0x036d
            java.lang.String r2 = "GRANTED"
            r19 = r3
            r3 = 1
            if (r7 == r3) goto L_0x0360
            java.lang.String r3 = "DENIED"
            r20 = r0
            r0 = 2
            if (r7 == r0) goto L_0x035c
            r0 = 4
            if (r7 == r0) goto L_0x02ea
            r0 = 5
            if (r7 == r0) goto L_0x02f4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid CoMo consent status: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r6, r0)
        L_0x02ea:
            r1 = r21
            r2 = r23
            r3 = r19
            r0 = r20
            goto L_0x0250
        L_0x02f4:
            java.lang.Object r0 = r23.get()
            if (r0 != 0) goto L_0x02fb
            goto L_0x0315
        L_0x02fb:
            java.lang.Object r0 = r23.get()
            android.os.Bundle r0 = (android.os.Bundle) r0
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L_0x0315
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto L_0x030e
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L_0x0316
        L_0x030e:
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L_0x0315
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x0316
        L_0x0315:
            r0 = 0
        L_0x0316:
            if (r0 != 0) goto L_0x031e
            java.lang.String r0 = "No default metadata"
            android.util.Log.w(r6, r0)
            goto L_0x02ea
        L_0x031e:
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto L_0x0330
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r1 == r0) goto L_0x032c
            r2 = r3
        L_0x032c:
            r4.put(r8, r2)
            goto L_0x02ea
        L_0x0330:
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L_0x0356
            java.lang.String r1 = "eu_consent_policy"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0356
            boolean r0 = r8.equals(r11)
            if (r0 != 0) goto L_0x0348
            boolean r0 = r8.equals(r10)
            if (r0 == 0) goto L_0x0356
        L_0x0348:
            if (r19 == 0) goto L_0x0356
            int r0 = r19.intValue()
            r1 = 1
            if (r0 != r1) goto L_0x0352
            r2 = r3
        L_0x0352:
            r4.put(r8, r2)
            goto L_0x02ea
        L_0x0356:
            java.lang.String r0 = "Failed to get the default eu_consent_policy value."
            android.util.Log.w(r6, r0)
            goto L_0x02ea
        L_0x035c:
            r4.put(r8, r3)
            goto L_0x02ea
        L_0x0360:
            r20 = r0
            r4.put(r8, r2)
            r1 = r21
            r2 = r23
            r3 = r19
            goto L_0x0250
        L_0x036d:
            r20 = r0
            r19 = r3
            goto L_0x02ea
        L_0x0373:
            java.lang.String r0 = r4.toString()
            java.lang.String r1 = "Update Firebase: "
            java.lang.String r0 = r1.concat(r0)
            android.util.Log.d(r6, r0)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Set r0 = r4.keySet()
            java.util.Iterator r2 = r0.iterator()
        L_0x038d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x03cd
            java.lang.Object r0 = r2.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = r12.get()     // Catch:{ Exception -> 0x03c5 }
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ Exception -> 0x03c5 }
            java.lang.Object[] r5 = new java.lang.Object[]{r0}     // Catch:{ Exception -> 0x03c5 }
            r11 = 0
            java.lang.Object r3 = r3.invoke(r11, r5)     // Catch:{ Exception -> 0x03c3 }
            java.lang.Enum r3 = (java.lang.Enum) r3     // Catch:{ Exception -> 0x03c5 }
            java.lang.Object r5 = r13.get()     // Catch:{ Exception -> 0x03c5 }
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ Exception -> 0x03c5 }
            java.lang.Object r0 = r4.get(r0)     // Catch:{ Exception -> 0x03c5 }
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch:{ Exception -> 0x03c5 }
            r11 = 0
            java.lang.Object r0 = r5.invoke(r11, r0)     // Catch:{ Exception -> 0x03c3 }
            java.lang.Enum r0 = (java.lang.Enum) r0     // Catch:{ Exception -> 0x03c3 }
            r1.put(r3, r0)     // Catch:{ Exception -> 0x03c3 }
            goto L_0x038d
        L_0x03c3:
            r0 = move-exception
            goto L_0x03c7
        L_0x03c5:
            r0 = move-exception
            r11 = 0
        L_0x03c7:
            java.lang.String r3 = "Failed to invoke the Firebase static method."
            android.util.Log.w(r6, r3, r0)
            goto L_0x038d
        L_0x03cd:
            java.lang.Object r0 = r14.get()
            if (r0 == 0) goto L_0x03f2
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L_0x03da
            goto L_0x03f2
        L_0x03da:
            java.lang.Object r0 = r14.get()     // Catch:{ Exception -> 0x03ec }
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ Exception -> 0x03ec }
            java.lang.Object r2 = r15.get()     // Catch:{ Exception -> 0x03ec }
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch:{ Exception -> 0x03ec }
            r0.invoke(r2, r1)     // Catch:{ Exception -> 0x03ec }
            goto L_0x03f2
        L_0x03ec:
            r0 = move-exception
            java.lang.String r1 = "Failed to invoke Firebase method. "
            android.util.Log.w(r6, r1, r0)
        L_0x03f2:
            r9.clear()
            r17 = 1
            goto L_0x03fa
        L_0x03f8:
            r17 = r4
        L_0x03fa:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: o4.C2563z.b(java.lang.String, org.json.JSONObject):boolean");
    }

    public File c(Context context) {
        ((C2572c) this.f21092s).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    public void d(String str, Object... objArr) {
        String format = String.format(Locale.US, str, objArr);
        if (((c) this.f21094u) != null) {
            Log.d(FlutterJNI.TAG, format);
        }
    }

    public Object get() {
        return new C2554q((C2274g) ((C2627c) this.f21091r).f21274r, (j) ((a) this.f21093t).get(), (C0691h) ((C2627c) this.f21092s).f21274r, (C2537c0) ((a) this.f21094u).get());
    }
}
