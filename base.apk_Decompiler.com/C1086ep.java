package com.google.android.gms.internal.ads;

import android.app.ApplicationExitInfo;
import android.media.RouteDiscoveryPreference;
import android.view.WindowInsetsAnimation;

/* renamed from: com.google.android.gms.internal.ads.ep  reason: case insensitive filesystem */
public abstract /* synthetic */ class C1086ep {
    public static /* bridge */ /* synthetic */ ApplicationExitInfo f(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ RouteDiscoveryPreference.Builder i(Mu mu) {
        return new RouteDiscoveryPreference.Builder(mu, false);
    }

    public static /* bridge */ /* synthetic */ WindowInsetsAnimation j(Object obj) {
        return (WindowInsetsAnimation) obj;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MethodInlineVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.visitors.MethodInlineVisitor.inlineMth(MethodInlineVisitor.java:57)
        	at jadx.core.dex.visitors.MethodInlineVisitor.visit(MethodInlineVisitor.java:47)
        */
    public static /* synthetic */ void p() {
        /*
            android.media.RouteDiscoveryPreference$Builder r0 = new android.media.RouteDiscoveryPreference$Builder
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1086ep.p():void");
    }
}
