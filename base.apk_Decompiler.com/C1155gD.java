package com.google.android.gms.internal.ads;

import android.util.Log;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.ads.gD  reason: case insensitive filesystem */
public final class C1155gD extends J7 {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f14267c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f14268d;

    public C1155gD(String str, int i6) {
        this.f14267c = i6;
        switch (i6) {
            case 1:
                this.f14268d = Logger.getLogger(str);
                return;
            default:
                this.f14268d = str;
                return;
        }
    }

    public final void p(String str) {
        switch (this.f14267c) {
            case 0:
                String str2 = (String) this.f14268d;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + String.valueOf(str2).length() + 1);
                sb.append(str2);
                sb.append(":");
                sb.append(str);
                Log.d("isoparser", sb.toString());
                return;
            default:
                ((Logger) this.f14268d).logp(Level.FINE, "com.googlecode.mp4parser.util.JuliLogger", "logDebug", str);
                return;
        }
    }
}
