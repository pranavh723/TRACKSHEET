package com.google.android.gms.internal.ads;

public final class Hs {

    /* renamed from: a  reason: collision with root package name */
    public String f10217a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f10218b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f10219c;

    /* renamed from: d  reason: collision with root package name */
    public long f10220d;

    /* renamed from: e  reason: collision with root package name */
    public long f10221e;

    /* renamed from: f  reason: collision with root package name */
    public byte f10222f;

    public final Is a() {
        String str;
        if (this.f10222f == 63 && (str = this.f10217a) != null) {
            return new Is(str, this.f10218b, this.f10219c, this.f10220d, this.f10221e);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f10217a == null) {
            sb.append(" clientVersion");
        }
        if ((this.f10222f & 1) == 0) {
            sb.append(" shouldGetAdvertisingId");
        }
        if ((this.f10222f & 2) == 0) {
            sb.append(" isGooglePlayServicesAvailable");
        }
        if ((this.f10222f & 4) == 0) {
            sb.append(" enableQuerySignalsTimeout");
        }
        if ((this.f10222f & 8) == 0) {
            sb.append(" querySignalsTimeoutMs");
        }
        if ((this.f10222f & 16) == 0) {
            sb.append(" enableQuerySignalsCache");
        }
        if ((this.f10222f & 32) == 0) {
            sb.append(" querySignalsCacheTtlSeconds");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
