package com.google.android.gms.internal.ads;

import P1.H;
import Q2.m;
import android.content.Context;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.SparseArray;

/* renamed from: com.google.android.gms.internal.ads.vm  reason: case insensitive filesystem */
public final class C1828vm extends m {

    /* renamed from: h  reason: collision with root package name */
    public static final SparseArray f17272h;

    /* renamed from: c  reason: collision with root package name */
    public final Context f17273c;

    /* renamed from: d  reason: collision with root package name */
    public final C1428mh f17274d;

    /* renamed from: e  reason: collision with root package name */
    public final TelephonyManager f17275e;

    /* renamed from: f  reason: collision with root package name */
    public final C1740tm f17276f;

    /* renamed from: g  reason: collision with root package name */
    public int f17277g;

    static {
        SparseArray sparseArray = new SparseArray();
        f17272h = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), J6.CONNECTED);
        int ordinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        J6 j6 = J6.CONNECTING;
        sparseArray.put(ordinal, j6);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), j6);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), j6);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), J6.DISCONNECTING);
        int ordinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        J6 j62 = J6.DISCONNECTED;
        sparseArray.put(ordinal2, j62);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), j62);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), j62);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), j62);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), j62);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), J6.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), j6);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), j6);
    }

    public C1828vm(Context context, C1428mh mhVar, C1740tm tmVar, C0841Vb vb, H h6) {
        super(vb, h6);
        this.f17273c = context;
        this.f17274d = mhVar;
        this.f17276f = tmVar;
        this.f17275e = (TelephonyManager) context.getSystemService("phone");
    }
}
