package com.google.android.gms.internal.ads;

public final class Jv extends Throwable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f10469r;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Jv(String str, int i6) {
        super(str);
        this.f10469r = i6;
    }

    public final synchronized Throwable fillInStackTrace() {
        switch (this.f10469r) {
            case 0:
                synchronized (this) {
                }
                return this;
            case 1:
                synchronized (this) {
                }
                return this;
            default:
                synchronized (this) {
                }
                return this;
        }
    }
}
