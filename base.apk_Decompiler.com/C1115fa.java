package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.fa  reason: case insensitive filesystem */
public final class C1115fa {

    /* renamed from: m  reason: collision with root package name */
    public static final Object f14140m = new Object();

    /* renamed from: n  reason: collision with root package name */
    public static final B3 f14141n;

    /* renamed from: a  reason: collision with root package name */
    public Object f14142a = f14140m;

    /* renamed from: b  reason: collision with root package name */
    public B3 f14143b = f14141n;

    /* renamed from: c  reason: collision with root package name */
    public long f14144c;

    /* renamed from: d  reason: collision with root package name */
    public long f14145d;

    /* renamed from: e  reason: collision with root package name */
    public long f14146e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f14147f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f14148g;

    /* renamed from: h  reason: collision with root package name */
    public H1 f14149h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f14150i;
    public long j;

    /* renamed from: k  reason: collision with root package name */
    public int f14151k;

    /* renamed from: l  reason: collision with root package name */
    public int f14152l;

    /* JADX WARNING: type inference failed for: r5v0, types: [com.google.android.gms.internal.ads.I0, com.google.android.gms.internal.ads.r0] */
    /* JADX WARNING: type inference failed for: r7v0, types: [java.lang.Object, com.google.android.gms.internal.ads.H1] */
    static {
        X1 x12;
        Ku ku = Mu.f10874s;
        C0960bv bvVar = C0960bv.f13573v;
        List list = Collections.EMPTY_LIST;
        C0960bv bvVar2 = C0960bv.f13573v;
        J2 j22 = J2.f10385a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            x12 = new X1(uri, bvVar2);
        } else {
            x12 = null;
        }
        f14141n = new B3("androidx.media3.common.Timeline", new C1623r0(), x12, new Object(), C1979z4.f17939B);
        int i6 = So.f11890a;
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
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
    }

    public final void a(B3 b32, boolean z3, boolean z6, H1 h12, long j5) {
        this.f14142a = f14140m;
        if (b32 == null) {
            b32 = f14141n;
        }
        this.f14143b = b32;
        this.f14144c = -9223372036854775807L;
        this.f14145d = -9223372036854775807L;
        this.f14146e = -9223372036854775807L;
        this.f14147f = z3;
        this.f14148g = z6;
        this.f14149h = h12;
        this.j = j5;
        this.f14151k = 0;
        this.f14152l = 0;
        this.f14150i = false;
    }

    public final boolean b() {
        return this.f14149h != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!C1115fa.class.equals(obj.getClass())) {
            return false;
        }
        C1115fa faVar = (C1115fa) obj;
        Object obj2 = this.f14142a;
        Object obj3 = faVar.f14142a;
        int i6 = So.f11890a;
        if (Objects.equals(obj2, obj3) && Objects.equals(this.f14143b, faVar.f14143b) && Objects.equals(this.f14149h, faVar.f14149h) && this.f14144c == faVar.f14144c && this.f14145d == faVar.f14145d && this.f14146e == faVar.f14146e && this.f14147f == faVar.f14147f && this.f14148g == faVar.f14148g && this.f14150i == faVar.f14150i && this.j == faVar.j && this.f14151k == faVar.f14151k && this.f14152l == faVar.f14152l) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = ((this.f14142a.hashCode() + 217) * 31) + this.f14143b.hashCode();
        H1 h12 = this.f14149h;
        if (h12 == null) {
            i6 = 0;
        } else {
            i6 = h12.hashCode();
        }
        long j5 = this.f14144c;
        long j6 = this.f14145d;
        long j7 = this.f14146e;
        int i7 = (((((((((((((hashCode * 961) + i6) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.f14147f ? 1 : 0)) * 31) + (this.f14148g ? 1 : 0)) * 31) + (this.f14150i ? 1 : 0);
        long j8 = this.j;
        return ((((((i7 * 961) + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.f14151k) * 31) + this.f14152l) * 31;
    }
}
