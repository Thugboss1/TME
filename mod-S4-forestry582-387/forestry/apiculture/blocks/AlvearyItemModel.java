// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.api.core.IItemModelRegister;

public class AlvearyItemModel implements IItemModelRegister
{
    private final BlockAlveary blockAlveary;
    
    public AlvearyItemModel(final BlockAlveary blockAlveary) {
        this.blockAlveary = blockAlveary;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, "apiculture/alveary." + this.blockAlveary.getAlvearyType());
    }
}
