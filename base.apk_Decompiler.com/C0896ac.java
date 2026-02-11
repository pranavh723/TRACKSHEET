package com.google.android.gms.internal.ads;

import L1.m;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.ac  reason: case insensitive filesystem */
public final class C0896ac extends E5 {
    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            return false;
        }
        m.f2706B.f2714g.h("FlagsAccessedBeforeInitialized", new Exception("Flags were accessed before initialized."));
        parcel2.writeNoException();
        return true;
    }
}
