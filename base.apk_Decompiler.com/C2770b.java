package w2;

import A.j;
import C3.f;
import J.e;
import L1.m;
import N2.c;
import Q1.a;
import Q3.A;
import W1.l;
import Y0.C0459b;
import Y0.V;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.JsonReader;
import android.util.JsonWriter;
import android.util.Log;
import android.webkit.WebSettings;
import androidx.work.impl.WorkDatabase;
import com.google.android.gms.internal.ads.C0767Ke;
import com.google.android.gms.internal.ads.C0788Ne;
import com.google.android.gms.internal.ads.C0920b;
import com.google.android.gms.internal.ads.C0986cd;
import com.google.android.gms.internal.ads.C1049dw;
import com.google.android.gms.internal.ads.C1509oa;
import com.google.android.gms.internal.ads.C1700sq;
import com.google.android.gms.internal.ads.C1747tt;
import com.google.android.gms.internal.ads.C1761u6;
import com.google.android.gms.internal.ads.C1788uq;
import com.google.android.gms.internal.ads.C1937y6;
import com.google.android.gms.internal.ads.Em;
import com.google.android.gms.internal.ads.Eq;
import com.google.android.gms.internal.ads.Im;
import com.google.android.gms.internal.ads.T4;
import com.google.android.gms.internal.ads.W7;
import com.google.android.gms.internal.ads.Yk;
import com.google.android.gms.internal.measurement.D0;
import f1.C2264a;
import g1.r;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.concurrent.Executor;
import n5.h;
import o4.C2563z;
import p1.C2572c;
import q2.C2602g;

/* renamed from: w2.b  reason: case insensitive filesystem */
public final class C2770b implements C1049dw, w {

    /* renamed from: z  reason: collision with root package name */
    public static C2770b f22180z;

    /* renamed from: r  reason: collision with root package name */
    public Object f22181r;

    /* renamed from: s  reason: collision with root package name */
    public Object f22182s;

    /* renamed from: t  reason: collision with root package name */
    public Object f22183t;

    /* renamed from: u  reason: collision with root package name */
    public Object f22184u;

    /* renamed from: v  reason: collision with root package name */
    public Object f22185v;

    /* renamed from: w  reason: collision with root package name */
    public Object f22186w;

    /* renamed from: x  reason: collision with root package name */
    public Object f22187x;

    /* renamed from: y  reason: collision with root package name */
    public Object f22188y;

    /* JADX WARNING: type inference failed for: r6v3, types: [java.lang.Object, n.Q0] */
    public C2770b(Application application) {
        this.f22181r = this;
        l lVar = new l(22, (Object) application);
        this.f22182s = lVar;
        H b6 = H.b(new C2774f(lVar, 0));
        this.f22183t = b6;
        H b7 = H.b(s.f22246b);
        this.f22184u = b7;
        H b8 = H.b(new A(27, (Object) new l(20, (Object) this)));
        this.f22185v = b8;
        O o6 = new O(lVar, b6, 1);
        H b9 = H.b(new C2602g(10));
        this.f22186w = b9;
        V v6 = new V(lVar, b6, H.b(new O(lVar, H.b(new A(25, (Object) lVar)), 0)), 20);
        this.f22188y = v6;
        V v7 = new V(b9, v6, b6, 19);
        ? obj = new Object();
        obj.f20645r = lVar;
        obj.f20646s = b7;
        obj.f20647t = b6;
        obj.f20648u = b8;
        obj.f20649v = o6;
        obj.f20650w = v7;
        obj.f20651x = b9;
        this.f22187x = H.b(new V(b6, obj, b8, 22));
    }

    public static C2770b c(Context context) {
        C2770b bVar;
        synchronized (C2770b.class) {
            try {
                if (f22180z == null) {
                    Application application = (Application) context.getApplicationContext();
                    application.getClass();
                    f22180z = new C2770b(application);
                }
                bVar = f22180z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public c a() {
        C1509oa oaVar = m.f2706B.f2711d;
        C0920b bVar = new C0920b(0, 0, 0);
        C1937y6 y6Var = new C1937y6();
        a aVar = (a) this.f22183t;
        j jVar = (j) this.f22184u;
        Yk yk = (Yk) this.f22187x;
        C0767Ke f6 = C1509oa.f(jVar, aVar, (Context) this.f22181r, bVar, (T4) this.f22182s, y6Var, (W7) null, yk, (Em) this.f22185v, (C1700sq) null, (C1788uq) null, (Eq) this.f22186w, (C1747tt) null, "", false, false);
        C1761u6 u6Var = new C1761u6((Object) f6);
        f6.I().f12918x = new C0788Ne(u6Var, 0);
        f6.loadUrl((String) this.f22188y);
        return u6Var;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(java.lang.String r10, org.json.JSONObject r11) {
        /*
            r9 = this;
            int r0 = r10.hashCode()
            r1 = -1
            r2 = 0
            r3 = 2
            r4 = 3
            r5 = 1
            switch(r0) {
                case -1370505102: goto L_0x002b;
                case -278739366: goto L_0x0021;
                case 150940456: goto L_0x0017;
                case 1671672458: goto L_0x000d;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x0035
        L_0x000d:
            java.lang.String r0 = "dismiss"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L_0x0035
            r10 = r5
            goto L_0x0036
        L_0x0017:
            java.lang.String r0 = "browser"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L_0x0035
            r10 = r3
            goto L_0x0036
        L_0x0021:
            java.lang.String r0 = "configure_app_assets"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L_0x0035
            r10 = r4
            goto L_0x0036
        L_0x002b:
            java.lang.String r0 = "load_complete"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L_0x0035
            r10 = r2
            goto L_0x0036
        L_0x0035:
            r10 = r1
        L_0x0036:
            r0 = 0
            java.lang.Object r6 = r9.f22187x
            w2.i r6 = (w2.C2777i) r6
            if (r10 == 0) goto L_0x0169
            if (r10 == r5) goto L_0x009b
            if (r10 == r3) goto L_0x0052
            if (r10 == r4) goto L_0x0044
            return r2
        L_0x0044:
            w2.m r10 = new w2.m
            r11 = 1
            r10.<init>(r9, r11)
            java.lang.Object r11 = r9.f22184u
            M4.p0 r11 = (M4.p0) r11
            r11.execute(r10)
            return r5
        L_0x0052:
            java.lang.String r10 = "url"
            java.lang.String r10 = r11.optString(r10)
            boolean r11 = android.text.TextUtils.isEmpty(r10)
            java.lang.String r0 = "UserMessagingPlatform"
            if (r11 == 0) goto L_0x0065
            java.lang.String r11 = "Action[browser]: empty url."
            android.util.Log.d(r0, r11)
        L_0x0065:
            android.net.Uri r11 = android.net.Uri.parse(r10)
            java.lang.String r1 = r11.getScheme()
            if (r1 != 0) goto L_0x007c
            java.lang.String r1 = java.lang.String.valueOf(r10)
            java.lang.String r2 = "Action[browser]: empty scheme: "
            java.lang.String r1 = r2.concat(r1)
            android.util.Log.d(r0, r1)
        L_0x007c:
            android.content.Intent r1 = new android.content.Intent     // Catch:{ ActivityNotFoundException -> 0x008b }
            java.lang.String r2 = "android.intent.action.VIEW"
            r1.<init>(r2, r11)     // Catch:{ ActivityNotFoundException -> 0x008b }
            java.lang.Object r11 = r9.f22182s     // Catch:{ ActivityNotFoundException -> 0x008b }
            w2.o r11 = (w2.C2783o) r11     // Catch:{ ActivityNotFoundException -> 0x008b }
            r11.startActivity(r1)     // Catch:{ ActivityNotFoundException -> 0x008b }
            return r5
        L_0x008b:
            r11 = move-exception
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.String r1 = "Action[browser]: can not open url: "
            java.lang.String r10 = r1.concat(r10)
            android.util.Log.d(r0, r10, r11)
            goto L_0x0173
        L_0x009b:
            java.lang.String r10 = "status"
            java.lang.String r10 = r11.optString(r10)
            int r11 = r10.hashCode()
            r7 = 4
            r8 = 5
            switch(r11) {
                case -954325659: goto L_0x00dd;
                case -258041904: goto L_0x00d3;
                case 429411856: goto L_0x00c9;
                case 467888915: goto L_0x00bf;
                case 1666911234: goto L_0x00b5;
                case 1725474845: goto L_0x00ab;
                default: goto L_0x00aa;
            }
        L_0x00aa:
            goto L_0x00e6
        L_0x00ab:
            java.lang.String r11 = "CONSENT_SIGNAL_NOT_REQUIRED"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00e6
            r1 = r8
            goto L_0x00e6
        L_0x00b5:
            java.lang.String r11 = "non_personalized"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00e6
            r1 = r3
            goto L_0x00e6
        L_0x00bf:
            java.lang.String r11 = "CONSENT_SIGNAL_PERSONALIZED_ADS"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00e6
            r1 = r5
            goto L_0x00e6
        L_0x00c9:
            java.lang.String r11 = "CONSENT_SIGNAL_SUFFICIENT"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00e6
            r1 = r7
            goto L_0x00e6
        L_0x00d3:
            java.lang.String r11 = "personalized"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00e6
            r1 = r2
            goto L_0x00e6
        L_0x00dd:
            java.lang.String r11 = "CONSENT_SIGNAL_NON_PERSONALIZED_ADS"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00e6
            r1 = r4
        L_0x00e6:
            if (r1 == 0) goto L_0x012b
            if (r1 == r5) goto L_0x012b
            if (r1 == r3) goto L_0x012b
            if (r1 == r4) goto L_0x012b
            if (r1 == r7) goto L_0x012b
            if (r1 == r8) goto L_0x012a
            w2.L r10 = new w2.L
            java.lang.String r11 = "We are getting something wrong with the webview."
            r10.<init>(r5, r11)
            android.app.Dialog r11 = r6.f22212f
            if (r11 == 0) goto L_0x0102
            r11.dismiss()
            r6.f22212f = r0
        L_0x0102:
            w2.o r11 = r6.f22208b
            r11.f22232a = r0
            java.util.concurrent.atomic.AtomicReference r11 = r6.f22216k
            java.lang.Object r11 = r11.getAndSet(r0)
            w2.g r11 = (w2.C2775g) r11
            if (r11 == 0) goto L_0x0117
            w2.i r1 = r11.f22204s
            android.app.Application r1 = r1.f22207a
            r1.unregisterActivityLifecycleCallbacks(r11)
        L_0x0117:
            java.util.concurrent.atomic.AtomicReference r11 = r6.j
            java.lang.Object r11 = r11.getAndSet(r0)
            H2.c r11 = (H2.c) r11
            if (r11 != 0) goto L_0x0122
            goto L_0x0173
        L_0x0122:
            H2.j r10 = r10.a()
            r11.onConsentFormDismissed(r10)
            return r5
        L_0x012a:
            r4 = r5
        L_0x012b:
            android.app.Dialog r10 = r6.f22212f
            if (r10 == 0) goto L_0x0134
            r10.dismiss()
            r6.f22212f = r0
        L_0x0134:
            w2.o r10 = r6.f22208b
            r10.f22232a = r0
            java.util.concurrent.atomic.AtomicReference r10 = r6.f22216k
            java.lang.Object r10 = r10.getAndSet(r0)
            w2.g r10 = (w2.C2775g) r10
            if (r10 == 0) goto L_0x0149
            w2.i r11 = r10.f22204s
            android.app.Application r11 = r11.f22207a
            r11.unregisterActivityLifecycleCallbacks(r10)
        L_0x0149:
            java.util.concurrent.atomic.AtomicReference r10 = r6.j
            java.lang.Object r10 = r10.getAndSet(r0)
            H2.c r10 = (H2.c) r10
            if (r10 != 0) goto L_0x0154
            goto L_0x0173
        L_0x0154:
            w2.e r11 = r6.f22209c
            android.content.SharedPreferences r11 = r11.f22199b
            android.content.SharedPreferences$Editor r11 = r11.edit()
            java.lang.String r1 = "consent_status"
            android.content.SharedPreferences$Editor r11 = r11.putInt(r1, r4)
            r11.commit()
            r10.onConsentFormDismissed(r0)
            return r5
        L_0x0169:
            java.util.concurrent.atomic.AtomicReference r10 = r6.f22215i
            java.lang.Object r10 = r10.getAndSet(r0)
            w2.h r10 = (w2.C2776h) r10
            if (r10 != 0) goto L_0x0174
        L_0x0173:
            return r5
        L_0x0174:
            r10.onConsentFormLoadSuccess(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.C2770b.b(java.lang.String, org.json.JSONObject):boolean");
    }

    public Im d(f fVar) {
        JsonWriter jsonWriter;
        BufferedReader bufferedReader;
        JsonReader jsonReader;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://fundingchoicesmessages.google.com/a/consent").openConnection();
            httpURLConnection.setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent((Application) this.f22181r));
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
            try {
                jsonWriter = new JsonWriter(outputStreamWriter);
                jsonWriter.beginObject();
                String str = (String) fVar.f1680a;
                if (str != null) {
                    jsonWriter.name("admob_app_id");
                    jsonWriter.value(str);
                }
                H2.a aVar = (H2.a) fVar.f1681b;
                if (aVar != null) {
                    jsonWriter.name("device_info");
                    jsonWriter.beginObject();
                    int i6 = aVar.f2151b;
                    if (i6 != 1) {
                        jsonWriter.name("os_type");
                        int i7 = i6 - 1;
                        if (i7 == 0) {
                            jsonWriter.value("UNKNOWN");
                        } else if (i7 == 1) {
                            jsonWriter.value("ANDROID");
                        }
                    }
                    String str2 = (String) aVar.f2152c;
                    if (str2 != null) {
                        jsonWriter.name("model");
                        jsonWriter.value(str2);
                    }
                    Integer num = (Integer) aVar.f2153d;
                    if (num != null) {
                        jsonWriter.name("android_api_level");
                        jsonWriter.value(num);
                    }
                    jsonWriter.endObject();
                }
                String str3 = (String) fVar.f1682c;
                if (str3 != null) {
                    jsonWriter.name("language_code");
                    jsonWriter.value(str3);
                }
                Boolean bool = (Boolean) fVar.f1683d;
                if (bool != null) {
                    jsonWriter.name("tag_for_under_age_of_consent");
                    jsonWriter.value(bool.booleanValue());
                }
                Map map = (Map) fVar.f1684e;
                if (!map.isEmpty()) {
                    jsonWriter.name("stored_infos_map");
                    jsonWriter.beginObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jsonWriter.name((String) entry.getKey());
                        jsonWriter.value((String) entry.getValue());
                    }
                    jsonWriter.endObject();
                }
                D0 d02 = (D0) fVar.f1685f;
                if (d02 != null) {
                    jsonWriter.name("screen_info");
                    jsonWriter.beginObject();
                    Integer num2 = (Integer) d02.f18112r;
                    if (num2 != null) {
                        jsonWriter.name("width");
                        jsonWriter.value(num2);
                    }
                    Integer num3 = (Integer) d02.f18113s;
                    if (num3 != null) {
                        jsonWriter.name("height");
                        jsonWriter.value(num3);
                    }
                    Double d6 = (Double) d02.f18114t;
                    if (d6 != null) {
                        jsonWriter.name("density");
                        jsonWriter.value(d6);
                    }
                    List<q> list = (List) d02.f18115u;
                    if (!list.isEmpty()) {
                        jsonWriter.name("screen_insets");
                        jsonWriter.beginArray();
                        for (q qVar : list) {
                            jsonWriter.beginObject();
                            Integer num4 = qVar.f22239a;
                            if (num4 != null) {
                                jsonWriter.name("top");
                                jsonWriter.value(num4);
                            }
                            Integer num5 = qVar.f22240b;
                            if (num5 != null) {
                                jsonWriter.name("left");
                                jsonWriter.value(num5);
                            }
                            Integer num6 = qVar.f22241c;
                            if (num6 != null) {
                                jsonWriter.name("right");
                                jsonWriter.value(num6);
                            }
                            Integer num7 = qVar.f22242d;
                            if (num7 != null) {
                                jsonWriter.name("bottom");
                                jsonWriter.value(num7);
                            }
                            jsonWriter.endObject();
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.endObject();
                }
                V v6 = (V) fVar.f1686g;
                if (v6 != null) {
                    jsonWriter.name("app_info");
                    jsonWriter.beginObject();
                    String str4 = (String) v6.f6797s;
                    if (str4 != null) {
                        jsonWriter.name("package_name");
                        jsonWriter.value(str4);
                    }
                    String str5 = (String) v6.f6798t;
                    if (str5 != null) {
                        jsonWriter.name("publisher_display_name");
                        jsonWriter.value(str5);
                    }
                    String str6 = (String) v6.f6799u;
                    if (str6 != null) {
                        jsonWriter.name("version");
                        jsonWriter.value(str6);
                    }
                    jsonWriter.endObject();
                }
                if (((C2572c) fVar.f1687h) != null) {
                    jsonWriter.name("sdk_info");
                    jsonWriter.beginObject();
                    jsonWriter.name("version");
                    jsonWriter.value("3.2.0");
                    jsonWriter.endObject();
                }
                List<C2784p> list2 = (List) fVar.f1688i;
                if (!list2.isEmpty()) {
                    jsonWriter.name("debug_params");
                    jsonWriter.beginArray();
                    for (C2784p ordinal : list2) {
                        switch (ordinal.ordinal()) {
                            case 0:
                                jsonWriter.value("DEBUG_PARAM_UNKNOWN");
                                break;
                            case 1:
                                jsonWriter.value("ALWAYS_SHOW");
                                break;
                            case 2:
                                jsonWriter.value("GEO_OVERRIDE_EEA");
                                break;
                            case 3:
                                jsonWriter.value("GEO_OVERRIDE_REGULATED_US_STATE");
                                break;
                            case 4:
                                jsonWriter.value("GEO_OVERRIDE_OTHER");
                                break;
                            case 5:
                                jsonWriter.value("GEO_OVERRIDE_NON_EEA");
                                break;
                            case 6:
                                jsonWriter.value("PREVIEWING_DEBUG_MESSAGES");
                                break;
                        }
                    }
                    jsonWriter.endArray();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                outputStreamWriter.close();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 200) {
                    String headerField = httpURLConnection.getHeaderField("x-ump-using-header");
                    if (headerField != null) {
                        Im d7 = Im.d(new JsonReader(new StringReader(headerField)));
                        d7.f10349a = new Scanner(httpURLConnection.getInputStream()).useDelimiter("\\A").next();
                        return d7;
                    }
                    bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                    bufferedReader.readLine();
                    jsonReader = new JsonReader(bufferedReader);
                    Im d8 = Im.d(jsonReader);
                    jsonReader.close();
                    bufferedReader.close();
                    return d8;
                }
                throw new IOException("Http error code - " + responseCode + ".\n" + new Scanner(httpURLConnection.getErrorStream()).useDelimiter("\\A").next());
                throw th;
                throw th;
                throw th;
            } catch (Throwable th) {
                outputStreamWriter.close();
                throw th;
            }
        } catch (SocketTimeoutException e4) {
            throw new L(4, "The server timed out.", e4);
        } catch (IOException e6) {
            throw new L(2, "Error making request.", e6);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v22, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: com.google.android.gms.internal.ads.r4} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.HashMap e() {
        /*
            r8 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.Object r1 = r8.f22181r
            com.google.android.gms.internal.ads.Is r1 = (com.google.android.gms.internal.ads.Is) r1
            java.lang.Object r2 = r8.f22182s
            com.google.android.gms.internal.ads.cd r2 = (com.google.android.gms.internal.ads.C0986cd) r2
            java.lang.Object r2 = r2.f13674v
            G2.r r2 = (G2.r) r2
            com.google.android.gms.internal.ads.r4 r3 = com.google.android.gms.internal.ads.Ls.f10744a
            boolean r4 = r2.m()
            if (r4 != 0) goto L_0x001a
            goto L_0x0021
        L_0x001a:
            java.lang.Object r2 = r2.i()
            r3 = r2
            com.google.android.gms.internal.ads.r4 r3 = (com.google.android.gms.internal.ads.C1627r4) r3
        L_0x0021:
            java.lang.String r2 = "v"
            java.lang.String r1 = r1.f10364a
            r0.put(r2, r1)
            java.lang.Object r1 = r8.f22181r
            com.google.android.gms.internal.ads.Is r1 = (com.google.android.gms.internal.ads.Is) r1
            boolean r1 = r1.f10366c
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "gms"
            r0.put(r2, r1)
            java.lang.String r1 = r3.n0()
            java.lang.String r2 = "int"
            r0.put(r2, r1)
            com.google.android.gms.internal.ads.x4 r1 = r3.m0()
            long r1 = r1.w()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "attts"
            r0.put(r2, r1)
            com.google.android.gms.internal.ads.x4 r1 = r3.m0()
            com.google.android.gms.internal.ads.jB r1 = r1.y()
            java.lang.String r2 = "att"
            r0.put(r2, r1)
            com.google.android.gms.internal.ads.x4 r1 = r3.m0()
            java.lang.String r1 = r1.z()
            java.lang.String r2 = "attkid"
            r0.put(r2, r1)
            java.lang.Object r1 = r8.f22184u
            com.google.android.gms.internal.ads.d5 r1 = (com.google.android.gms.internal.ads.C1015d5) r1
            boolean r1 = r1.f13835a
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "up"
            r0.put(r2, r1)
            java.lang.Throwable r1 = new java.lang.Throwable
            r1.<init>()
            java.lang.String r2 = "t"
            r0.put(r2, r1)
            java.lang.Object r1 = r8.f22187x
            com.google.android.gms.internal.ads.z r1 = (com.google.android.gms.internal.ads.C1974z) r1
            if (r1 == 0) goto L_0x0173
            long r1 = r1.f17916a
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "tcq"
            r0.put(r2, r1)
            java.lang.Object r1 = r8.f22187x
            com.google.android.gms.internal.ads.z r1 = (com.google.android.gms.internal.ads.C1974z) r1
            long r1 = r1.f17917b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "tpq"
            r0.put(r2, r1)
            java.lang.Object r1 = r8.f22187x
            com.google.android.gms.internal.ads.z r1 = (com.google.android.gms.internal.ads.C1974z) r1
            long r1 = r1.f17918c
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "tcv"
            r0.put(r2, r1)
            java.lang.Object r1 = r8.f22187x
            com.google.android.gms.internal.ads.z r1 = (com.google.android.gms.internal.ads.C1974z) r1
            long r1 = r1.f17919d
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "tpv"
            r0.put(r2, r1)
            java.lang.Object r1 = r8.f22187x
            com.google.android.gms.internal.ads.z r1 = (com.google.android.gms.internal.ads.C1974z) r1
            long r1 = r1.f17920e
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "tchv"
            r0.put(r2, r1)
            java.lang.Object r1 = r8.f22187x
            com.google.android.gms.internal.ads.z r1 = (com.google.android.gms.internal.ads.C1974z) r1
            long r1 = r1.f17921f
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "tphv"
            r0.put(r2, r1)
            java.lang.Object r1 = r8.f22187x
            com.google.android.gms.internal.ads.z r1 = (com.google.android.gms.internal.ads.C1974z) r1
            long r1 = r1.f17922g
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "tcc"
            r0.put(r2, r1)
            java.lang.Object r1 = r8.f22187x
            com.google.android.gms.internal.ads.z r1 = (com.google.android.gms.internal.ads.C1974z) r1
            long r1 = r1.f17923h
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "tpc"
            r0.put(r2, r1)
            java.lang.Object r1 = r8.f22185v
            com.google.android.gms.internal.ads.X4 r1 = (com.google.android.gms.internal.ads.X4) r1
            r2 = -1
            if (r1 == 0) goto L_0x0148
            java.lang.Class<com.google.android.gms.internal.ads.X4> r4 = com.google.android.gms.internal.ads.X4.class
            monitor-enter(r4)
            java.lang.Object r5 = r1.f12678s     // Catch:{ all -> 0x011a }
            android.net.NetworkCapabilities r5 = (android.net.NetworkCapabilities) r5     // Catch:{ all -> 0x011a }
            if (r5 == 0) goto L_0x013a
            r6 = 4
            boolean r5 = r5.hasTransport(r6)     // Catch:{ all -> 0x011a }
            if (r5 == 0) goto L_0x011c
            monitor-exit(r4)     // Catch:{ all -> 0x011a }
            r4 = 2
            goto L_0x013c
        L_0x011a:
            r0 = move-exception
            goto L_0x0146
        L_0x011c:
            java.lang.Object r5 = r1.f12678s     // Catch:{ all -> 0x011a }
            android.net.NetworkCapabilities r5 = (android.net.NetworkCapabilities) r5     // Catch:{ all -> 0x011a }
            r6 = 1
            boolean r5 = r5.hasTransport(r6)     // Catch:{ all -> 0x011a }
            if (r5 == 0) goto L_0x012b
            monitor-exit(r4)     // Catch:{ all -> 0x011a }
            r4 = 1
            goto L_0x013c
        L_0x012b:
            java.lang.Object r1 = r1.f12678s     // Catch:{ all -> 0x011a }
            android.net.NetworkCapabilities r1 = (android.net.NetworkCapabilities) r1     // Catch:{ all -> 0x011a }
            r5 = 0
            boolean r1 = r1.hasTransport(r5)     // Catch:{ all -> 0x011a }
            if (r1 == 0) goto L_0x013a
            monitor-exit(r4)     // Catch:{ all -> 0x011a }
            r4 = 0
            goto L_0x013c
        L_0x013a:
            monitor-exit(r4)     // Catch:{ all -> 0x011a }
            r4 = r2
        L_0x013c:
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            java.lang.String r4 = "nt"
            r0.put(r4, r1)
            goto L_0x0148
        L_0x0146:
            monitor-exit(r4)     // Catch:{ all -> 0x011a }
            throw r0
        L_0x0148:
            java.lang.Object r1 = r8.f22186w
            com.google.android.gms.internal.ads.n5 r1 = (com.google.android.gms.internal.ads.C1453n5) r1
            if (r1 == 0) goto L_0x0173
            boolean r4 = r1.f15338d
            if (r4 == 0) goto L_0x0158
            long r4 = r1.f15336b
            long r6 = r1.f15335a
            long r4 = r4 - r6
            goto L_0x0159
        L_0x0158:
            r4 = r2
        L_0x0159:
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            java.lang.String r4 = "vs"
            r0.put(r4, r1)
            java.lang.Object r1 = r8.f22186w
            com.google.android.gms.internal.ads.n5 r1 = (com.google.android.gms.internal.ads.C1453n5) r1
            long r4 = r1.f15337c
            r1.f15337c = r2
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            java.lang.String r2 = "vf"
            r0.put(r2, r1)
        L_0x0173:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.C2770b.e():java.util.HashMap");
    }

    public void f(String str) {
        Log.d("UserMessagingPlatform", "Receive consent action: ".concat(String.valueOf(str)));
        Uri parse = Uri.parse(str);
        String queryParameter = parse.getQueryParameter("action");
        String queryParameter2 = parse.getQueryParameter("args");
        w[] wVarArr = {this, (C2563z) this.f22186w};
        K k5 = (K) this.f22185v;
        k5.getClass();
        k5.f22162a.execute(new B2.D0((Object) queryParameter, (Object) queryParameter2, (Object) wVarArr, 24));
    }

    public /* synthetic */ C2770b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        this.f22181r = obj;
        this.f22182s = obj2;
        this.f22183t = obj3;
        this.f22184u = obj4;
        this.f22185v = obj5;
        this.f22186w = obj6;
        this.f22187x = obj7;
        this.f22188y = obj8;
    }

    public C2770b(Context context, C0459b bVar, C0986cd cdVar, C2264a aVar, WorkDatabase workDatabase, r rVar, ArrayList arrayList) {
        h.e("context", context);
        h.e("foregroundProcessor", aVar);
        this.f22181r = bVar;
        this.f22182s = cdVar;
        this.f22183t = aVar;
        this.f22184u = workDatabase;
        this.f22185v = rVar;
        this.f22186w = arrayList;
        Context applicationContext = context.getApplicationContext();
        h.d("getApplicationContext(...)", applicationContext);
        this.f22187x = applicationContext;
        this.f22188y = new V(0);
    }

    /* renamed from: a  reason: collision with other method in class */
    public Executor m48a() {
        Handler handler = (Handler) this.f22183t;
        Objects.requireNonNull(handler);
        return new e(handler, 2);
    }
}
