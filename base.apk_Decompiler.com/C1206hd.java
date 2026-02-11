package com.google.android.gms.internal.ads;

import L1.m;
import android.content.SharedPreferences;
import com.google.android.gms.internal.measurement.M1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import m2.C2399a;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.hd  reason: case insensitive filesystem */
public final class C1206hd implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14406a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f14407b;

    /* renamed from: c  reason: collision with root package name */
    public Object f14408c;

    public /* synthetic */ C1206hd(int i6, Object obj, String str) {
        this.f14406a = i6;
        this.f14408c = obj;
        this.f14407b = str;
    }

    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        switch (this.f14406a) {
            case 0:
                synchronized (((C1250id) this.f14408c)) {
                    try {
                        Iterator it = ((C1250id) this.f14408c).f14562b.iterator();
                        while (it.hasNext()) {
                            C1162gd gdVar = (C1162gd) it.next();
                            String str2 = (String) this.f14407b;
                            C1250id idVar = gdVar.f14280a;
                            HashMap hashMap = gdVar.f14281b;
                            if (hashMap.containsKey(str2)) {
                                if (((Set) hashMap.get(str2)).contains(str)) {
                                    C0841Vb vb = idVar.f14564d;
                                    ((C2399a) vb.f12405s).getClass();
                                    ((C0870Zc) vb.f12406t).a(System.currentTimeMillis(), -1);
                                }
                            }
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                C0950bl blVar = (C0950bl) this.f14408c;
                blVar.j.set(M1.r(blVar.f13546b, (String) this.f14407b));
                return;
            default:
                if (str != null && ((List) this.f14408c).contains(str)) {
                    try {
                        Object obj = sharedPreferences.getAll().get(str);
                        JSONObject jSONObject = (JSONObject) this.f14407b;
                        if (obj == null) {
                            jSONObject.remove(str);
                            return;
                        } else {
                            jSONObject.put(str, obj);
                            return;
                        }
                    } catch (JSONException e4) {
                        m.f2706B.f2714g.g("InspectorSharedPreferenceCollector.onSharedPreferenceChanged", e4);
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public C1206hd() {
        this.f14406a = 2;
        this.f14407b = new JSONObject();
    }
}
