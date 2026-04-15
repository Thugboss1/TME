// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.BlockFluidFinite;

public class BlockFluidBlood extends BlockFluidFinite
{
    private final String name;
    
    public BlockFluidBlood(final Fluid blood, final String name) {
        super(blood, Material.field_151586_h);
        this.name = name;
        blood.setBlock((Block)this);
        this.func_149663_c(blood.getUnlocalizedName());
        this.setRegistryName("vampirism", name);
    }
    
    public String getRegisteredName() {
        return this.name;
    }
}
