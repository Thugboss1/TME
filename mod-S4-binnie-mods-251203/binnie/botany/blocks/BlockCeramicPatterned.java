// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.blocks;

import binnie.core.util.I18N;
import binnie.design.blocks.DesignBlock;
import binnie.design.api.IDesignMaterial;
import binnie.design.DesignHelper;
import binnie.botany.ceramic.CeramicColor;
import binnie.botany.api.genetics.EnumFlowerColor;
import net.minecraft.item.ItemStack;
import binnie.design.api.IDesign;
import binnie.design.api.IDesignSystem;
import net.minecraft.block.material.Material;
import binnie.botany.ceramic.CeramicDesignSystem;
import binnie.design.blocks.BlockDesign;

public class BlockCeramicPatterned extends BlockDesign
{
    public BlockCeramicPatterned() {
        super(CeramicDesignSystem.instance, Material.field_151576_e);
        this.func_149711_c(1.0f);
        this.func_149752_b(5.0f);
        this.setRegistryName("ceramicPattern");
    }
    
    @Override
    public ItemStack getCreativeStack(final IDesign design) {
        return DesignHelper.getItemStack(this, CeramicColor.get(EnumFlowerColor.White), CeramicColor.get(EnumFlowerColor.Black), design);
    }
    
    @Override
    public String getBlockName(final DesignBlock design) {
        return I18N.localise("botany.ceramic.block.name", design.getDesign().getName());
    }
}
