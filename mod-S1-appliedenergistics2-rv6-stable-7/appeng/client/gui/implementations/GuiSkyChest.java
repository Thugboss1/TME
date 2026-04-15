// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.integration.Integrations;
import appeng.core.localization.GuiText;
import net.minecraft.inventory.Container;
import appeng.container.implementations.ContainerSkyChest;
import appeng.tile.storage.TileSkyChest;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.AEBaseGui;

public class GuiSkyChest extends AEBaseGui
{
    public GuiSkyChest(final InventoryPlayer inventoryPlayer, final TileSkyChest te) {
        super(new ContainerSkyChest(inventoryPlayer, te));
        this.field_147000_g = 195;
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.SkyChest.getLocal()), 8, 8, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 2, 4210752);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/skychest.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    @Override
    protected boolean enableSpaceClicking() {
        return !Integrations.invTweaks().isEnabled();
    }
}
