package Y0;

import Z4.v;
import android.net.NetworkRequest;
import h1.g;
import java.util.Set;
import n5.h;

/* renamed from: Y0.e  reason: case insensitive filesystem */
public final class C0462e {
    public static final C0462e j = new C0462e();

    /* renamed from: a  reason: collision with root package name */
    public final B f6819a;

    /* renamed from: b  reason: collision with root package name */
    public final g f6820b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f6821c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f6822d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f6823e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f6824f;

    /* renamed from: g  reason: collision with root package name */
    public final long f6825g;

    /* renamed from: h  reason: collision with root package name */
    public final long f6826h;

    /* renamed from: i  reason: collision with root package name */
    public final Set f6827i;

    public C0462e() {
        B b6 = B.f6749r;
        v vVar = v.f7152r;
        this.f6820b = new g((NetworkRequest) null);
        this.f6819a = b6;
        this.f6821c = false;
        this.f6822d = false;
        this.f6823e = false;
        this.f6824f = false;
        this.f6825g = -1;
        this.f6826h = -1;
        this.f6827i = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!C0462e.class.equals(obj.getClass())) {
            return false;
        }
        C0462e eVar = (C0462e) obj;
        if (this.f6821c == eVar.f6821c && this.f6822d == eVar.f6822d && this.f6823e == eVar.f6823e && this.f6824f == eVar.f6824f && this.f6825g == eVar.f6825g && this.f6826h == eVar.f6826h && h.a(this.f6820b.f19662a, eVar.f6820b.f19662a) && this.f6819a == eVar.f6819a) {
            return h.a(this.f6827i, eVar.f6827i);
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        long j5 = this.f6825g;
        long j6 = this.f6826h;
        int hashCode = (this.f6827i.hashCode() + (((((((((((((this.f6819a.hashCode() * 31) + (this.f6821c ? 1 : 0)) * 31) + (this.f6822d ? 1 : 0)) * 31) + (this.f6823e ? 1 : 0)) * 31) + (this.f6824f ? 1 : 0)) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31)) * 31;
        NetworkRequest networkRequest = this.f6820b.f19662a;
        if (networkRequest != null) {
            i6 = networkRequest.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.f6819a + ", requiresCharging=" + this.f6821c + ", requiresDeviceIdle=" + this.f6822d + ", requiresBatteryNotLow=" + this.f6823e + ", requiresStorageNotLow=" + this.f6824f + ", contentTriggerUpdateDelayMillis=" + this.f6825g + ", contentTriggerMaxDelayMillis=" + this.f6826h + ", contentUriTriggers=" + this.f6827i + ", }";
    }

    public C0462e(g gVar, B b6, boolean z3, boolean z6, boolean z7, boolean z8, long j5, long j6, Set set) {
        this.f6820b = gVar;
        this.f6819a = b6;
        this.f6821c = z3;
        this.f6822d = z6;
        this.f6823e = z7;
        this.f6824f = z8;
        this.f6825g = j5;
        this.f6826h = j6;
        this.f6827i = set;
    }

    public C0462e(C0462e eVar) {
        h.e("other", eVar);
        this.f6821c = eVar.f6821c;
        this.f6822d = eVar.f6822d;
        this.f6820b = eVar.f6820b;
        this.f6819a = eVar.f6819a;
        this.f6823e = eVar.f6823e;
        this.f6824f = eVar.f6824f;
        this.f6827i = eVar.f6827i;
        this.f6825g = eVar.f6825g;
        this.f6826h = eVar.f6826h;
    }
}
