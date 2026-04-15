// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import java.io.IOException;
import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.Mekanism;
import mekanism.api.TileNetworkList;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiProgress;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.client.gui.element.tab.GuiTransporterConfigTab;
import mekanism.client.gui.element.tab.GuiSideConfigurationTab;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerMetallurgicInfuser;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityMetallurgicInfuser;

@SideOnly(Side.CLIENT)
public class GuiMetallurgicInfuser extends GuiMekanismTile<TileEntityMetallurgicInfuser>
{
    public GuiMetallurgicInfuser(final InventoryPlayer inventory, final TileEntityMetallurgicInfuser tile) {
        super(tile, new ContainerMetallurgicInfuser(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSideConfigurationTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiTransporterConfigTab(this, 34, this.tileEntity, resource));
        this.addGuiElement(new GuiPowerBar(this, (IStrictEnergyStorage)this.tileEntity, resource, 164, 15));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String multiplier = MekanismUtils.getEnergyDisplay(((TileEntityMetallurgicInfuser)this.tileEntity).energyPerTick);
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + multiplier + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityMetallurgicInfuser)this.tileEntity).getMaxEnergy() - ((TileEntityMetallurgicInfuser)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.EXTRA, this, resource, 16, 34));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.INPUT, this, resource, 50, 42));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.POWER, this, resource, 142, 34).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.OUTPUT, this, resource, 108, 42));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntityMetallurgicInfuser)GuiMetallurgicInfuser.this.tileEntity).getScaledProgress();
            }
        }, GuiProgress.ProgressBar.MEDIUM, this, resource, 70, 46));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), 45, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (xAxis >= 7 && xAxis <= 11 && yAxis >= 17 && yAxis <= 69) {
            this.displayTooltip((((TileEntityMetallurgicInfuser)this.tileEntity).infuseStored.getType() != null) ? (((TileEntityMetallurgicInfuser)this.tileEntity).infuseStored.getType().getLocalizedName() + ": " + ((TileEntityMetallurgicInfuser)this.tileEntity).infuseStored.getAmount()) : LangUtils.localize("gui.empty"), xAxis, yAxis);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        if (((TileEntityMetallurgicInfuser)this.tileEntity).infuseStored.getType() != null) {
            this.field_146297_k.field_71446_o.func_110577_a(TextureMap.field_110575_b);
            final int displayInt = ((TileEntityMetallurgicInfuser)this.tileEntity).getScaledInfuseLevel(52);
            this.drawTexturedRectFromIcon(this.field_147003_i + 7, this.field_147009_r + 17 + 52 - displayInt, ((TileEntityMetallurgicInfuser)this.tileEntity).infuseStored.getType().sprite, 4, displayInt);
        }
    }
    
    @Override
    protected void func_73864_a(final int x, final int y, final int button) throws IOException {
        super.func_73864_a(x, y, button);
        if (button == 0) {
            final int xAxis = x - this.field_147003_i;
            final int yAxis = y - this.field_147009_r;
            if (xAxis > 148 && xAxis < 168 && yAxis > 73 && yAxis < 82) {
                final TileNetworkList data = TileNetworkList.withContents(0);
                Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
                SoundHandler.playSound(SoundEvents.field_187909_gi);
            }
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiMetallurgicInfuser.png");
    }
}
