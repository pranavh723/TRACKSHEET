package com.google.android.gms.internal.ads;

import M5.c;
import android.app.UiModeManager;
import android.view.View;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.sr  reason: case insensitive filesystem */
public final /* synthetic */ class C1701sr implements C1220hr, C0914au, C1343kk, C0959bu {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f16644r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f16645s;

    public /* synthetic */ C1701sr(int i6, Object obj) {
        this.f16644r = i6;
        this.f16645s = obj;
    }

    public static C1701sr e(byte[] bArr) {
        return new C1701sr(5, (Object) C0932bB.a(bArr));
    }

    public static C1701sr f(int i6) {
        c cVar = Vy.f12490a;
        byte[] bArr = new byte[i6];
        ((SecureRandom) Vy.f12490a.get()).nextBytes(bArr);
        return new C1701sr(5, (Object) C0932bB.a(bArr));
    }

    public Object a() {
        return Boolean.valueOf(((UD) this.f16645s).f12131R);
    }

    public Iterator b(C1262iq iqVar, CharSequence charSequence) {
        return new Xt(charSequence, (Ot) this.f16645s, 0);
    }

    public JSONObject c(View view) {
        int i6;
        int currentModeType;
        boolean z3 = false;
        JSONObject a6 = C1966ys.a(0, 0, 0, 0);
        UiModeManager uiModeManager = J7.f10406a;
        if (uiModeManager == null || (currentModeType = uiModeManager.getCurrentModeType()) == 1 || currentModeType != 4) {
            i6 = 2;
        } else {
            i6 = I7.f10256a;
        }
        int i7 = i6 - 1;
        if (i6 != 0) {
            if (i7 == 0) {
                z3 = true;
            }
            try {
                a6.put("noOutputDevice", z3);
                return a6;
            } catch (JSONException e4) {
                C7.r("Error with setting output device status", e4);
                return a6;
            }
        } else {
            throw null;
        }
    }

    public void d(String str, C1636rD rDVar) {
        I7.n("provider", rDVar);
        ((LinkedHashMap) this.f16645s).put(str, rDVar);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.lD, com.google.android.gms.internal.ads.pD] */
    public C1549pD g() {
        return new C1373lD((LinkedHashMap) this.f16645s);
    }

    public Object k(Object obj) {
        if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
            ((C1570pr) this.f16645s).d();
        }
        return obj;
    }

    public /* synthetic */ C1701sr(C1813vE vEVar, C1900xD xDVar) {
        this.f16644r = 9;
        this.f16645s = xDVar;
    }

    public /* synthetic */ C1701sr(C1813vE vEVar, Object obj, long j) {
        this.f16644r = 10;
        this.f16645s = obj;
    }

    /* renamed from: k  reason: collision with other method in class */
    public void m32k(Object obj) {
        switch (this.f16644r) {
            case 7:
                AE ae = (AE) obj;
                T7 t7 = ((PD) this.f16645s).f11334Y;
                ae.i(ae.g(), 13, new KD(8));
                return;
            case 9:
                ((C1857wE) obj).l((C1900xD) this.f16645s);
                return;
            default:
                ((C1857wE) obj).n();
                return;
        }
    }

    public C1701sr() {
        this.f16644r = 13;
        this.f16645s = new CopyOnWriteArrayList();
    }

    public C1701sr(int i6) {
        this.f16644r = 6;
        this.f16645s = C7.F(i6);
    }
}
