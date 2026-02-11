package B2;

import android.content.SharedPreferences;
import i2.y;
import java.util.Objects;

/* renamed from: B2.i0  reason: case insensitive filesystem */
public final class C0038i0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f1162a;

    /* renamed from: b  reason: collision with root package name */
    public final long f1163b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1164c;

    /* renamed from: d  reason: collision with root package name */
    public long f1165d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0047l0 f1166e;

    public C0038i0(C0047l0 l0Var, String str, long j) {
        Objects.requireNonNull(l0Var);
        this.f1166e = l0Var;
        y.e(str);
        this.f1162a = str;
        this.f1163b = j;
    }

    public final long a() {
        if (!this.f1164c) {
            this.f1164c = true;
            this.f1165d = this.f1166e.v().getLong(this.f1162a, this.f1163b);
        }
        return this.f1165d;
    }

    public final void b(long j) {
        SharedPreferences.Editor edit = this.f1166e.v().edit();
        edit.putLong(this.f1162a, j);
        edit.apply();
        this.f1165d = j;
    }
}
