// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.gui;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotFilterFacing extends Slot
{
    public SlotFilterFacing(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
        super(inventoryIn, index, xPosition, yPosition);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public ResourceLocation getBackgroundLocation() {
        return TextureManagerForestry.getInstance().getGuiTextureMap();
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getBackgroundSprite() {
        return TextureManagerForestry.getInstance().getDefault("slots/bee");
    }
}
