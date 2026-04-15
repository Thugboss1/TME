// 
// Decompiled by Procyon v0.6.0
// 

package micdoodle8.mods.galacticraft.api.client.tabs;

import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;

public class InventoryTabVanilla extends AbstractTab
{
    public InventoryTabVanilla() {
        super(0, 0, 0, new ItemStack(Blocks.field_150462_ai));
    }
    
    @Override
    public void onTabClicked() {
        TabRegistry.openInventoryGui();
    }
    
    @Override
    public boolean shouldAddToList() {
        return true;
    }
}
