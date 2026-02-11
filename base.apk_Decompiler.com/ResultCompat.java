package io.flutter.plugins.webviewflutter;

import Y4.i;
import Y4.l;
import n5.e;
import n5.h;
import n5.s;

public final class ResultCompat<T> {
    public static final Companion Companion = new Companion((e) null);
    private final Throwable exception;
    private final boolean isFailure;
    private final boolean isSuccess;
    private final Object result;
    private final T value;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        /* access modifiers changed from: private */
        public static final l asCompatCallback$lambda$0(m5.l lVar, i iVar) {
            lVar.d(new ResultCompat(iVar.f6966r));
            return l.f6971a;
        }

        public final <T> m5.l asCompatCallback(m5.l lVar) {
            h.e("result", lVar);
            return new k(2, lVar);
        }

        public final <T> void success(T t4, Object obj) {
            h.e("callback", obj);
            s.b(1, obj);
            ((m5.l) obj).d(new i(t4));
        }

        private Companion() {
        }
    }

    public ResultCompat(Object obj) {
        Object obj2;
        this.result = obj;
        boolean z3 = obj instanceof Y4.h;
        if (z3) {
            obj2 = null;
        } else {
            obj2 = obj;
        }
        this.value = obj2;
        this.exception = i.a(obj);
        this.isSuccess = !z3;
        this.isFailure = z3;
    }

    public static final <T> m5.l asCompatCallback(m5.l lVar) {
        return Companion.asCompatCallback(lVar);
    }

    public static final <T> void success(T t4, Object obj) {
        Companion.success(t4, obj);
    }

    public final Throwable exceptionOrNull() {
        return this.exception;
    }

    public final T getOrNull() {
        return this.value;
    }

    /* renamed from: getResult-d1pmJ48  reason: not valid java name */
    public final Object m47getResultd1pmJ48() {
        return this.result;
    }

    public final boolean isFailure() {
        return this.isFailure;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }
}
