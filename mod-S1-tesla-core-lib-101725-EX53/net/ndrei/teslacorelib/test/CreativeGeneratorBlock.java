// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.test;

import net.ndrei.teslacorelib.TeslaCoreLib;
import kotlin.Metadata;
import net.ndrei.teslacorelib.annotations.AutoRegisterBlock;
import net.ndrei.teslacorelib.blocks.OrientedBlock;

@AutoRegisterBlock(configFlags = { "registerTestMachines" })
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "Lnet/ndrei/teslacorelib/test/CreativeGeneratorBlock;", "Lnet/ndrei/teslacorelib/blocks/OrientedBlock;", "Lnet/ndrei/teslacorelib/test/CreativeGeneratorEntity;", "()V", "tesla-core-lib" })
public final class CreativeGeneratorBlock extends OrientedBlock<CreativeGeneratorEntity>
{
    public static final CreativeGeneratorBlock INSTANCE;
    
    private CreativeGeneratorBlock() {
        super("teslacorelib", TeslaCoreLib.INSTANCE.getCreativeTab(), "creative_generator", CreativeGeneratorEntity.class);
    }
    
    static {
        INSTANCE = new CreativeGeneratorBlock();
    }
}
