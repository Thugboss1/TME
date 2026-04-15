// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.infopiece;

import java.util.List;
import java.util.Collections;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.village.MerchantRecipe;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.tile.mob.VillagerTradeExchangerTile;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;

public class VillagerTradeExchangerInfoPiece extends BasicRenderedGuiPiece
{
    private VillagerTradeExchangerTile tile;
    
    public VillagerTradeExchangerInfoPiece(final VillagerTradeExchangerTile tile) {
        super(52, 22, 82, 26, new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 0, 0);
        this.tile = tile;
    }
    
    public void drawBackgroundLayer(final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        super.drawBackgroundLayer((BasicTeslaGuiContainer)container, guiX, guiY, partialTicks, mouseX, mouseY);
        if (this.tile.getMerchantRecipes() != null && this.tile.getMerchantRecipes().size() > this.tile.getCurrent()) {
            final MerchantRecipe currentRecipe = (MerchantRecipe)this.tile.getMerchantRecipes().get(this.tile.getCurrent());
            ItemStackUtils.renderItemIntoGUI(currentRecipe.func_77394_a(), guiX + this.getLeft() + 1, guiY + this.getHeight() + 1, 7);
            ItemStackUtils.renderItemIntoGUI(currentRecipe.func_77397_d(), guiX + this.getLeft() + 1 + 59, guiY + this.getHeight() + 1, 7);
        }
    }
    
    public void drawForegroundTopLayer(final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        super.drawForegroundTopLayer((BasicTeslaGuiContainer)container, guiX, guiY, mouseX, mouseY);
        if (this.tile.getMerchantRecipes() != null && this.tile.getMerchantRecipes().size() > this.tile.getCurrent()) {
            final MerchantRecipe currentRecipe = (MerchantRecipe)this.tile.getMerchantRecipes().get(this.tile.getCurrent());
            if (mouseX > guiX + this.getLeft() && mouseY > guiY + this.getHeight() && mouseX < guiX + this.getLeft() + 18 && mouseY < guiY + this.getHeight() + 18) {
                container.drawTooltip((List)Collections.singletonList(currentRecipe.func_77394_a().func_190916_E() + "x " + currentRecipe.func_77394_a().func_82833_r()), mouseX - guiX, mouseY - guiY);
            }
            if (mouseX > guiX + this.getLeft() + 1 + 59 && mouseY > guiY + this.getHeight() && mouseX < guiX + this.getLeft() + 1 + 59 + 18 && mouseY < guiY + this.getHeight() + 18) {
                container.drawTooltip((List)Collections.singletonList(currentRecipe.func_77397_d().func_190916_E() + "x " + currentRecipe.func_77397_d().func_82833_r()), mouseX - guiX, mouseY - guiY);
            }
        }
    }
}
