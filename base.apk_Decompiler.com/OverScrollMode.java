package io.flutter.plugins.webviewflutter;

import f5.C2280a;
import n5.e;
import o2.C2502a;

public enum OverScrollMode {
    ALWAYS(0),
    IF_CONTENT_SCROLLS(1),
    NEVER(2),
    UNKNOWN(3);
    
    public static final Companion Companion = null;
    private final int raw;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final OverScrollMode ofRaw(int i6) {
            for (OverScrollMode overScrollMode : OverScrollMode.values()) {
                if (overScrollMode.getRaw() == i6) {
                    return overScrollMode;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    static {
        OverScrollMode[] $values;
        $ENTRIES = C2502a.d($values);
        Companion = new Companion((e) null);
    }

    private OverScrollMode(int i6) {
        this.raw = i6;
    }

    public static C2280a getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }
}
