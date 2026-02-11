package com.google.android.gms.internal.ads;

import A.d;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

public final class ZE implements Parcelable {
    public static final Parcelable.Creator<ZE> CREATOR = new C1586q6(26);

    /* renamed from: r  reason: collision with root package name */
    public int f13053r;

    /* renamed from: s  reason: collision with root package name */
    public final UUID f13054s;

    /* renamed from: t  reason: collision with root package name */
    public final String f13055t;

    /* renamed from: u  reason: collision with root package name */
    public final String f13056u;

    /* renamed from: v  reason: collision with root package name */
    public final byte[] f13057v;

    public ZE(Parcel parcel) {
        this.f13054s = new UUID(parcel.readLong(), parcel.readLong());
        this.f13055t = parcel.readString();
        String readString = parcel.readString();
        int i6 = So.f11890a;
        this.f13056u = readString;
        this.f13057v = parcel.createByteArray();
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ZE)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ZE ze = (ZE) obj;
        String str = ze.f13055t;
        int i6 = So.f11890a;
        if (!Objects.equals(this.f13055t, str) || !Objects.equals(this.f13056u, ze.f13056u) || !Objects.equals(this.f13054s, ze.f13054s) || !Arrays.equals(this.f13057v, ze.f13057v)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int i7 = this.f13053r;
        if (i7 != 0) {
            return i7;
        }
        int hashCode = this.f13054s.hashCode() * 31;
        String str = this.f13055t;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int hashCode2 = Arrays.hashCode(this.f13057v) + d.f((hashCode + i6) * 31, this.f13056u, 31);
        this.f13053r = hashCode2;
        return hashCode2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        UUID uuid = this.f13054s;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f13055t);
        parcel.writeString(this.f13056u);
        parcel.writeByteArray(this.f13057v);
    }

    public ZE(UUID uuid, String str, byte[] bArr) {
        uuid.getClass();
        this.f13054s = uuid;
        this.f13055t = null;
        this.f13056u = O5.e(str);
        this.f13057v = bArr;
    }
}
