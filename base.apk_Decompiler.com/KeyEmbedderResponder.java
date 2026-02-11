package io.flutter.embedding.android;

import android.view.KeyEvent;
import io.flutter.Log;
import io.flutter.embedding.android.KeyData;
import io.flutter.embedding.android.KeyboardManager;
import io.flutter.embedding.android.KeyboardMap;
import io.flutter.plugin.common.BinaryMessenger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class KeyEmbedderResponder implements KeyboardManager.Responder {
    private static final String TAG = "KeyEmbedderResponder";
    private final KeyboardManager.CharacterCombiner characterCombiner = new KeyboardManager.CharacterCombiner();
    private final BinaryMessenger messenger;
    private final HashMap<Long, Long> pressingRecords = new HashMap<>();
    private final HashMap<Long, KeyboardMap.TogglingGoal> togglingGoals = new HashMap<>();

    /* renamed from: io.flutter.embedding.android.KeyEmbedderResponder$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$embedding$android$KeyData$Type;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                io.flutter.embedding.android.KeyData$Type[] r0 = io.flutter.embedding.android.KeyData.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$flutter$embedding$android$KeyData$Type = r0
                io.flutter.embedding.android.KeyData$Type r1 = io.flutter.embedding.android.KeyData.Type.kDown     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$flutter$embedding$android$KeyData$Type     // Catch:{ NoSuchFieldError -> 0x001d }
                io.flutter.embedding.android.KeyData$Type r1 = io.flutter.embedding.android.KeyData.Type.kUp     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$io$flutter$embedding$android$KeyData$Type     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.flutter.embedding.android.KeyData$Type r1 = io.flutter.embedding.android.KeyData.Type.kRepeat     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.android.KeyEmbedderResponder.AnonymousClass1.<clinit>():void");
        }
    }

    public KeyEmbedderResponder(BinaryMessenger binaryMessenger) {
        this.messenger = binaryMessenger;
        for (KeyboardMap.TogglingGoal togglingGoal : KeyboardMap.getTogglingGoals()) {
            this.togglingGoals.put(Long.valueOf(togglingGoal.logicalKey), togglingGoal);
        }
    }

    private static KeyData.Type getEventType(KeyEvent keyEvent) {
        boolean z3;
        if (keyEvent.getRepeatCount() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int action = keyEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                return KeyData.Type.kUp;
            }
            throw new AssertionError("Unexpected event type");
        } else if (z3) {
            return KeyData.Type.kRepeat;
        } else {
            return KeyData.Type.kDown;
        }
    }

    private Long getLogicalKey(KeyEvent keyEvent) {
        Long l5 = KeyboardMap.keyCodeToLogical.get(Long.valueOf((long) keyEvent.getKeyCode()));
        if (l5 != null) {
            return l5;
        }
        return Long.valueOf(keyOfPlane((long) keyEvent.getKeyCode(), KeyboardMap.kAndroidPlane));
    }

    private Long getPhysicalKey(KeyEvent keyEvent) {
        long scanCode = (long) keyEvent.getScanCode();
        if (scanCode == 0) {
            return Long.valueOf(keyOfPlane((long) keyEvent.getKeyCode(), KeyboardMap.kAndroidPlane));
        }
        Long l5 = KeyboardMap.scanCodeToPhysical.get(Long.valueOf(scanCode));
        if (l5 != null) {
            return l5;
        }
        return Long.valueOf(keyOfPlane((long) keyEvent.getScanCode(), KeyboardMap.kAndroidPlane));
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x013e A[LOOP:2: B:68:0x0138->B:70:0x013e, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean handleEventImpl(android.view.KeyEvent r16, io.flutter.embedding.android.KeyboardManager.Responder.OnKeyEventHandledCallback r17) {
        /*
            r15 = this;
            int r0 = r16.getScanCode()
            r9 = 0
            if (r0 != 0) goto L_0x000e
            int r0 = r16.getKeyCode()
            if (r0 != 0) goto L_0x000e
            return r9
        L_0x000e:
            java.lang.Long r10 = r15.getPhysicalKey(r16)
            java.lang.Long r11 = r15.getLogicalKey(r16)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            io.flutter.embedding.android.KeyboardMap$PressingGoal[] r12 = io.flutter.embedding.android.KeyboardMap.pressingGoals
            int r13 = r12.length
            r14 = r9
        L_0x001f:
            r6 = 1
            if (r14 >= r13) goto L_0x0041
            r1 = r12[r14]
            int r0 = r16.getMetaState()
            int r2 = r1.mask
            r0 = r0 & r2
            if (r0 == 0) goto L_0x002f
            r2 = r6
            goto L_0x0030
        L_0x002f:
            r2 = r9
        L_0x0030:
            long r3 = r11.longValue()
            long r5 = r10.longValue()
            r0 = r15
            r7 = r16
            r0.synchronizePressingKey(r1, r2, r3, r5, r7, r8)
            int r14 = r14 + 1
            goto L_0x001f
        L_0x0041:
            java.util.HashMap<java.lang.Long, io.flutter.embedding.android.KeyboardMap$TogglingGoal> r1 = r15.togglingGoals
            java.util.Collection r1 = r1.values()
            java.util.Iterator r7 = r1.iterator()
        L_0x004b:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L_0x006e
            java.lang.Object r1 = r7.next()
            io.flutter.embedding.android.KeyboardMap$TogglingGoal r1 = (io.flutter.embedding.android.KeyboardMap.TogglingGoal) r1
            int r2 = r16.getMetaState()
            int r3 = r1.mask
            r2 = r2 & r3
            if (r2 == 0) goto L_0x0062
            r2 = r6
            goto L_0x0063
        L_0x0062:
            r2 = r9
        L_0x0063:
            long r3 = r11.longValue()
            r0 = r15
            r5 = r16
            r0.synchronizeTogglingKey(r1, r2, r3, r5)
            goto L_0x004b
        L_0x006e:
            int r1 = r16.getAction()
            if (r1 == 0) goto L_0x0079
            if (r1 == r6) goto L_0x0077
            return r9
        L_0x0077:
            r7 = r9
            goto L_0x007a
        L_0x0079:
            r7 = r6
        L_0x007a:
            java.util.HashMap<java.lang.Long, java.lang.Long> r1 = r15.pressingRecords
            java.lang.Object r1 = r1.get(r10)
            r2 = r1
            java.lang.Long r2 = (java.lang.Long) r2
            r12 = 0
            if (r7 == 0) goto L_0x00c0
            if (r2 != 0) goto L_0x008c
            io.flutter.embedding.android.KeyData$Type r1 = io.flutter.embedding.android.KeyData.Type.kDown
        L_0x008a:
            r3 = r10
            goto L_0x00a1
        L_0x008c:
            int r1 = r16.getRepeatCount()
            if (r1 <= 0) goto L_0x0095
            io.flutter.embedding.android.KeyData$Type r1 = io.flutter.embedding.android.KeyData.Type.kRepeat
            goto L_0x008a
        L_0x0095:
            r1 = 0
            long r4 = r16.getEventTime()
            r0 = r15
            r3 = r10
            r0.synthesizeEvent(r1, r2, r3, r4)
            io.flutter.embedding.android.KeyData$Type r1 = io.flutter.embedding.android.KeyData.Type.kDown
        L_0x00a1:
            io.flutter.embedding.android.KeyboardManager$CharacterCombiner r2 = r15.characterCombiner
            int r4 = r16.getUnicodeChar()
            java.lang.Character r2 = r2.applyCombiningCharacterToBaseCharacter(r4)
            char r2 = r2.charValue()
            if (r2 == 0) goto L_0x00c6
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = ""
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            goto L_0x00c7
        L_0x00c0:
            r3 = r10
            if (r2 != 0) goto L_0x00c4
            return r9
        L_0x00c4:
            io.flutter.embedding.android.KeyData$Type r1 = io.flutter.embedding.android.KeyData.Type.kUp
        L_0x00c6:
            r2 = r12
        L_0x00c7:
            io.flutter.embedding.android.KeyData$Type r4 = io.flutter.embedding.android.KeyData.Type.kRepeat
            if (r1 == r4) goto L_0x00d1
            if (r7 == 0) goto L_0x00ce
            r12 = r11
        L_0x00ce:
            r15.updatePressingState(r3, r12)
        L_0x00d1:
            io.flutter.embedding.android.KeyData$Type r4 = io.flutter.embedding.android.KeyData.Type.kDown
            if (r1 != r4) goto L_0x00e4
            java.util.HashMap<java.lang.Long, io.flutter.embedding.android.KeyboardMap$TogglingGoal> r4 = r15.togglingGoals
            java.lang.Object r4 = r4.get(r11)
            io.flutter.embedding.android.KeyboardMap$TogglingGoal r4 = (io.flutter.embedding.android.KeyboardMap.TogglingGoal) r4
            if (r4 == 0) goto L_0x00e4
            boolean r5 = r4.enabled
            r5 = r5 ^ r6
            r4.enabled = r5
        L_0x00e4:
            io.flutter.embedding.android.KeyData r4 = new io.flutter.embedding.android.KeyData
            r4.<init>()
            int r5 = r16.getSource()
            r7 = 513(0x201, float:7.19E-43)
            if (r5 == r7) goto L_0x0113
            r7 = 1025(0x401, float:1.436E-42)
            if (r5 == r7) goto L_0x010e
            r7 = 16777232(0x1000010, float:2.3509932E-38)
            if (r5 == r7) goto L_0x0109
            r7 = 33554433(0x2000001, float:9.403956E-38)
            if (r5 == r7) goto L_0x0104
            io.flutter.embedding.android.KeyData$DeviceType r5 = io.flutter.embedding.android.KeyData.DeviceType.kKeyboard
            r4.deviceType = r5
            goto L_0x0117
        L_0x0104:
            io.flutter.embedding.android.KeyData$DeviceType r5 = io.flutter.embedding.android.KeyData.DeviceType.kHdmi
            r4.deviceType = r5
            goto L_0x0117
        L_0x0109:
            io.flutter.embedding.android.KeyData$DeviceType r5 = io.flutter.embedding.android.KeyData.DeviceType.kJoystick
            r4.deviceType = r5
            goto L_0x0117
        L_0x010e:
            io.flutter.embedding.android.KeyData$DeviceType r5 = io.flutter.embedding.android.KeyData.DeviceType.kGamepad
            r4.deviceType = r5
            goto L_0x0117
        L_0x0113:
            io.flutter.embedding.android.KeyData$DeviceType r5 = io.flutter.embedding.android.KeyData.DeviceType.kDirectionalPad
            r4.deviceType = r5
        L_0x0117:
            long r12 = r16.getEventTime()
            r4.timestamp = r12
            r4.type = r1
            long r10 = r11.longValue()
            r4.logicalKey = r10
            long r10 = r3.longValue()
            r4.physicalKey = r10
            r4.character = r2
            r4.synthesized = r9
            r1 = r17
            r15.sendKeyEvent(r4, r1)
            java.util.Iterator r1 = r8.iterator()
        L_0x0138:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0148
            java.lang.Object r2 = r1.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L_0x0138
        L_0x0148:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.android.KeyEmbedderResponder.handleEventImpl(android.view.KeyEvent, io.flutter.embedding.android.KeyboardManager$Responder$OnKeyEventHandledCallback):boolean");
    }

    private static long keyOfPlane(long j, long j5) {
        return (j & KeyboardMap.kValueMask) | j5;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendKeyEvent$2(KeyboardManager.Responder.OnKeyEventHandledCallback onKeyEventHandledCallback, ByteBuffer byteBuffer) {
        boolean z3;
        Boolean bool = Boolean.FALSE;
        if (byteBuffer != null) {
            byteBuffer.rewind();
            if (byteBuffer.capacity() != 0) {
                if (byteBuffer.get() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                bool = Boolean.valueOf(z3);
            }
        } else {
            Log.w(TAG, "A null reply was received when sending a key event to the framework.");
        }
        onKeyEventHandledCallback.onKeyEventHandled(bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$synchronizePressingKey$0(KeyboardMap.KeyPair keyPair, long j, KeyEvent keyEvent) {
        synthesizeEvent(false, Long.valueOf(keyPair.logicalKey), Long.valueOf(j), keyEvent.getEventTime());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$synchronizePressingKey$1(KeyboardMap.KeyPair keyPair, long j, KeyEvent keyEvent) {
        synthesizeEvent(false, Long.valueOf(keyPair.logicalKey), Long.valueOf(j), keyEvent.getEventTime());
    }

    private void sendKeyEvent(KeyData keyData, KeyboardManager.Responder.OnKeyEventHandledCallback onKeyEventHandledCallback) {
        a aVar;
        if (onKeyEventHandledCallback == null) {
            aVar = null;
        } else {
            aVar = new a(onKeyEventHandledCallback);
        }
        this.messenger.send(KeyData.CHANNEL, keyData.toBytes(), aVar);
    }

    private void synthesizeEvent(boolean z3, Long l5, Long l6, long j) {
        KeyData.Type type;
        KeyData keyData = new KeyData();
        keyData.timestamp = j;
        if (z3) {
            type = KeyData.Type.kDown;
        } else {
            type = KeyData.Type.kUp;
        }
        keyData.type = type;
        keyData.logicalKey = l5.longValue();
        keyData.physicalKey = l6.longValue();
        keyData.character = null;
        keyData.synthesized = true;
        keyData.deviceType = KeyData.DeviceType.kKeyboard;
        if (!(l6.longValue() == 0 || l5.longValue() == 0)) {
            if (!z3) {
                l5 = null;
            }
            updatePressingState(l6, l5);
        }
        sendKeyEvent(keyData, (KeyboardManager.Responder.OnKeyEventHandledCallback) null);
    }

    public Map<Long, Long> getPressedState() {
        return Collections.unmodifiableMap(this.pressingRecords);
    }

    public void handleEvent(KeyEvent keyEvent, KeyboardManager.Responder.OnKeyEventHandledCallback onKeyEventHandledCallback) {
        if (!handleEventImpl(keyEvent, onKeyEventHandledCallback)) {
            synthesizeEvent(true, 0L, 0L, 0);
            onKeyEventHandledCallback.onKeyEventHandled(true);
        }
    }

    public void synchronizePressingKey(KeyboardMap.PressingGoal pressingGoal, boolean z3, long j, long j5, KeyEvent keyEvent, ArrayList<Runnable> arrayList) {
        KeyboardMap.PressingGoal pressingGoal2 = pressingGoal;
        ArrayList<Runnable> arrayList2 = arrayList;
        KeyboardMap.KeyPair[] keyPairArr = pressingGoal2.keys;
        boolean[] zArr = new boolean[keyPairArr.length];
        Boolean[] boolArr = new Boolean[keyPairArr.length];
        int i6 = 0;
        boolean z6 = false;
        while (true) {
            KeyboardMap.KeyPair[] keyPairArr2 = pressingGoal2.keys;
            boolean z7 = true;
            if (i6 >= keyPairArr2.length) {
                break;
            }
            KeyboardMap.KeyPair keyPair = keyPairArr2[i6];
            boolean containsKey = this.pressingRecords.containsKey(Long.valueOf(keyPair.physicalKey));
            zArr[i6] = containsKey;
            if (keyPair.logicalKey == j) {
                int i7 = AnonymousClass1.$SwitchMap$io$flutter$embedding$android$KeyData$Type[getEventType(keyEvent).ordinal()];
                if (i7 != 1) {
                    if (i7 == 2) {
                        boolArr[i6] = Boolean.valueOf(zArr[i6]);
                    } else if (i7 == 3) {
                        if (!z3) {
                            arrayList2.add(new b(this, keyPair, j5, keyEvent, 1));
                        }
                        boolArr[i6] = Boolean.valueOf(zArr[i6]);
                    }
                    i6++;
                } else {
                    boolArr[i6] = Boolean.FALSE;
                    if (!z3) {
                        arrayList2.add(new b(this, keyPair, j5, keyEvent, 0));
                    }
                }
            } else if (!z6 && !containsKey) {
                z7 = false;
            }
            z6 = z7;
            i6++;
        }
        if (z3) {
            for (int i8 = 0; i8 < pressingGoal2.keys.length; i8++) {
                if (boolArr[i8] == null) {
                    if (z6) {
                        boolArr[i8] = Boolean.valueOf(zArr[i8]);
                    } else {
                        boolArr[i8] = Boolean.TRUE;
                        z6 = true;
                    }
                }
            }
            if (!z6) {
                boolArr[0] = Boolean.TRUE;
            }
        } else {
            for (int i9 = 0; i9 < pressingGoal2.keys.length; i9++) {
                if (boolArr[i9] == null) {
                    boolArr[i9] = Boolean.FALSE;
                }
            }
        }
        for (int i10 = 0; i10 < pressingGoal2.keys.length; i10++) {
            if (zArr[i10] != boolArr[i10].booleanValue()) {
                KeyboardMap.KeyPair keyPair2 = pressingGoal2.keys[i10];
                synthesizeEvent(boolArr[i10].booleanValue(), Long.valueOf(keyPair2.logicalKey), Long.valueOf(keyPair2.physicalKey), keyEvent.getEventTime());
            }
        }
    }

    public void synchronizeTogglingKey(KeyboardMap.TogglingGoal togglingGoal, boolean z3, long j, KeyEvent keyEvent) {
        if (togglingGoal.logicalKey != j && togglingGoal.enabled != z3) {
            boolean containsKey = this.pressingRecords.containsKey(Long.valueOf(togglingGoal.physicalKey));
            boolean z6 = !containsKey;
            if (!containsKey) {
                togglingGoal.enabled = !togglingGoal.enabled;
            }
            synthesizeEvent(z6, Long.valueOf(togglingGoal.logicalKey), Long.valueOf(togglingGoal.physicalKey), keyEvent.getEventTime());
            if (containsKey) {
                togglingGoal.enabled = !togglingGoal.enabled;
            }
            synthesizeEvent(containsKey, Long.valueOf(togglingGoal.logicalKey), Long.valueOf(togglingGoal.physicalKey), keyEvent.getEventTime());
        }
    }

    public void updatePressingState(Long l5, Long l6) {
        if (l6 != null) {
            if (this.pressingRecords.put(l5, l6) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (this.pressingRecords.remove(l5) == null) {
            throw new AssertionError("The key was empty");
        }
    }
}
