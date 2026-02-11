package com.google.android.gms.internal.ads;

import android.os.IBinder;
import androidx.fragment.app.C0564w;
import n.C2477s;

public final class Bt {

    /* renamed from: a  reason: collision with root package name */
    public final IBinder f9044a;

    /* renamed from: b  reason: collision with root package name */
    public final String f9045b;

    /* renamed from: c  reason: collision with root package name */
    public final int f9046c;

    /* renamed from: d  reason: collision with root package name */
    public final float f9047d;

    /* renamed from: e  reason: collision with root package name */
    public final int f9048e;

    /* renamed from: f  reason: collision with root package name */
    public final String f9049f;

    public Bt(IBinder iBinder, String str, int i6, float f6, int i7, String str2) {
        this.f9044a = iBinder;
        this.f9045b = str;
        this.f9046c = i6;
        this.f9047d = f6;
        this.f9048e = i7;
        this.f9049f = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Bt) {
            Bt bt = (Bt) obj;
            if (this.f9044a.equals(bt.f9044a)) {
                String str = bt.f9045b;
                String str2 = this.f9045b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.f9046c == bt.f9046c && Float.floatToIntBits(this.f9047d) == Float.floatToIntBits(bt.f9047d) && this.f9048e == bt.f9048e) {
                        String str3 = bt.f9049f;
                        String str4 = this.f9049f;
                        if (str4 != null ? str4.equals(str3) : str3 == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f9044a.hashCode() ^ 1000003;
        int i7 = 0;
        String str = this.f9045b;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int floatToIntBits = (((((hashCode * 1000003) ^ i6) * 1000003) ^ this.f9046c) * 1000003) ^ Float.floatToIntBits(this.f9047d);
        String str2 = this.f9049f;
        if (str2 != null) {
            i7 = str2.hashCode();
        }
        return ((((floatToIntBits * 1525764945) ^ this.f9048e) * -721379959) ^ i7) * 1000003;
    }

    public final String toString() {
        StringBuilder n6 = C0564w.n("OverlayDisplayShowRequest{windowToken=", this.f9044a.toString(), ", appId=");
        n6.append(this.f9045b);
        n6.append(", layoutGravity=");
        n6.append(this.f9046c);
        n6.append(", layoutVerticalMargin=");
        n6.append(this.f9047d);
        n6.append(", displayMode=0, triggerMode=0, sessionToken=null, windowWidthPx=");
        n6.append(this.f9048e);
        n6.append(", deeplinkUrl=null, adFieldEnifd=");
        return C2477s.h(n6, this.f9049f, ", thirdPartyAuthCallerId=null}");
    }
}
