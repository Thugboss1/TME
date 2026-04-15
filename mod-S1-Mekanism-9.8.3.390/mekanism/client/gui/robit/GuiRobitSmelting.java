// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.robit;

import mekanism.common.util.LangUtils;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.robit.ContainerRobitSmelting;
import mekanism.common.entity.EntityRobit;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiRobitSmelting extends GuiRobit
{
    public GuiRobitSmelting(final InventoryPlayer inventory, final EntityRobit entity) {
        super(entity, new ContainerRobitSmelting(inventory, entity));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.robit.smelting"), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 93, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected String getBackgroundImage() {
        return "GuiRobitSmelting.png";
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        if (this.robit.furnaceBurnTime > 0) {
            final int displayInt = this.getBurnTimeRemainingScaled(12);
            this.func_73729_b(this.field_147003_i + 56, this.field_147009_r + 36 + 12 - displayInt, 219, 48 - displayInt, 14, displayInt + 2);
        }
        final int displayInt = this.getCookProgressScaled(24);
        this.func_73729_b(this.field_147003_i + 79, this.field_147009_r + 34, 219, 50, displayInt + 1, 16);
    }
    
    @Override
    protected boolean shouldOpenGui(final int id) {
        return id != 3;
    }
    
    private int getCookProgressScaled(final int i) {
        return this.robit.furnaceCookTime * i / 200;
    }
    
    private int getBurnTimeRemainingScaled(final int i) {
        if (this.robit.currentItemBurnTime == 0) {
            this.robit.currentItemBurnTime = 200;
        }
        return this.robit.furnaceBurnTime * i / this.robit.currentItemBurnTime;
    }
}
