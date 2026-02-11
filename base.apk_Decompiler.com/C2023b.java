package com.google.android.gms.internal.measurement;

import K2.g;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.measurement.b  reason: case insensitive filesystem */
public final class C2023b {

    /* renamed from: d  reason: collision with root package name */
    public static final g f18319d = g.l(3, "_syn", "_err", "_el");

    /* renamed from: a  reason: collision with root package name */
    public String f18320a;

    /* renamed from: b  reason: collision with root package name */
    public final long f18321b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f18322c;

    public C2023b(String str, long j, HashMap hashMap) {
        this.f18320a = str;
        this.f18321b = j;
        HashMap hashMap2 = new HashMap();
        this.f18322c = hashMap2;
        if (hashMap != null) {
            hashMap2.putAll(hashMap);
        }
    }

    public static Object b(Object obj, Object obj2, String str) {
        if (f18319d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (!(obj instanceof String) && obj != null) {
                return obj;
            }
        } else if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    /* renamed from: a */
    public final C2023b clone() {
        return new C2023b(this.f18320a, this.f18321b, new HashMap(this.f18322c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2023b)) {
            return false;
        }
        C2023b bVar = (C2023b) obj;
        if (this.f18321b == bVar.f18321b && this.f18320a.equals(bVar.f18320a)) {
            return this.f18322c.equals(bVar.f18322c);
        }
        return false;
    }

    public final int hashCode() {
        HashMap hashMap = this.f18322c;
        long j = this.f18321b;
        return hashMap.hashCode() + (((this.f18320a.hashCode() * 31) + ((int) (j ^ (j >>> 32)))) * 31);
    }

    public final String toString() {
        String str = this.f18320a;
        String obj = this.f18322c.toString();
        int length = String.valueOf(str).length();
        long j = this.f18321b;
        StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(j).length() + 9 + obj.length() + 1);
        sb.append("Event{name='");
        sb.append(str);
        sb.append("', timestamp=");
        sb.append(j);
        sb.append(", params=");
        sb.append(obj);
        sb.append("}");
        return sb.toString();
    }
}
