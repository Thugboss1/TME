// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.render.ColourProperties;
import forestry.core.utils.Translator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileBottler;
import forestry.core.gui.GuiForestryTitled;

public class GuiBottler extends GuiForestryTitled<ContainerBottler>
{
    private final TileBottler tile;
    
    public GuiBottler(final InventoryPlayer inventory, final TileBottler tile) {
        super("textures/gui/bottler.png", new ContainerBottler(inventory, tile), tile);
        this.tile = tile;
        this.widgetManager.add(new TankWidget(this.widgetManager, 80, 14, 0));
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        this.bindTexture(this.textureFile);
        final int x = (this.field_146294_l - this.field_146999_f) / 2;
        final int y = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(x, y, 0, 0, this.field_146999_f, this.field_147000_g);
        RenderHelper.func_74520_c();
        GlStateManager.func_179140_f();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.field_147003_i, (float)this.field_147009_r, 0.0f);
        this.drawWidgets();
        GlStateManager.func_179121_F();
        final String name = Translator.translateToLocal(this.tile.getUnlocalizedTitle());
        this.textLayout.line = 5;
        this.textLayout.drawCenteredLine(name, 0, ColourProperties.INSTANCE.get("gui.title"));
        this.bindTexture(this.textureFile);
        this.bindTexture(this.textureFile);
        final TileBottler bottler = this.tile;
        final int progressArrow = bottler.getProgressScaled(22);
        if (progressArrow > 0) {
            if (bottler.isFillRecipe) {
                this.func_73729_b(this.field_147003_i + 108, this.field_147009_r + 35, 177, 74, progressArrow, 16);
            }
            else {
                this.func_73729_b(this.field_147003_i + 46, this.field_147009_r + 35, 177, 74, progressArrow, 16);
            }
        }
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger("bottler");
        this.addPowerLedger(this.tile.getEnergyManager());
    }
}
