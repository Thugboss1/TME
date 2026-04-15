// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.render.ColourProperties;
import forestry.core.utils.Translator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.renderer.GlStateManager;
import forestry.core.gui.widgets.GameTokenWidget;
import forestry.core.tiles.EscritoireGame;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.ProbeButton;
import net.minecraft.init.Items;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.tiles.TileEscritoire;
import forestry.core.tiles.EscritoireTextSource;
import net.minecraft.item.ItemStack;

public class GuiEscritoire extends GuiForestry<ContainerEscritoire>
{
    private final ItemStack LEVEL_ITEM;
    private final EscritoireTextSource textSource;
    private final TileEscritoire tile;
    
    public GuiEscritoire(final EntityPlayer player, final TileEscritoire tile) {
        super("textures/gui/escritoire.png", new ContainerEscritoire(player, tile));
        this.LEVEL_ITEM = new ItemStack(Items.field_151121_aF);
        this.textSource = new EscritoireTextSource();
        this.tile = tile;
        this.field_146999_f = 228;
        this.field_147000_g = 235;
        this.widgetManager.add(new ProbeButton(this, this.widgetManager, 14, 16));
        final EscritoireGame game = tile.getGame();
        this.addTokenWidget(game, 115, 51, 0);
        this.addTokenWidget(game, 115, 77, 1);
        this.addTokenWidget(game, 94, 90, 2);
        this.addTokenWidget(game, 73, 77, 3);
        this.addTokenWidget(game, 73, 51, 4);
        this.addTokenWidget(game, 94, 38, 5);
        this.addTokenWidget(game, 115, 25, 6);
        this.addTokenWidget(game, 136, 38, 7);
        this.addTokenWidget(game, 136, 64, 8);
        this.addTokenWidget(game, 136, 90, 9);
        this.addTokenWidget(game, 115, 103, 10);
        this.addTokenWidget(game, 94, 116, 11);
        this.addTokenWidget(game, 73, 103, 12);
        this.addTokenWidget(game, 52, 90, 13);
        this.addTokenWidget(game, 52, 64, 14);
        this.addTokenWidget(game, 52, 38, 15);
        this.addTokenWidget(game, 73, 25, 16);
        this.addTokenWidget(game, 94, 12, 17);
        this.addTokenWidget(game, 52, 12, 18);
        this.addTokenWidget(game, 136, 12, 19);
        this.addTokenWidget(game, 52, 116, 20);
        this.addTokenWidget(game, 136, 116, 21);
    }
    
    private void addTokenWidget(final EscritoireGame game, final int x, final int y, final int index) {
        final Widget gameTokenWidget = new GameTokenWidget(game, this.widgetManager, x, y, index);
        this.widgetManager.add(gameTokenWidget);
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        for (int i = 0; i <= this.tile.getGame().getBountyLevel() / 4; ++i) {
            GuiUtil.drawItemStack(this, this.LEVEL_ITEM, this.field_147003_i + 170 + i * 8, this.field_147009_r + 7);
        }
        this.textLayout.startPage();
        GlStateManager.func_179139_a(0.5, 0.5, 0.5);
        GlStateManager.func_179137_b((double)(this.field_147003_i + 170), (double)(this.field_147009_r + 10), 0.0);
        this.textLayout.newLine();
        this.textLayout.newLine();
        final String format = TextFormatting.UNDERLINE + TextFormatting.ITALIC.toString();
        final int attemptNo = 16 - this.tile.getGame().getBountyLevel();
        final String attemptNoString = Translator.translateToLocalFormatted("for.gui.escritoire.attempt.number", attemptNo);
        this.textLayout.drawLine(format + attemptNoString, 170, ColourProperties.INSTANCE.get("gui.mail.lettertext"));
        this.textLayout.newLine();
        final String escritoireText = this.textSource.getText(this.tile.getGame());
        this.textLayout.drawSplitLine(escritoireText, 170, 90, ColourProperties.INSTANCE.get("gui.mail.lettertext"));
        this.textLayout.endPage();
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger("escritoire");
    }
}
