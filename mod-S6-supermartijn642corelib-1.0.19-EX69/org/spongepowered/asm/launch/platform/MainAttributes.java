// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.launch.platform;

import java.util.HashMap;
import java.io.InputStream;
import com.google.common.io.ByteSource;
import com.google.common.io.Files;
import java.util.jar.Manifest;
import java.io.IOException;
import java.util.jar.JarFile;
import java.io.File;
import java.util.jar.Attributes;
import java.net.URI;
import java.util.Map;

public final class MainAttributes
{
    private static final Map<URI, MainAttributes> instances;
    protected final Attributes attributes;
    
    private MainAttributes() {
        this.attributes = new Attributes();
    }
    
    private MainAttributes(final File jar) {
        this.attributes = getAttributes(jar);
    }
    
    public final String get(final String name) {
        if (this.attributes != null) {
            return this.attributes.getValue(name);
        }
        return null;
    }
    
    private static Attributes getAttributes(final File codeSource) {
        if (codeSource == null) {
            return null;
        }
        if (codeSource.isFile()) {
            final Attributes attributes = getJarAttributes(codeSource);
            if (attributes != null) {
                return attributes;
            }
        }
        if (codeSource.isDirectory()) {
            final Attributes attributes = getDirAttributes(codeSource);
            if (attributes != null) {
                return attributes;
            }
        }
        return new Attributes();
    }
    
    private static Attributes getJarAttributes(final File jar) {
        JarFile jarFile = null;
        try {
            jarFile = new JarFile(jar);
            final Manifest manifest = jarFile.getManifest();
            if (manifest != null) {
                return manifest.getMainAttributes();
            }
        }
        catch (final IOException ex) {}
        finally {
            try {
                if (jarFile != null) {
                    jarFile.close();
                }
            }
            catch (final IOException ex2) {}
        }
        return null;
    }
    
    private static Attributes getDirAttributes(final File dir) {
        final File manifestFile = new File(dir, "META-INF/MANIFEST.MF");
        if (manifestFile.isFile()) {
            final ByteSource source = Files.asByteSource(manifestFile);
            InputStream inputStream = null;
            try {
                inputStream = source.openBufferedStream();
                final Manifest manifest = new Manifest(inputStream);
                return manifest.getMainAttributes();
            }
            catch (final IOException ex) {}
            finally {
                try {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
                catch (final IOException ex2) {}
            }
        }
        return null;
    }
    
    public static MainAttributes of(final File jar) {
        return of(jar.toURI());
    }
    
    public static MainAttributes of(final URI uri) {
        MainAttributes attributes = MainAttributes.instances.get(uri);
        if (attributes == null) {
            attributes = new MainAttributes(new File(uri));
            MainAttributes.instances.put(uri, attributes);
        }
        return attributes;
    }
    
    static {
        instances = new HashMap<URI, MainAttributes>();
    }
}
