package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.ads.ky  reason: case insensitive filesystem */
public final class C1357ky {

    /* renamed from: c  reason: collision with root package name */
    public static final Logger f14924c = Logger.getLogger(C1357ky.class.getName());

    /* renamed from: d  reason: collision with root package name */
    public static final C1357ky f14925d = new C1357ky();

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f14926a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f14927b = new ConcurrentHashMap();

    public final synchronized void a(C1577py pyVar) {
        b(pyVar, 1);
    }

    public final synchronized void b(C1577py pyVar, int i6) {
        if (I7.q(i6)) {
            d(pyVar);
        } else {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
    }

    public final synchronized C1577py c(String str) {
        if (this.f14926a.containsKey(str)) {
        } else {
            throw new GeneralSecurityException("No key manager found for key type ".concat(String.valueOf(str)));
        }
        return (C1577py) this.f14926a.get(str);
    }

    public final synchronized void d(C1577py pyVar) {
        try {
            String str = pyVar.f16013a;
            if (this.f14927b.containsKey(str)) {
                if (!((Boolean) this.f14927b.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(str));
                }
            }
            if (((C1577py) this.f14926a.get(str)) != null) {
                if (!C1577py.class.equals(C1577py.class)) {
                    f14924c.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type ".concat(str));
                    String name = C1577py.class.getName();
                    String name2 = C1577py.class.getName();
                    throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + name + ", cannot be re-registered with " + name2);
                }
            }
            this.f14926a.putIfAbsent(str, pyVar);
            this.f14927b.put(str, Boolean.TRUE);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }
}
