package io.flutter.plugins.sharedpreferences;

import android.support.v4.media.session.b;
import java.util.List;
import n5.e;
import n5.h;

public final class StringListResult {
    public static final Companion Companion = new Companion((e) null);
    private final String jsonEncodedValue;
    private final StringListLookupResultType type;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final StringListResult fromList(List<? extends Object> list) {
            h.e("pigeonVar_list", list);
            Object obj = list.get(1);
            h.c("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.StringListLookupResultType", obj);
            return new StringListResult((String) list.get(0), (StringListLookupResultType) obj);
        }

        private Companion() {
        }
    }

    public StringListResult(String str, StringListLookupResultType stringListLookupResultType) {
        h.e("type", stringListLookupResultType);
        this.jsonEncodedValue = str;
        this.type = stringListLookupResultType;
    }

    public static /* synthetic */ StringListResult copy$default(StringListResult stringListResult, String str, StringListLookupResultType stringListLookupResultType, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = stringListResult.jsonEncodedValue;
        }
        if ((i6 & 2) != 0) {
            stringListLookupResultType = stringListResult.type;
        }
        return stringListResult.copy(str, stringListLookupResultType);
    }

    public final String component1() {
        return this.jsonEncodedValue;
    }

    public final StringListLookupResultType component2() {
        return this.type;
    }

    public final StringListResult copy(String str, StringListLookupResultType stringListLookupResultType) {
        h.e("type", stringListLookupResultType);
        return new StringListResult(str, stringListLookupResultType);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof StringListResult)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesAsyncPigeonUtils.INSTANCE.deepEquals(toList(), ((StringListResult) obj).toList());
    }

    public final String getJsonEncodedValue() {
        return this.jsonEncodedValue;
    }

    public final StringListLookupResultType getType() {
        return this.type;
    }

    public int hashCode() {
        return toList().hashCode();
    }

    public final List<Object> toList() {
        return b.z(this.jsonEncodedValue, this.type);
    }

    public String toString() {
        String str = this.jsonEncodedValue;
        StringListLookupResultType stringListLookupResultType = this.type;
        return "StringListResult(jsonEncodedValue=" + str + ", type=" + stringListLookupResultType + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StringListResult(String str, StringListLookupResultType stringListLookupResultType, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : str, stringListLookupResultType);
    }
}
