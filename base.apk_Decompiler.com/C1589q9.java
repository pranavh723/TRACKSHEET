package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import Q1.j;
import android.os.SystemClock;
import android.text.TextUtils;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.q9  reason: case insensitive filesystem */
public final class C1589q9 implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public static final Pattern f16052r = Pattern.compile("^[a-zA-Z]([a-zA-Z0-9]|:|-|_)*$");

    public final void b(Object obj, Map map) {
        C0767Ke ke = (C0767Ke) obj;
        String str = (String) map.get("action");
        if ("tick".equals(str)) {
            String str2 = (String) map.get("label");
            String str3 = (String) map.get("start_label");
            String str4 = (String) map.get(Constants.TIMESTAMP);
            if (TextUtils.isEmpty(str2)) {
                j.i("No label given for CSI tick.");
                return;
            }
            D7 d7 = H7.c2;
            r rVar = r.f3035d;
            boolean booleanValue = ((Boolean) rVar.f3038c.a(d7)).booleanValue();
            Pattern pattern = f16052r;
            if (booleanValue && !pattern.matcher(str2).matches()) {
                j.d("Invalid label given for CSI tick. Should start with a letter and only alphanumerics, :, -, _ are allowed.");
            } else if (TextUtils.isEmpty(str4)) {
                j.i("No timestamp given for CSI tick.");
            } else {
                try {
                    long parseLong = Long.parseLong(str4);
                    m mVar = m.f2706B;
                    mVar.j.getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    mVar.j.getClass();
                    long elapsedRealtime = (parseLong - currentTimeMillis) + SystemClock.elapsedRealtime();
                    if (true == TextUtils.isEmpty(str3)) {
                        str3 = "native:view_load";
                    }
                    if (!((Boolean) rVar.f3038c.a(d7)).booleanValue() || pattern.matcher(str3).matches()) {
                        Xi l5 = ke.l();
                        HashMap hashMap = (HashMap) l5.f12733s;
                        L7 l7 = (L7) hashMap.get(str3);
                        String[] strArr = {str2};
                        if (l7 != null) {
                            ((N7) l5.f12734t).c(l7, elapsedRealtime, strArr);
                        }
                        hashMap.put(str2, new L7(elapsedRealtime, (String) null, (L7) null));
                        return;
                    }
                    j.d("Invalid start label given for CSI tick. Should start with a letter and only alphanumerics, :, -, _ are allowed.");
                } catch (NumberFormatException e4) {
                    j.j("Malformed timestamp for CSI tick.", e4);
                }
            }
        } else if ("experiment".equals(str)) {
            String str5 = (String) map.get("value");
            if (TextUtils.isEmpty(str5)) {
                j.i("No value given for CSI experiment.");
            } else {
                ((N7) ke.l().f12734t).b("e", str5);
            }
        } else if ("extra".equals(str)) {
            String str6 = (String) map.get(io.flutter.plugins.firebase.analytics.Constants.NAME);
            String str7 = (String) map.get("value");
            if (TextUtils.isEmpty(str7)) {
                j.i("No value given for CSI extra.");
            } else if (TextUtils.isEmpty(str6)) {
                j.i("No name given for CSI extra.");
            } else {
                ((N7) ke.l().f12734t).b(str6, str7);
            }
        }
    }
}
