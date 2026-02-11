package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class JsonStreamParser implements Iterator<JsonElement> {
    private final Object lock;
    private final JsonReader parser;

    public JsonStreamParser(String str) {
        this((Reader) new StringReader(str));
    }

    public boolean hasNext() {
        boolean z3;
        synchronized (this.lock) {
            try {
                if (this.parser.peek() != JsonToken.END_DOCUMENT) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } catch (MalformedJsonException e4) {
                throw new JsonSyntaxException((Throwable) e4);
            } catch (IOException e6) {
                throw new JsonIOException((Throwable) e6);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }

    public JsonStreamParser(Reader reader) {
        JsonReader jsonReader = new JsonReader(reader);
        this.parser = jsonReader;
        jsonReader.setStrictness(Strictness.LENIENT);
        this.lock = new Object();
    }

    public JsonElement next() {
        if (hasNext()) {
            try {
                return Streams.parse(this.parser);
            } catch (StackOverflowError e4) {
                throw new JsonParseException("Failed parsing JSON source to Json", e4);
            } catch (OutOfMemoryError e6) {
                throw new JsonParseException("Failed parsing JSON source to Json", e6);
            }
        } else {
            throw new NoSuchElementException();
        }
    }
}
