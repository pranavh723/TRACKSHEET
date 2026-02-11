package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import P1.F;
import P1.K;
import android.os.Environment;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.gms.internal.measurement.L1;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

/* renamed from: com.google.android.gms.internal.ads.y6  reason: case insensitive filesystem */
public final class C1937y6 {

    /* renamed from: a  reason: collision with root package name */
    public final L1 f17708a;

    /* renamed from: b  reason: collision with root package name */
    public final C1806v7 f17709b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f17710c;

    public C1937y6() {
        this.f17709b = C1850w7.H();
        this.f17710c = false;
        this.f17708a = new L1(9);
    }

    public final synchronized void a(C1893x6 x6Var) {
        if (this.f17710c) {
            try {
                x6Var.c(this.f17709b);
            } catch (NullPointerException e4) {
                m.f2706B.f2714g.h("AdMobClearcutLogger.modify", e4);
            }
        }
    }

    public final synchronized void b(int i6) {
        if (this.f17710c) {
            if (((Boolean) r.f3035d.f3038c.a(H7.f9952T4)).booleanValue()) {
                d(i6);
            } else {
                e(i6);
            }
        }
    }

    public final synchronized String c(int i6) {
        StringBuilder sb;
        String E = ((C1850w7) this.f17709b.f17338s).E();
        m.f2706B.j.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String encodeToString = Base64.encodeToString(((C1850w7) this.f17709b.b()).d(), 3);
        sb = new StringBuilder("id=");
        sb.append(E);
        sb.append(",timestamp=");
        sb.append(elapsedRealtime);
        sb.append(",event=");
        sb.append(i6 - 1);
        sb.append(",data=");
        sb.append(encodeToString);
        sb.append("\n");
        return sb.toString();
    }

    public final synchronized void d(int i6) {
        FileOutputStream fileOutputStream;
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory != null) {
            try {
                fileOutputStream = new FileOutputStream(new File(new File(externalStorageDirectory, "clearcut_events.txt").getPath()), true);
                try {
                    fileOutputStream.write(c(i6).getBytes());
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                        F.m("Could not close Clearcut output stream.");
                    }
                } catch (IOException unused2) {
                    F.m("Could not write Clearcut to file.");
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                        F.m("Could not close Clearcut output stream.");
                    }
                }
            } catch (FileNotFoundException unused4) {
                F.m("Could not find file for Clearcut");
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused5) {
                    F.m("Could not close Clearcut output stream.");
                }
                throw th;
            }
        }
    }

    public final synchronized void e(int i6) {
        C1806v7 v7Var = this.f17709b;
        v7Var.d();
        C1850w7.x((C1850w7) v7Var.f17338s);
        ArrayList y2 = K.y();
        v7Var.d();
        C1850w7.w((C1850w7) v7Var.f17338s, y2);
        byte[] d6 = ((C1850w7) this.f17709b.b()).d();
        L1 l12 = this.f17708a;
        J3 j32 = new J3(l12, d6);
        int i7 = i6 - 1;
        j32.f10388s = i7;
        synchronized (j32) {
            ((ExecutorService) l12.f18174t).execute(new O4(7, (Object) j32));
        }
        F.m("Logging Event with event code : ".concat(String.valueOf(Integer.toString(i7, 10))));
    }

    public C1937y6(L1 l12) {
        this.f17709b = C1850w7.H();
        this.f17708a = l12;
        this.f17710c = ((Boolean) r.f3035d.f3038c.a(H7.f9946S4)).booleanValue();
    }
}
