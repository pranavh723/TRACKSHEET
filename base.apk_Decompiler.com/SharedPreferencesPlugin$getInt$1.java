package io.flutter.plugins.sharedpreferences;

import A5.H;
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

@C2252e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getInt$1", f = "SharedPreferencesPlugin.kt", l = {160}, m = "invokeSuspend")
public final class SharedPreferencesPlugin$getInt$1 extends C2254g implements p {
    final /* synthetic */ String $key;
    final /* synthetic */ n5.p $value;
    Object L$0;
    int label;
    final /* synthetic */ SharedPreferencesPlugin this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin$getInt$1(String str, SharedPreferencesPlugin sharedPreferencesPlugin, n5.p pVar, C0686c cVar) {
        super(2, cVar);
        this.$key = str;
        this.this$0 = sharedPreferencesPlugin;
        this.$value = pVar;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new SharedPreferencesPlugin$getInt$1(this.$key, this.this$0, this.$value, cVar);
    }

    public final Object invokeSuspend(Object obj) {
        n5.p pVar;
        a aVar = a.f19221r;
        int i6 = this.label;
        if (i6 == 0) {
            C2801C.A(obj);
            String str = this.$key;
            h.e(Constants.NAME, str);
            f fVar = new f(str);
            Context access$getContext$p = this.this$0.context;
            if (access$getContext$p != null) {
                SharedPreferencesPlugin$getInt$1$invokeSuspend$$inlined$map$1 sharedPreferencesPlugin$getInt$1$invokeSuspend$$inlined$map$1 = new SharedPreferencesPlugin$getInt$1$invokeSuspend$$inlined$map$1(SharedPreferencesPluginKt.getSharedPreferencesDataStore(access$getContext$p).getData(), fVar);
                n5.p pVar2 = this.$value;
                this.L$0 = pVar2;
                this.label = 1;
                Object h6 = H.h(sharedPreferencesPlugin$getInt$1$invokeSuspend$$inlined$map$1, this);
                if (h6 == aVar) {
                    return aVar;
                }
                pVar = pVar2;
                obj = h6;
            } else {
                h.i("context");
                throw null;
            }
        } else if (i6 == 1) {
            pVar = (n5.p) this.L$0;
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pVar.f20840r = obj;
        return l.f6971a;
    }

    public final Object invoke(C2929t tVar, C0686c cVar) {
        return ((SharedPreferencesPlugin$getInt$1) create(tVar, cVar)).invokeSuspend(l.f6971a);
    }
}
