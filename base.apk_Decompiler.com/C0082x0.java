package B2;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: B2.x0  reason: case insensitive filesystem */
public final /* synthetic */ class C0082x0 implements C0039i1 {

    /* renamed from: r  reason: collision with root package name */
    public final C0088z0 f1381r;

    public /* synthetic */ C0082x0(C0088z0 z0Var) {
        this.f1381r = z0Var;
    }

    public void a(Bundle bundle, String str) {
        String str2;
        C0088z0 z0Var = this.f1381r;
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        if (!z0Var.b()) {
            if (bundle.isEmpty()) {
                str2 = null;
            } else {
                if (true == str.isEmpty()) {
                    str = "auto";
                }
                Uri.Builder builder = new Uri.Builder();
                builder.path(str);
                for (String next : bundle.keySet()) {
                    builder.appendQueryParameter(next, bundle.getString(next));
                }
                str2 = builder.build().toString();
            }
            if (!TextUtils.isEmpty(str2)) {
                C0047l0 l0Var = z0Var.f1413v;
                C0088z0.j(l0Var);
                l0Var.f1218O.l(str2);
                z0Var.f1392B.getClass();
                l0Var.f1219P.b(System.currentTimeMillis());
            }
        }
    }

    public boolean b() {
        if (!c()) {
            return false;
        }
        C0088z0 z0Var = this.f1381r;
        z0Var.f1392B.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C0047l0 l0Var = z0Var.f1413v;
        C0088z0.j(l0Var);
        if (currentTimeMillis - l0Var.f1219P.a() > z0Var.f1412u.y((String) null, H.f721j0)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        C0047l0 l0Var = this.f1381r.f1413v;
        C0088z0.j(l0Var);
        if (l0Var.f1219P.a() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(int r18, java.io.IOException r19, byte[] r20) {
        /*
            r17 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            java.lang.String r3 = "timestamp"
            java.lang.String r4 = "gad_source"
            java.lang.String r5 = "gbraid"
            java.lang.String r6 = "gclid"
            java.lang.String r7 = "deeplink"
            java.lang.String r8 = ""
            r9 = r17
            B2.z0 r10 = r9.f1381r
            B2.Z r11 = r10.f1414w
            r12 = 200(0xc8, float:2.8E-43)
            if (r0 == r12) goto L_0x0029
            r12 = 204(0xcc, float:2.86E-43)
            if (r0 == r12) goto L_0x0029
            r12 = 304(0x130, float:4.26E-43)
            if (r0 != r12) goto L_0x0025
            goto L_0x002a
        L_0x0025:
            r12 = r0
        L_0x0026:
            r3 = r11
            goto L_0x0155
        L_0x0029:
            r12 = r0
        L_0x002a:
            if (r1 != 0) goto L_0x0026
            B2.l0 r0 = r10.f1413v
            B2.C0088z0.j(r0)
            B2.h0 r0 = r0.f1215L
            r1 = 1
            r0.d(r1)
            if (r2 == 0) goto L_0x003c
            int r0 = r2.length
            if (r0 != 0) goto L_0x003f
        L_0x003c:
            r3 = r11
            goto L_0x014a
        L_0x003f:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2)
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x005e }
            r1.<init>(r0)     // Catch:{ JSONException -> 0x005e }
            java.lang.String r0 = r1.optString(r7, r8)     // Catch:{ JSONException -> 0x005e }
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ JSONException -> 0x005e }
            if (r2 == 0) goto L_0x0062
            B2.C0088z0.l(r11)     // Catch:{ JSONException -> 0x005e }
            B2.X r0 = r11.E     // Catch:{ JSONException -> 0x005e }
            java.lang.String r1 = "Deferred Deep Link is empty."
            r0.f(r1)     // Catch:{ JSONException -> 0x005e }
            return
        L_0x005e:
            r0 = move-exception
            r3 = r11
            goto L_0x013f
        L_0x0062:
            java.lang.String r2 = r1.optString(r6, r8)     // Catch:{ JSONException -> 0x005e }
            java.lang.String r12 = r1.optString(r5, r8)     // Catch:{ JSONException -> 0x005e }
            java.lang.String r8 = r1.optString(r4, r8)     // Catch:{ JSONException -> 0x005e }
            r13 = 0
            double r13 = r1.optDouble(r3, r13)     // Catch:{ JSONException -> 0x005e }
            android.os.Bundle r1 = new android.os.Bundle     // Catch:{ JSONException -> 0x005e }
            r1.<init>()     // Catch:{ JSONException -> 0x005e }
            B2.f2 r15 = r10.f1417z     // Catch:{ JSONException -> 0x005e }
            B2.C0088z0.j(r15)     // Catch:{ JSONException -> 0x005e }
            java.lang.Object r15 = r15.f768s
            B2.z0 r15 = (B2.C0088z0) r15
            boolean r16 = android.text.TextUtils.isEmpty(r0)     // Catch:{ JSONException -> 0x005e }
            if (r16 == 0) goto L_0x008c
            r16 = r11
            goto L_0x0131
        L_0x008c:
            android.content.Context r9 = r15.f1409r     // Catch:{ JSONException -> 0x005e }
            r18 = r13
            android.content.pm.PackageManager r13 = r9.getPackageManager()     // Catch:{ JSONException -> 0x005e }
            android.content.Intent r14 = new android.content.Intent     // Catch:{ JSONException -> 0x005e }
            r16 = r11
            java.lang.String r11 = "android.intent.action.VIEW"
            r20 = r15
            android.net.Uri r15 = android.net.Uri.parse(r0)     // Catch:{ JSONException -> 0x00ba }
            r14.<init>(r11, r15)     // Catch:{ JSONException -> 0x00ba }
            r11 = 0
            java.util.List r13 = r13.queryIntentActivities(r14, r11)     // Catch:{ JSONException -> 0x00ba }
            if (r13 == 0) goto L_0x0131
            boolean r13 = r13.isEmpty()     // Catch:{ JSONException -> 0x00ba }
            if (r13 != 0) goto L_0x0131
            boolean r13 = android.text.TextUtils.isEmpty(r12)     // Catch:{ JSONException -> 0x00ba }
            if (r13 != 0) goto L_0x00bf
            r1.putString(r5, r12)     // Catch:{ JSONException -> 0x00ba }
            goto L_0x00bf
        L_0x00ba:
            r0 = move-exception
            r3 = r16
            goto L_0x013f
        L_0x00bf:
            boolean r5 = android.text.TextUtils.isEmpty(r8)     // Catch:{ JSONException -> 0x00ba }
            if (r5 != 0) goto L_0x00c8
            r1.putString(r4, r8)     // Catch:{ JSONException -> 0x00ba }
        L_0x00c8:
            r1.putString(r6, r2)     // Catch:{ JSONException -> 0x00ba }
            java.lang.String r2 = "_cis"
            java.lang.String r4 = "ddp"
            r1.putString(r2, r4)     // Catch:{ JSONException -> 0x00ba }
            B2.g1 r2 = r10.f1394D     // Catch:{ JSONException -> 0x00ba }
            java.lang.String r4 = "auto"
            java.lang.String r5 = "_cmp"
            r2.y(r4, r5, r1)     // Catch:{ JSONException -> 0x00ba }
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ JSONException -> 0x00ba }
            if (r1 == 0) goto L_0x00e2
            goto L_0x0149
        L_0x00e2:
            java.lang.String r1 = "google.analytics.deferred.deeplink.prefs"
            android.content.SharedPreferences r1 = r9.getSharedPreferences(r1, r11)     // Catch:{ RuntimeException -> 0x0121 }
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch:{ RuntimeException -> 0x0121 }
            r1.putString(r7, r0)     // Catch:{ RuntimeException -> 0x0121 }
            long r4 = java.lang.Double.doubleToRawLongBits(r18)     // Catch:{ RuntimeException -> 0x0121 }
            r1.putLong(r3, r4)     // Catch:{ RuntimeException -> 0x0121 }
            boolean r0 = r1.commit()     // Catch:{ RuntimeException -> 0x0121 }
            if (r0 == 0) goto L_0x0149
            android.content.Intent r0 = new android.content.Intent     // Catch:{ JSONException -> 0x00ba }
            java.lang.String r1 = "android.google.analytics.action.DEEPLINK_ACTION"
            r0.<init>(r1)     // Catch:{ JSONException -> 0x00ba }
            r15 = r20
            android.content.Context r1 = r15.f1409r     // Catch:{ JSONException -> 0x00ba }
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch:{ JSONException -> 0x00ba }
            r3 = 34
            if (r2 >= r3) goto L_0x0111
            r1.sendBroadcast(r0)     // Catch:{ JSONException -> 0x00ba }
            return
        L_0x0111:
            android.app.BroadcastOptions r2 = android.app.BroadcastOptions.makeBasic()     // Catch:{ JSONException -> 0x00ba }
            android.app.BroadcastOptions r2 = r2.setShareIdentityEnabled(true)     // Catch:{ JSONException -> 0x00ba }
            android.os.Bundle r2 = r2.toBundle()     // Catch:{ JSONException -> 0x00ba }
            r1.sendBroadcast(r0, (java.lang.String) null, r2)     // Catch:{ JSONException -> 0x00ba }
            return
        L_0x0121:
            r0 = move-exception
            r15 = r20
            B2.Z r1 = r15.f1414w     // Catch:{ JSONException -> 0x00ba }
            B2.C0088z0.l(r1)     // Catch:{ JSONException -> 0x00ba }
            B2.X r1 = r1.f910x     // Catch:{ JSONException -> 0x00ba }
            java.lang.String r2 = "Failed to persist Deferred Deep Link. exception"
            r1.g(r2, r0)     // Catch:{ JSONException -> 0x00ba }
            goto L_0x0149
        L_0x0131:
            B2.C0088z0.l(r16)     // Catch:{ JSONException -> 0x00ba }
            r3 = r16
            B2.X r1 = r3.f902A     // Catch:{ JSONException -> 0x013e }
            java.lang.String r4 = "Deferred Deep Link validation failed. gclid, gbraid, deep link"
            r1.i(r4, r2, r12, r0)     // Catch:{ JSONException -> 0x013e }
            return
        L_0x013e:
            r0 = move-exception
        L_0x013f:
            B2.C0088z0.l(r3)
            java.lang.String r1 = "Failed to parse the Deferred Deep Link response. exception"
            B2.X r2 = r3.f910x
            r2.g(r1, r0)
        L_0x0149:
            return
        L_0x014a:
            B2.C0088z0.l(r3)
            java.lang.String r0 = "Deferred Deep Link response empty."
            B2.X r1 = r3.E
            r1.f(r0)
            return
        L_0x0155:
            B2.C0088z0.l(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            B2.X r2 = r3.f902A
            java.lang.String r3 = "Network Request for Deferred Deep Link failed. response, exception"
            r2.h(r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0082x0.j(int, java.io.IOException, byte[]):void");
    }
}
