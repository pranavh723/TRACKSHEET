package com.google.android.gms.internal.ads;

import M1.r;
import P1.F;
import Q1.j;
import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.qm  reason: case insensitive filesystem */
public final class C1609qm implements C1220hr {

    /* renamed from: u  reason: collision with root package name */
    public static final Pattern f16147u = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);

    /* renamed from: r  reason: collision with root package name */
    public final String f16148r;

    /* renamed from: s  reason: collision with root package name */
    public final C1570pr f16149s;

    /* renamed from: t  reason: collision with root package name */
    public final C1745tr f16150t;

    public C1609qm(String str, C1745tr trVar, C1570pr prVar) {
        this.f16148r = str;
        this.f16150t = trVar;
        this.f16149s = prVar;
    }

    public final Object k(Object obj) {
        Ll ll;
        JSONObject jSONObject;
        String str;
        C1565pm pmVar = (C1565pm) obj;
        int optInt = pmVar.f15973a.optInt("http_timeout_millis", 60000);
        C1467nc ncVar = pmVar.f15974b;
        int i6 = ncVar.f15382g;
        C1745tr trVar = this.f16150t;
        C1570pr prVar = this.f16149s;
        String str2 = "";
        if (i6 == -2) {
            HashMap hashMap = new HashMap();
            if (ncVar.f15380e) {
                String str3 = this.f16148r;
                if (!TextUtils.isEmpty(str3)) {
                    if (((Boolean) r.f3035d.f3038c.a(H7.f9948T0)).booleanValue()) {
                        if (TextUtils.isEmpty(str3)) {
                            str = str2;
                        } else {
                            Matcher matcher = f16147u.matcher(str3);
                            str = str2;
                            while (matcher.find()) {
                                String group = matcher.group(1);
                                if (group != null) {
                                    Locale locale = Locale.ROOT;
                                    if (group.toLowerCase(locale).startsWith("id=") || group.toLowerCase(locale).startsWith("ide=")) {
                                        if (!TextUtils.isEmpty(str)) {
                                            str = str.concat("; ");
                                        }
                                        str = str.concat(group);
                                    }
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(str)) {
                            hashMap.put("Cookie", str);
                        }
                    } else {
                        hashMap.put("Cookie", str3);
                    }
                }
            }
            if (ncVar.f15379d && (jSONObject = pmVar.f15973a) != null) {
                JSONObject optJSONObject = jSONObject.optJSONObject("pii");
                if (optJSONObject != null) {
                    if (!TextUtils.isEmpty(optJSONObject.optString("doritos", str2))) {
                        hashMap.put("x-afma-drt-cookie", optJSONObject.optString("doritos", str2));
                    }
                    if (!TextUtils.isEmpty(optJSONObject.optString("doritos_v2", str2))) {
                        hashMap.put("x-afma-drt-v2-cookie", optJSONObject.optString("doritos_v2", str2));
                    }
                } else {
                    F.m("DSID signal does not exist.");
                }
            }
            String str4 = ncVar.f15378c;
            if (!TextUtils.isEmpty(str4)) {
                str2 = str4;
            }
            prVar.f0(true);
            trVar.a(prVar);
            return new C1477nm(ncVar.f15381f, optInt, hashMap, str2.getBytes(StandardCharsets.UTF_8), "");
        }
        if (i6 == 1) {
            List list = ncVar.f15376a;
            if (list != null) {
                str2 = TextUtils.join(", ", list);
                j.f(str2);
            }
            ll = new Ll(2, "Error building request URL: ".concat(String.valueOf(str2)));
        } else {
            ll = new Ll(1);
        }
        prVar.g(ll);
        prVar.f0(false);
        trVar.a(prVar);
        throw ll;
    }
}
