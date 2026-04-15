// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar.tiles;

import java.io.IOException;
import ic2.api.network.IGrowingBuffer;
import ic2.core.network.DataEncoder;
import ic2.api.network.INetworkCustomEncoder;
import java.util.Arrays;
import com.chocohead.advsolar.gui.TransparentDynamicGUI;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.inventory.IInventory;
import ic2.core.gui.dynamic.DynamicContainer;
import ic2.core.gui.dynamic.GuiParser;
import ic2.core.ContainerBase;
import net.minecraft.entity.player.EntityPlayer;
import ic2.core.init.Localization;
import net.minecraft.client.util.ITooltipFlag;
import ic2.api.energy.tile.IEnergyEmitter;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import ic2.core.util.StackUtil;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.nbt.NBTBase;
import ic2.api.recipe.MachineRecipeResult;
import net.minecraft.nbt.NBTTagCompound;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.common.MinecraftForge;
import ic2.core.util.Util;
import ic2.api.recipe.IMachineRecipeManager;
import ic2.core.network.GuiSynced;
import ic2.core.util.Tuple;
import ic2.core.block.invslot.InvSlotOutput;
import net.minecraft.item.ItemStack;
import com.chocohead.advsolar.IMolecularTransformerRecipeManager;
import ic2.core.block.invslot.InvSlotProcessable;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import ic2.core.gui.dynamic.IGuiValueProvider;
import ic2.core.IHasGui;
import ic2.api.energy.tile.IEnergySink;
import ic2.core.block.TileEntityInventory;

public class TileEntityMolecularAssembler extends TileEntityInventory implements IEnergySink, IHasGui, IGuiValueProvider
{
    protected static final List<AxisAlignedBB> AABBs;
    protected static final byte MAX_TIME_WAIT = 40;
    public final InvSlotProcessable<IMolecularTransformerRecipeManager.Input, ItemStack, ItemStack> inputSlot;
    public final InvSlotOutput outputSlot;
    @GuiSynced
    protected Tuple.T2<ItemStack, MolecularOutput> currentRecipe;
    private boolean addedToEnet;
    protected double energyIn;
    protected double energyGiven;
    @GuiSynced
    protected double lastEnergyGiven;
    @GuiSynced
    protected double energyUsed;
    protected byte wait;
    
    public TileEntityMolecularAssembler() {
        this.inputSlot = new InvSlotProcessable<IMolecularTransformerRecipeManager.Input, ItemStack, ItemStack>(this, "input", 1, IMolecularTransformerRecipeManager.RECIPES) {
            protected ItemStack getInput(final ItemStack stack) {
                return stack;
            }
            
            protected void setInput(final ItemStack input) {
                this.put(input);
            }
        };
        this.outputSlot = new InvSlotOutput((TileEntityInventory)this, "output", 1);
        this.comparator.setUpdate(() -> (this.currentRecipe == null) ? 0 : ((int)Util.lerp(0.0, 15.0, this.energyUsed / ((MolecularOutput)this.currentRecipe.b).totalEU)));
    }
    
    protected void onLoaded() {
        super.onLoaded();
        if (!this.field_145850_b.field_72995_K) {
            MinecraftForge.EVENT_BUS.post((Event)new EnergyTileLoadEvent((IEnergyTile)this));
            this.addedToEnet = true;
        }
    }
    
    protected void onUnloaded() {
        super.onUnloaded();
        if (this.addedToEnet) {
            MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent((IEnergyTile)this));
            this.addedToEnet = false;
        }
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.energyUsed = nbt.func_74769_h("energyUsed");
        if (nbt.func_74764_b("recipe")) {
            final ItemStack input = new ItemStack(nbt.func_74775_l("recipe"));
            if (input != null) {
                final MachineRecipeResult<IMolecularTransformerRecipeManager.Input, ItemStack, ItemStack> output = (MachineRecipeResult<IMolecularTransformerRecipeManager.Input, ItemStack, ItemStack>)IMolecularTransformerRecipeManager.RECIPES.apply((Object)input, false);
                if (output != null) {
                    this.currentRecipe = (Tuple.T2<ItemStack, MolecularOutput>)new Tuple.T2((Object)input, (Object)new MolecularOutput(output));
                }
            }
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74780_a("energyUsed", this.energyUsed);
        if (this.currentRecipe != null) {
            nbt.func_74782_a("recipe", (NBTBase)((ItemStack)this.currentRecipe.a).func_77955_b(new NBTTagCompound()));
        }
        return nbt;
    }
    
    public List<String> getNetworkedFields() {
        final List<String> out = super.getNetworkedFields();
        out.add("energyUsed");
        out.add("energyIn");
        return out;
    }
    
    protected void updateEntityServer() {
        super.updateEntityServer();
        boolean nextActive = this.getActive();
        boolean updateInv = false;
        if (this.currentRecipe == null) {
            if (!this.inputSlot.isEmpty()) {
                updateInv = (nextActive = this.canWork());
            }
            else {
                nextActive = false;
            }
        }
        else {
            nextActive = true;
        }
        this.lastEnergyGiven = this.energyGiven;
        this.energyGiven = 0.0;
        if (nextActive) {
            if (this.energyIn <= 0.0) {
                this.energyIn = 0.0;
                final byte wait = this.wait;
                this.wait = (byte)(wait + 1);
                if (wait >= 40) {
                    nextActive = false;
                }
            }
            else {
                this.wait = 0;
                final double energyLeft = this.getDemandedEnergy();
                if (energyLeft > this.energyIn) {
                    this.energyUsed += this.energyIn;
                    this.energyIn = 0.0;
                }
                else {
                    this.energyIn -= energyLeft;
                    this.outputSlot.add(((MolecularOutput)this.currentRecipe.b).output);
                    this.currentRecipe = null;
                    this.energyUsed = 0.0;
                    updateInv = true;
                }
            }
        }
        if (this.getActive() != nextActive) {
            this.setActive(nextActive);
            this.func_145831_w().func_180500_c(EnumSkyBlock.BLOCK, this.field_174879_c);
        }
        if (updateInv) {
            this.func_70296_d();
        }
    }
    
    protected boolean canWork() {
        final MachineRecipeResult<IMolecularTransformerRecipeManager.Input, ItemStack, ItemStack> result = (MachineRecipeResult<IMolecularTransformerRecipeManager.Input, ItemStack, ItemStack>)this.inputSlot.process();
        if (result != null && this.outputSlot.canAdd(StackUtil.copy((ItemStack)result.getOutput()))) {
            this.currentRecipe = (Tuple.T2<ItemStack, MolecularOutput>)new Tuple.T2((Object)this.inputSlot.get().func_77946_l(), (Object)new MolecularOutput(result));
            this.inputSlot.consume((MachineRecipeResult)result);
            return true;
        }
        return false;
    }
    
    protected List<AxisAlignedBB> getAabbs(final boolean forCollision) {
        return TileEntityMolecularAssembler.AABBs;
    }
    
    @SideOnly(Side.CLIENT)
    protected boolean shouldSideBeRendered(final EnumFacing side, final BlockPos otherPos) {
        return false;
    }
    
    public boolean canRenderBreaking() {
        return true;
    }
    
    protected int getLightValue() {
        return this.getActive() ? 12 : 0;
    }
    
    public void onNetworkUpdate(final String field) {
        super.onNetworkUpdate(field);
        if (field.equals("active")) {
            this.func_145831_w().func_180500_c(EnumSkyBlock.BLOCK, this.field_174879_c);
        }
    }
    
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing side) {
        return true;
    }
    
    public int getSinkTier() {
        return 14;
    }
    
    public double getDemandedEnergy() {
        return (this.currentRecipe == null) ? (this.energyGiven = 0.0) : (((MolecularOutput)this.currentRecipe.b).totalEU - this.energyUsed);
    }
    
    public double injectEnergy(final EnumFacing directionFrom, final double amount, final double voltage) {
        this.energyGiven += amount;
        final double wanted = this.getDemandedEnergy();
        if (wanted == 0.0) {
            return amount;
        }
        if (wanted >= amount) {
            this.energyIn += amount;
            return 0.0;
        }
        final double in = amount - wanted;
        this.energyIn += in;
        return amount - in;
    }
    
    @SideOnly(Side.CLIENT)
    public void addInformation(final ItemStack stack, final List<String> tooltip, final ITooltipFlag advanced) {
        super.addInformation(stack, (List)tooltip, advanced);
        tooltip.add(Localization.translate("ic2.item.tooltip.PowerTier", new Object[] { this.getSinkTier() }));
    }
    
    public ContainerBase<TileEntityMolecularAssembler> getGuiContainer(final EntityPlayer player) {
        return (ContainerBase<TileEntityMolecularAssembler>)DynamicContainer.create((IInventory)this, player, GuiParser.parse(this.teBlock));
    }
    
    @SideOnly(Side.CLIENT)
    public GuiScreen getGui(final EntityPlayer player, final boolean isAdmin) {
        return (GuiScreen)TransparentDynamicGUI.create(this, player, GuiParser.parse(this.teBlock));
    }
    
    public void onGuiClosed(final EntityPlayer player) {
    }
    
    public double getGuiValue(final String name) {
        if ("progress".equals(name)) {
            return (this.currentRecipe == null) ? 0.0 : (this.energyUsed / ((MolecularOutput)this.currentRecipe.b).totalEU);
        }
        throw new IllegalArgumentException("Unexpected GUI value requested: " + name);
    }
    
    @SideOnly(Side.CLIENT)
    public String getInput() {
        return (this.currentRecipe == null) ? "" : ((ItemStack)this.currentRecipe.a).func_82833_r();
    }
    
    @SideOnly(Side.CLIENT)
    public String getOutput() {
        return (this.currentRecipe == null) ? "" : ((MolecularOutput)this.currentRecipe.b).output.func_82833_r();
    }
    
    @SideOnly(Side.CLIENT)
    public String getEnergyNeeded() {
        return (this.currentRecipe == null) ? "" : String.format("%,d %s", ((MolecularOutput)this.currentRecipe.b).totalEU, Localization.translate("ic2.generic.text.EU"));
    }
    
    @SideOnly(Side.CLIENT)
    public String getEU() {
        return (this.currentRecipe == null) ? "" : String.format("%,.0f %s", this.lastEnergyGiven, Localization.translate("ic2.generic.text.EUt"));
    }
    
    @SideOnly(Side.CLIENT)
    public String getPercent() {
        return (this.currentRecipe == null) ? "" : String.format("%,.0f%%", this.energyUsed * 100.0 / ((MolecularOutput)this.currentRecipe.b).totalEU);
    }
    
    static {
        AABBs = Arrays.asList(new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 1.0, 0.75), new AxisAlignedBB(0.05, 0.0, 0.2, 0.6, 1.0, 0.8));
    }
    
    public static final class MolecularOutput implements INetworkCustomEncoder
    {
        public final ItemStack output;
        public final int totalEU;
        
        public MolecularOutput(final MachineRecipeResult<IMolecularTransformerRecipeManager.Input, ItemStack, ItemStack> result) {
            this((ItemStack)result.getOutput(), ((IMolecularTransformerRecipeManager.Input)result.getRecipe().getInput()).totalEU);
        }
        
        private MolecularOutput(final ItemStack output, final int totalEU) {
            this.output = output;
            this.totalEU = totalEU;
        }
        
        public static void registerNetwork() {
            DataEncoder.addNetworkEncoder((Class)MolecularOutput.class, (INetworkCustomEncoder)new MolecularOutput(null, 0));
        }
        
        public boolean isThreadSafe() {
            return true;
        }
        
        public void encode(final IGrowingBuffer buffer, final Object instance) throws IOException {
            final MolecularOutput mo = (MolecularOutput)instance;
            DataEncoder.encode(buffer, (Object)mo.output, false);
            DataEncoder.encode(buffer, (Object)mo.totalEU, false);
        }
        
        public Object decode(final IGrowingBuffer buffer) throws IOException {
            return new MolecularOutput((ItemStack)DataEncoder.decode(buffer, DataEncoder.EncodedType.ItemStack), (int)DataEncoder.decode(buffer, DataEncoder.EncodedType.Integer));
        }
    }
}
