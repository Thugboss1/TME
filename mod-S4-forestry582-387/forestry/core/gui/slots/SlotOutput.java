// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.slots;

import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public class SlotOutput extends SlotWatched
{
    public SlotOutput(final IInventory iinventory, final int slotIndex, final int posX, final int posY) {
        super(iinventory, slotIndex, posX, posY);
    }
    
    public boolean func_75214_a(final ItemStack itemstack) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public TextureAtlasSprite getBackgroundSprite() {
        return null;
    }
}
