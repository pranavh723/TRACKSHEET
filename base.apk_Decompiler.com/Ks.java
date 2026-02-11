package com.google.android.gms.internal.ads;

import E0.b;
import android.content.Context;
import android.os.Looper;

public final class Ks {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10601a;

    /* renamed from: b  reason: collision with root package name */
    public final Looper f10602b;

    public Ks(Context context, Looper looper) {
        this.f10601a = context;
        this.f10602b = looper;
    }

    public final void a(String str) {
        Os w6 = Ps.w();
        String packageName = this.f10601a.getPackageName();
        w6.d();
        Ps.x((Ps) w6.f17338s, packageName);
        w6.d();
        Ps.z((Ps) w6.f17338s);
        Ms w7 = Ns.w();
        w7.d();
        Ns.x((Ns) w7.f17338s, str);
        w7.d();
        Ns.y((Ns) w7.f17338s);
        w6.d();
        Ps.y((Ps) w6.f17338s, (Ns) w7.b());
        b bVar = new b(this.f10601a, this.f10602b, (Ps) w6.b());
        synchronized (bVar.f1766v) {
            try {
                if (!bVar.f1762r) {
                    bVar.f1762r = true;
                    ((Ts) bVar.f1764t).n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
