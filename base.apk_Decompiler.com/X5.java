package com.google.android.gms.internal.ads;

import java.io.IOException;
import n.C2477s;

public class X5 extends IOException {

    /* renamed from: r  reason: collision with root package name */
    public final boolean f12679r;

    /* renamed from: s  reason: collision with root package name */
    public final int f12680s;

    public X5(String str, RuntimeException runtimeException, boolean z3, int i6) {
        super(str, runtimeException);
        this.f12679r = z3;
        this.f12680s = i6;
    }

    public static X5 a(RuntimeException runtimeException, String str) {
        return new X5(str, runtimeException, true, 1);
    }

    public static X5 b(String str) {
        return new X5(str, (RuntimeException) null, false, 1);
    }

    public final String getMessage() {
        String str;
        String message = super.getMessage();
        if (message != null) {
            str = message.concat(" ");
        } else {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("{contentIsMalformed=");
        sb.append(this.f12679r);
        sb.append(", dataType=");
        return C2477s.g(sb, this.f12680s, "}");
    }
}
