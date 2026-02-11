package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;
import java.util.Objects;

public final class GG extends C0799Pb {

    /* renamed from: C  reason: collision with root package name */
    public static final GG f9732C = new GG(new FG());

    /* renamed from: A  reason: collision with root package name */
    public final SparseArray f9733A;

    /* renamed from: B  reason: collision with root package name */
    public final SparseBooleanArray f9734B;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f9735t;

    /* renamed from: u  reason: collision with root package name */
    public final boolean f9736u;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f9737v;

    /* renamed from: w  reason: collision with root package name */
    public final boolean f9738w;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f9739x;

    /* renamed from: y  reason: collision with root package name */
    public final boolean f9740y;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f9741z;

    static {
        int i6 = So.f11890a;
        Integer.toString(1000, 36);
        Integer.toString(1001, 36);
        Integer.toString(1002, 36);
        Integer.toString(1003, 36);
        Integer.toString(1004, 36);
        Integer.toString(1005, 36);
        Integer.toString(1006, 36);
        Integer.toString(1007, 36);
        Integer.toString(1008, 36);
        Integer.toString(1009, 36);
        Integer.toString(1010, 36);
        Integer.toString(1011, 36);
        Integer.toString(1012, 36);
        Integer.toString(1013, 36);
        Integer.toString(1014, 36);
        Integer.toString(1015, 36);
        Integer.toString(1016, 36);
        Integer.toString(1017, 36);
        Integer.toString(1018, 36);
    }

    public GG(FG fg) {
        super(fg);
        this.f9735t = fg.f9620t;
        this.f9736u = fg.f9621u;
        this.f9737v = fg.f9622v;
        this.f9738w = fg.f9623w;
        this.f9739x = fg.f9624x;
        this.f9740y = fg.f9625y;
        this.f9741z = fg.f9626z;
        this.f9733A = fg.f9618A;
        this.f9734B = fg.f9619B;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && GG.class == obj.getClass()) {
                GG gg = (GG) obj;
                if (super.equals(gg) && this.f9735t == gg.f9735t && this.f9736u == gg.f9736u && this.f9737v == gg.f9737v && this.f9738w == gg.f9738w && this.f9739x == gg.f9739x && this.f9740y == gg.f9740y && this.f9741z == gg.f9741z) {
                    SparseBooleanArray sparseBooleanArray = this.f9734B;
                    int size = sparseBooleanArray.size();
                    SparseBooleanArray sparseBooleanArray2 = gg.f9734B;
                    if (sparseBooleanArray2.size() == size) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size) {
                                SparseArray sparseArray = this.f9733A;
                                int size2 = sparseArray.size();
                                SparseArray sparseArray2 = gg.f9733A;
                                if (sparseArray2.size() == size2) {
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i7));
                                        if (indexOfKey >= 0) {
                                            Map map = (Map) sparseArray.valueAt(i7);
                                            Map map2 = (Map) sparseArray2.valueAt(indexOfKey);
                                            if (map2.size() == map.size()) {
                                                for (Map.Entry entry : map.entrySet()) {
                                                    C1903xG xGVar = (C1903xG) entry.getKey();
                                                    if (map2.containsKey(xGVar)) {
                                                        Object value = entry.getValue();
                                                        Object obj2 = map2.get(xGVar);
                                                        int i8 = So.f11890a;
                                                        if (!Objects.equals(value, obj2)) {
                                                        }
                                                    }
                                                }
                                                i7++;
                                            }
                                        }
                                    }
                                }
                            } else if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i6)) < 0) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.f9735t ? 1 : 0)) * 961) + (this.f9736u ? 1 : 0)) * 961) + (this.f9737v ? 1 : 0)) * 28629151) + (this.f9738w ? 1 : 0)) * 31) + (this.f9739x ? 1 : 0)) * 31) + (this.f9740y ? 1 : 0)) * 961) + (this.f9741z ? 1 : 0)) * 31;
    }
}
