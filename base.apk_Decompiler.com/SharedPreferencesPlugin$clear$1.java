package io.flutter.plugins.sharedpreferences;

import T.C0410i;
import W.b;
import Y4.l;
import a.C0491a;
import android.content.Context;
import c5.C0686c;
import d5.a;
import e5.C2252e;
import e5.C2254g;
import java.util.List;
import m5.p;
import n5.h;
import w4.C2801C;
import x5.C2929t;

@C2252e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$1", f = "SharedPreferencesPlugin.kt", l = {134}, m = "invokeSuspend")
public final class SharedPreferencesPlugin$clear$1 extends C2254g implements p {
    final /* synthetic */ List<String> $allowList;
    int label;
    final /* synthetic */ SharedPreferencesPlugin this$0;

    @C2252e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$1$1", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend")
    /* renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends C2254g implements p {
        /* synthetic */ Object L$0;
        int label;

        public final C0686c create(Object obj, C0686c cVar) {
            AnonymousClass1 r02 = new AnonymousClass1(list, cVar);
            r02.L$0 = obj;
            return r02;
        }

        public final Object invoke(b bVar, C0686c cVar) {
            return ((AnonymousClass1) create(bVar, cVar)).invokeSuspend(l.f6971a);
        }

        public final Object invokeSuspend(Object obj) {
            a aVar = a.f19221r;
            if (this.label == 0) {
                C2801C.A(obj);
                b bVar = (b) this.L$0;
                List<String> list = list;
                if (list != null) {
                    for (String d6 : list) {
                        bVar.d(C0491a.d(d6));
                    }
                } else {
                    bVar.b();
                    bVar.f6209a.clear();
                }
                return l.f6971a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin$clear$1(SharedPreferencesPlugin sharedPreferencesPlugin, List<String> list, C0686c cVar) {
        super(2, cVar);
        this.this$0 = sharedPreferencesPlugin;
        this.$allowList = list;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new SharedPreferencesPlugin$clear$1(this.this$0, this.$allowList, cVar);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.label;
        if (i6 == 0) {
            C2801C.A(obj);
            Context access$getContext$p = this.this$0.context;
            if (access$getContext$p != null) {
                C0410i sharedPreferencesDataStore = SharedPreferencesPluginKt.getSharedPreferencesDataStore(access$getContext$p);
                final List<String> list = this.$allowList;
                AnonymousClass1 r32 = new AnonymousClass1((C0686c) null);
                this.label = 1;
                Object p6 = android.support.v4.media.session.b.p(sharedPreferencesDataStore, r32, this);
                if (p6 == aVar) {
                    return aVar;
                }
                return p6;
            }
            h.i("context");
            throw null;
        } else if (i6 == 1) {
            C2801C.A(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(C2929t tVar, C0686c cVar) {
        return ((SharedPreferencesPlugin$clear$1) create(tVar, cVar)).invokeSuspend(l.f6971a);
    }
}
