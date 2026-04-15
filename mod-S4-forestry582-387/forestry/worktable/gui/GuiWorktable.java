// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.utils.SoundUtil;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketGuiSelectRequest;
import net.minecraft.client.gui.GuiButton;
import forestry.core.gui.buttons.IButtonTextureSet;
import forestry.core.gui.buttons.GuiBetterButton;
import forestry.core.gui.buttons.StandardButtonTextureSets;
import forestry.worktable.recipes.RecipeMemory;
import forestry.worktable.gui.widgets.ClearWorktable;
import forestry.core.gui.widgets.Widget;
import forestry.worktable.gui.widgets.MemorizedRecipeSlot;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.EntityPlayer;
import forestry.worktable.tiles.TileWorktable;
import forestry.core.gui.GuiForestryTitled;

public class GuiWorktable extends GuiForestryTitled<ContainerWorktable>
{
    private static final int SPACING = 18;
    private final TileWorktable tile;
    private boolean hasRecipeConflict;
    
    public GuiWorktable(final EntityPlayer player, final TileWorktable tile) {
        super("textures/gui/worktable2.png", new ContainerWorktable(player, tile), tile);
        this.hasRecipeConflict = false;
        this.tile = tile;
        this.field_147000_g = 218;
        final RecipeMemory recipeMemory = tile.getMemory();
        int slot = 0;
        for (int y = 0; y < 3; ++y) {
            final int yPos = 20 + y * 18;
            for (int x = 0; x < 3; ++x) {
                final int xPos = 110 + x * 18;
                final MemorizedRecipeSlot memorizedRecipeSlot = new MemorizedRecipeSlot(this.widgetManager, xPos, yPos, recipeMemory, slot++);
                this.widgetManager.add(memorizedRecipeSlot);
            }
        }
        this.widgetManager.add(new ClearWorktable(this.widgetManager, 66, 19));
    }
    
    @Override
    public void func_73876_c() {
        super.func_73876_c();
        if (this.hasRecipeConflict != this.tile.hasRecipeConflict()) {
            this.hasRecipeConflict = this.tile.hasRecipeConflict();
            if (this.hasRecipeConflict) {
                this.addButtons();
            }
            else {
                this.field_146292_n.clear();
            }
        }
    }
    
    private void addButtons() {
        this.field_146292_n.add(new GuiBetterButton(0, this.field_147003_i + 76, this.field_147009_r + 56, StandardButtonTextureSets.LEFT_BUTTON_SMALL));
        this.field_146292_n.add(new GuiBetterButton(1, this.field_147003_i + 85, this.field_147009_r + 56, StandardButtonTextureSets.RIGHT_BUTTON_SMALL));
    }
    
    protected void func_146284_a(final GuiButton button) {
        final int id = 100 + button.field_146127_k;
        NetworkUtil.sendToServer(new PacketGuiSelectRequest(id, 0));
        SoundUtil.playButtonClick();
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger("worktable");
    }
}
