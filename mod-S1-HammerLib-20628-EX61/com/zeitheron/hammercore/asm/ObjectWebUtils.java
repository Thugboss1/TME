// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.asm;

import java.io.FileOutputStream;
import java.io.OutputStream;
import org.objectweb.asm.ClassWriter;
import java.net.URLConnection;
import java.net.URL;
import java.io.FileInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;

class ObjectWebUtils
{
    public static ClassNode loadClass(final byte[] data) {
        final ClassReader reader = new ClassReader(data);
        final ClassNode node = new ClassNode();
        reader.accept((ClassVisitor)node, 0);
        return node;
    }
    
    public static ClassNode loadClass(final InputStream stream) throws IOException {
        final ClassReader reader = new ClassReader(stream);
        final ClassNode node = new ClassNode();
        reader.accept((ClassVisitor)node, 0);
        return node;
    }
    
    public static ClassNode loadClass(final File file) throws IOException {
        final FileInputStream stream = new FileInputStream(file);
        final ClassNode node = loadClass(stream);
        stream.close();
        return node;
    }
    
    public static ClassNode loadClass(final URL url) throws IOException {
        final URLConnection conn = url.openConnection();
        try {
            conn.setDoInput(true);
            conn.connect();
        }
        catch (final Throwable t) {}
        final InputStream stream = conn.getInputStream();
        final ClassNode node = loadClass(stream);
        stream.close();
        return node;
    }
    
    public static byte[] writeClassToByteArray(final ClassNode node) {
        final ClassWriter writer = new ClassWriter(3);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }
    
    public static void writeClassToOutputStream(final ClassNode node, final OutputStream stream) throws IOException {
        stream.write(writeClassToByteArray(node));
    }
    
    public static void writeClassToFile(final ClassNode node, final File file) throws IOException {
        final FileOutputStream os = new FileOutputStream(file);
        writeClassToOutputStream(node, os);
        os.close();
    }
    
    public static void writeClassToURL(final ClassNode node, final URL url) throws IOException {
        final URLConnection conn = url.openConnection();
        try {
            conn.setDoOutput(true);
            conn.connect();
        }
        catch (final Throwable t) {}
        final OutputStream os = conn.getOutputStream();
        writeClassToOutputStream(node, os);
        os.close();
    }
}
