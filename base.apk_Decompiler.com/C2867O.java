package x3;

import n.C2477s;

/* renamed from: x3.O  reason: case insensitive filesystem */
public final class C2867O {

    /* renamed from: a  reason: collision with root package name */
    public long f22719a;

    /* renamed from: b  reason: collision with root package name */
    public String f22720b;

    /* renamed from: c  reason: collision with root package name */
    public C2869Q f22721c;

    /* renamed from: d  reason: collision with root package name */
    public C2875c0 f22722d;

    /* renamed from: e  reason: collision with root package name */
    public C2877d0 f22723e;

    /* renamed from: f  reason: collision with root package name */
    public C2885h0 f22724f;

    /* renamed from: g  reason: collision with root package name */
    public byte f22725g;

    public final C2868P a() {
        String str;
        C2869Q q6;
        C2875c0 c0Var;
        if (this.f22725g == 1 && (str = this.f22720b) != null && (q6 = this.f22721c) != null && (c0Var = this.f22722d) != null) {
            return new C2868P(this.f22719a, str, q6, c0Var, this.f22723e, this.f22724f);
        }
        StringBuilder sb = new StringBuilder();
        if ((1 & this.f22725g) == 0) {
            sb.append(" timestamp");
        }
        if (this.f22720b == null) {
            sb.append(" type");
        }
        if (this.f22721c == null) {
            sb.append(" app");
        }
        if (this.f22722d == null) {
            sb.append(" device");
        }
        throw new IllegalStateException(C2477s.f("Missing required properties:", sb));
    }
}
