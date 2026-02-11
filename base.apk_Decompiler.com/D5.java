package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public abstract class D5 implements IInterface {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9293r;

    /* renamed from: s  reason: collision with root package name */
    public final IBinder f9294s;

    /* renamed from: t  reason: collision with root package name */
    public final String f9295t;

    public /* synthetic */ D5(IBinder iBinder, String str, int i6) {
        this.f9293r = i6;
        this.f9294s = iBinder;
        this.f9295t = str;
    }

    public Parcel L1(Parcel parcel, int i6) {
        parcel = Parcel.obtain();
        try {
            this.f9294s.transact(i6, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e4) {
            throw e4;
        } finally {
            parcel.recycle();
        }
    }

    public Parcel N(Parcel parcel, int i6) {
        parcel = Parcel.obtain();
        try {
            this.f9294s.transact(i6, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e4) {
            throw e4;
        } finally {
            parcel.recycle();
        }
    }

    public Parcel O(Parcel parcel, int i6) {
        parcel = Parcel.obtain();
        try {
            this.f9294s.transact(i6, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e4) {
            throw e4;
        } finally {
            parcel.recycle();
        }
    }

    public Parcel R() {
        switch (this.f9293r) {
            case 0:
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(this.f9295t);
                return obtain;
            case 1:
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(this.f9295t);
                return obtain2;
            default:
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken(this.f9295t);
                return obtain3;
        }
    }

    public void U2(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f9294s.transact(i6, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    public final IBinder asBinder() {
        switch (this.f9293r) {
            case 0:
                return this.f9294s;
            case 1:
                return this.f9294s;
            case 2:
                return this.f9294s;
            default:
                return this.f9294s;
        }
    }

    public void j2(Parcel parcel) {
        try {
            this.f9294s.transact(2, parcel, (Parcel) null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public void p3(Parcel parcel, int i6) {
        try {
            this.f9294s.transact(i6, parcel, (Parcel) null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public void q1(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f9294s.transact(i6, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }
}
