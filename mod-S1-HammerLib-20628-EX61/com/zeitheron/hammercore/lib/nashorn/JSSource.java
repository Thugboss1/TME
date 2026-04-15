// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.nashorn;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import java.io.InputStream;
import java.io.IOException;
import com.zeitheron.hammercore.lib.zlib.io.IOUtils;
import java.lang.reflect.Method;
import java.util.function.BiPredicate;
import java.util.Scanner;
import com.google.common.base.Strings;

public interface JSSource
{
    String read();
    
    default boolean exists() {
        return !Strings.isNullOrEmpty(this.read());
    }
    
    default JSSource copy() {
        final JSSource root = this;
        return new JSSource() {
            @Override
            public String read() {
                return root.read();
            }
            
            @Override
            public boolean exists() {
                return root.exists();
            }
        };
    }
    
    default JSSource processImports() {
        final JSSource main = this;
        return new JSSource() {
            @Override
            public String read() {
                final StringBuilder ns = new StringBuilder();
                final String script = main.read();
                try (final Scanner scan = new Scanner(script)) {
                    while (scan.hasNextLine()) {
                        String ln = scan.nextLine();
                        final String trimmed = ln.trim();
                        if (trimmed.startsWith("import ")) {
                            if (trimmed.endsWith(";")) {
                                ln = trimmed.substring(7, trimmed.length() - 1);
                            }
                            else {
                                ln = trimmed.substring(7);
                            }
                            final String simpleName = ln.substring(ln.lastIndexOf(46) + 1);
                            ln = "var " + simpleName + " = Java.type(\"" + ln + "\");";
                        }
                        ns.append(ln).append(scan.hasNextLine() ? "\n" : "");
                    }
                }
                return ns.toString();
            }
            
            @Override
            public boolean exists() {
                return main.exists();
            }
        };
    }
    
    default JSSource addClassPointer(final Class<?> type, final String reference) {
        final JSSource main = this;
        return new JSSource() {
            @Override
            public String read() {
                return "var " + reference + " = Java.type(\"" + type.getCanonicalName() + "\");" + main.read();
            }
            
            @Override
            public boolean exists() {
                return main.exists();
            }
        };
    }
    
    default JSSource inheritClassMethods(final Class<?> type) {
        return this.inheritClassMethods(type, JSImporter.alwaysTrue);
    }
    
    default JSSource inheritClassMethods(final Class<?> type, final BiPredicate<String, Method> allow) {
        final JSSource main = this;
        return new JSSource() {
            @Override
            public String read() {
                return JSImporter.createJSWrap(type, allow) + main.read();
            }
            
            @Override
            public boolean exists() {
                return main.exists();
            }
        };
    }
    
    default JSSource fromLocalResource(final Class<?> from, final String path) {
        final String fp = path.startsWith("/") ? path : ("/" + path);
        return () -> {
            byte[] data = new byte[0];
            try {
                final InputStream in = from.getResourceAsStream(fp);
                try {
                    if (in != null) {
                        data = IOUtils.pipeOut(in);
                    }
                }
                catch (final Throwable t) {
                    throw t;
                }
                finally {
                    if (in != null) {
                        final Throwable t2;
                        if (t2 != null) {
                            try {
                                in.close();
                            }
                            catch (final Throwable t3) {
                                t2.addSuppressed(t3);
                            }
                        }
                        else {
                            in.close();
                        }
                    }
                }
            }
            catch (final IOException ex) {}
            String s = null;
            if (data.length == 0) {
                s = null;
            }
            else {
                new(java.lang.String.class)();
                new String(data);
            }
            return s;
        };
    }
    
    @SideOnly(Side.CLIENT)
    default JSSource fromResourceManager(final IResourceManager manager, final ResourceLocation path) {
        return () -> {
            byte[] data = new byte[0];
            try {
                final IResource res = manager.func_110536_a(path);
                try {
                    data = IOUtils.pipeOut(res.func_110527_b());
                }
                catch (final Throwable t) {
                    throw t;
                }
                finally {
                    if (res != null) {
                        final Throwable t2;
                        if (t2 != null) {
                            try {
                                res.close();
                            }
                            catch (final Throwable t3) {
                                t2.addSuppressed(t3);
                            }
                        }
                        else {
                            res.close();
                        }
                    }
                }
            }
            catch (final IOException ex) {}
            String s = null;
            if (data.length == 0) {
                s = null;
            }
            else {
                new(java.lang.String.class)();
                new String(data);
            }
            return s;
        };
    }
}
