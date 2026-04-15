// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks;

import binnie.core.util.I18N;
import binnie.design.blocks.DesignBlock;
import binnie.design.api.IDesignMaterial;
import binnie.design.DesignHelper;
import binnie.extratrees.wood.planks.VanillaPlanks;
import binnie.extratrees.wood.planks.ExtraTreePlanks;
import net.minecraft.item.ItemStack;
import binnie.design.api.IDesign;
import net.minecraft.block.SoundType;
import binnie.extratrees.CreativeTabCarpentry;
import binnie.design.api.IDesignSystem;
import net.minecraft.block.material.Material;
import binnie.extratrees.carpentry.DesignSystem;
import binnie.design.blocks.BlockDesign;

public class BlockCarpentry extends BlockDesign
{
    public BlockCarpentry(final String name) {
        super(DesignSystem.Wood, Material.field_151575_d);
        this.func_149647_a(CreativeTabCarpentry.INSTANCE);
        this.setRegistryName(name);
        this.func_149752_b(5.0f);
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    @Override
    public ItemStack getCreativeStack(final IDesign design) {
        return DesignHelper.getItemStack(this, ExtraTreePlanks.Apple, VanillaPlanks.BIRCH, design);
    }
    
    @Override
    public String getBlockName(final DesignBlock design) {
        return I18N.localise("extratrees.block.woodentile.name", design.getDesign().getName());
    }
}
