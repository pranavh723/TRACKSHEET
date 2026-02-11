package com.google.android.gms.internal.ads;

import F1.C0116a;
import F1.h;
import F1.i;
import F1.l;
import F1.p;
import F1.w;
import H1.b;
import L1.m;
import M1.C0160q0;
import M1.C0165t0;
import Q1.j;
import R1.a;
import Z1.c;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.stoopidideas.attendex.R;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import p2.C2573a;
import p2.C2574b;

public final class Jl extends E5 implements C0160q0 {

    /* renamed from: r  reason: collision with root package name */
    public final HashMap f10440r = new HashMap();

    /* renamed from: s  reason: collision with root package name */
    public final Context f10441s;

    /* renamed from: t  reason: collision with root package name */
    public final WeakReference f10442t;

    /* renamed from: u  reason: collision with root package name */
    public final Dl f10443u;

    /* renamed from: v  reason: collision with root package name */
    public final C0710Cd f10444v;

    /* renamed from: w  reason: collision with root package name */
    public Cl f10445w;

    public Jl(Context context, WeakReference weakReference, Dl dl, C0710Cd cd) {
        super("com.google.android.gms.ads.internal.client.IOutOfContextTester");
        this.f10441s = context;
        this.f10442t = weakReference;
        this.f10443u = dl;
        this.f10444v = cd;
    }

    public static i e4() {
        Bundle bundle = new Bundle();
        bundle.putString("request_origin", "inspector_ooct");
        return new i((h) new C0116a().a(bundle, AdMobAdapter.class));
    }

    public static String f4(Object obj) {
        w wVar;
        C0165t0 t0Var;
        if (obj instanceof p) {
            wVar = ((p) obj).f1947e;
        } else {
            C0165t0 t0Var2 = null;
            if (obj instanceof b) {
                C1016d6 d6Var = (C1016d6) ((b) obj);
                d6Var.getClass();
                try {
                    t0Var2 = d6Var.f13836a.c();
                } catch (RemoteException e4) {
                    j.k("#007 Could not call remote method.", e4);
                }
                wVar = new w(t0Var2);
            } else if (obj instanceof a) {
                wVar = ((a) obj).a();
            } else if (obj instanceof c) {
                C0793Oc oc = (C0793Oc) ((c) obj);
                oc.getClass();
                try {
                    C0730Fc fc = oc.f11210a;
                    if (fc != null) {
                        t0Var2 = fc.j();
                    }
                } catch (RemoteException e6) {
                    j.k("#007 Could not call remote method.", e6);
                }
                wVar = new w(t0Var2);
            } else if (obj instanceof a2.a) {
                C0828Tc tc = (C0828Tc) ((a2.a) obj);
                tc.getClass();
                try {
                    C0730Fc fc2 = tc.f11967a;
                    if (fc2 != null) {
                        t0Var2 = fc2.j();
                    }
                } catch (RemoteException e7) {
                    j.k("#007 Could not call remote method.", e7);
                }
                wVar = new w(t0Var2);
            } else if (obj instanceof l) {
                wVar = ((l) obj).getResponseInfo();
            } else if (!(obj instanceof NativeAd)) {
                return "";
            } else {
                wVar = ((NativeAd) obj).g();
            }
        }
        if (wVar == null || (t0Var = wVar.f1959a) == null) {
            return "";
        }
        try {
            return t0Var.g();
        } catch (RemoteException unused) {
            return "";
        }
    }

    /* JADX WARNING: type inference failed for: r11v9, types: [android.widget.FrameLayout, android.view.View, com.google.android.gms.ads.nativead.MediaView] */
    public final void V1(String str, C2573a aVar, C2573a aVar2) {
        String str2;
        String str3;
        String string;
        Context context = (Context) C2574b.j2(aVar);
        ViewGroup viewGroup = (ViewGroup) C2574b.j2(aVar2);
        if (context != null && viewGroup != null) {
            HashMap hashMap = this.f10440r;
            Object obj = hashMap.get(str);
            if (obj != null) {
                hashMap.remove(str);
            }
            if (obj instanceof l) {
                l lVar = (l) obj;
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setTag("layout");
                J7.Z(linearLayout, -1, -1);
                linearLayout.setGravity(17);
                linearLayout.addView(lVar);
                lVar.setTag("ad_view");
                viewGroup.addView(linearLayout);
            } else if (obj instanceof NativeAd) {
                NativeAd nativeAd = (NativeAd) obj;
                NativeAdView nativeAdView = new NativeAdView(context);
                nativeAdView.setTag("ad_view_tag");
                J7.Z(nativeAdView, -1, -1);
                viewGroup.addView(nativeAdView);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setTag("layout_tag");
                linearLayout2.setOrientation(1);
                J7.Z(linearLayout2, -1, -1);
                linearLayout2.setBackgroundColor(-1);
                nativeAdView.addView(linearLayout2);
                Resources b6 = m.f2706B.f2714g.b();
                if (b6 == null) {
                    str2 = "Headline";
                } else {
                    str2 = b6.getString(R.string.native_headline);
                }
                linearLayout2.addView(J7.T(context, str2, 16973894, -9210245, 0.0f, "headline_header_tag"));
                String e4 = nativeAd.e();
                if (e4 == null) {
                    e4 = "";
                }
                TextView T6 = J7.T(context, e4, 16973892, -16777216, 12.0f, "headline_tag");
                nativeAdView.setHeadlineView(T6);
                linearLayout2.addView(T6);
                if (b6 == null) {
                    str3 = "Body";
                } else {
                    str3 = b6.getString(R.string.native_body);
                }
                linearLayout2.addView(J7.T(context, str3, 16973894, -9210245, 0.0f, "body_header_tag"));
                String c2 = nativeAd.c();
                if (c2 == null) {
                    c2 = "";
                }
                TextView T7 = J7.T(context, c2, 16973892, -16777216, 12.0f, "body_tag");
                nativeAdView.setBodyView(T7);
                linearLayout2.addView(T7);
                if (b6 == null) {
                    string = "Media View";
                } else {
                    string = b6.getString(R.string.native_media_view);
                }
                linearLayout2.addView(J7.T(context, string, 16973894, -9210245, 0.0f, "media_view_header_tag"));
                ? frameLayout = new FrameLayout(context);
                frameLayout.setTag("media_view_tag");
                nativeAdView.setMediaView(frameLayout);
                linearLayout2.addView(frameLayout);
                nativeAdView.setNativeAd(nativeAd);
            }
        }
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            return false;
        }
        String readString = parcel.readString();
        C2573a L12 = C2574b.L1(parcel.readStrongBinder());
        C2573a L13 = C2574b.L1(parcel.readStrongBinder());
        F5.b(parcel);
        V1(readString, L12, L13);
        parcel2.writeNoException();
        return true;
    }

    public final synchronized void c4(String str, String str2, Object obj) {
        this.f10440r.put(str, obj);
        g4(f4(obj), str2);
    }

    public final Context d4() {
        Context context = (Context) this.f10442t.get();
        if (context == null) {
            return this.f10441s;
        }
        return context;
    }

    public final synchronized void g4(String str, String str2) {
        try {
            C0731Fd a6 = this.f10445w.a(str);
            Xi xi = new Xi(this, str2, 22, false);
            a6.a(new C1575pw(0, a6, xi), this.f10444v);
        } catch (NullPointerException e4) {
            m.f2706B.f2714g.h("OutOfContextTester.setAdAsOutOfContext", e4);
            this.f10443u.b(str2);
        }
    }

    public final synchronized void h4(String str, String str2) {
        try {
            C0731Fd a6 = this.f10445w.a(str);
            C0841Vb vb = new C0841Vb(this, str2, 22, false);
            a6.a(new C1575pw(0, a6, vb), this.f10444v);
        } catch (NullPointerException e4) {
            m.f2706B.f2714g.h("OutOfContextTester.setAdAsShown", e4);
            this.f10443u.b(str2);
        }
    }
}
