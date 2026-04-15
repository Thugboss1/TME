// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.Locale;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_MetalMultiblock implements IStringSerializable, BlockIEBase.IBlockEnum
{
    METAL_PRESS(true), 
    CRUSHER(true), 
    TANK(false), 
    SILO(false), 
    ASSEMBLER(false), 
    AUTO_WORKBENCH(true), 
    BOTTLING_MACHINE(true), 
    SQUEEZER(true), 
    FERMENTER(true), 
    REFINERY(true), 
    DIESEL_GENERATOR(true), 
    EXCAVATOR(true), 
    BUCKET_WHEEL(true), 
    ARC_FURNACE(true), 
    LIGHTNINGROD(false), 
    MIXER(true);
    
    private boolean needsCustomState;
    
    private BlockTypes_MetalMultiblock(final boolean needsCustomState) {
        this.needsCustomState = needsCustomState;
    }
    
    public String func_176610_l() {
        return this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    public int getMeta() {
        return this.ordinal();
    }
    
    public boolean listForCreative() {
        return false;
    }
    
    public boolean needsCustomState() {
        return this.needsCustomState;
    }
    
    public String getCustomState() {
        return this.func_176610_l().toLowerCase();
    }
}
