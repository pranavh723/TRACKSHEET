package io.flutter.plugins.sharedpreferences;

import f5.C2280a;
import n5.e;
import o2.C2502a;

public enum StringListLookupResultType {
    PLATFORM_ENCODED(0),
    JSON_ENCODED(1),
    UNEXPECTED_STRING(2);
    
    public static final Companion Companion = null;
    private final int raw;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final StringListLookupResultType ofRaw(int i6) {
            for (StringListLookupResultType stringListLookupResultType : StringListLookupResultType.values()) {
                if (stringListLookupResultType.getRaw() == i6) {
                    return stringListLookupResultType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    static {
        StringListLookupResultType[] $values;
        $ENTRIES = C2502a.d($values);
        Companion = new Companion((e) null);
    }

    private StringListLookupResultType(int i6) {
        this.raw = i6;
    }

    public static C2280a getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }
}
