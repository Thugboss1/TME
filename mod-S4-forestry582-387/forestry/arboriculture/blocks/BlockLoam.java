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
import net.minecraft.block.material.Material;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.Block;

public class BlockLoam extends Block implements IItemModelRegister
{
    public BlockLoam() {
        super(Material.field_151578_c);
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185849_b);
        this.func_149647_a(ModuleCharcoal.getTag());
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
}
