package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.a  reason: case insensitive filesystem */
public final class C0875a {

    /* renamed from: a  reason: collision with root package name */
    public final int f13127a;

    /* renamed from: b  reason: collision with root package name */
    public final Uri[] f13128b;

    /* renamed from: c  reason: collision with root package name */
    public final B3[] f13129c;

    /* renamed from: d  reason: collision with root package name */
    public final int[] f13130d;

    /* renamed from: e  reason: collision with root package name */
    public final long[] f13131e;

    /* renamed from: f  reason: collision with root package name */
    public final String[] f13132f;

    static {
        int i6 = So.f11890a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
    }

    public C0875a(int i6, int[] iArr, B3[] b3Arr, long[] jArr, String[] strArr) {
        boolean z3;
        Uri uri;
        int length = iArr.length;
        int length2 = b3Arr.length;
        int i7 = 0;
        if (length == length2) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        this.f13127a = i6;
        this.f13130d = iArr;
        this.f13129c = b3Arr;
        this.f13131e = jArr;
        this.f13128b = new Uri[length2];
        while (true) {
            Uri[] uriArr = this.f13128b;
            if (i7 < uriArr.length) {
                B3 b32 = b3Arr[i7];
                if (b32 == null) {
                    uri = null;
                } else {
                    X1 x12 = b32.f8944b;
                    x12.getClass();
                    uri = x12.f12664a;
                }
                uriArr[i7] = uri;
                i7++;
            } else {
                this.f13132f = strArr;
                return;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0875a.class == obj.getClass()) {
            C0875a aVar = (C0875a) obj;
            if (this.f13127a != aVar.f13127a || !Arrays.equals(this.f13129c, aVar.f13129c) || !Arrays.equals(this.f13130d, aVar.f13130d) || !Arrays.equals(this.f13131e, aVar.f13131e) || !Arrays.equals(this.f13132f, aVar.f13132f)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.f13129c);
        int hashCode2 = Arrays.hashCode(this.f13130d);
        return (((Arrays.hashCode(this.f13131e) + ((hashCode2 + ((hashCode + (((this.f13127a * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f13132f)) * 31;
    }
}
