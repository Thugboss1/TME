// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.inventory.Slot;
import blusunrize.immersiveengineering.client.gui.elements.GuiButtonItem;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.items.ItemEngineersBlueprint;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerAutoWorkbench;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAutoWorkbench;

public class GuiAutoWorkbench extends GuiIEContainerBase
{
    TileEntityAutoWorkbench tile;
    NBTTagCompound lastMessage;
    
    public GuiAutoWorkbench(final InventoryPlayer inventoryPlayer, final TileEntityAutoWorkbench tile) {
        super(new ContainerAutoWorkbench(inventoryPlayer, tile));
        this.tile = tile;
        this.field_147000_g = 184;
    }
    
    public void func_73866_w_() {
        this.field_146292_n.clear();
        super.func_73866_w_();
        final Slot s = this.field_147002_h.func_75139_a(0);
        if (s != null && s.func_75216_d() && s.func_75211_c().func_77973_b() instanceof ItemEngineersBlueprint) {
            final BlueprintCraftingRecipe[] recipes = BlueprintCraftingRecipe.findRecipes(ItemNBTHelper.getString(s.func_75211_c(), "blueprint"));
            if (recipes != null && recipes.length > 0) {
                final int l = recipes.length;
                final int xx = this.field_147003_i + 121;
                final int yy = this.field_147009_r + ((l > 6) ? (59 - (l - 3) / 3 * 18) : ((l > 3) ? 59 : 68));
                for (int i = 0; i < l; ++i) {
                    if (recipes[i] != null && !recipes[i].output.func_190926_b()) {
                        this.field_146292_n.add(new GuiButtonItem(i, xx + i % 3 * 18, yy + i / 3 * 18, recipes[i].output.func_77946_l(), i == this.tile.selectedRecipe));
                    }
                }
            }
        }
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button instanceof GuiButtonItem) {
            if (button.field_146127_k == this.tile.selectedRecipe) {
                this.tile.selectedRecipe = -1;
            }
            else {
                this.tile.selectedRecipe = button.field_146127_k;
            }
            final NBTTagCompound message = new NBTTagCompound();
            message.func_74768_a("recipe", this.tile.selectedRecipe);
            ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageTileSync(this.tile, message));
            this.func_73866_w_();
        }
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        super.func_146286_b(mouseX, mouseY, state);
        final Slot s = this.field_147002_h.func_75139_a(0);
    }
    
    @Override
    public void func_73863_a(final int mx, final int my, final float partial) {
        super.func_73863_a(mx, my, partial);
        final ArrayList<String> tooltip = new ArrayList<String>();
        if (mx > this.field_147003_i + 80 && mx < this.field_147003_i + 87 && my > this.field_147009_r + 36 && my < this.field_147009_r + 82) {
            tooltip.add(this.tile.getEnergyStored(null) + "/" + this.tile.getMaxEnergyStored(null) + " IF");
        }
        if (!tooltip.isEmpty()) {
            ClientUtils.drawHoveringText(tooltip, mx, my, this.field_146289_q, this.field_147003_i + this.field_146999_f, -1);
            RenderHelper.func_74520_c();
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/auto_workbench.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        final int stored = (int)(46.0f * (this.tile.getEnergyStored(null) / (float)this.tile.getMaxEnergyStored(null)));
        ClientUtils.drawGradientRect(this.field_147003_i + 80, this.field_147009_r + 36 + (46 - stored), this.field_147003_i + 87, this.field_147009_r + 82, -4909824, -10482944);
    }
}
