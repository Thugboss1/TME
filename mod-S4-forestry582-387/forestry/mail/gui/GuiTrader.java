// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import forestry.core.owner.IOwnedTile;
import forestry.api.core.IErrorLogicSource;
import forestry.core.render.ColourProperties;
import forestry.core.utils.Translator;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.mail.tiles.TileTrader;
import forestry.core.gui.GuiForestry;

public class GuiTrader extends GuiForestry<ContainerTrader>
{
    private final TileTrader tile;
    
    public GuiTrader(final InventoryPlayer inventoryplayer, final TileTrader tile) {
        super("textures/gui/mailtrader2.png", new ContainerTrader(inventoryplayer, tile));
        this.tile = tile;
        this.field_146999_f = 226;
        this.field_147000_g = 220;
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final String name = Translator.translateToLocal(this.tile.getUnlocalizedTitle());
        this.field_146289_q.func_78276_b(name, this.textLayout.getCenteredOffset(name), 6, ColourProperties.INSTANCE.get("gui.mail.text"));
        final String receive = Translator.translateToLocal("for.gui.mail.receive");
        this.field_146289_q.func_78276_b(receive, this.textLayout.getCenteredOffset(receive, 70) + 51, 45, ColourProperties.INSTANCE.get("gui.mail.text"));
        final String send = Translator.translateToLocal("for.gui.mail.send");
        this.field_146289_q.func_78276_b(send, this.textLayout.getCenteredOffset(send, 70) + 51, 99, ColourProperties.INSTANCE.get("gui.mail.text"));
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        this.field_146289_q.func_78276_b(((ContainerTrader)this.container).getAddress().getName(), this.field_147003_i + 19, this.field_147009_r + 22, ColourProperties.INSTANCE.get("gui.mail.text"));
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger("trade.station");
        this.addOwnerLedger(this.tile);
    }
}
