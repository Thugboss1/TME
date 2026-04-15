// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.filter;

import java.io.IOException;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import mekanism.common.util.LangUtils;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerNull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

@SideOnly(Side.CLIENT)
public abstract class GuiFilterSelect<TILE extends TileEntityContainerBlock> extends GuiFilter<TILE>
{
    protected GuiButton itemStackButton;
    protected GuiButton oredictButton;
    protected GuiButton materialButton;
    protected GuiButton modIDButton;
    protected GuiButton backButton;
    
    protected GuiFilterSelect(final EntityPlayer player, final TILE tile) {
        super(tile, new ContainerNull(player, tile));
    }
    
    @Override
    protected void addButtons() {
        this.field_146292_n.add(this.itemStackButton = new GuiButton(0, this.field_147003_i + 24, this.field_147009_r + 32, 128, 20, LangUtils.localize("gui.itemstack")));
        this.field_146292_n.add(this.oredictButton = new GuiButton(1, this.field_147003_i + 24, this.field_147009_r + 52, 128, 20, LangUtils.localize("gui.oredict")));
        this.field_146292_n.add(this.materialButton = new GuiButton(2, this.field_147003_i + 24, this.field_147009_r + 72, 128, 20, LangUtils.localize("gui.material")));
        this.field_146292_n.add(this.modIDButton = new GuiButton(3, this.field_147003_i + 24, this.field_147009_r + 92, 128, 20, LangUtils.localize("gui.modID")));
        this.field_146292_n.add(this.backButton = new GuiButtonDisableableImage(4, this.field_147003_i + 5, this.field_147009_r + 5, 11, 11, 176, 11, -11, this.getGuiLocation()));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.filterSelect.title"), 43, 6, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == this.itemStackButton.field_146127_k) {
            this.sendPacketToServer(1);
        }
        else if (guibutton.field_146127_k == this.oredictButton.field_146127_k) {
            this.sendPacketToServer(2);
        }
        else if (guibutton.field_146127_k == this.materialButton.field_146127_k) {
            this.sendPacketToServer(3);
        }
        else if (guibutton.field_146127_k == this.backButton.field_146127_k) {
            this.sendPacketToServer(0);
        }
    }
}
