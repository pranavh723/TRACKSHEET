package w3;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* renamed from: w3.e  reason: case insensitive filesystem */
public final class C2789e {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f22275a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final int f22276b = 64;

    /* renamed from: c  reason: collision with root package name */
    public final int f22277c;

    public C2789e(int i6) {
        this.f22277c = i6;
    }

    public static String a(int i6, String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() > i6) {
                return str.substring(0, i6);
            }
        }
        return str;
    }

    public final synchronized boolean b(String str, String str2) {
        boolean z3;
        if (str != null) {
            String a6 = a(this.f22277c, str);
            if (this.f22275a.size() >= this.f22276b) {
                if (!this.f22275a.containsKey(a6)) {
                    Log.w("FirebaseCrashlytics", "Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f22276b, (Throwable) null);
                    return false;
                }
            }
            String a7 = a(this.f22277c, str2);
            String str3 = (String) this.f22275a.get(a6);
            if (str3 != null) {
                z3 = str3.equals(a7);
            } else if (a7 == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                return false;
            }
            HashMap hashMap = this.f22275a;
            if (str2 == null) {
                a7 = "";
            }
            hashMap.put(a6, a7);
            return true;
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public final synchronized void c(Map map) {
        String str;
        try {
            int i6 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                if (str2 != null) {
                    String a6 = a(this.f22277c, str2);
                    if (this.f22275a.size() >= this.f22276b) {
                        if (!this.f22275a.containsKey(a6)) {
                            i6++;
                        }
                    }
                    String str3 = (String) entry.getValue();
                    HashMap hashMap = this.f22275a;
                    if (str3 == null) {
                        str = "";
                    } else {
                        str = a(this.f22277c, str3);
                    }
                    hashMap.put(a6, str);
                } else {
                    throw new IllegalArgumentException("Custom attribute key must not be null.");
                }
            }
            if (i6 > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i6 + " entries when adding custom keys. Maximum allowable: " + this.f22276b, (Throwable) null);
            }
        } finally {
            while (true) {
            }
        }
    }
}
