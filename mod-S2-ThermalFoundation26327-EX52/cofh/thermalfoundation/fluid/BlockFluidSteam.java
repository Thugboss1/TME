// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.fluid;

import net.minecraft.block.material.MaterialLiquid;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.material.Material;
import cofh.core.fluid.BlockFluidCore;

public class BlockFluidSteam extends BlockFluidCore
{
    public static final int LEVELS = 8;
    public static final Material materialFluidSteam;
    
    public BlockFluidSteam(final Fluid fluid) {
        super(fluid, BlockFluidSteam.materialFluidSteam, "thermalfoundation", "steam");
        this.setQuantaPerBlock(8);
        this.setTickRate(2);
        this.func_149711_c(1.0f);
        this.func_149713_g(0);
        this.setParticleColor(0.9f, 0.9f, 0.9f);
    }
    
    public boolean preInit() {
        this.setRegistryName("fluid_steam");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlock itemBlock = new ItemBlock((Block)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        return true;
    }
    
    static {
        materialFluidSteam = (Material)new MaterialLiquid(MapColor.field_151680_x);
    }
}
