// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.slots;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import javax.annotation.Nullable;
import forestry.core.tiles.IFilterSlotDelegate;

public class SlotFiltered extends SlotWatched
{
    private final IFilterSlotDelegate filterSlotDelegate;
    @Nullable
    private String backgroundTexture;
    private String blockedTexture;
    
    public <T extends IInventory & IFilterSlotDelegate> SlotFiltered(final T inventory, final int slotIndex, final int xPos, final int yPos) {
        super(inventory, slotIndex, xPos, yPos);
        this.backgroundTexture = null;
        this.blockedTexture = "slots/blocked";
        this.filterSlotDelegate = inventory;
    }
    
    public boolean func_75214_a(final ItemStack itemstack) {
        final int slotIndex = this.getSlotIndex();
        return !this.filterSlotDelegate.isLocked(slotIndex) && (itemstack.func_190926_b() || this.filterSlotDelegate.canSlotAccept(slotIndex, itemstack));
    }
    
    public SlotFiltered setBlockedTexture(final String ident) {
        this.blockedTexture = ident;
        return this;
    }
    
    public SlotFiltered setBackgroundTexture(final String backgroundTexture) {
        this.backgroundTexture = backgroundTexture;
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public TextureAtlasSprite getBackgroundSprite() {
        final ItemStack stack = this.func_75211_c();
        if (!this.func_75214_a(stack)) {
            return TextureManagerForestry.getInstance().getDefault(this.blockedTexture);
        }
        if (this.backgroundTexture != null) {
            return TextureManagerForestry.getInstance().getDefault(this.backgroundTexture);
        }
        return null;
    }
}
