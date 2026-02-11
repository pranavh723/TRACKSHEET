package io.flutter.plugins.sharedpreferences;

import W.b;
import W.f;
import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2252e;
import e5.C2254g;
import m5.p;
import w4.C2801C;

@C2252e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$dataStoreSetString$2", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend")
public final class SharedPreferencesPlugin$dataStoreSetString$2 extends C2254g implements p {
    final /* synthetic */ f $stringKey;
    final /* synthetic */ String $value;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin$dataStoreSetString$2(f fVar, String str, C0686c cVar) {
        super(2, cVar);
        this.$stringKey = fVar;
        this.$value = str;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        SharedPreferencesPlugin$dataStoreSetString$2 sharedPreferencesPlugin$dataStoreSetString$2 = new SharedPreferencesPlugin$dataStoreSetString$2(this.$stringKey, this.$value, cVar);
        sharedPreferencesPlugin$dataStoreSetString$2.L$0 = obj;
        return sharedPreferencesPlugin$dataStoreSetString$2;
    }

    public final Object invoke(b bVar, C0686c cVar) {
        return ((SharedPreferencesPlugin$dataStoreSetString$2) create(bVar, cVar)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        if (this.label == 0) {
            C2801C.A(obj);
            ((b) this.L$0).e(this.$stringKey, this.$value);
            return l.f6971a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
