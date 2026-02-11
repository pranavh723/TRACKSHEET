package com.google.android.gms.internal.ads;

import android.os.IBinder;

public final class At {

    /* renamed from: a  reason: collision with root package name */
    public IBinder f8904a;

    /* renamed from: b  reason: collision with root package name */
    public String f8905b;

    /* renamed from: c  reason: collision with root package name */
    public int f8906c;

    /* renamed from: d  reason: collision with root package name */
    public float f8907d;

    /* renamed from: e  reason: collision with root package name */
    public int f8908e;

    /* renamed from: f  reason: collision with root package name */
    public String f8909f;

    /* renamed from: g  reason: collision with root package name */
    public byte f8910g;

    public final Bt a() {
        IBinder iBinder;
        if (this.f8910g == 31 && (iBinder = this.f8904a) != null) {
            return new Bt(iBinder, this.f8905b, this.f8906c, this.f8907d, this.f8908e, this.f8909f);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f8904a == null) {
            sb.append(" windowToken");
        }
        if ((this.f8910g & 1) == 0) {
            sb.append(" layoutGravity");
        }
        if ((this.f8910g & 2) == 0) {
            sb.append(" layoutVerticalMargin");
        }
        if ((this.f8910g & 4) == 0) {
            sb.append(" displayMode");
        }
        if ((this.f8910g & 8) == 0) {
            sb.append(" triggerMode");
        }
        if ((this.f8910g & 16) == 0) {
            sb.append(" windowWidthPx");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
