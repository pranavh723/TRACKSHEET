package com.google.android.gms.internal.ads;

import M1.r;
import Q1.j;
import androidx.fragment.app.C0564w;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Ze  reason: case insensitive filesystem */
public abstract class C0872Ze {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f13073a = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*\\s*<!DOCTYPE(\\s)+html(|(\\s)+[^>]*)>", 2);

    /* renamed from: b  reason: collision with root package name */
    public static final Pattern f13074b = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE[^>]*>", 2);

    public static String a(C1700sq sqVar) {
        D7 d7 = H7.f10003b5;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue() && sqVar.f16589T) {
            C1437mq mqVar = sqVar.f16590V;
            mqVar.getClass();
            D7 d72 = H7.f10016d5;
            int i6 = 1;
            if (((JSONObject) mqVar.f15305s).optBoolean((String) rVar.f3038c.a(d72), true) && sqVar.f16597b != 4) {
                if (mqVar.f() == 1) {
                    i6 = 3;
                }
                String str = sqVar.f16616l0;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("creativeType", C0564w.d(i6));
                    jSONObject.put("contentUrl", str);
                    return "<script>Object.defineProperty(window,'GOOG_OMID_JAVASCRIPT_SESSION_SERVICE_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
                } catch (JSONException e4) {
                    j.j("Unable to build OMID ENV JSON", e4);
                }
            }
        }
        return null;
    }

    public static String b(String str, String... strArr) {
        String str2;
        StringBuilder sb = new StringBuilder();
        Matcher matcher = f13073a.matcher(str);
        if (matcher.find()) {
            int end = matcher.end();
            sb.append(str.substring(0, end));
            String str3 = strArr[0];
            if (str3 != null) {
                sb.append(str3);
            }
            sb.append(str.substring(end));
        } else {
            if (!f13074b.matcher(str).find() && (str2 = strArr[0]) != null) {
                sb.append(str2);
            }
            sb.append(str);
        }
        return sb.toString();
    }
}
