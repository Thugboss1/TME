// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.asm;

import org.apache.logging.log4j.LogManager;
import com.google.common.collect.Lists;
import java.util.Iterator;
import org.apache.logging.log4j.Logger;
import java.util.ArrayList;
import net.minecraft.launchwrapper.IClassTransformer;

public class ClassTransformerHandler implements IClassTransformer
{
    static final ArrayList<IClassTransformer> transformers;
    static Logger logger;
    
    public ClassTransformerHandler() {
        ClassTransformerHandler.logger.info("Transformer Created");
    }
    
    public byte[] transform(final String s, final String s2, byte[] bytes) {
        StringBuilder builder = null;
        for (final IClassTransformer transformer : ClassTransformerHandler.transformers) {
            final byte[] b = bytes;
            bytes = transformer.transform(s, s2, bytes);
            if (b != bytes) {
                if (builder == null) {
                    builder = new StringBuilder("XU Transformer: ").append(s).append("(").append(s2).append(")").append(" {").append(transformer.toString());
                }
                else {
                    builder.append(",  ").append(transformer.toString());
                }
            }
        }
        if (builder != null) {
            builder.append("}");
            ClassTransformerHandler.logger.info(builder.toString());
        }
        return bytes;
    }
    
    static {
        transformers = Lists.newArrayList();
        (ClassTransformerHandler.logger = LogManager.getLogger("ExtraUtils2CoreMod")).info("Transformer Class Initialized");
    }
}
