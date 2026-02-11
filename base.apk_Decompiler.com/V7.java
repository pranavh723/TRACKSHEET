package com.google.android.gms.internal.ads;

import F1.C0116a;
import F1.h;
import F1.i;
import M1.r;
import Q1.j;
import W1.D;
import W1.l;
import W1.w;
import W1.z;
import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.measurement.D0;
import java.util.Date;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class V7 {

    /* renamed from: a  reason: collision with root package name */
    public final ScheduledExecutorService f12356a;

    /* renamed from: b  reason: collision with root package name */
    public final D f12357b;

    /* renamed from: c  reason: collision with root package name */
    public final z f12358c;

    /* renamed from: d  reason: collision with root package name */
    public final C0950bl f12359d;

    /* renamed from: e  reason: collision with root package name */
    public O4 f12360e;

    /* renamed from: f  reason: collision with root package name */
    public U7 f12361f;

    /* renamed from: g  reason: collision with root package name */
    public D0 f12362g;

    /* renamed from: h  reason: collision with root package name */
    public String f12363h;

    /* renamed from: i  reason: collision with root package name */
    public long f12364i = 0;
    public long j;

    /* renamed from: k  reason: collision with root package name */
    public JSONArray f12365k;

    /* renamed from: l  reason: collision with root package name */
    public Context f12366l;

    public V7(ScheduledExecutorService scheduledExecutorService, D d6, z zVar, C0950bl blVar) {
        this.f12356a = scheduledExecutorService;
        this.f12357b = d6;
        this.f12358c = zVar;
        this.f12359d = blVar;
    }

    public final JSONObject a(String str, String str2) {
        long j5;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("error", str2);
        if (((Boolean) C1500o8.f15515d.p()).booleanValue()) {
            j5 = ((Long) C1500o8.f15518g.p()).longValue();
        } else {
            j5 = 0;
        }
        jSONObject.put("sdk_ttl_ms", j5);
        e(jSONObject);
        if (((Boolean) C1500o8.f15513b.p()).booleanValue()) {
            jSONObject.put("as", this.f12358c.a());
        }
        return jSONObject;
    }

    public final JSONObject b(String str, String str2) {
        long j5;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("signal", str2);
        if (((Boolean) C1500o8.f15515d.p()).booleanValue()) {
            j5 = ((Long) C1500o8.f15518g.p()).longValue();
        } else {
            j5 = 0;
        }
        jSONObject.put("sdk_ttl_ms", j5);
        e(jSONObject);
        if (((Boolean) C1500o8.f15513b.p()).booleanValue()) {
            jSONObject.put("as", this.f12358c.a());
        }
        return jSONObject;
    }

    public final void c(String str) {
        try {
            D0 d02 = this.f12362g;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gsppack", true);
            jSONObject.put("fpt", new Date(this.j).toString());
            e(jSONObject);
            if (((Boolean) C1500o8.f15513b.p()).booleanValue()) {
                jSONObject.put("as", this.f12358c.a());
            }
            d02.b(jSONObject.toString());
            w wVar = new w(1, this, str);
            if (((Boolean) C1500o8.f15515d.p()).booleanValue()) {
                this.f12357b.b(this.f12362g, wVar);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("query_info_type", "requester_type_6");
            l.o(this.f12366l, new i((h) new C0116a().a(bundle, AdMobAdapter.class)), wVar);
        } catch (JSONException e4) {
            j.g("Error creating JSON: ", e4);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0037, code lost:
        if (android.os.SystemClock.elapsedRealtime() <= r6.f12364i) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004a, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.C9)).booleanValue() != false) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004c, code lost:
        r1 = r6.f12362g;
        r2 = android.net.Uri.parse(r6.f12363h);
        r1.getClass();
        r3 = new android.os.Bundle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r4 = new android.os.Bundle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0065, code lost:
        if (r4.isEmpty() == false) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0067, code lost:
        r4 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0068, code lost:
        r5 = (r.f) r1.f18114t;
        r1 = (b.d) r1.f18113s;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0070, code lost:
        if (r4 == null) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        r3.putAll(r4);
        ((b.b) r1).q1(r5, r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x007b, code lost:
        ((b.b) r1).R(r5, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.U7 r0 = r6.f12361f
            if (r0 != 0) goto L_0x000a
            java.lang.String r0 = "PACT callback is not present, please initialize the PawCustomTabsImpl."
            Q1.j.f(r0)
            return
        L_0x000a:
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f12100a
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x0013
            return
        L_0x0013:
            java.lang.String r0 = r6.f12363h
            if (r0 == 0) goto L_0x0098
            com.google.android.gms.internal.measurement.D0 r0 = r6.f12362g
            if (r0 == 0) goto L_0x0098
            java.util.concurrent.ScheduledExecutorService r0 = r6.f12356a
            if (r0 == 0) goto L_0x0098
            long r1 = r6.f12364i
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x0028
            goto L_0x003a
        L_0x0028:
            L1.m r1 = L1.m.f2706B
            m2.a r1 = r1.j
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r3 = r6.f12364i
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x003a
            goto L_0x004c
        L_0x003a:
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.C9
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r1 = r2.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0098
        L_0x004c:
            com.google.android.gms.internal.measurement.D0 r1 = r6.f12362g
            java.lang.String r2 = r6.f12363h
            android.net.Uri r2 = android.net.Uri.parse(r2)
            r1.getClass()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            android.os.Bundle r4 = new android.os.Bundle     // Catch:{ RemoteException -> 0x0080 }
            r4.<init>()     // Catch:{ RemoteException -> 0x0080 }
            boolean r5 = r4.isEmpty()     // Catch:{ RemoteException -> 0x0080 }
            if (r5 == 0) goto L_0x0068
            r4 = 0
        L_0x0068:
            java.lang.Object r5 = r1.f18114t
            r.f r5 = (r.f) r5
            java.lang.Object r1 = r1.f18113s
            b.d r1 = (b.d) r1
            if (r4 == 0) goto L_0x007b
            r3.putAll(r4)     // Catch:{ RemoteException -> 0x0080 }
            b.b r1 = (b.b) r1     // Catch:{ RemoteException -> 0x0080 }
            r1.q1(r5, r2, r3)     // Catch:{ RemoteException -> 0x0080 }
            goto L_0x0080
        L_0x007b:
            b.b r1 = (b.b) r1     // Catch:{ RemoteException -> 0x0080 }
            r1.R(r5, r2)     // Catch:{ RemoteException -> 0x0080 }
        L_0x0080:
            com.google.android.gms.internal.ads.O4 r1 = r6.f12360e
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.D9
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
            r0.schedule(r1, r2, r4)
            return
        L_0x0098:
            java.lang.String r0 = "PACT max retry connection duration timed out"
            P1.F.m(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.V7.d():void");
    }

    public final void e(JSONObject jSONObject) {
        try {
            if (this.f12365k == null) {
                this.f12365k = new JSONArray((String) r.f3035d.f3038c.a(H7.F9));
            }
            jSONObject.put("eids", this.f12365k);
        } catch (JSONException e4) {
            j.g("Error fetching the PACT active eids JSON: ", e4);
        }
    }
}
