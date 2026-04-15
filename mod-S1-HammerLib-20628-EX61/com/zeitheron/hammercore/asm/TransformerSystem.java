// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.asm;

import java.io.IOException;
import org.objectweb.asm.tree.MethodNode;
import java.util.Arrays;
import java.util.zip.ZipEntry;
import java.io.OutputStream;
import java.util.zip.ZipOutputStream;
import java.io.FileOutputStream;
import org.objectweb.asm.tree.ClassNode;
import java.util.Iterator;
import java.util.ArrayList;
import java.io.File;
import com.zeitheron.hammercore.lib.zlib.utils.TaskedThread;
import java.util.List;

class TransformerSystem
{
    private String indentstr;
    private int indents;
    private final List<iASMHook> hooks;
    private final TaskedThread SAVE_THREAD;
    private final File CLASS_SAVE_DIR;
    String currentClass;
    String transformedCurrentClass;
    
    TransformerSystem() {
        this.indentstr = "";
        this.indents = 0;
        this.hooks = new ArrayList<iASMHook>();
        this.SAVE_THREAD = new TaskedThread();
        this.CLASS_SAVE_DIR = new File("HammerCore", "asm_classes");
    }
    
    private void saveClass(final byte[] original, final byte[] modified, final String clazz) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   [B.clone:()Ljava/lang/Object;
        //     4: checkcast       [B
        //     7: astore          o
        //     9: aload_2         /* modified */
        //    10: invokevirtual   [B.clone:()Ljava/lang/Object;
        //    13: checkcast       [B
        //    16: astore          m
        //    18: aload_0         /* this */
        //    19: getfield        com/zeitheron/hammercore/asm/TransformerSystem.SAVE_THREAD:Lcom/zeitheron/hammercore/lib/zlib/utils/TaskedThread;
        //    22: aload_0         /* this */
        //    23: aload_3         /* clazz */
        //    24: aload_1         /* original */
        //    25: aload_2         /* modified */
        //    26: aload           m
        //    28: invokedynamic   BootstrapMethod #0, run:(Lcom/zeitheron/hammercore/asm/TransformerSystem;Ljava/lang/String;[B[B[B)Ljava/lang/Runnable;
        //    33: invokevirtual   com/zeitheron/hammercore/lib/zlib/utils/TaskedThread.addTask:(Ljava/lang/Runnable;)V
        //    36: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Could not infer any expression.
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:382)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public void push() {
        if (this.indents < 15) {
            ++this.indents;
        }
        this.indentstr = "";
        for (int i = 0; i < this.indents; ++i) {
            this.indentstr += "  ";
        }
    }
    
    public void pop() {
        if (this.indents > 0) {
            --this.indents;
        }
        this.indentstr = "";
        for (int i = 0; i < this.indents; ++i) {
            this.indentstr += "  ";
        }
    }
    
    public void info(final String text) {
        if (this.indents == 0) {
            HCASM.ASM_LOG.info(text);
        }
        else {
            HCASM.ASM_LOG.info(this.indentstr + "-" + text);
        }
    }
    
    public void addHook(final iASMHook hook) {
        this.hooks.add(hook);
    }
    
    public String getCurrentClass() {
        return this.currentClass;
    }
    
    public String getTransformedCurrentClass() {
        return this.transformedCurrentClass;
    }
    
    public byte[] transform(final String name, final String transformedName, byte[] data) {
        this.currentClass = name;
        this.transformedCurrentClass = transformedName;
        final byte[] origin = data;
        boolean l = false;
        for (final iASMHook h : this.hooks) {
            if (h.accepts(transformedName) || h.accepts(name)) {
                if (!l) {
                    l = true;
                    this.info("Transforming " + transformedName + " (" + name + ")...");
                }
                this.push();
                if (h.opName() != null) {
                    this.info(h.opName());
                }
                final boolean obf = !name.equals(transformedName);
                final ClassNode node = ObjectWebUtils.loadClass(data);
                this.currentClass = name;
                this.transformedCurrentClass = transformedName;
                this.push();
                h.transform(node, obf);
                this.pop();
                data = ObjectWebUtils.writeClassToByteArray(node);
                this.pop();
            }
        }
        this.currentClass = null;
        this.transformedCurrentClass = null;
        return data;
    }
    
    public interface iASMHook
    {
        boolean accepts(final String p0);
        
        String opName();
        
        void transform(final ClassNode p0, final boolean p1);
    }
}
