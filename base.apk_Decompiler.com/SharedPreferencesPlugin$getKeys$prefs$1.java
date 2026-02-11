package io.flutter.plugins.sharedpreferences;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2252e;
import e5.C2254g;
import java.util.List;
import m5.p;
import w4.C2801C;
import x5.C2929t;

@C2252e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getKeys$prefs$1", f = "SharedPreferencesPlugin.kt", l = {248}, m = "invokeSuspend")
public final class SharedPreferencesPlugin$getKeys$prefs$1 extends C2254g implements p {
    final /* synthetic */ List<String> $allowList;
    int label;
    final /* synthetic */ SharedPreferencesPlugin this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin$getKeys$prefs$1(SharedPreferencesPlugin sharedPreferencesPlugin, List<String> list, C0686c cVar) {
        super(2, cVar);
        this.this$0 = sharedPreferencesPlugin;
        this.$allowList = list;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new SharedPreferencesPlugin$getKeys$prefs$1(this.this$0, this.$allowList, cVar);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.label;
        if (i6 == 0) {
            C2801C.A(obj);
            SharedPreferencesPlugin sharedPreferencesPlugin = this.this$0;
            List<String> list = this.$allowList;
            this.label = 1;
            Object access$getPrefs = sharedPreferencesPlugin.getPrefs(list, this);
            if (access$getPrefs == aVar) {
                return aVar;
            }
            return access$getPrefs;
        } else if (i6 == 1) {
            C2801C.A(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(C2929t tVar, C0686c cVar) {
        return ((SharedPreferencesPlugin$getKeys$prefs$1) create(tVar, cVar)).invokeSuspend(l.f6971a);
    }
}
