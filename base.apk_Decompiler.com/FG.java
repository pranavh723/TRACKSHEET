package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

public final class FG extends C0708Cb {

    /* renamed from: A  reason: collision with root package name */
    public final SparseArray f9618A;

    /* renamed from: B  reason: collision with root package name */
    public final SparseBooleanArray f9619B;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f9620t;

    /* renamed from: u  reason: collision with root package name */
    public final boolean f9621u;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f9622v;

    /* renamed from: w  reason: collision with root package name */
    public final boolean f9623w;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f9624x;

    /* renamed from: y  reason: collision with root package name */
    public final boolean f9625y;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f9626z;

    public FG() {
        this.f9618A = new SparseArray();
        this.f9619B = new SparseBooleanArray();
        this.f9620t = true;
        this.f9621u = true;
        this.f9622v = true;
        this.f9623w = true;
        this.f9624x = true;
        this.f9625y = true;
        this.f9626z = true;
    }

    public FG(GG gg) {
        a(gg);
        this.f9620t = gg.f9735t;
        this.f9621u = gg.f9736u;
        this.f9622v = gg.f9737v;
        this.f9623w = gg.f9738w;
        this.f9624x = gg.f9739x;
        this.f9625y = gg.f9740y;
        this.f9626z = gg.f9741z;
        SparseArray sparseArray = new SparseArray();
        int i6 = 0;
        while (true) {
            SparseArray sparseArray2 = gg.f9733A;
            if (i6 < sparseArray2.size()) {
                sparseArray.put(sparseArray2.keyAt(i6), new HashMap((Map) sparseArray2.valueAt(i6)));
                i6++;
            } else {
                this.f9618A = sparseArray;
                this.f9619B = gg.f9734B.clone();
                return;
            }
        }
    }
}
