// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.infopiece;

import com.buuz135.industrial.utils.ItemStackUtils;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import java.util.List;
import java.util.Arrays;
import net.minecraft.util.text.TextComponentTranslation;
import com.buuz135.industrial.proxy.client.ClientProxy;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import com.buuz135.industrial.tile.world.MaterialStoneWorkFactoryTile;
import net.ndrei.teslacorelib.gui.ToggleButtonPiece;

public class MaterialStoneWorkInfoPiece extends ToggleButtonPiece
{
    private MaterialStoneWorkFactoryTile tile;
    private int id;
    
    public MaterialStoneWorkInfoPiece(final MaterialStoneWorkFactoryTile tile, final int left, final int top, final int id) {
        super(left, top, 17, 17, 0);
        this.tile = tile;
        this.id = id;
    }
    
    public void drawBackgroundLayer(final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        super.drawBackgroundLayer((BasicTeslaGuiContainer)container, guiX, guiY, partialTicks, mouseX, mouseY);
        container.field_146297_k.func_110434_K().func_110577_a(ClientProxy.GUI);
        container.drawTexturedRect(this.getLeft() - 1, this.getTop() - 1, 1, 168, 18, 18);
    }
    
    public void drawForegroundTopLayer(final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        super.drawForegroundTopLayer((BasicTeslaGuiContainer)container, guiX, guiY, mouseX, mouseY);
        if (super.isInside((BasicTeslaGuiContainer)container, mouseX, mouseY)) {
            container.drawTooltip((List)Arrays.asList(new TextComponentTranslation(this.tile.getEntry(this.id).getValue().getName(), new Object[0]).func_150261_e()), this.getLeft() + 8, this.getTop() + 8);
        }
    }
    
    protected void renderState(final BasicTeslaGuiContainer<?> basicTeslaGuiContainer, final int i, final BoundingRectangle boundingRectangle) {
        ItemStackUtils.renderItemIntoGUI(this.tile.getEntry(this.id).getValue().getItemStack(), this.getLeft(), this.getTop(), 7);
    }
    
    protected void clicked() {
        this.tile.nextMode(this.id);
    }
}
