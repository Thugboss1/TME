// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.block.SoundType;
import forestry.core.CreativeTabForestry;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.Block;

public class BlockAshBrick extends Block implements IItemModelRegister
{
    public BlockAshBrick() {
        super(Material.field_151576_e, MapColor.field_151665_m);
        this.func_149647_a(CreativeTabForestry.tabForestry);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
}
