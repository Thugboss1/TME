// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.arboriculture.ModuleCharcoal;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.Block;

public class BlockCharcoal extends Block implements IItemModelRegister
{
    public BlockCharcoal() {
        super(Material.field_151576_e, MapColor.field_151646_E);
        this.func_149711_c(5.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149647_a(ModuleCharcoal.getTag());
        this.setHarvestLevel("pickaxe", 1);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
}
