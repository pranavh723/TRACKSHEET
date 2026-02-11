package com.google.firebase.remoteconfig.internal;

import C.K;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.internal.ads.C1285jD;
import j$.util.DesugarTimeZone;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

public class ConfigFetchHttpClient {

    /* renamed from: h  reason: collision with root package name */
    public static final Pattern f18933h = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* renamed from: a  reason: collision with root package name */
    public final Context f18934a;

    /* renamed from: b  reason: collision with root package name */
    public final String f18935b;

    /* renamed from: c  reason: collision with root package name */
    public final String f18936c;

    /* renamed from: d  reason: collision with root package name */
    public final String f18937d;

    /* renamed from: e  reason: collision with root package name */
    public final String f18938e;

    /* renamed from: f  reason: collision with root package name */
    public final long f18939f;

    /* renamed from: g  reason: collision with root package name */
    public final long f18940g;

    public ConfigFetchHttpClient(Context context, String str, String str2, long j, long j5) {
        String str3;
        this.f18934a = context;
        this.f18935b = str;
        this.f18936c = str2;
        Matcher matcher = f18933h.matcher(str);
        if (matcher.matches()) {
            str3 = matcher.group(1);
        } else {
            str3 = null;
        }
        this.f18937d = str3;
        this.f18938e = "firebase";
        this.f18939f = j;
        this.f18940g = j5;
    }

    public static JSONObject c(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "utf-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            int read = bufferedReader.read();
            if (read == -1) {
                return new JSONObject(sb.toString());
            }
            sb.append((char) read);
        }
    }

    public static void d(HttpURLConnection httpURLConnection, byte[] bArr) {
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bArr);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public final JSONObject a(String str, String str2, Map map, Long l5, Map map2) {
        long j;
        HashMap hashMap = new HashMap();
        if (str != null) {
            hashMap.put("appInstanceId", str);
            hashMap.put("appInstanceIdToken", str2);
            hashMap.put("appId", this.f18935b);
            Context context = this.f18934a;
            Locale locale = context.getResources().getConfiguration().locale;
            hashMap.put("countryCode", locale.getCountry());
            int i6 = Build.VERSION.SDK_INT;
            hashMap.put("languageCode", locale.toLanguageTag());
            hashMap.put("platformVersion", Integer.toString(i6));
            hashMap.put("timeZone", TimeZone.getDefault().getID());
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                if (packageInfo != null) {
                    hashMap.put("appVersion", packageInfo.versionName);
                    if (i6 >= 28) {
                        j = K.f(packageInfo);
                    } else {
                        j = (long) packageInfo.versionCode;
                    }
                    hashMap.put("appBuild", Long.toString(j));
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            hashMap.put("packageName", context.getPackageName());
            hashMap.put("sdkVersion", "22.1.2");
            hashMap.put("analyticsUserProperties", new JSONObject(map));
            if (!map2.isEmpty()) {
                hashMap.put("customSignals", new JSONObject(map2));
                Log.d("FirebaseRemoteConfig", "Keys of custom signals during fetch: " + map2.keySet());
            }
            if (l5 != null) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
                hashMap.put("firstOpenTime", simpleDateFormat.format(l5));
            }
            return new JSONObject(hashMap);
        }
        throw new C1285jD("Fetch failed: Firebase installation id is null.");
    }

    public final HttpURLConnection b() {
        try {
            String str = this.f18937d;
            String str2 = this.f18938e;
            return (HttpURLConnection) new URL("https://firebaseremoteconfig.googleapis.com/v1/projects/" + str + "/namespaces/" + str2 + ":fetch").openConnection();
        } catch (IOException e4) {
            throw new C1285jD(e4.getMessage());
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(33:18|19|20|21|22|24|25|26|27|28|(2:32|33)|34|36|37|(2:41|42)|43|(2:45|46)|(2:50|51)|52|53|(1:55)(1:58)|(1:60)|61|62|63|(2:67|68)|69|70|71|72|73|74|(2:78|79)(2:80|81)) */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x013f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0188, code lost:
        throw new com.google.android.gms.internal.ads.C1285jD("Fetch failed: fetch response could not be parsed.", r0);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:52:0x0134 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x015f */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x009d A[LOOP:0: B:11:0x0097->B:13:0x009d, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00d7 A[Catch:{ IOException | JSONException -> 0x018b, all -> 0x0189 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x013a A[Catch:{ JSONException -> 0x013f }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0141 A[Catch:{ JSONException -> 0x013f }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0144 A[Catch:{ JSONException -> 0x013f }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0154 A[SYNTHETIC, Splitter:B:67:0x0154] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0174  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x018f A[SYNTHETIC, Splitter:B:86:0x018f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public k4.d fetch(java.net.HttpURLConnection r10, java.lang.String r11, java.lang.String r12, java.util.Map<java.lang.String, java.lang.String> r13, java.lang.String r14, java.util.Map<java.lang.String, java.lang.String> r15, java.lang.Long r16, java.util.Date r17, java.util.Map<java.lang.String, java.lang.String> r18) {
        /*
            r9 = this;
            r7 = 1
            r10.setDoOutput(r7)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            long r2 = r9.f18939f
            long r2 = r0.toMillis(r2)
            int r2 = (int) r2
            r10.setConnectTimeout(r2)
            long r2 = r9.f18940g
            long r2 = r0.toMillis(r2)
            int r0 = (int) r2
            r10.setReadTimeout(r0)
            java.lang.String r0 = "If-None-Match"
            r10.setRequestProperty(r0, r14)
            java.lang.String r0 = "X-Goog-Api-Key"
            java.lang.String r2 = r9.f18936c
            r10.setRequestProperty(r0, r2)
            android.content.Context r2 = r9.f18934a
            java.lang.String r0 = r2.getPackageName()
            java.lang.String r3 = "X-Android-Package"
            r10.setRequestProperty(r3, r0)
            java.lang.String r3 = "FirebaseRemoteConfig"
            java.lang.String r0 = "Could not get fingerprint hash for package: "
            r8 = 0
            java.lang.String r4 = r2.getPackageName()     // Catch:{ NameNotFoundException -> 0x0055 }
            byte[] r4 = m2.b.g(r2, r4)     // Catch:{ NameNotFoundException -> 0x0055 }
            if (r4 != 0) goto L_0x0057
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ NameNotFoundException -> 0x0055 }
            r4.<init>(r0)     // Catch:{ NameNotFoundException -> 0x0055 }
            java.lang.String r0 = r2.getPackageName()     // Catch:{ NameNotFoundException -> 0x0055 }
            r4.append(r0)     // Catch:{ NameNotFoundException -> 0x0055 }
            java.lang.String r0 = r4.toString()     // Catch:{ NameNotFoundException -> 0x0055 }
            android.util.Log.e(r3, r0)     // Catch:{ NameNotFoundException -> 0x0055 }
        L_0x0053:
            r0 = r8
            goto L_0x0072
        L_0x0055:
            r0 = move-exception
            goto L_0x005c
        L_0x0057:
            java.lang.String r0 = m2.b.c(r4)     // Catch:{ NameNotFoundException -> 0x0055 }
            goto L_0x0072
        L_0x005c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "No such package: "
            r4.<init>(r5)
            java.lang.String r2 = r2.getPackageName()
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            android.util.Log.e(r3, r2, r0)
            goto L_0x0053
        L_0x0072:
            java.lang.String r2 = "X-Android-Cert"
            r10.setRequestProperty(r2, r0)
            java.lang.String r0 = "X-Google-GFE-Can-Retry"
            java.lang.String r2 = "yes"
            r10.setRequestProperty(r0, r2)
            java.lang.String r0 = "X-Goog-Firebase-Installations-Auth"
            r10.setRequestProperty(r0, r12)
            java.lang.String r0 = "Content-Type"
            java.lang.String r2 = "application/json"
            r10.setRequestProperty(r0, r2)
            java.lang.String r0 = "Accept"
            r10.setRequestProperty(r0, r2)
            java.util.Set r0 = r15.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0097:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00b3
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            r10.setRequestProperty(r4, r2)
            goto L_0x0097
        L_0x00b3:
            r1 = r9
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r16
            r6 = r18
            org.json.JSONObject r0 = r1.a(r2, r3, r4, r5, r6)     // Catch:{ IOException -> 0x018d, JSONException -> 0x018b }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x018d, JSONException -> 0x018b }
            java.lang.String r1 = "utf-8"
            byte[] r0 = r0.getBytes(r1)     // Catch:{ IOException -> 0x018d, JSONException -> 0x018b }
            d(r10, r0)     // Catch:{ IOException -> 0x018d, JSONException -> 0x018b }
            r10.connect()     // Catch:{ IOException -> 0x018d, JSONException -> 0x018b }
            int r0 = r10.getResponseCode()     // Catch:{ IOException -> 0x018d, JSONException -> 0x018b }
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L_0x018f
            java.lang.String r0 = "ETag"
            java.lang.String r0 = r10.getHeaderField(r0)     // Catch:{ IOException -> 0x018d, JSONException -> 0x018b }
            org.json.JSONObject r1 = c(r10)     // Catch:{ IOException -> 0x018d, JSONException -> 0x018b }
            r10.disconnect()
            java.io.InputStream r2 = r10.getInputStream()     // Catch:{ IOException -> 0x00eb }
            r2.close()     // Catch:{ IOException -> 0x00eb }
        L_0x00eb:
            java.lang.String r2 = "templateVersion"
            com.google.android.gms.internal.ads.oG r3 = k4.c.c()     // Catch:{ JSONException -> 0x013f }
            r4 = r17
            r3.f15540c = r4     // Catch:{ JSONException -> 0x013f }
            java.lang.String r4 = "entries"
            org.json.JSONObject r4 = r1.getJSONObject(r4)     // Catch:{ JSONException -> 0x00fc }
            goto L_0x00fd
        L_0x00fc:
            r4 = r8
        L_0x00fd:
            if (r4 == 0) goto L_0x010a
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x010a }
            java.lang.String r4 = r4.toString()     // Catch:{ JSONException -> 0x010a }
            r5.<init>(r4)     // Catch:{ JSONException -> 0x010a }
            r3.f15539b = r5     // Catch:{ JSONException -> 0x010a }
        L_0x010a:
            java.lang.String r4 = "experimentDescriptions"
            org.json.JSONArray r4 = r1.getJSONArray(r4)     // Catch:{ JSONException -> 0x0111 }
            goto L_0x0112
        L_0x0111:
            r4 = r8
        L_0x0112:
            if (r4 == 0) goto L_0x011f
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch:{ JSONException -> 0x011f }
            java.lang.String r4 = r4.toString()     // Catch:{ JSONException -> 0x011f }
            r5.<init>(r4)     // Catch:{ JSONException -> 0x011f }
            r3.f15541d = r5     // Catch:{ JSONException -> 0x011f }
        L_0x011f:
            java.lang.String r4 = "personalizationMetadata"
            org.json.JSONObject r4 = r1.getJSONObject(r4)     // Catch:{ JSONException -> 0x0126 }
            goto L_0x0127
        L_0x0126:
            r4 = r8
        L_0x0127:
            if (r4 == 0) goto L_0x0134
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0134 }
            java.lang.String r4 = r4.toString()     // Catch:{ JSONException -> 0x0134 }
            r5.<init>(r4)     // Catch:{ JSONException -> 0x0134 }
            r3.f15542e = r5     // Catch:{ JSONException -> 0x0134 }
        L_0x0134:
            boolean r4 = r1.has(r2)     // Catch:{ JSONException -> 0x013f }
            if (r4 == 0) goto L_0x0141
            java.lang.String r2 = r1.getString(r2)     // Catch:{ JSONException -> 0x013f }
            goto L_0x0142
        L_0x013f:
            r0 = move-exception
            goto L_0x0181
        L_0x0141:
            r2 = r8
        L_0x0142:
            if (r2 == 0) goto L_0x014a
            long r4 = java.lang.Long.parseLong(r2)     // Catch:{ JSONException -> 0x013f }
            r3.f15538a = r4     // Catch:{ JSONException -> 0x013f }
        L_0x014a:
            java.lang.String r2 = "rolloutMetadata"
            org.json.JSONArray r2 = r1.getJSONArray(r2)     // Catch:{ JSONException -> 0x0151 }
            goto L_0x0152
        L_0x0151:
            r2 = r8
        L_0x0152:
            if (r2 == 0) goto L_0x015f
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch:{ JSONException -> 0x015f }
            java.lang.String r2 = r2.toString()     // Catch:{ JSONException -> 0x015f }
            r4.<init>(r2)     // Catch:{ JSONException -> 0x015f }
            r3.f15543f = r4     // Catch:{ JSONException -> 0x015f }
        L_0x015f:
            k4.c r2 = r3.a()     // Catch:{ JSONException -> 0x013f }
            java.lang.String r3 = "state"
            java.lang.Object r1 = r1.get(r3)     // Catch:{ JSONException -> 0x0171 }
            java.lang.String r3 = "NO_CHANGE"
            boolean r1 = r1.equals(r3)     // Catch:{ JSONException -> 0x0171 }
            r1 = r1 ^ r7
            goto L_0x0172
        L_0x0171:
            r1 = r7
        L_0x0172:
            if (r1 != 0) goto L_0x017a
            k4.d r0 = new k4.d
            r0.<init>(r7, r2, r8)
            return r0
        L_0x017a:
            k4.d r1 = new k4.d
            r3 = 0
            r1.<init>(r3, r2, r0)
            return r1
        L_0x0181:
            j4.f r1 = new j4.f
            java.lang.String r2 = "Fetch failed: fetch response could not be parsed."
            r1.<init>(r2, r0)
            throw r1
        L_0x0189:
            r0 = move-exception
            goto L_0x01a1
        L_0x018b:
            r0 = move-exception
            goto L_0x0199
        L_0x018d:
            r0 = move-exception
            goto L_0x0199
        L_0x018f:
            j4.i r1 = new j4.i     // Catch:{ IOException -> 0x018d, JSONException -> 0x018b }
            java.lang.String r2 = r10.getResponseMessage()     // Catch:{ IOException -> 0x018d, JSONException -> 0x018b }
            r1.<init>(r0, r2)     // Catch:{ IOException -> 0x018d, JSONException -> 0x018b }
            throw r1     // Catch:{ IOException -> 0x018d, JSONException -> 0x018b }
        L_0x0199:
            j4.f r1 = new j4.f     // Catch:{ all -> 0x0189 }
            java.lang.String r2 = "The client had an error while calling the backend!"
            r1.<init>(r2, r0)     // Catch:{ all -> 0x0189 }
            throw r1     // Catch:{ all -> 0x0189 }
        L_0x01a1:
            r10.disconnect()
            java.io.InputStream r1 = r10.getInputStream()     // Catch:{ IOException -> 0x01ab }
            r1.close()     // Catch:{ IOException -> 0x01ab }
        L_0x01ab:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient.fetch(java.net.HttpURLConnection, java.lang.String, java.lang.String, java.util.Map, java.lang.String, java.util.Map, java.lang.Long, java.util.Date, java.util.Map):k4.d");
    }
}
