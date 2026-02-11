package B2;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import com.google.firebase.messaging.u;
import i2.y;

/* renamed from: B2.l0  reason: case insensitive filesystem */
public final class C0047l0 extends K0 {

    /* renamed from: R  reason: collision with root package name */
    public static final Pair f1205R = new Pair("", 0L);

    /* renamed from: A  reason: collision with root package name */
    public boolean f1206A;

    /* renamed from: B  reason: collision with root package name */
    public long f1207B;

    /* renamed from: C  reason: collision with root package name */
    public final C0038i0 f1208C = new C0038i0(this, "session_timeout", 1800000);

    /* renamed from: D  reason: collision with root package name */
    public final C0035h0 f1209D = new C0035h0(this, "start_new_session", true);
    public final C0044k0 E = new C0044k0(this, "non_personalized_ads");

    /* renamed from: F  reason: collision with root package name */
    public final u f1210F = new u(this, "last_received_uri_timestamps_by_source");

    /* renamed from: G  reason: collision with root package name */
    public final C0035h0 f1211G = new C0035h0(this, "allow_remote_dynamite", false);

    /* renamed from: H  reason: collision with root package name */
    public final C0038i0 f1212H = new C0038i0(this, "last_pause_time", 0);
    public final C0038i0 I = new C0038i0(this, "session_id", 0);

    /* renamed from: J  reason: collision with root package name */
    public boolean f1213J;

    /* renamed from: K  reason: collision with root package name */
    public final C0035h0 f1214K;

    /* renamed from: L  reason: collision with root package name */
    public final C0035h0 f1215L;

    /* renamed from: M  reason: collision with root package name */
    public final C0038i0 f1216M;

    /* renamed from: N  reason: collision with root package name */
    public final C0044k0 f1217N;

    /* renamed from: O  reason: collision with root package name */
    public final C0044k0 f1218O;

    /* renamed from: P  reason: collision with root package name */
    public final C0038i0 f1219P;

    /* renamed from: Q  reason: collision with root package name */
    public final u f1220Q;

    /* renamed from: u  reason: collision with root package name */
    public SharedPreferences f1221u;

    /* renamed from: v  reason: collision with root package name */
    public SharedPreferences f1222v;

    /* renamed from: w  reason: collision with root package name */
    public C0041j0 f1223w;

    /* renamed from: x  reason: collision with root package name */
    public final C0038i0 f1224x = new C0038i0(this, "first_open_time", 0);

    /* renamed from: y  reason: collision with root package name */
    public final C0044k0 f1225y;

    /* renamed from: z  reason: collision with root package name */
    public String f1226z;

    public C0047l0(C0088z0 z0Var) {
        super(z0Var);
        y.e("app_install_time");
        this.f1225y = new C0044k0(this, "app_instance_id");
        this.f1214K = new C0035h0(this, "app_backgrounded", false);
        this.f1215L = new C0035h0(this, "deep_link_retrieval_complete", false);
        this.f1216M = new C0038i0(this, "deep_link_retrieval_attempts", 0);
        this.f1217N = new C0044k0(this, "firebase_feature_rollouts");
        this.f1218O = new C0044k0(this, "deferred_attribution_cache");
        this.f1219P = new C0038i0(this, "deferred_attribution_cache_timestamp", 0);
        this.f1220Q = new u(this, "default_event_parameters");
    }

    public final void A(boolean z3) {
        r();
        Z z6 = ((C0088z0) this.f768s).f1414w;
        C0088z0.l(z6);
        z6.f906F.g("App measurement setting deferred collection", Boolean.valueOf(z3));
        SharedPreferences.Editor edit = v().edit();
        edit.putBoolean("deferred_analytics_collection", z3);
        edit.apply();
    }

    public final boolean B(long j) {
        if (j - this.f1208C.a() > this.f1212H.a()) {
            return true;
        }
        return false;
    }

    public final boolean s() {
        return true;
    }

    public final SharedPreferences v() {
        r();
        t();
        y.h(this.f1221u);
        return this.f1221u;
    }

    public final SharedPreferences w() {
        r();
        t();
        if (this.f1222v == null) {
            C0088z0 z0Var = (C0088z0) this.f768s;
            String valueOf = String.valueOf(z0Var.f1409r.getPackageName());
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            String concat = valueOf.concat("_preferences");
            z3.f906F.g("Default prefs file", concat);
            this.f1222v = z0Var.f1409r.getSharedPreferences(concat, 0);
        }
        return this.f1222v;
    }

    public final SparseArray x() {
        Bundle D5 = this.f1210F.D();
        int[] intArray = D5.getIntArray("uriSources");
        long[] longArray = D5.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.f("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i6 = 0; i6 < intArray.length; i6++) {
            sparseArray.put(intArray[i6], Long.valueOf(longArray[i6]));
        }
        return sparseArray;
    }

    public final P0 y() {
        r();
        return P0.c(v().getInt("consent_source", 100), v().getString("consent_settings", "G1"));
    }

    public final boolean z(L1 l12) {
        r();
        String string = v().getString("stored_tcf_param", "");
        String a6 = l12.a();
        if (a6.equals(string)) {
            return false;
        }
        SharedPreferences.Editor edit = v().edit();
        edit.putString("stored_tcf_param", a6);
        edit.apply();
        return true;
    }
}
