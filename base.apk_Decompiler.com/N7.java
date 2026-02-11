package com.google.android.gms.internal.ads;

import C3.f;
import L1.m;
import M1.r;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

public final class N7 {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList f11101a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f11102b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f11103c;

    public N7(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f11102b = linkedHashMap;
        this.f11103c = new Object();
        linkedHashMap.put("action", "make_wv");
        linkedHashMap.put("ad_format", str);
    }

    public static final L7 d() {
        m.f2706B.j.getClass();
        return new L7(SystemClock.elapsedRealtime(), (String) null, (L7) null);
    }

    public final M7 a() {
        M7 m7;
        boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.f9943S1)).booleanValue();
        StringBuilder sb = new StringBuilder();
        HashMap hashMap = new HashMap();
        synchronized (this.f11103c) {
            try {
                for (L7 l7 : this.f11101a) {
                    long j = l7.f10648a;
                    String str = l7.f10649b;
                    L7 l72 = l7.f10650c;
                    if (l72 != null && j > 0) {
                        sb.append(str);
                        sb.append('.');
                        sb.append(j - l72.f10648a);
                        sb.append(',');
                        if (booleanValue) {
                            if (!hashMap.containsKey(Long.valueOf(l72.f10648a))) {
                                hashMap.put(Long.valueOf(l72.f10648a), new StringBuilder(str));
                            } else {
                                StringBuilder sb2 = (StringBuilder) hashMap.get(Long.valueOf(l72.f10648a));
                                sb2.append('+');
                                sb2.append(str);
                            }
                        }
                    }
                }
                this.f11101a.clear();
                String str2 = null;
                if (!TextUtils.isEmpty((CharSequence) null)) {
                    sb.append((String) null);
                } else if (sb.length() > 0) {
                    sb.setLength(sb.length() - 1);
                }
                StringBuilder sb3 = new StringBuilder();
                if (booleanValue) {
                    for (Map.Entry entry : hashMap.entrySet()) {
                        sb3.append((CharSequence) entry.getValue());
                        sb3.append('.');
                        long longValue = ((Long) entry.getKey()).longValue();
                        m mVar = m.f2706B;
                        mVar.j.getClass();
                        long currentTimeMillis = System.currentTimeMillis();
                        mVar.j.getClass();
                        sb3.append(currentTimeMillis + (longValue - SystemClock.elapsedRealtime()));
                        sb3.append(',');
                    }
                    if (sb3.length() > 0) {
                        sb3.setLength(sb3.length() - 1);
                    }
                    str2 = sb3.toString();
                }
                m7 = new M7(sb.toString(), str2);
            } finally {
            }
        }
        return m7;
    }

    public final void b(String str, String str2) {
        f c2;
        if (!TextUtils.isEmpty(str2) && (c2 = m.f2706B.f2714g.c()) != null) {
            synchronized (this.f11103c) {
                K7 k7 = (K7) ((HashMap) c2.f1683d).get(str);
                if (k7 == null) {
                    k7 = K7.f10519b;
                }
                LinkedHashMap linkedHashMap = this.f11102b;
                linkedHashMap.put(str, k7.a((String) linkedHashMap.get(str), str2));
            }
        }
    }

    public final void c(L7 l7, long j, String... strArr) {
        synchronized (this.f11103c) {
            this.f11101a.add(new L7(j, strArr[0], l7));
        }
    }
}
