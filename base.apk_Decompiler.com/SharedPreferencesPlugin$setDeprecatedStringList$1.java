package io.flutter.plugins.sharedpreferences;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2252e;
import e5.C2254g;
import m5.p;
import w4.C2801C;
import x5.C2929t;

@C2252e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDeprecatedStringList$1", f = "SharedPreferencesPlugin.kt", l = {128}, m = "invokeSuspend")
public final class SharedPreferencesPlugin$setDeprecatedStringList$1 extends C2254g implements p {
    final /* synthetic */ String $key;
    final /* synthetic */ String $valueString;
    int label;
    final /* synthetic */ SharedPreferencesPlugin this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin$setDeprecatedStringList$1(SharedPreferencesPlugin sharedPreferencesPlugin, String str, String str2, C0686c cVar) {
        super(2, cVar);
        this.this$0 = sharedPreferencesPlugin;
        this.$key = str;
        this.$valueString = str2;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new SharedPreferencesPlugin$setDeprecatedStringList$1(this.this$0, this.$key, this.$valueString, cVar);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.label;
        if (i6 == 0) {
            C2801C.A(obj);
            SharedPreferencesPlugin sharedPreferencesPlugin = this.this$0;
            String str = this.$key;
            String str2 = this.$valueString;
            this.label = 1;
            if (sharedPreferencesPlugin.dataStoreSetString(str, str2, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return l.f6971a;
    }

    public final Object invoke(C2929t tVar, C0686c cVar) {
        return ((SharedPreferencesPlugin$setDeprecatedStringList$1) create(tVar, cVar)).invokeSuspend(l.f6971a);
    }
}
