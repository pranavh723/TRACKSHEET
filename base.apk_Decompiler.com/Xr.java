package com.google.android.gms.internal.ads;

import F1.c;
import P1.G;
import P1.K;
import Q1.j;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.util.Log;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import o2.C2503b;

public final class Xr implements Fu, C1914xk, Hi {

    /* renamed from: t  reason: collision with root package name */
    public static Xr f12762t;

    /* renamed from: r  reason: collision with root package name */
    public Object f12763r;

    /* renamed from: s  reason: collision with root package name */
    public Object f12764s;

    public Xr(int i6) {
        switch (i6) {
            case 4:
                this.f12763r = new HashMap();
                this.f12764s = new HashMap();
                return;
            case 10:
                this.f12763r = new HashSet();
                return;
            default:
                C1528ot otVar = new C1528ot(28);
                this.f12763r = otVar;
                this.f12764s = new C1701sr(1, (Object) otVar);
                return;
        }
    }

    public Xu a() {
        C0966c1 c1Var = (C0966c1) this.f12764s;
        return new C1050dx((Context) this.f12763r, new C1313jy((String) null, c1Var.f13615r, c1Var.f13616s, false, (C0956br) c1Var.f13617t));
    }

    public void b(Ny ny) {
        if (ny != null) {
            Py py = new Py(ny.f11173a, ny.f11174b);
            HashMap hashMap = (HashMap) this.f12763r;
            if (hashMap.containsKey(py)) {
                Ny ny2 = (Ny) hashMap.get(py);
                if (!ny2.equals(ny) || !ny.equals(ny2)) {
                    throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(py.toString()));
                }
                return;
            }
            hashMap.put(py, ny);
            return;
        }
        throw new NullPointerException("primitive constructor must be non-null");
    }

    public void c(c cVar, long j, Long l5, String str) {
        C0841Vb a6 = ((Yk) this.f12763r).a();
        a6.l("plaac_ts", Long.toString(j));
        a6.l("ad_format", cVar.name());
        a6.l("app", (String) this.f12764s);
        a6.l("action", "is_ad_available");
        if (l5 != null) {
            a6.l("plaay_ts", Long.toString(l5.longValue()));
        }
        if (str != null) {
            a6.l("gqi", str);
        }
        a6.s();
    }

    public void d(Sy sy) {
        Class e4 = sy.e();
        HashMap hashMap = (HashMap) this.f12764s;
        if (hashMap.containsKey(e4)) {
            Sy sy2 = (Sy) hashMap.get(e4);
            if (!sy2.equals(sy) || !sy.equals(sy2)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(e4.toString()));
            }
            return;
        }
        hashMap.put(e4, sy);
    }

    public void e(Object obj, C0892aG aGVar) {
        ((C1857wE) obj).m((C1725tE) this.f12764s, new C0956br(aGVar, ((AE) this.f12763r).f8740e));
    }

    public void f(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (((HashSet) this.f12763r).remove(mediaCodec) && (loudnessCodecController = (LoudnessCodecController) this.f12764s) != null) {
            loudnessCodecController.removeMediaCodec(mediaCodec);
        }
    }

    public void g(String str, Object obj) {
        boolean z3;
        boolean z6 = obj instanceof String;
        String str2 = (String) this.f12764s;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f12763r;
        if (z6) {
            z3 = sharedPreferences.edit().putString(str, (String) obj).commit();
        } else if (obj instanceof Long) {
            z3 = sharedPreferences.edit().putLong(str, ((Long) obj).longValue()).commit();
        } else if (obj instanceof Boolean) {
            z3 = sharedPreferences.edit().putBoolean(str, ((Boolean) obj).booleanValue()).commit();
        } else if (obj instanceof Integer) {
            z3 = sharedPreferences.edit().putInt(str, ((Integer) obj).intValue()).commit();
        } else {
            String valueOf = String.valueOf(obj.getClass());
            Log.e("GpidLifecycleSPHandler", "Unexpected object class " + valueOf + " for app " + str2);
            throw new IOException("Failed to store " + str + " for app " + str2);
        }
        if (z3) {
            return;
        }
        throw new IOException("Failed to store " + str + " for app " + str2);
    }

    public void h(String str) {
        if (!((SharedPreferences) this.f12763r).edit().remove(str).commit()) {
            throw new IOException("Failed to remove " + str + " for app " + ((String) this.f12764s));
        }
    }

    public void i(EnumMap enumMap, long j) {
        C0841Vb a6 = ((Yk) this.f12763r).a();
        a6.l("action", "start_preload");
        a6.l("sp_ts", Long.toString(j));
        a6.l("app", (String) this.f12764s);
        for (c cVar : enumMap.keySet()) {
            String valueOf = String.valueOf(cVar.name().toLowerCase(Locale.ENGLISH));
            a6.l(valueOf.concat("_count"), Integer.toString(((Integer) enumMap.get(cVar)).intValue()));
        }
        a6.s();
    }

    public void j(c cVar, int i6, long j) {
        C0841Vb a6 = ((Yk) this.f12763r).a();
        a6.l("action", "start_preload");
        a6.l("sp_ts", Long.toString(j));
        a6.l("app", (String) this.f12764s);
        a6.l("ad_format", cVar.name().toLowerCase(Locale.ENGLISH));
        a6.l("max_ads", Integer.toString(i6));
        a6.s();
    }

    public void k(Object obj) {
        ((C0937bG) obj).c(0, ((C1157gF) this.f12763r).f14274a, (TF) this.f12764s);
    }

    public void l(c cVar, String str, String str2, long j, String str3) {
        String str4;
        C0841Vb a6 = ((Yk) this.f12763r).a();
        a6.l(str2, Long.toString(j));
        a6.l("app", (String) this.f12764s);
        if (cVar == null) {
            str4 = "unknown";
        } else {
            str4 = cVar.name();
        }
        a6.l("ad_format", str4);
        if (str != null) {
            a6.l("action", str);
        }
        if (str3 != null) {
            a6.l("gqi", str3);
        }
        a6.s();
    }

    public /* synthetic */ Xr(Object obj, Object obj2) {
        this.f12763r = obj;
        this.f12764s = obj2;
    }

    public Xr(Context context, int i6) {
        switch (i6) {
            case 3:
                C0966c1 c1Var = new C0966c1(5);
                this.f12763r = context.getApplicationContext();
                this.f12764s = c1Var;
                return;
            case 9:
                this.f12763r = context;
                return;
            default:
                this.f12764s = context.getPackageName();
                this.f12763r = context.getSharedPreferences("paid_storage_sp", 0);
                return;
        }
    }

    public Xr(Context context, Yk yk) {
        Object obj;
        this.f12763r = yk;
        G g6 = K.f4520l;
        try {
            obj = C2503b.a(context).c(context.getPackageName());
        } catch (PackageManager.NameNotFoundException e4) {
            j.j("Failed to get application name", e4);
            obj = "";
        }
        this.f12764s = obj.toString();
    }

    public /* synthetic */ Xr(Qy qy) {
        this.f12763r = new HashMap(qy.f11577a);
        this.f12764s = new HashMap(qy.f11578b);
    }
}
