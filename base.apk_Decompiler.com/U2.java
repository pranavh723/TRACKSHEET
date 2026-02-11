package com.google.android.gms.internal.measurement;

import androidx.glance.appwidget.protobuf.C0571d;

public final class U2 extends IllegalArgumentException {
    public U2(int i6, int i7) {
        super(C0571d.a(i7, i6, (byte) 32, "Unpaired surrogate at index ", " of "));
    }
}
