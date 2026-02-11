package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.fs  reason: case insensitive filesystem */
public final class C1133fs {

    /* renamed from: a  reason: collision with root package name */
    public final C0967c2 f14208a;

    /* renamed from: b  reason: collision with root package name */
    public final C1658rs f14209b = new C1658rs();

    /* renamed from: c  reason: collision with root package name */
    public Fs f14210c;

    /* renamed from: d  reason: collision with root package name */
    public C1834vs f14211d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f14212e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f14213f = false;

    /* renamed from: g  reason: collision with root package name */
    public final String f14214g;

    /* JADX WARNING: type inference failed for: r0v2, types: [com.google.android.gms.internal.ads.Fs, java.lang.ref.WeakReference] */
    /* JADX WARNING: type inference failed for: r6v4, types: [com.google.android.gms.internal.ads.Fs, java.lang.ref.WeakReference] */
    public C1133fs(C0913at atVar, C0967c2 c2Var, String str) {
        this.f14208a = c2Var;
        this.f14214g = str;
        this.f14210c = new WeakReference((Object) null);
        C1089es esVar = C1089es.HTML;
        C1089es esVar2 = (C1089es) c2Var.f13627x;
        if (esVar2 == esVar || esVar2 == C1089es.JAVASCRIPT) {
            C1834vs vsVar = new C1834vs(str);
            WebView webView = (WebView) c2Var.f13622s;
            if (!webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            }
            vsVar.f17306b = new WeakReference(webView);
            this.f14211d = vsVar;
        } else {
            this.f14211d = new C1922xs(str, Collections.unmodifiableMap((HashMap) c2Var.f13624u));
        }
        this.f14211d.f();
        C1483ns.f15461c.f15462a.add(this);
        C1834vs vsVar2 = this.f14211d;
        WebView a6 = vsVar2.a();
        JSONObject jSONObject = new JSONObject();
        C1966ys.c(jSONObject, "impressionOwner", (C1307js) atVar.f13321r);
        C1966ys.c(jSONObject, "mediaEventsOwner", (C1307js) atVar.f13323t);
        C1966ys.c(jSONObject, "creativeType", (C1177gs) atVar.f13324u);
        C1966ys.c(jSONObject, "impressionType", (C1264is) atVar.f13325v);
        C1966ys.c(jSONObject, "isolateVerificationScripts", Boolean.valueOf(atVar.f13322s));
        I7.z(a6, "init", jSONObject, vsVar2.f17305a);
    }

    public final void a() {
        if (!this.f14213f) {
            this.f14210c.clear();
            if (!this.f14213f) {
                this.f14209b.f16327a.clear();
            }
            boolean z3 = true;
            this.f14213f = true;
            C1834vs vsVar = this.f14211d;
            I7.z(vsVar.a(), "finishSession", vsVar.f17305a);
            C1483ns nsVar = C1483ns.f15461c;
            ArrayList arrayList = nsVar.f15462a;
            ArrayList arrayList2 = nsVar.f15463b;
            if (arrayList2.size() <= 0) {
                z3 = false;
            }
            arrayList.remove(this);
            arrayList2.remove(this);
            if (z3 && arrayList2.size() <= 0) {
                C1746ts a6 = C1746ts.a();
                a6.getClass();
                Bs bs = Bs.f9034g;
                bs.getClass();
                Handler handler = Bs.f9036i;
                if (handler != null) {
                    handler.removeCallbacks(Bs.f9037k);
                    Bs.f9036i = null;
                }
                bs.f9038a.clear();
                Bs.f9035h.post(new Tl(14, (Object) bs));
                C1439ms msVar = C1439ms.f15310u;
                msVar.f15986r = false;
                msVar.f15988t = null;
                C1351ks ksVar = a6.f16811b;
                ksVar.f14897a.getContentResolver().unregisterContentObserver(ksVar);
            }
            this.f14211d.b();
            this.f14211d = null;
        }
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [com.google.android.gms.internal.ads.Fs, java.lang.ref.WeakReference] */
    public final void b(View view) {
        if (!this.f14213f && ((View) this.f14210c.get()) != view) {
            this.f14210c = new WeakReference(view);
            C1834vs vsVar = this.f14211d;
            vsVar.getClass();
            vsVar.f17307c = System.nanoTime();
            vsVar.f17308d = 1;
            Collection<C1133fs> unmodifiableCollection = Collections.unmodifiableCollection(C1483ns.f15461c.f15462a);
            if (unmodifiableCollection != null && !unmodifiableCollection.isEmpty()) {
                for (C1133fs fsVar : unmodifiableCollection) {
                    if (fsVar != this && ((View) fsVar.f14210c.get()) == view) {
                        fsVar.f14210c.clear();
                    }
                }
            }
        }
    }

    public final void c() {
        boolean z3;
        Date date;
        if (!this.f14212e && this.f14211d != null) {
            this.f14212e = true;
            ArrayList arrayList = C1483ns.f15461c.f15463b;
            boolean z6 = false;
            if (arrayList.size() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            arrayList.add(this);
            if (!z3) {
                C1746ts a6 = C1746ts.a();
                a6.getClass();
                C1439ms msVar = C1439ms.f15310u;
                msVar.f15988t = a6;
                msVar.f15986r = true;
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                if (runningAppProcessInfo.importance == 100 || msVar.b()) {
                    z6 = true;
                }
                msVar.f15987s = z6;
                msVar.a(z6);
                Bs.f9034g.getClass();
                Bs.b();
                C1351ks ksVar = a6.f16811b;
                ksVar.f14899c = ksVar.a();
                ksVar.b();
                ksVar.f14897a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, ksVar);
            }
            float f6 = C1746ts.a().f16810a;
            C1834vs vsVar = this.f14211d;
            I7.z(vsVar.a(), "setDeviceVolume", Float.valueOf(f6), vsVar.f17305a);
            C1834vs vsVar2 = this.f14211d;
            Date date2 = (Date) C1395ls.f15126e.f15129c;
            if (date2 != null) {
                date = (Date) date2.clone();
            } else {
                date = null;
            }
            vsVar2.c(date);
            this.f14211d.d(this, this.f14208a);
        }
    }
}
