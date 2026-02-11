package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import P1.F;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.internal.measurement.E1;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import r.C2614a;

public final class U7 extends C2614a {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f12100a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    public final List f12101b;

    /* renamed from: c  reason: collision with root package name */
    public final V7 f12102c;

    /* renamed from: d  reason: collision with root package name */
    public final C2614a f12103d;

    /* renamed from: e  reason: collision with root package name */
    public final C0950bl f12104e;

    public U7(V7 v7, C2614a aVar, C0950bl blVar) {
        this.f12103d = aVar;
        this.f12102c = v7;
        this.f12104e = blVar;
        this.f12101b = Arrays.asList(((String) r.f3035d.f3038c.a(H7.E9)).split(","));
    }

    public final void a(Bundle bundle, String str) {
        C2614a aVar = this.f12103d;
        if (aVar != null) {
            aVar.a(bundle, str);
        }
    }

    public final Bundle b(Bundle bundle, String str) {
        C2614a aVar = this.f12103d;
        if (aVar != null) {
            return aVar.b(bundle, str);
        }
        return null;
    }

    public final void c(int i6, int i7, Bundle bundle) {
        C2614a aVar = this.f12103d;
        if (aVar != null) {
            aVar.c(i6, i7, bundle);
        }
    }

    public final void d(Bundle bundle) {
        this.f12100a.set(false);
        C2614a aVar = this.f12103d;
        if (aVar != null) {
            aVar.d(bundle);
        }
    }

    public final void e(int i6, Bundle bundle) {
        this.f12100a.set(false);
        C2614a aVar = this.f12103d;
        if (aVar != null) {
            aVar.e(i6, bundle);
        }
        m mVar = m.f2706B;
        mVar.j.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        V7 v7 = this.f12102c;
        v7.j = currentTimeMillis;
        List list = this.f12101b;
        if (list != null && list.contains(String.valueOf(i6))) {
            mVar.j.getClass();
            v7.f12364i = SystemClock.elapsedRealtime() + ((long) ((Integer) r.f3035d.f3038c.a(H7.B9)).intValue());
            if (v7.f12360e == null) {
                v7.f12360e = new O4(10, (Object) v7);
            }
            v7.d();
            E1.W(this.f12104e, "pact_action", new Pair("pe", "pact_reqpmc"));
        }
    }

    public final void f(Bundle bundle, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("gpa", -1) == 0) {
                this.f12100a.set(true);
                E1.W(this.f12104e, "pact_action", new Pair("pe", "pact_con"));
                this.f12102c.c(jSONObject.getString("paw_id"));
            }
        } catch (JSONException e4) {
            F.n("Message is not in JSON format: ", e4);
        }
        C2614a aVar = this.f12103d;
        if (aVar != null) {
            aVar.f(bundle, str);
        }
    }

    public final void g(int i6, Uri uri, boolean z3, Bundle bundle) {
        C2614a aVar = this.f12103d;
        if (aVar != null) {
            aVar.g(i6, uri, z3, bundle);
        }
    }
}
