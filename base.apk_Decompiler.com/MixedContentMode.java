package io.flutter.plugins.webviewflutter;

import f5.C2280a;
import n5.e;
import o2.C2502a;

public enum MixedContentMode {
    ALWAYS_ALLOW(0),
    COMPATIBILITY_MODE(1),
    NEVER_ALLOW(2);
    
    public static final Companion Companion = null;
    private final int raw;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final MixedContentMode ofRaw(int i6) {
            for (MixedContentMode mixedContentMode : MixedContentMode.values()) {
                if (mixedContentMode.getRaw() == i6) {
                    return mixedContentMode;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    static {
        MixedContentMode[] $values;
        $ENTRIES = C2502a.d($values);
        Companion = new Companion((e) null);
    }

    private MixedContentMode(int i6) {
        this.raw = i6;
    }

    public static C2280a getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }
}
