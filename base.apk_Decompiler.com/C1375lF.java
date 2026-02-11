package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;

/* renamed from: com.google.android.gms.internal.ads.lF  reason: case insensitive filesystem */
public final class C1375lF implements Comparator, Parcelable {
    public static final Parcelable.Creator<C1375lF> CREATOR = new C1586q6(25);

    /* renamed from: r  reason: collision with root package name */
    public final ZE[] f15008r;

    /* renamed from: s  reason: collision with root package name */
    public int f15009s;

    /* renamed from: t  reason: collision with root package name */
    public final String f15010t;

    /* renamed from: u  reason: collision with root package name */
    public final int f15011u;

    public C1375lF(Parcel parcel) {
        this.f15010t = parcel.readString();
        ZE[] zeArr = (ZE[]) parcel.createTypedArray(ZE.CREATOR);
        int i6 = So.f11890a;
        this.f15008r = zeArr;
        this.f15011u = zeArr.length;
    }

    public final C1375lF a(String str) {
        int i6 = So.f11890a;
        if (Objects.equals(this.f15010t, str)) {
            return this;
        }
        return new C1375lF(str, false, this.f15008r);
    }

    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        ZE ze = (ZE) obj;
        ZE ze2 = (ZE) obj2;
        UUID uuid = C1284jC.f14673a;
        if (!uuid.equals(ze.f13054s)) {
            return ze.f13054s.compareTo(ze2.f13054s);
        }
        if (!uuid.equals(ze2.f13054s)) {
            return 1;
        }
        return 0;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1375lF.class == obj.getClass()) {
            C1375lF lFVar = (C1375lF) obj;
            int i6 = So.f11890a;
            if (!Objects.equals(this.f15010t, lFVar.f15010t) || !Arrays.equals(this.f15008r, lFVar.f15008r)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7 = this.f15009s;
        if (i7 != 0) {
            return i7;
        }
        String str = this.f15010t;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int hashCode = (i6 * 31) + Arrays.hashCode(this.f15008r);
        this.f15009s = hashCode;
        return hashCode;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f15010t);
        parcel.writeTypedArray(this.f15008r, 0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: com.google.android.gms.internal.ads.ZE[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1375lF(java.lang.String r1, boolean r2, com.google.android.gms.internal.ads.ZE... r3) {
        /*
            r0 = this;
            r0.<init>()
            r0.f15010t = r1
            if (r2 == 0) goto L_0x000e
            java.lang.Object r1 = r3.clone()
            r3 = r1
            com.google.android.gms.internal.ads.ZE[] r3 = (com.google.android.gms.internal.ads.ZE[]) r3
        L_0x000e:
            r0.f15008r = r3
            int r1 = r3.length
            r0.f15011u = r1
            java.util.Arrays.sort(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1375lF.<init>(java.lang.String, boolean, com.google.android.gms.internal.ads.ZE[]):void");
    }
}
