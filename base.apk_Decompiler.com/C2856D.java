package x3;

import java.util.List;

/* renamed from: x3.D  reason: case insensitive filesystem */
public final class C2856D extends q0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f22654a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22655b;

    /* renamed from: c  reason: collision with root package name */
    public final int f22656c;

    /* renamed from: d  reason: collision with root package name */
    public final int f22657d;

    /* renamed from: e  reason: collision with root package name */
    public final long f22658e;

    /* renamed from: f  reason: collision with root package name */
    public final long f22659f;

    /* renamed from: g  reason: collision with root package name */
    public final long f22660g;

    /* renamed from: h  reason: collision with root package name */
    public final String f22661h;

    /* renamed from: i  reason: collision with root package name */
    public final List f22662i;

    public C2856D(int i6, String str, int i7, int i8, long j, long j5, long j6, String str2, List list) {
        this.f22654a = i6;
        this.f22655b = str;
        this.f22656c = i7;
        this.f22657d = i8;
        this.f22658e = j;
        this.f22659f = j5;
        this.f22660g = j6;
        this.f22661h = str2;
        this.f22662i = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q0) {
            q0 q0Var = (q0) obj;
            if (this.f22654a == ((C2856D) q0Var).f22654a) {
                C2856D d6 = (C2856D) q0Var;
                if (this.f22655b.equals(d6.f22655b) && this.f22656c == d6.f22656c && this.f22657d == d6.f22657d && this.f22658e == d6.f22658e && this.f22659f == d6.f22659f && this.f22660g == d6.f22660g) {
                    String str = d6.f22661h;
                    String str2 = this.f22661h;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        List list = d6.f22662i;
                        List list2 = this.f22662i;
                        if (list2 != null ? !list2.equals(list) : list != null) {
                            return false;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        long j = this.f22658e;
        long j5 = this.f22659f;
        long j6 = this.f22660g;
        int hashCode = (((((((((((((this.f22654a ^ 1000003) * 1000003) ^ this.f22655b.hashCode()) * 1000003) ^ this.f22656c) * 1000003) ^ this.f22657d) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        int i7 = 0;
        String str = this.f22661h;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i8 = (hashCode ^ i6) * 1000003;
        List list = this.f22662i;
        if (list != null) {
            i7 = list.hashCode();
        }
        return i8 ^ i7;
    }

    public final String toString() {
        return "ApplicationExitInfo{pid=" + this.f22654a + ", processName=" + this.f22655b + ", reasonCode=" + this.f22656c + ", importance=" + this.f22657d + ", pss=" + this.f22658e + ", rss=" + this.f22659f + ", timestamp=" + this.f22660g + ", traceFile=" + this.f22661h + ", buildIdMappingForArch=" + this.f22662i + "}";
    }
}
