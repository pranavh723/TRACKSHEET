package B2;

import N3.K;
import N3.U;
import N3.V;
import N3.Y;
import android.content.SharedPreferences;
import i2.y;
import java.util.Objects;

/* renamed from: B2.h0  reason: case insensitive filesystem */
public final class C0035h0 {

    /* renamed from: a  reason: collision with root package name */
    public String f1118a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1119b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1120c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1121d;

    /* renamed from: e  reason: collision with root package name */
    public Object f1122e;

    public C0035h0(C0047l0 l0Var, String str, boolean z3) {
        Objects.requireNonNull(l0Var);
        this.f1122e = l0Var;
        y.e(str);
        this.f1118a = str;
        this.f1119b = z3;
    }

    public K a() {
        if (this.f1119b || !this.f1118a.equals("firestore.googleapis.com")) {
            return new K(this);
        }
        throw new IllegalStateException("You can't set the 'sslEnabled' setting unless you also set a non-default 'host'.");
    }

    public void b(U u6) {
        if (this.f1121d) {
            throw new IllegalStateException("Deprecated setPersistenceEnabled() or setCacheSizeBytes() is already used, remove those first.");
        } else if ((u6 instanceof V) || (u6 instanceof Y)) {
            this.f1122e = u6;
        } else {
            throw new IllegalArgumentException("Only MemoryCacheSettings and PersistentCacheSettings are accepted");
        }
    }

    public boolean c() {
        if (!this.f1120c) {
            this.f1120c = true;
            this.f1121d = ((C0047l0) this.f1122e).v().getBoolean(this.f1118a, this.f1119b);
        }
        return this.f1121d;
    }

    public void d(boolean z3) {
        SharedPreferences.Editor edit = ((C0047l0) this.f1122e).v().edit();
        edit.putBoolean(this.f1118a, z3);
        edit.apply();
        this.f1121d = z3;
    }

    public C0035h0() {
        this.f1121d = false;
        this.f1118a = "firestore.googleapis.com";
        this.f1119b = true;
        this.f1120c = true;
    }
}
