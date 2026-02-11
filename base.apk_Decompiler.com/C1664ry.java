package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ry  reason: case insensitive filesystem */
public final class C1664ry extends Rw {

    /* renamed from: a  reason: collision with root package name */
    public final String f16345a;

    /* renamed from: b  reason: collision with root package name */
    public final HA f16346b;

    public C1664ry(String str, HA ha) {
        this.f16345a = str;
        this.f16346b = ha;
    }

    public final boolean a() {
        return this.f16346b != HA.RAW;
    }

    public final String toString() {
        String str;
        int ordinal = this.f16346b.ordinal();
        if (ordinal == 1) {
            str = "TINK";
        } else if (ordinal == 2) {
            str = "LEGACY";
        } else if (ordinal == 3) {
            str = "RAW";
        } else if (ordinal != 4) {
            str = "UNKNOWN";
        } else {
            str = "CRUNCHY";
        }
        return "(typeUrl=" + this.f16345a + ", outputPrefixType=" + str + ")";
    }
}
