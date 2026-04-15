// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.LogRecord;
import java.text.SimpleDateFormat;
import java.text.DateFormat;
import java.util.logging.Level;
import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Formatter;
import java.util.logging.ConsoleHandler;
import net.minecraft.client.Minecraft;
import java.util.logging.Handler;
import java.io.File;
import java.util.logging.Logger;

public final class cB
{
    private final Logger a;
    private final File b;
    private boolean c;
    private Handler d;
    private static cB e;
    
    private cB() {
        this.a = Logger.getLogger("worldeditcuife2");
        this.b = new File(Minecraft.func_71410_x().field_71412_D.toString() + "/logs/" + "worldeditcuife2" + ".log");
        this.c = false;
    }
    
    private cB b() {
        this.a.setUseParentHandlers(false);
        final a formatter = new a();
        final ConsoleHandler handler = new ConsoleHandler();
        handler.setFormatter(formatter);
        this.a.addHandler(handler);
        try {
            (this.d = new FileHandler(this.b.getAbsolutePath())).setFormatter(formatter);
        }
        catch (final IOException e) {
            e.printStackTrace(System.err);
        }
        return this;
    }
    
    public static void a(final boolean debug) {
        if (debug != cB.e.c && debug) {
            a().addHandler(cB.e.d);
        }
        else if (debug != cB.e.c && !debug) {
            a().removeHandler(cB.e.d);
        }
        cB.e.c = debug;
    }
    
    public static void a(final String msg) {
        if (cB.e.c) {
            d(msg);
        }
    }
    
    public static Logger a() {
        return cB.e.a;
    }
    
    public static void b(final String msg) {
        a().log(Level.SEVERE, msg);
    }
    
    public static void c(final String msg) {
        a().log(Level.WARNING, msg);
    }
    
    public static void d(final String msg) {
        a().log(Level.INFO, msg);
    }
    
    public static void e(final String msg) {
        a().log(Level.CONFIG, msg);
    }
    
    public static void f(final String msg) {
        a().log(Level.FINE, msg);
    }
    
    public static void g(final String msg) {
        a().log(Level.FINER, msg);
    }
    
    public static void h(final String msg) {
        a().log(Level.FINEST, msg);
    }
    
    static {
        cB.e = new cB().b();
    }
    
    public class a extends Formatter
    {
        private final DateFormat b;
        
        public a() {
            this.b = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss.SSS");
        }
        
        @Override
        public String format(final LogRecord record) {
            final StringBuilder builder = new StringBuilder(1000);
            builder.append(this.b.format(record.getMillis())).append(" - ");
            builder.append("[").append(record.getLevel()).append("] - ");
            builder.append(this.formatMessage(record)).append("\n");
            if (record.getThrown() != null) {
                final StringWriter writer = new StringWriter();
                record.getThrown().printStackTrace(new PrintWriter(writer));
                builder.append(writer.toString());
            }
            return builder.toString();
        }
        
        @Override
        public String getHead(final Handler h) {
            return super.getHead(h);
        }
        
        @Override
        public String getTail(final Handler h) {
            return super.getTail(h);
        }
    }
}
