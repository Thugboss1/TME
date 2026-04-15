// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraftforge.fml.common.Loader;
import net.minecraft.util.BlockRenderLayer;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;

public class BlockMetalDecoration0 extends BlockIEBase<BlockTypes_MetalDecoration0>
{
    public BlockMetalDecoration0() {
        super("metal_decoration0", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_MetalDecoration0.class), ItemBlockIEBase.class, new Object[0]);
        this.func_149711_c(3.0f);
        this.func_149752_b(15.0f);
        this.setBlockLayer(BlockRenderLayer.SOLID, BlockRenderLayer.CUTOUT);
    }
    
    @Override
    public boolean useCustomStateMapper() {
        return true;
    }
    
    @Override
    public String getCustomStateMapping(final int meta, final boolean itemBlock) {
        if (Loader.isModLoaded("ctm") && !itemBlock && meta > 2) {
            return "ctm";
        }
        return null;
    }
}
