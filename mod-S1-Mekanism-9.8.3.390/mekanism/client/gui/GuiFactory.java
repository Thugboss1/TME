// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import java.io.IOException;
import net.minecraft.item.ItemStack;
import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.Mekanism;
import mekanism.api.TileNetworkList;
import mekanism.common.item.ItemGaugeDropper;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.tier.FactoryTier;
import mekanism.api.infuse.InfuseType;
import mekanism.api.gas.GasStack;
import mekanism.common.base.IFactory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButtonImage;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.tab.GuiSortingTab;
import mekanism.client.gui.element.tab.GuiTransporterConfigTab;
import mekanism.client.gui.element.tab.GuiSideConfigurationTab;
import mekanism.client.gui.element.GuiRecipeType;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerFactory;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityFactory;

@SideOnly(Side.CLIENT)
public class GuiFactory extends GuiMekanismTile<TileEntityFactory>
{
    private GuiButton infuserDumpButton;
    
    public GuiFactory(final InventoryPlayer inventory, final TileEntityFactory tile) {
        super(tile, new ContainerFactory(inventory, tile));
        this.infuserDumpButton = null;
        this.field_147000_g += 11;
        final ResourceLocation resource = ((TileEntityFactory)this.tileEntity).tier.guiLocation;
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiRecipeType(this, (TileEntityFactory)this.tileEntity, resource));
        this.addGuiElement(new GuiSideConfigurationTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiTransporterConfigTab(this, 34, this.tileEntity, resource));
        this.addGuiElement(new GuiSortingTab(this, (TileEntityFactory)this.tileEntity, resource));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String multiplier = MekanismUtils.getEnergyDisplay(((TileEntityFactory)this.tileEntity).lastUsage);
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + multiplier + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityFactory)this.tileEntity).getMaxEnergy() - ((TileEntityFactory)this.tileEntity).getEnergy()));
        }, this, resource));
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.add(this.infuserDumpButton = (GuiButton)new GuiButtonImage(1, this.field_147003_i + 6, this.field_147009_r + 44, 21, 10, 147, 72, 0, MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiMetallurgicInfuser.png")) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (((TileEntityFactory)GuiFactory.this.tileEntity).getRecipeType() == IFactory.RecipeType.INFUSING) {
                    super.func_191745_a(mc, mouseX, mouseY, partialTicks);
                }
            }
            
            public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
                return ((TileEntityFactory)GuiFactory.this.tileEntity).getRecipeType() == IFactory.RecipeType.INFUSING && super.func_146116_c(mc, mouseX, mouseY);
            }
        });
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntityFactory)this.tileEntity).func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(((TileEntityFactory)this.tileEntity).func_70005_c_()) / 2, 4, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 93 + 2, 4210752);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (xAxis >= 165 && xAxis <= 169 && yAxis >= 17 && yAxis <= 69) {
            this.displayTooltip(MekanismUtils.getEnergyDisplay(((TileEntityFactory)this.tileEntity).getEnergy(), ((TileEntityFactory)this.tileEntity).getMaxEnergy()), xAxis, yAxis);
        }
        else if (xAxis >= 8 && xAxis <= 168 && yAxis >= 78 && yAxis <= 83) {
            if (((TileEntityFactory)this.tileEntity).getRecipeType().getFuelType() == IFactory.MachineFuelType.ADVANCED) {
                final GasStack gasStack = ((TileEntityFactory)this.tileEntity).gasTank.getGas();
                this.displayTooltip((gasStack != null) ? (gasStack.getGas().getLocalizedName() + ": " + ((TileEntityFactory)this.tileEntity).gasTank.getStored()) : LangUtils.localize("gui.none"), xAxis, yAxis);
            }
            else if (((TileEntityFactory)this.tileEntity).getRecipeType() == IFactory.RecipeType.INFUSING) {
                final InfuseType type = ((TileEntityFactory)this.tileEntity).infuseStored.getType();
                this.displayTooltip((type != null) ? (type.getLocalizedName() + ": " + ((TileEntityFactory)this.tileEntity).infuseStored.getAmount()) : LangUtils.localize("gui.empty"), xAxis, yAxis);
            }
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        int displayInt = ((TileEntityFactory)this.tileEntity).getScaledEnergyLevel(52);
        this.func_73729_b(this.field_147003_i + 165, this.field_147009_r + 17 + 52 - displayInt, 176, 52 - displayInt, 4, displayInt);
        final int xOffset = (((TileEntityFactory)this.tileEntity).tier == FactoryTier.BASIC) ? 59 : ((((TileEntityFactory)this.tileEntity).tier == FactoryTier.ADVANCED) ? 39 : 33);
        final int xDistance = (((TileEntityFactory)this.tileEntity).tier == FactoryTier.BASIC) ? 38 : ((((TileEntityFactory)this.tileEntity).tier == FactoryTier.ADVANCED) ? 26 : 19);
        for (int i = 0; i < ((TileEntityFactory)this.tileEntity).tier.processes; ++i) {
            final int xPos = xOffset + i * xDistance;
            displayInt = ((TileEntityFactory)this.tileEntity).getScaledProgress(20, i);
            this.func_73729_b(this.field_147003_i + xPos, this.field_147009_r + 33, 176, 52, 8, displayInt);
        }
        if (((TileEntityFactory)this.tileEntity).getRecipeType().getFuelType() == IFactory.MachineFuelType.ADVANCED) {
            if (((TileEntityFactory)this.tileEntity).getScaledGasLevel(160) > 0) {
                final GasStack gas = ((TileEntityFactory)this.tileEntity).gasTank.getGas();
                if (gas != null) {
                    MekanismRenderer.color(gas);
                    this.displayGauge(8, 78, ((TileEntityFactory)this.tileEntity).getScaledGasLevel(160), 5, gas.getGas().getSprite());
                    MekanismRenderer.resetColor();
                }
            }
        }
        else if (((TileEntityFactory)this.tileEntity).getRecipeType() == IFactory.RecipeType.INFUSING && ((TileEntityFactory)this.tileEntity).getScaledInfuseLevel(160) > 0) {
            this.displayGauge(8, 78, ((TileEntityFactory)this.tileEntity).getScaledInfuseLevel(160), 5, ((TileEntityFactory)this.tileEntity).infuseStored.getType().sprite);
        }
    }
    
    public void displayGauge(final int xPos, final int yPos, final int sizeX, final int sizeY, final TextureAtlasSprite icon) {
        if (icon != null) {
            this.field_146297_k.field_71446_o.func_110577_a(TextureMap.field_110575_b);
            this.func_175175_a(this.field_147003_i + xPos, this.field_147009_r + yPos, icon, sizeX, sizeY);
        }
    }
    
    @Override
    protected void func_73864_a(final int x, final int y, final int button) throws IOException {
        super.func_73864_a(x, y, button);
        if (button == 0 || Keyboard.isKeyDown(42)) {
            final int xAxis = x - this.field_147003_i;
            final int yAxis = y - this.field_147009_r;
            if (xAxis > 8 && xAxis < 168 && yAxis > 78 && yAxis < 83) {
                final ItemStack stack = this.field_146297_k.field_71439_g.field_71071_by.func_70445_o();
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemGaugeDropper) {
                    final TileNetworkList data = TileNetworkList.withContents(1);
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
                    SoundHandler.playSound(SoundEvents.field_187909_gi);
                }
            }
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return ((TileEntityFactory)this.tileEntity).tier.guiLocation;
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        super.func_146284_a(button);
        if (button == this.infuserDumpButton) {
            final TileNetworkList data = TileNetworkList.withContents(1);
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
            SoundHandler.playSound(SoundEvents.field_187909_gi);
        }
    }
}
