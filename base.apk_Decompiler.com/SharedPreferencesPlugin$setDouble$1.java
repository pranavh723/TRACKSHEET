package io.flutter.plugins.sharedpreferences;

import T.C0410i;
import W.b;
import W.f;
import Y4.l;
import android.content.Context;
import c5.C0686c;
import d5.a;
import e5.C2252e;
import e5.C2254g;
import io.flutter.plugins.firebase.analytics.Constants;
import m5.p;
import n5.h;
import w4.C2801C;
import x5.C2929t;

@C2252e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1", f = "SharedPreferencesPlugin.kt", l = {107}, m = "invokeSuspend")
public final class SharedPreferencesPlugin$setDouble$1 extends C2254g implements p {
    final /* synthetic */ String $key;
    final /* synthetic */ double $value;
    int label;
    final /* synthetic */ SharedPreferencesPlugin this$0;

    @C2252e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1$1", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend")
    /* renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends C2254g implements p {
        /* synthetic */ Object L$0;
        int label;

        public final C0686c create(Object obj, C0686c cVar) {
            AnonymousClass1 r02 = new AnonymousClass1(fVar, d6, cVar);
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
                ((b) this.L$0).e(fVar, new Double(d6));
                return l.f6971a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin$setDouble$1(String str, SharedPreferencesPlugin sharedPreferencesPlugin, double d6, C0686c cVar) {
        super(2, cVar);
        this.$key = str;
        this.this$0 = sharedPreferencesPlugin;
        this.$value = d6;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new SharedPreferencesPlugin$setDouble$1(this.$key, this.this$0, this.$value, cVar);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.label;
        if (i6 == 0) {
            C2801C.A(obj);
            String str = this.$key;
            h.e(Constants.NAME, str);
            final f fVar = new f(str);
            Context access$getContext$p = this.this$0.context;
            if (access$getContext$p != null) {
                C0410i sharedPreferencesDataStore = SharedPreferencesPluginKt.getSharedPreferencesDataStore(access$getContext$p);
                final double d6 = this.$value;
                AnonymousClass1 r42 = new AnonymousClass1((C0686c) null);
                this.label = 1;
                if (android.support.v4.media.session.b.p(sharedPreferencesDataStore, r42, this) == aVar) {
                    return aVar;
                }
            } else {
                h.i("context");
                throw null;
            }
        } else if (i6 == 1) {
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return l.f6971a;
    }

    public final Object invoke(C2929t tVar, C0686c cVar) {
        return ((SharedPreferencesPlugin$setDouble$1) create(tVar, cVar)).invokeSuspend(l.f6971a);
    }
}
