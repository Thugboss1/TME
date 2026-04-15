// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.gui.widgets;

import forestry.core.utils.SoundUtil;
import forestry.worktable.gui.ContainerWorktable;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import forestry.core.gui.widgets.WidgetManager;
import forestry.worktable.recipes.RecipeMemory;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.core.gui.widgets.ItemStackWidgetBase;

public class MemorizedRecipeSlot extends ItemStackWidgetBase
{
    private static final TextureAtlasSprite lockIcon;
    private final RecipeMemory recipeMemory;
    private final int slotNumber;
    
    public MemorizedRecipeSlot(final WidgetManager manager, final int xPos, final int yPos, final RecipeMemory recipeMemory, final int slot) {
        super(manager, xPos, yPos);
        this.recipeMemory = recipeMemory;
        this.slotNumber = slot;
    }
    
    public ItemStack getItemStack() {
        return this.recipeMemory.getRecipeDisplayOutput(this.slotNumber);
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        super.draw(startX, startY);
        GlStateManager.func_179097_i();
        if (this.recipeMemory.isLocked(this.slotNumber)) {
            TextureManagerForestry.getInstance().bindGuiTextureMap();
            this.manager.gui.func_175175_a(startX + this.xPos, startY + this.yPos, MemorizedRecipeSlot.lockIcon, 16, 16);
        }
        GlStateManager.func_179126_j();
    }
    
    @Override
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
        if (!this.getItemStack().func_190926_b()) {
            ContainerWorktable.sendRecipeClick(mouseButton, this.slotNumber);
            SoundUtil.playButtonClick();
        }
    }
    
    static {
        lockIcon = TextureManagerForestry.getInstance().getDefault("slots/locked");
    }
}
