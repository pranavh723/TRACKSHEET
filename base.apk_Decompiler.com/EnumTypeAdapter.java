package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.lang.Enum;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter<T> {
    static final TypeAdapterFactory FACTORY = new TypeAdapterFactory() {
        /* JADX WARNING: type inference failed for: r4v0, types: [com.google.gson.reflect.TypeToken<T>, com.google.gson.reflect.TypeToken] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson r3, com.google.gson.reflect.TypeToken<T> r4) {
            /*
                r2 = this;
                java.lang.Class r3 = r4.getRawType()
                java.lang.Class<java.lang.Enum> r4 = java.lang.Enum.class
                boolean r0 = r4.isAssignableFrom(r3)
                r1 = 0
                if (r0 == 0) goto L_0x0020
                if (r3 != r4) goto L_0x0010
                goto L_0x0020
            L_0x0010:
                boolean r4 = r3.isEnum()
                if (r4 != 0) goto L_0x001a
                java.lang.Class r3 = r3.getSuperclass()
            L_0x001a:
                com.google.gson.internal.bind.EnumTypeAdapter r4 = new com.google.gson.internal.bind.EnumTypeAdapter
                r4.<init>(r3)
                return r4
            L_0x0020:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.EnumTypeAdapter.AnonymousClass1.create(com.google.gson.Gson, com.google.gson.reflect.TypeToken):com.google.gson.TypeAdapter");
        }
    };
    private final Map<T, String> constantToName;
    private final Map<String, T> nameToConstant;
    private final Map<String, T> stringToConstant;

    private EnumTypeAdapter(Class<T> cls) {
        this.nameToConstant = new HashMap();
        this.stringToConstant = new HashMap();
        this.constantToName = new HashMap();
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            int i6 = 0;
            for (Field field : declaredFields) {
                if (field.isEnumConstant()) {
                    declaredFields[i6] = field;
                    i6++;
                }
            }
            Field[] fieldArr = (Field[]) Arrays.copyOf(declaredFields, i6);
            AccessibleObject.setAccessible(fieldArr, true);
            for (Field field2 : fieldArr) {
                Enum enumR = (Enum) field2.get((Object) null);
                String name = enumR.name();
                String str = enumR.toString();
                SerializedName serializedName = (SerializedName) field2.getAnnotation(SerializedName.class);
                if (serializedName != null) {
                    name = serializedName.value();
                    for (String put : serializedName.alternate()) {
                        this.nameToConstant.put(put, enumR);
                    }
                }
                this.nameToConstant.put(name, enumR);
                this.stringToConstant.put(str, enumR);
                this.constantToName.put(enumR, name);
            }
        } catch (IllegalAccessException e4) {
            throw new AssertionError(e4);
        }
    }

    public T read(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String nextString = jsonReader.nextString();
        T t4 = (Enum) this.nameToConstant.get(nextString);
        return t4 == null ? (Enum) this.stringToConstant.get(nextString) : t4;
    }

    public void write(JsonWriter jsonWriter, T t4) {
        jsonWriter.value(t4 == null ? null : this.constantToName.get(t4));
    }
}
