package com.google.android.gms.internal.ads;

import Q1.j;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import p2.C2573a;
import p2.C2574b;

public final class M8 {

    /* renamed from: a  reason: collision with root package name */
    public final L8 f10792a;

    /* renamed from: b  reason: collision with root package name */
    public final Drawable f10793b;

    /* renamed from: c  reason: collision with root package name */
    public final Uri f10794c;

    /* renamed from: d  reason: collision with root package name */
    public final double f10795d;

    /* renamed from: e  reason: collision with root package name */
    public final int f10796e;

    /* renamed from: f  reason: collision with root package name */
    public final int f10797f;

    public M8(L8 l8) {
        Drawable drawable;
        double d6;
        int i6;
        this.f10792a = l8;
        Uri uri = null;
        try {
            C2573a c2 = l8.c();
            if (c2 != null) {
                drawable = (Drawable) C2574b.j2(c2);
                this.f10793b = drawable;
                uri = this.f10792a.b();
                this.f10794c = uri;
                d6 = this.f10792a.e();
                this.f10795d = d6;
                int i7 = -1;
                i6 = this.f10792a.h();
                this.f10796e = i6;
                i7 = this.f10792a.j();
                this.f10797f = i7;
            }
        } catch (RemoteException e4) {
            j.g("", e4);
        }
        drawable = null;
        this.f10793b = drawable;
        try {
            uri = this.f10792a.b();
        } catch (RemoteException e6) {
            j.g("", e6);
        }
        this.f10794c = uri;
        try {
            d6 = this.f10792a.e();
        } catch (RemoteException e7) {
            j.g("", e7);
            d6 = 1.0d;
        }
        this.f10795d = d6;
        int i72 = -1;
        try {
            i6 = this.f10792a.h();
        } catch (RemoteException e8) {
            j.g("", e8);
            i6 = -1;
        }
        this.f10796e = i6;
        try {
            i72 = this.f10792a.j();
        } catch (RemoteException e9) {
            j.g("", e9);
        }
        this.f10797f = i72;
    }
}
