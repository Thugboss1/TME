// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.chemical;

import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.api.gas.GasTank;
import java.util.Iterator;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.oredict.OreDictionary;
import mekanism.common.recipe.machines.CrystallizerRecipe;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.api.gas.OreGas;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiProgress;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.tab.GuiTransporterConfigTab;
import mekanism.client.gui.element.tab.GuiSideConfigurationTab;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.GuiRedstoneControl;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerChemicalCrystallizer;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.api.gas.Gas;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityChemicalCrystallizer;
import mekanism.client.gui.GuiMekanismTile;

@SideOnly(Side.CLIENT)
public class GuiChemicalCrystallizer extends GuiMekanismTile<TileEntityChemicalCrystallizer>
{
    private List<ItemStack> iterStacks;
    private ItemStack renderStack;
    private int stackSwitch;
    private int stackIndex;
    private Gas prevGas;
    
    public GuiChemicalCrystallizer(final InventoryPlayer inventory, final TileEntityChemicalCrystallizer tile) {
        super(tile, new ContainerChemicalCrystallizer(inventory, tile));
        this.iterStacks = new ArrayList<ItemStack>();
        this.renderStack = ItemStack.field_190927_a;
        this.stackSwitch = 0;
        this.stackIndex = 0;
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiPowerBar(this, (IStrictEnergyStorage)this.tileEntity, resource, 160, 23));
        this.addGuiElement(new GuiSideConfigurationTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiTransporterConfigTab(this, 34, this.tileEntity, resource));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String multiplier = MekanismUtils.getEnergyDisplay(((TileEntityChemicalCrystallizer)this.tileEntity).energyPerTick);
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + multiplier + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityChemicalCrystallizer)this.tileEntity).getMaxEnergy() - ((TileEntityChemicalCrystallizer)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityChemicalCrystallizer)this.tileEntity).inputTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 5, 4));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.EXTRA, this, resource, 5, 64).with(GuiSlot.SlotOverlay.PLUS));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.POWER, this, resource, 154, 4).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.OUTPUT, this, resource, 130, 56));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntityChemicalCrystallizer)GuiChemicalCrystallizer.this.tileEntity).getScaledProgress();
            }
        }, GuiProgress.ProgressBar.LARGE_RIGHT, this, resource, 51, 60));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), 37, 4, 4210752);
        if (((TileEntityChemicalCrystallizer)this.tileEntity).inputTank.getGas() != null) {
            this.field_146289_q.func_78276_b(((TileEntityChemicalCrystallizer)this.tileEntity).inputTank.getGas().getGas().getLocalizedName(), 29, 15, 52480);
            if (((TileEntityChemicalCrystallizer)this.tileEntity).inputTank.getGas().getGas() instanceof OreGas) {
                this.field_146289_q.func_78276_b("(" + ((OreGas)((TileEntityChemicalCrystallizer)this.tileEntity).inputTank.getGas().getGas()).getOreName() + ")", 29, 24, 52480);
            }
            else {
                final CrystallizerRecipe recipe = ((TileEntityChemicalCrystallizer)this.tileEntity).getRecipe();
                if (recipe == null) {
                    this.field_146289_q.func_78276_b("(" + LangUtils.localize("gui.noRecipe") + ")", 29, 24, 52480);
                }
                else {
                    this.field_146289_q.func_78276_b("(" + ((ItemStackOutput)recipe.recipeOutput).output.func_82833_r() + ")", 29, 24, 52480);
                }
            }
        }
        this.renderItem(this.renderStack, 131, 14);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiChemicalCrystallizer.png");
    }
    
    private Gas getInputGas() {
        return (((TileEntityChemicalCrystallizer)this.tileEntity).inputTank.getGas() != null) ? ((TileEntityChemicalCrystallizer)this.tileEntity).inputTank.getGas().getGas() : null;
    }
    
    private void resetStacks() {
        this.iterStacks.clear();
        this.renderStack = ItemStack.field_190927_a;
        this.stackSwitch = 0;
        this.stackIndex = -1;
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (this.prevGas != this.getInputGas()) {
            this.prevGas = this.getInputGas();
            boolean reset = false;
            if (this.prevGas == null || !(this.prevGas instanceof OreGas) || !((OreGas)this.prevGas).isClean()) {
                reset = true;
                this.resetStacks();
            }
            if (!reset) {
                final OreGas gas = (OreGas)this.prevGas;
                final String oreDictName = "ore" + gas.getName().substring(5);
                this.updateStackList(oreDictName);
            }
        }
        if (this.stackSwitch > 0) {
            --this.stackSwitch;
        }
        if (this.stackSwitch == 0 && this.iterStacks != null && this.iterStacks.size() > 0) {
            this.stackSwitch = 20;
            if (this.stackIndex == -1 || this.stackIndex == this.iterStacks.size() - 1) {
                this.stackIndex = 0;
            }
            else if (this.stackIndex < this.iterStacks.size() - 1) {
                ++this.stackIndex;
            }
            this.renderStack = this.iterStacks.get(this.stackIndex);
        }
        else if (this.iterStacks != null && this.iterStacks.size() == 0) {
            this.renderStack = ItemStack.field_190927_a;
        }
    }
    
    private void updateStackList(final String oreName) {
        if (this.iterStacks == null) {
            this.iterStacks = new ArrayList<ItemStack>();
        }
        else {
            this.iterStacks.clear();
        }
        final List<String> keys = new ArrayList<String>();
        for (final String s : OreDictionary.getOreNames()) {
            if (oreName.equals(s) || oreName.equals("*")) {
                keys.add(s);
            }
            else {
                final boolean endsWith = oreName.endsWith("*");
                final boolean startsWith = oreName.startsWith("*");
                if (endsWith && !startsWith) {
                    if (s.startsWith(oreName.substring(0, oreName.length() - 1))) {
                        keys.add(s);
                    }
                }
                else if (startsWith && !endsWith) {
                    if (s.endsWith(oreName.substring(1))) {
                        keys.add(s);
                    }
                }
                else if (startsWith && s.contains(oreName.substring(1, oreName.length() - 1))) {
                    keys.add(s);
                }
            }
        }
        for (final String key : keys) {
            for (final ItemStack stack : OreDictionary.getOres(key, false)) {
                final ItemStack toAdd = stack.func_77946_l();
                if (!this.iterStacks.contains(stack) && toAdd.func_77973_b() instanceof ItemBlock) {
                    this.iterStacks.add(stack.func_77946_l());
                }
            }
        }
        this.stackSwitch = 0;
        this.stackIndex = -1;
    }
}
