package com.google.android.gms.internal.ads;

import W3.g;
import android.os.ConditionVariable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;

public final class Q4 {

    /* renamed from: c  reason: collision with root package name */
    public static final ConditionVariable f11478c = new ConditionVariable();

    /* renamed from: d  reason: collision with root package name */
    public static volatile C1090et f11479d = null;

    /* renamed from: e  reason: collision with root package name */
    public static volatile Random f11480e = null;

    /* renamed from: a  reason: collision with root package name */
    public final C1191h5 f11481a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Boolean f11482b;

    public Q4(C1191h5 h5Var) {
        this.f11481a = h5Var;
        h5Var.f14369b.execute(new O4(1, (Object) this));
    }

    public final void a(int i6, int i7, long j, String str, Exception exc) {
        try {
            f11478c.block();
            if (this.f11482b.booleanValue() && f11479d != null) {
                C0880a4 w6 = C1058e4.w();
                String packageName = this.f11481a.f14368a.getPackageName();
                w6.d();
                C1058e4.x((C1058e4) w6.f17338s, packageName);
                w6.d();
                C1058e4.B((C1058e4) w6.f17338s, j);
                if (str != null) {
                    w6.d();
                    C1058e4.y((C1058e4) w6.f17338s, str);
                }
                if (exc != null) {
                    StringWriter stringWriter = new StringWriter();
                    exc.printStackTrace(new PrintWriter(stringWriter));
                    String stringWriter2 = stringWriter.toString();
                    w6.d();
                    C1058e4.C((C1058e4) w6.f17338s, stringWriter2);
                    String name = exc.getClass().getName();
                    w6.d();
                    C1058e4.A((C1058e4) w6.f17338s, name);
                }
                C1090et etVar = f11479d;
                byte[] d6 = ((C1058e4) w6.b()).d();
                etVar.getClass();
                g gVar = new g(etVar, d6);
                gVar.f6454c = i6;
                if (i7 != -1) {
                    gVar.f6453b = i7;
                }
                gVar.i();
            }
        } catch (Exception unused) {
        }
    }
}
