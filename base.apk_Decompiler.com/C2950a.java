package z0;

import D0.a;
import n5.h;
import y0.C2938a;

/* renamed from: z0.a  reason: case insensitive filesystem */
public abstract class C2950a {

    /* renamed from: a  reason: collision with root package name */
    public final int f23142a;

    /* renamed from: b  reason: collision with root package name */
    public final int f23143b;

    public C2950a(int i6, int i7) {
        this.f23142a = i6;
        this.f23143b = i7;
    }

    public void a(a aVar) {
        h.e("connection", aVar);
        if (aVar instanceof C2938a) {
            b(((C2938a) aVar).f23116r);
            return;
        }
        throw new Error("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
    }

    public void b(E0.a aVar) {
        h.e("db", aVar);
        throw new Error("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }
}
