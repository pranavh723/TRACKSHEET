package com.google.android.gms.internal.ads;

import java.util.Map;

public final /* synthetic */ class Ax implements Tt {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f8923r;

    public /* synthetic */ Ax(int i6) {
        this.f8923r = i6;
    }

    public final boolean k(Object obj) {
        switch (this.f8923r) {
            case 0:
                if (((Map.Entry) obj).getKey() != null) {
                    return true;
                }
                return false;
            default:
                if (((String) obj) != null) {
                    return true;
                }
                return false;
        }
    }
}
