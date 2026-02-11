package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import android.text.TextUtils;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.Qf  reason: case insensitive filesystem */
public final class C0810Qf implements C0761Jf {
    public final void a(HashMap hashMap) {
        if (((Boolean) r.f3035d.f3038c.a(H7.ea)).booleanValue() && !hashMap.isEmpty()) {
            String str = (String) hashMap.get("is_topics_ad_personalization_allowed");
            if (!TextUtils.isEmpty(str)) {
                m.f2706B.f2714g.d().d(Boolean.parseBoolean(str));
            }
        }
    }
}
