package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Set;

public final class Oh extends C1416mC implements C1501o9 {

    /* renamed from: t  reason: collision with root package name */
    public final Bundle f11233t = new Bundle();

    public Oh(Set set) {
        super(set);
    }

    public final synchronized void B(Bundle bundle, String str) {
        this.f11233t.putAll(bundle);
        l1(new Gh(4));
    }
}
