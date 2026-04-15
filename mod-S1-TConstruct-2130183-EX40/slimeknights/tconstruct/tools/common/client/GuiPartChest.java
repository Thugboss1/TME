// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.client;

import slimeknights.tconstruct.tools.common.client.module.GuiGeneric;
import slimeknights.mantle.client.gui.GuiModule;
import slimeknights.mantle.client.gui.GuiMultiModule;
import slimeknights.tconstruct.tools.common.inventory.ContainerPartChest;
import slimeknights.mantle.inventory.BaseContainer;
import slimeknights.tconstruct.tools.common.inventory.ContainerTinkerStation;
import slimeknights.tconstruct.tools.common.tileentity.TilePartChest;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import slimeknights.mantle.client.gui.GuiElementScalable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiPartChest extends GuiTinkerStation
{
    protected static final GuiElementScalable background;
    public GuiScalingChest guiInventory;
    
    public GuiPartChest(final InventoryPlayer playerInv, final World world, final BlockPos pos, final TilePartChest tile) {
        super(world, pos, (ContainerTinkerStation<?>)tile.createContainer(playerInv, world, pos));
        this.addModule((GuiModule)(this.guiInventory = new GuiScalingChest(this, (BaseContainer)this.container.getSubContainer((Class)ContainerPartChest.DynamicChestInventory.class))));
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.drawBackground(GuiPartChest.BLANK_BACK);
        this.guiInventory.update(mouseX, mouseY);
        super.func_146976_a(partialTicks, mouseX, mouseY);
    }
    
    static {
        background = GuiGeneric.slotEmpty;
    }
}
