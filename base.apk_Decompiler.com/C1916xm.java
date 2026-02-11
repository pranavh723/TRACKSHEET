package com.google.android.gms.internal.ads;

import O1.d;
import android.app.Activity;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.xm  reason: case insensitive filesystem */
public final class C1916xm {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f17645a;

    /* renamed from: b  reason: collision with root package name */
    public final d f17646b;

    /* renamed from: c  reason: collision with root package name */
    public final String f17647c;

    /* renamed from: d  reason: collision with root package name */
    public final String f17648d;

    public C1916xm(Activity activity, d dVar, String str, String str2) {
        this.f17645a = activity;
        this.f17646b = dVar;
        this.f17647c = str;
        this.f17648d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1916xm) {
            C1916xm xmVar = (C1916xm) obj;
            if (this.f17645a.equals(xmVar.f17645a)) {
                d dVar = xmVar.f17646b;
                d dVar2 = this.f17646b;
                if (dVar2 != null ? dVar2.equals(dVar) : dVar == null) {
                    String str = xmVar.f17647c;
                    String str2 = this.f17647c;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        String str3 = xmVar.f17648d;
                        String str4 = this.f17648d;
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
        int i7;
        int hashCode = this.f17645a.hashCode() ^ 1000003;
        int i8 = 0;
        d dVar = this.f17646b;
        if (dVar == null) {
            i6 = 0;
        } else {
            i6 = dVar.hashCode();
        }
        int i9 = ((hashCode * 1000003) ^ i6) * 1000003;
        String str = this.f17647c;
        if (str == null) {
            i7 = 0;
        } else {
            i7 = str.hashCode();
        }
        int i10 = (i9 ^ i7) * 1000003;
        String str2 = this.f17648d;
        if (str2 != null) {
            i8 = str2.hashCode();
        }
        return i10 ^ i8;
    }

    public final String toString() {
        String obj = this.f17645a.toString();
        String valueOf = String.valueOf(this.f17646b);
        StringBuilder sb = new StringBuilder("OfflineUtilsParams{activity=");
        sb.append(obj);
        sb.append(", adOverlay=");
        sb.append(valueOf);
        sb.append(", gwsQueryId=");
        sb.append(this.f17647c);
        sb.append(", uri=");
        return C2477s.h(sb, this.f17648d, "}");
    }
}
