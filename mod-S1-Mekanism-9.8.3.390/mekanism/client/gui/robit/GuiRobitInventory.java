// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.robit;

import mekanism.common.util.LangUtils;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.robit.ContainerRobitInventory;
import mekanism.common.entity.EntityRobit;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiRobitInventory extends GuiRobit
{
    public GuiRobitInventory(final InventoryPlayer inventory, final EntityRobit entity) {
        super(entity, new ContainerRobitInventory(inventory, entity));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.robit.inventory"), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 93, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected String getBackgroundImage() {
        return "GuiRobitInventory.png";
    }
    
    @Override
    protected boolean shouldOpenGui(final int id) {
        return id != 2;
    }
}
