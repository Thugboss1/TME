// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import com.google.gson.Gson;
import kotlin.io.CloseableKt;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import kotlin.text.Charsets;
import java.io.Reader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.Writer;
import java.io.InputStream;
import java.io.Closeable;
import kotlin.TypeCastException;
import com.google.gson.GsonBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Unit;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import java.io.File;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ1\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00100\u0013R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018" }, d2 = { "Lnet/ndrei/teslacorelib/config/ModConfigHandler;", "", "modId", "", "modClass", "Ljava/lang/Class;", "logger", "Lorg/apache/logging/log4j/Logger;", "modConfigurationDirectory", "Ljava/io/File;", "modVersion", "(Ljava/lang/String;Ljava/lang/Class;Lorg/apache/logging/log4j/Logger;Ljava/io/File;Ljava/lang/String;)V", "configFolder", "getConfigFolder", "()Ljava/io/File;", "readExtraRecipesFile", "", "fileName", "callback", "Lkotlin/Function1;", "Lcom/google/gson/JsonObject;", "Lkotlin/ParameterName;", "name", "json", "tesla-core-lib" })
public final class ModConfigHandler
{
    @NotNull
    private final File configFolder;
    private final String modId;
    private final Class<?> modClass;
    private final Logger logger;
    private final String modVersion;
    
    @NotNull
    public final File getConfigFolder() {
        return this.configFolder;
    }
    
    public final void readExtraRecipesFile(@NotNull final String fileName, @NotNull final Function1<? super JsonObject, Unit> callback) {
        Intrinsics.checkParameterIsNotNull((Object)fileName, "fileName");
        Intrinsics.checkParameterIsNotNull((Object)callback, "callback");
        final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
        final File config = new File(this.configFolder, fileName + "-base.json");
        if (config.exists()) {
            final String property = System.getProperty("teslaDev", "false");
            Intrinsics.checkExpressionValueIsNotNull((Object)property, "System.getProperty(\"teslaDev\", \"false\")");
            final String s2 = property;
            if (s2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            final String lowerCase = s2.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull((Object)lowerCase, "(this as java.lang.String).toLowerCase()");
            if (Intrinsics.areEqual((Object)lowerCase, (Object)"true")) {
                config.delete();
            }
        }
        if (!config.exists()) {
            final InputStream stream = this.modClass.getResourceAsStream("/assets/" + this.modId + "/extra-recipes/" + fileName + ".json");
            if (stream == null) {
                this.logger.error("Could not locate extra recipes base resource file: '" + fileName + ".json'.");
            }
            else {
                final Closeable closeable = stream;
                Throwable t = null;
                try {
                    final InputStream s = (InputStream)closeable;
                    if (config.createNewFile()) {
                        final BufferedWriter writer = new BufferedWriter(new FileWriter(config, false));
                        final Closeable closeable2 = writer;
                        Throwable t2 = null;
                        try {
                            final BufferedWriter outs = (BufferedWriter)closeable2;
                            final Reader reader = new InputStreamReader(s, Charsets.UTF_8);
                            final int n = 8192;
                            final Closeable closeable3 = (reader instanceof BufferedReader) ? reader : new BufferedReader(reader, n);
                            Throwable t3 = null;
                            try {
                                final BufferedReader ins = (BufferedReader)closeable3;
                                for (String line = ins.readLine(); line != null; line = ins.readLine()) {
                                    outs.write(line + "\n");
                                }
                                final Unit instance = Unit.INSTANCE;
                            }
                            catch (final Throwable t4) {
                                t3 = t4;
                                throw t4;
                            }
                            finally {
                                CloseableKt.closeFinally(closeable3, t3);
                            }
                            final Unit instance2 = Unit.INSTANCE;
                        }
                        catch (final Throwable t5) {
                            t2 = t5;
                            throw t5;
                        }
                        finally {
                            CloseableKt.closeFinally(closeable2, t2);
                        }
                    }
                    else {
                        this.logger.error("Could not create extra recipes file: '" + config.getPath() + "'.");
                    }
                    final Unit instance3 = Unit.INSTANCE;
                }
                catch (final Throwable t6) {
                    t = t6;
                    throw t6;
                }
                finally {
                    CloseableKt.closeFinally(closeable, t);
                }
            }
        }
        final ModConfigHandler$readExtraRecipesFile.ModConfigHandler$readExtraRecipesFile$2 readFile$ = new ModConfigHandler$readExtraRecipesFile.ModConfigHandler$readExtraRecipesFile$2(GSON, (Function1)callback);
        readFile$.invoke(config);
        readFile$.invoke(new File(this.configFolder, fileName + "-extra.json"));
    }
    
    public ModConfigHandler(@NotNull final String modId, @NotNull final Class<?> modClass, @NotNull final Logger logger, @NotNull final File modConfigurationDirectory, @Nullable final String modVersion) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)modClass, "modClass");
        Intrinsics.checkParameterIsNotNull((Object)logger, "logger");
        Intrinsics.checkParameterIsNotNull((Object)modConfigurationDirectory, "modConfigurationDirectory");
        this.modId = modId;
        this.modClass = modClass;
        this.logger = logger;
        this.modVersion = modVersion;
        (this.configFolder = new File(modConfigurationDirectory, this.modId)).mkdirs();
    }
}
