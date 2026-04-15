// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.block;

import io.github.phantamanta44.libnine.InitMe;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class ThrEngBlocks
{
    @GameRegistry.ObjectHolder("threng:machine")
    public static BlockMachine MACHINE;
    @GameRegistry.ObjectHolder("threng:big_assembler")
    public static BlockBigAssembler BIG_ASSEMBLER;
    
    @InitMe("threng")
    public static void init() {
        new BlockMachine();
        new BlockBigAssembler();
    }
}
