package com.google.android.gms.internal.ads;

import M1.r;
import android.content.SharedPreferences;
import java.util.ArrayList;
import org.json.JSONObject;

public final class D7 {

    /* renamed from: a  reason: collision with root package name */
    public final int f9296a;

    /* renamed from: b  reason: collision with root package name */
    public final String f9297b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f9298c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f9299d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f9300e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D7(int i6, String str, Object obj, Object obj2, int i7) {
        this(i6, obj, obj2, str);
        this.f9300e = i7;
    }

    public static D7 c(int i6, String str, int i7) {
        return new D7(1, str, Integer.valueOf(i6), Integer.valueOf(i7), 1);
    }

    public static D7 d(long j, long j5, String str) {
        return new D7(1, str, Long.valueOf(j), Long.valueOf(j5), 2);
    }

    public static void e() {
        ((ArrayList) r.f3035d.f3036a.f10599t).add(new D7(1, "gads:sdk_core_constants:experiment_id", (Object) null, (Object) null, 4));
    }

    public final Object a(JSONObject jSONObject) {
        switch (this.f9300e) {
            case 0:
                return Boolean.valueOf(jSONObject.optBoolean(this.f9297b, ((Boolean) f()).booleanValue()));
            case 1:
                return Integer.valueOf(jSONObject.optInt(this.f9297b, ((Integer) f()).intValue()));
            case 2:
                return Long.valueOf(jSONObject.optLong(this.f9297b, ((Long) f()).longValue()));
            case 3:
                return Float.valueOf((float) jSONObject.optDouble(this.f9297b, (double) ((Float) f()).floatValue()));
            default:
                return jSONObject.optString(this.f9297b, (String) f());
        }
    }

    public final Object b(SharedPreferences sharedPreferences) {
        switch (this.f9300e) {
            case 0:
                return Boolean.valueOf(sharedPreferences.getBoolean(this.f9297b, ((Boolean) f()).booleanValue()));
            case 1:
                return Integer.valueOf(sharedPreferences.getInt(this.f9297b, ((Integer) f()).intValue()));
            case 2:
                return Long.valueOf(sharedPreferences.getLong(this.f9297b, ((Long) f()).longValue()));
            case 3:
                return Float.valueOf(sharedPreferences.getFloat(this.f9297b, ((Float) f()).floatValue()));
            default:
                return sharedPreferences.getString(this.f9297b, (String) f());
        }
    }

    public final Object f() {
        if (r.f3035d.f3038c.f9587i) {
            return this.f9299d;
        }
        return this.f9298c;
    }

    public D7(int i6, Object obj, Object obj2, String str) {
        this.f9296a = i6;
        this.f9297b = str;
        this.f9298c = obj;
        this.f9299d = obj2;
        ((ArrayList) r.f3035d.f3036a.f10598s).add(this);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public D7(String str, String str2, String str3) {
        this(1, str2, str3, str);
        this.f9300e = 4;
    }
}
