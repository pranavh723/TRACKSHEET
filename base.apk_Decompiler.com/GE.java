package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import java.util.Objects;

public final class GE {

    /* renamed from: a  reason: collision with root package name */
    public final String f9727a;

    /* renamed from: b  reason: collision with root package name */
    public final Wt f9728b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f9729c;

    static {
        new GE("");
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [java.lang.Object, com.google.android.gms.internal.ads.Wt] */
    public GE(String str) {
        Wt wt;
        this.f9727a = str;
        if (So.f11890a >= 31) {
            ? obj = new Object();
            obj.f12653r = LogSessionId.LOG_SESSION_ID_NONE;
            wt = obj;
        } else {
            wt = null;
        }
        this.f9728b = wt;
        this.f9729c = new Object();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GE)) {
            return false;
        }
        GE ge = (GE) obj;
        if (!Objects.equals(this.f9727a, ge.f9727a) || !Objects.equals(this.f9728b, ge.f9728b) || !Objects.equals(this.f9729c, ge.f9729c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f9727a, this.f9728b, this.f9729c});
    }
}
