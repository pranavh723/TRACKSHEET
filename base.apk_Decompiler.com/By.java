package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

public final class By {

    /* renamed from: b  reason: collision with root package name */
    public static final By f9053b = new By();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f9054a = new HashMap();

    public final synchronized void a(String str, Rw rw) {
        try {
            if (!this.f9054a.containsKey(str)) {
                this.f9054a.put(str, rw);
            } else if (!((Rw) this.f9054a.get(str)).equals(rw)) {
                String valueOf = String.valueOf(this.f9054a.get(str));
                String valueOf2 = String.valueOf(rw);
                throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + valueOf + "), cannot insert " + valueOf2);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void b(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            a((String) entry.getKey(), (Rw) entry.getValue());
        }
    }
}
