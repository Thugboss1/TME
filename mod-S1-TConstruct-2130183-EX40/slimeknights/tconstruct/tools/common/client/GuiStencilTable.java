// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.client;

import slimeknights.tconstruct.library.Util;
import slimeknights.tconstruct.library.client.Icons;
import slimeknights.tconstruct.tools.common.network.StencilTableSelectionPacket;
import net.minecraft.inventory.Container;
import slimeknights.mantle.client.gui.GuiMultiModule;
import slimeknights.tconstruct.tools.common.inventory.ContainerStencilTable;
import slimeknights.mantle.client.gui.GuiModule;
import slimeknights.tconstruct.tools.common.inventory.ContainerTinkerStation;
import slimeknights.tconstruct.tools.common.tileentity.TileStencilTable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import slimeknights.tconstruct.tools.common.inventory.ContainerPatternChest;
import slimeknights.tconstruct.tools.common.client.module.GuiSideInventory;
import slimeknights.tconstruct.tools.common.client.module.GuiButtonsStencilTable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiStencilTable extends GuiTinkerStation
{
    private static final ResourceLocation BACKGROUND;
    public static final int Column_Count = 4;
    protected GuiButtonsStencilTable buttons;
    protected GuiSideInventory sideInventory;
    protected ContainerPatternChest.DynamicChestInventory chestContainer;
    
    public GuiStencilTable(final InventoryPlayer playerInv, final World world, final BlockPos pos, final TileStencilTable tile) {
        super(world, pos, (ContainerTinkerStation<?>)tile.createContainer(playerInv, world, pos));
        this.addModule((GuiModule)(this.buttons = new GuiButtonsStencilTable(this, this.field_147002_h, false)));
        if (this.field_147002_h instanceof ContainerStencilTable) {
            final ContainerStencilTable container = (ContainerStencilTable)this.field_147002_h;
            this.chestContainer = (ContainerPatternChest.DynamicChestInventory)container.getSubContainer((Class)ContainerPatternChest.DynamicChestInventory.class);
            if (this.chestContainer != null) {
                this.addModule((GuiModule)(this.sideInventory = new GuiSideInventory(this, (Container)this.chestContainer, this.chestContainer.getSizeInventory(), this.chestContainer.columns, true, false)));
            }
        }
    }
    
    public void onSelectionPacket(final StencilTableSelectionPacket packet) {
        this.buttons.setSelectedbuttonByItem(packet.output);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.drawBackground(GuiStencilTable.BACKGROUND);
        if (this.sideInventory != null) {
            this.sideInventory.updateSlotCount(this.chestContainer.getSizeInventory());
        }
        this.drawIcon(this.field_147002_h.func_75139_a(0), Icons.ICON_Pattern);
        super.func_146976_a(partialTicks, mouseX, mouseY);
    }
    
    static {
        BACKGROUND = Util.getResource("textures/gui/stenciltable.png");
    }
}
