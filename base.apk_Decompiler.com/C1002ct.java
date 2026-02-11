package com.google.android.gms.internal.ads;

import B2.C0044k0;
import M1.C0153n;
import android.content.Context;
import android.os.Bundle;
import com.google.firebase.messaging.u;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import w2.C2770b;

/* renamed from: com.google.android.gms.internal.ads.ct  reason: case insensitive filesystem */
public final class C1002ct {

    /* renamed from: f  reason: collision with root package name */
    public static final HashMap f13742f = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final Context f13743a;

    /* renamed from: b  reason: collision with root package name */
    public final C2770b f13744b;

    /* renamed from: c  reason: collision with root package name */
    public final C0044k0 f13745c;

    /* renamed from: d  reason: collision with root package name */
    public u f13746d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f13747e = new Object();

    public C1002ct(Context context, C2770b bVar, C0044k0 k0Var, C1712t1 t1Var) {
        this.f13743a = context;
        this.f13744b = bVar;
        this.f13745c = k0Var;
    }

    public final u a() {
        u uVar;
        synchronized (this.f13747e) {
            uVar = this.f13746d;
        }
        return uVar;
    }

    public final boolean b(C0153n nVar) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            u uVar = new u(c(nVar).getDeclaredConstructor(new Class[]{Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE}).newInstance(new Object[]{this.f13743a, "msa-r", nVar.w(), null, new Bundle(), 2}), (Object) nVar, (Object) this.f13744b, (Object) this.f13745c, 25);
            if (uVar.S()) {
                int N6 = uVar.N();
                if (N6 == 0) {
                    synchronized (this.f13747e) {
                        u uVar2 = this.f13746d;
                        if (uVar2 != null) {
                            try {
                                uVar2.R();
                            } catch (C0958bt e4) {
                                this.f13745c.m(e4.f13572r, -1, e4);
                            }
                        }
                        this.f13746d = uVar;
                    }
                    this.f13745c.n(System.currentTimeMillis() - currentTimeMillis, 3000);
                    return true;
                }
                throw new C0958bt(4001, "ci: " + N6);
            }
            throw new C0958bt(4000, "init failed");
        } catch (Exception e6) {
            throw new C0958bt(2004, e6);
        } catch (C0958bt e7) {
            C0958bt btVar = e7;
            this.f13745c.m(btVar.f13572r, System.currentTimeMillis() - currentTimeMillis, btVar);
            return false;
        } catch (Exception e8) {
            this.f13745c.m(4010, System.currentTimeMillis() - currentTimeMillis, e8);
            return false;
        }
    }

    public final synchronized Class c(C0153n nVar) {
        try {
            String E = ((C5) nVar.f3022s).E();
            HashMap hashMap = f13742f;
            Class cls = (Class) hashMap.get(E);
            if (cls != null) {
                return cls;
            }
            if (C1712t1.v((File) nVar.f3023t)) {
                try {
                    File file = (File) nVar.f3024u;
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    Class<?> loadClass = new DexClassLoader(((File) nVar.f3023t).getAbsolutePath(), file.getAbsolutePath(), (String) null, this.f13743a.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    hashMap.put(E, loadClass);
                    return loadClass;
                } catch (ClassNotFoundException e4) {
                    e = e4;
                    throw new C0958bt(2008, e);
                } catch (SecurityException e6) {
                    e = e6;
                    throw new C0958bt(2008, e);
                } catch (IllegalArgumentException e7) {
                    e = e7;
                    throw new C0958bt(2008, e);
                }
            } else {
                throw new C0958bt(2026, "VM did not pass signature verification");
            }
        } catch (GeneralSecurityException e8) {
            throw new C0958bt(2026, (Exception) e8);
        } catch (Throwable th) {
            throw th;
        }
    }
}
