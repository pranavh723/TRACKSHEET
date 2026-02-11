package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.fragment.app.C0564w;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import n.C2477s;

public final class Dw {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f9394f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Uri f9395a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f9396b;

    /* renamed from: c  reason: collision with root package name */
    public final long f9397c;

    /* renamed from: d  reason: collision with root package name */
    public final long f9398d;

    /* renamed from: e  reason: collision with root package name */
    public final int f9399e;

    static {
        O3.a("media3.datasource");
    }

    public Dw(Uri uri, long j, long j5) {
        this(uri, Collections.EMPTY_MAP, j, j5, 0);
    }

    public final String toString() {
        StringBuilder n6 = C0564w.n("DataSpec[GET ", this.f9395a.toString(), ", ");
        n6.append(this.f9397c);
        n6.append(", ");
        n6.append(this.f9398d);
        n6.append(", null, ");
        return C2477s.g(n6, this.f9399e, "]");
    }

    public Dw(Uri uri, Map map, long j, long j5, int i6) {
        boolean z3 = false;
        boolean z6 = j >= 0;
        C7.V(z6);
        C7.V(z6);
        if (j5 <= 0) {
            j5 = j5 == -1 ? -1 : j5;
            C7.V(z3);
            uri.getClass();
            this.f9395a = uri;
            this.f9396b = Collections.unmodifiableMap(new HashMap(map));
            this.f9397c = j;
            this.f9398d = j5;
            this.f9399e = i6;
        }
        z3 = true;
        C7.V(z3);
        uri.getClass();
        this.f9395a = uri;
        this.f9396b = Collections.unmodifiableMap(new HashMap(map));
        this.f9397c = j;
        this.f9398d = j5;
        this.f9399e = i6;
    }
}
