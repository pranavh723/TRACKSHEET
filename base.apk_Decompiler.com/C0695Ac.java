package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import i2.y;
import j2.C2371a;
import java.util.Arrays;
import org.json.JSONArray;

/* renamed from: com.google.android.gms.internal.ads.Ac  reason: case insensitive filesystem */
public final class C0695Ac extends C2371a {
    public static final Parcelable.Creator<C0695Ac> CREATOR = new C1586q6(15);

    /* renamed from: r  reason: collision with root package name */
    public final String f8765r;

    /* renamed from: s  reason: collision with root package name */
    public final int f8766s;

    public C0695Ac(String str, int i6) {
        this.f8765r = str;
        this.f8766s = i6;
    }

    public static C0695Ac b(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        return new C0695Ac(jSONArray.getJSONObject(0).optString("rb_type"), jSONArray.getJSONObject(0).optInt("rb_amount"));
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C0695Ac)) {
            C0695Ac ac = (C0695Ac) obj;
            if (!y.l(this.f8765r, ac.f8765r) || !y.l(Integer.valueOf(this.f8766s), Integer.valueOf(ac.f8766s))) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8765r, Integer.valueOf(this.f8766s)});
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 2, this.f8765r);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f8766s);
        E1.T(parcel, R6);
    }
}
