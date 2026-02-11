package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.id  reason: case insensitive filesystem */
public final class C1250id {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f14561a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f14562b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final Context f14563c;

    /* renamed from: d  reason: collision with root package name */
    public final C0841Vb f14564d;

    public C1250id(Context context, C0841Vb vb) {
        this.f14563c = context;
        this.f14564d = vb;
    }

    public final synchronized void a(String str) {
        SharedPreferences sharedPreferences;
        try {
            if (!this.f14561a.containsKey(str)) {
                if (Objects.equals(str, "__default__")) {
                    sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f14563c);
                } else {
                    sharedPreferences = this.f14563c.getSharedPreferences(str, 0);
                }
                C1206hd hdVar = new C1206hd(0, this, str);
                this.f14561a.put(str, hdVar);
                sharedPreferences.registerOnSharedPreferenceChangeListener(hdVar);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }
}
