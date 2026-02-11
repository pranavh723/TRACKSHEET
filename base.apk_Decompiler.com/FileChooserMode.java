package io.flutter.plugins.webviewflutter;

import f5.C2280a;
import n5.e;
import o2.C2502a;

public enum FileChooserMode {
    OPEN(0),
    OPEN_MULTIPLE(1),
    SAVE(2),
    UNKNOWN(3);
    
    public static final Companion Companion = null;
    private final int raw;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final FileChooserMode ofRaw(int i6) {
            for (FileChooserMode fileChooserMode : FileChooserMode.values()) {
                if (fileChooserMode.getRaw() == i6) {
                    return fileChooserMode;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    static {
        FileChooserMode[] $values;
        $ENTRIES = C2502a.d($values);
        Companion = new Companion((e) null);
    }

    private FileChooserMode(int i6) {
        this.raw = i6;
    }

    public static C2280a getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }
}
