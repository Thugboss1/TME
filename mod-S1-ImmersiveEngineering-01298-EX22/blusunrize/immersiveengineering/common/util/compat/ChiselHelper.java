// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.IEContent;

public class ChiselHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        this.addVariation("treated_wood", IEContent.blockTreatedWood, 0);
        this.addVariation("treated_wood", IEContent.blockTreatedWood, 1);
        this.addVariation("treated_wood", IEContent.blockTreatedWood, 2);
        this.addVariation("steel_scaffold", IEContent.blockMetalDecoration1, 1);
        this.addVariation("steel_scaffold", IEContent.blockMetalDecoration1, 2);
        this.addVariation("steel_scaffold", IEContent.blockMetalDecoration1, 3);
        this.addVariation("aluminum_scaffold", IEContent.blockMetalDecoration1, 5);
        this.addVariation("aluminum_scaffold", IEContent.blockMetalDecoration1, 6);
        this.addVariation("aluminum_scaffold", IEContent.blockMetalDecoration1, 7);
    }
    
    @Override
    public void postInit() {
    }
    
    private void addVariation(final String group, final Block block, final int meta) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("group", group);
        tag.func_74778_a("block", block.getRegistryName().toString());
        tag.func_74768_a("meta", meta);
        FMLInterModComms.sendMessage("chisel", "add_variation", tag);
    }
}
