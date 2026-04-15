// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import com.google.gson.GsonBuilder;
import java.lang.reflect.Type;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import com.bloodnbonesgaming.lib.BNBGamingLib;
import java.io.Reader;
import com.google.gson.JsonElement;
import java.io.File;
import com.google.gson.Gson;
import com.google.gson.JsonParser;

public class JsonHelper
{
    private static final JsonParser parser;
    private static final Gson gson;
    
    public static JsonElement readJson(final File file) {
        synchronized (JsonHelper.parser) {
            try (final BufferedReader reader = FileHelper.openReader(file)) {
                return JsonHelper.parser.parse((Reader)reader);
            }
            catch (final Exception e) {
                BNBGamingLib.libInstance.getLog().error("Failed to read Json file " + file.getName());
                e.printStackTrace();
                return null;
            }
        }
    }
    
    public static boolean writeJson(final JsonElement e, final File file) {
        return writeJson(e, file, JsonHelper.gson);
    }
    
    public static boolean writeJson(final JsonElement e, final File file, final Gson gson) {
        synchronized (gson) {
            try (final BufferedWriter writer = FileHelper.openWriter(file)) {
                writer.write(gson.toJson(e));
                return true;
            }
            catch (final Exception e2) {
                BNBGamingLib.libInstance.getLog().error("Failed to write Json file " + file.getName());
                e2.printStackTrace();
                return false;
            }
        }
    }
    
    public static JsonElement toJsonTree(final Object obj) {
        return toJsonTree(obj, JsonHelper.gson);
    }
    
    public static JsonElement toJsonTree(final Object obj, final Gson gson) {
        return gson.toJsonTree(obj);
    }
    
    public static boolean writeGson(final Object obj, final File file) {
        return writeGson(obj, file, JsonHelper.gson);
    }
    
    public static boolean writeGson(final Object obj, final File file, final Gson gson) {
        synchronized (gson) {
            try (final BufferedWriter writer = FileHelper.openWriter(file)) {
                writer.write(gson.toJson(obj));
                return true;
            }
            catch (final Exception e1) {
                BNBGamingLib.libInstance.getLog().error("Failed to write Json file " + file.getName());
                e1.printStackTrace();
                return false;
            }
        }
    }
    
    public static <T> T readGson(final Class<T> clazz, final File file) {
        return readGson(clazz, file, JsonHelper.gson, false);
    }
    
    public static <T> T readGson(final Class<T> clazz, final File file, final Gson gson) {
        return readGson(clazz, file, gson, false);
    }
    
    public static <T> T readGson(final Class<T> clazz, final File file, final boolean printStackTrace) {
        return readGson(clazz, file, JsonHelper.gson, printStackTrace);
    }
    
    public static <T> T readGson(final Class<T> clazz, final File file, final Gson gson, final boolean printStackTrace) {
        synchronized (gson) {
            try (final BufferedReader reader = FileHelper.openReader(file)) {
                return (T)gson.fromJson((Reader)reader, (Class)clazz);
            }
            catch (final Exception e) {
                BNBGamingLib.libInstance.getLog().error("Failed to read Json from file " + file.getName());
                if (printStackTrace) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }
    
    public static <T> T readGson(final Type type, final File file) {
        return readGson(type, file, JsonHelper.gson, false);
    }
    
    public static <T> T readGson(final Type type, final File file, final boolean printStackTrace) {
        return readGson(type, file, JsonHelper.gson, printStackTrace);
    }
    
    public static <T> T readGson(final Type type, final File file, final Gson gson) {
        return readGson(type, file, gson, false);
    }
    
    public static <T> T readGson(final Type type, final File file, final Gson gson, final boolean printStackTrace) {
        synchronized (gson) {
            try (final BufferedReader reader = FileHelper.openReader(file)) {
                return (T)gson.fromJson((Reader)reader, type);
            }
            catch (final Exception e) {
                BNBGamingLib.libInstance.getLog().error("Failed to read Json from file " + file.getName());
                if (printStackTrace) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }
    
    static {
        parser = new JsonParser();
        gson = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    }
}
