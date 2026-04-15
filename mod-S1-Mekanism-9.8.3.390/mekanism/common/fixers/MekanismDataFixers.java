// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.fixers;

import net.minecraftforge.common.util.ModFixs;
import net.minecraftforge.common.util.CompoundDataFixer;
import net.minecraft.util.datafix.IFixableData;
import net.minecraft.util.datafix.IFixType;
import net.minecraft.util.datafix.FixTypes;
import net.minecraftforge.fml.common.FMLCommonHandler;

public class MekanismDataFixers
{
    public static final int DATA_VERSION;
    
    public static void register() {
        final CompoundDataFixer fixer = FMLCommonHandler.instance().getDataFixer();
        final ModFixs fixes = fixer.init("mekanism", MekanismDataFixers.DATA_VERSION);
        fixes.registerFix((IFixType)FixTypes.BLOCK_ENTITY, (IFixableData)new MekanismTEFixer(MekFixers.TILE_ENTITIES));
    }
    
    static {
        DATA_VERSION = MekFixers.values().length;
    }
    
    public enum MekFixers
    {
        TILE_ENTITIES;
        
        public int getFixVersion() {
            return this.ordinal() + 1;
        }
    }
}
