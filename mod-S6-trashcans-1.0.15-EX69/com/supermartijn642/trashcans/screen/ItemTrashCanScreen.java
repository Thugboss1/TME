// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.screen;

import net.minecraft.util.text.ITextComponent;
import com.supermartijn642.core.gui.ScreenUtils;
import net.minecraft.util.text.TextComponentTranslation;
import com.supermartijn642.core.gui.widget.Widget;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.supermartijn642.trashcans.packet.PacketToggleItemWhitelist;
import com.supermartijn642.trashcans.TrashCans;
import com.supermartijn642.trashcans.TrashCanTile;

public class ItemTrashCanScreen extends TrashCanScreen<ItemTrashCanContainer>
{
    private WhitelistButton whitelistButton;
    
    public ItemTrashCanScreen(final ItemTrashCanContainer container) {
        super(container, "trashcans.gui.item_trash_can.title");
    }
    
    protected void addWidgets(final TrashCanTile tile) {
        (this.whitelistButton = (WhitelistButton)this.addWidget((Widget)new WhitelistButton(175, this.sizeY() - 118, () -> TrashCans.channel.sendToServer((IMessage)new PacketToggleItemWhitelist(((ItemTrashCanContainer)this.container).getTilePos()))))).update(tile.itemFilterWhitelist);
    }
    
    protected void renderTooltips(final int mouseX, final int mouseY, final TrashCanTile tile) {
    }
    
    protected void tick(final TrashCanTile tile) {
        this.whitelistButton.update(tile.itemFilterWhitelist);
    }
    
    @Override
    protected String getBackground() {
        return "item_screen.png";
    }
    
    @Override
    protected void drawText(final TrashCanTile tile) {
        ScreenUtils.drawString((ITextComponent)new TextComponentTranslation("trashcans.gui.item_trash_can.filter", new Object[0]), 8.0f, 52.0f);
    }
}
