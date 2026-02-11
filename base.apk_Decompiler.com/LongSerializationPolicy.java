package com.google.gson;

public enum LongSerializationPolicy {
    DEFAULT {
        public JsonElement serialize(Long l5) {
            if (l5 == null) {
                return JsonNull.INSTANCE;
            }
            return new JsonPrimitive((Number) l5);
        }
    },
    STRING {
        public JsonElement serialize(Long l5) {
            if (l5 == null) {
                return JsonNull.INSTANCE;
            }
            return new JsonPrimitive(l5.toString());
        }
    };

    public abstract JsonElement serialize(Long l5);
}
