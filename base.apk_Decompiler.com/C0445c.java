package X2;

import A.d;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* renamed from: X2.c  reason: case insensitive filesystem */
public final class C0445c {

    /* renamed from: c  reason: collision with root package name */
    public static final Logger f6656c = Logger.getLogger(C0445c.class.getName());

    /* renamed from: d  reason: collision with root package name */
    public static final C0445c f6657d;

    /* renamed from: a  reason: collision with root package name */
    public ConcurrentHashMap f6658a;

    /* renamed from: b  reason: collision with root package name */
    public ConcurrentHashMap f6659b;

    /* JADX WARNING: type inference failed for: r0v3, types: [X2.c, java.lang.Object] */
    static {
        ? obj = new Object();
        obj.f6658a = new ConcurrentHashMap();
        obj.f6659b = new ConcurrentHashMap();
        f6657d = obj;
    }

    public final C0450h a(Class cls, String str) {
        C0450h b6 = b(str);
        if (b6.f6665b.equals(cls)) {
            return b6;
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + C0450h.class + ", which only supports: " + b6.f6665b);
    }

    public final synchronized C0450h b(String str) {
        if (this.f6658a.containsKey(str)) {
        } else {
            throw new GeneralSecurityException("No key manager found for key type " + str + ", see https://developers.google.com/tink/faq/registration_errors");
        }
        return (C0450h) this.f6658a.get(str);
    }

    public final synchronized void c(C0450h hVar) {
        try {
            String str = hVar.f6664a;
            if (this.f6659b.containsKey(str)) {
                if (!((Boolean) this.f6659b.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(str));
                }
            }
            if (((C0450h) this.f6658a.get(str)) != null) {
                if (!C0450h.class.equals(C0450h.class)) {
                    f6656c.warning("Attempted overwrite of a registered key manager for key type ".concat(str));
                    String name = C0450h.class.getName();
                    String name2 = C0450h.class.getName();
                    throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + name + ", cannot be re-registered with " + name2);
                }
            }
            this.f6658a.putIfAbsent(str, hVar);
            this.f6659b.put(str, Boolean.TRUE);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void d(C0450h hVar) {
        e(hVar, 1);
    }

    public final synchronized void e(C0450h hVar, int i6) {
        if (d.a(i6)) {
            c(hVar);
        } else {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
    }
}
