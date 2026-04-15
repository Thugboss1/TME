// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.common.util.LangUtils;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import net.minecraft.inventory.IInventory;
import mekanism.common.inventory.InventoryPersonalChest;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerPersonalChest;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityPersonalChest;

@SideOnly(Side.CLIENT)
public class GuiPersonalChest extends GuiMekanismTile<TileEntityPersonalChest>
{
    public GuiPersonalChest(final InventoryPlayer inventory, final TileEntityPersonalChest tile) {
        super(tile, new ContainerPersonalChest(inventory, tile));
        this.field_146999_f += 26;
        this.field_147000_g += 64;
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, this.getGuiLocation()));
    }
    
    public GuiPersonalChest(final InventoryPlayer inventory, final InventoryPersonalChest inv) {
        super(null, new ContainerPersonalChest(inventory, (IInventory)inv));
        this.field_146999_f += 26;
        this.field_147000_g += 64;
        this.addGuiElement(new GuiSecurityTab(this, this.getGuiLocation(), inv.currentHand));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(LangUtils.localize("tile.MachineBlock.PersonalChest.name"), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiPersonalChest.png");
    }
}
