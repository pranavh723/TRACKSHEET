package v0;

import D0.b;
import E0.c;
import Y0.C0467j;
import android.content.Context;
import android.content.Intent;
import c5.C0691h;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import n5.h;

/* renamed from: v0.a  reason: case insensitive filesystem */
public final class C2731a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f21992a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21993b;

    /* renamed from: c  reason: collision with root package name */
    public final c f21994c;

    /* renamed from: d  reason: collision with root package name */
    public final C0467j f21995d;

    /* renamed from: e  reason: collision with root package name */
    public final List f21996e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f21997f;

    /* renamed from: g  reason: collision with root package name */
    public final x f21998g;

    /* renamed from: h  reason: collision with root package name */
    public final Executor f21999h;

    /* renamed from: i  reason: collision with root package name */
    public final Executor f22000i;
    public final Intent j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f22001k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f22002l;

    /* renamed from: m  reason: collision with root package name */
    public final Set f22003m;

    /* renamed from: n  reason: collision with root package name */
    public final String f22004n;

    /* renamed from: o  reason: collision with root package name */
    public final File f22005o;

    /* renamed from: p  reason: collision with root package name */
    public final Callable f22006p;

    /* renamed from: q  reason: collision with root package name */
    public final List f22007q;

    /* renamed from: r  reason: collision with root package name */
    public final List f22008r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f22009s;

    /* renamed from: t  reason: collision with root package name */
    public final b f22010t;

    /* renamed from: u  reason: collision with root package name */
    public final C0691h f22011u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f22012v = true;

    public C2731a(Context context, String str, c cVar, C0467j jVar, List list, boolean z3, x xVar, Executor executor, Executor executor2, Intent intent, boolean z6, boolean z7, Set set, String str2, File file, Callable callable, List list2, List list3, boolean z8, b bVar, C0691h hVar) {
        List list4 = list2;
        List list5 = list3;
        h.e("context", context);
        h.e("migrationContainer", jVar);
        h.e("queryExecutor", executor);
        h.e("transactionExecutor", executor2);
        h.e("typeConverters", list4);
        h.e("autoMigrationSpecs", list5);
        this.f21992a = context;
        this.f21993b = str;
        this.f21994c = cVar;
        this.f21995d = jVar;
        this.f21996e = list;
        this.f21997f = z3;
        this.f21998g = xVar;
        this.f21999h = executor;
        this.f22000i = executor2;
        this.j = intent;
        this.f22001k = z6;
        this.f22002l = z7;
        this.f22003m = set;
        this.f22004n = str2;
        this.f22005o = file;
        this.f22006p = callable;
        this.f22007q = list4;
        this.f22008r = list5;
        this.f22009s = z8;
        this.f22010t = bVar;
        this.f22011u = hVar;
    }
}
