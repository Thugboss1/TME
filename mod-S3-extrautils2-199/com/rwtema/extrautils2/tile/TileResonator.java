// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.gui.backend.WidgetTextData;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import java.util.List;
import com.rwtema.extrautils2.gui.backend.WidgetProgressArrowTimer;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.entity.player.InventoryPlayer;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.Iterables;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import com.rwtema.extrautils2.crafting.ResonatorRecipe;
import com.rwtema.extrautils2.itemhandler.ConcatItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.rwtema.extrautils2.itemhandler.PublicWrapper;
import java.util.Iterator;
import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.itemhandler.XUTileItemStackHandler;
import com.rwtema.extrautils2.power.IPower;
import com.rwtema.extrautils2.power.PowerManager;
import java.util.EnumSet;
import com.rwtema.extrautils2.transfernodes.Upgrade;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import com.rwtema.extrautils2.itemhandler.SingleStackHandler;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerUpgrades;
import com.rwtema.extrautils2.api.resonator.IResonatorRecipe;
import java.util.ArrayList;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import com.rwtema.extrautils2.power.IWorldPowerMultiplier;
import net.minecraft.util.ITickable;

public class TileResonator extends TilePower implements ITickable, IWorldPowerMultiplier, IDynamicHandler
{
    public static final ArrayList<IResonatorRecipe> resonatorRecipes;
    public final float MULTIPLIER = 0.01f;
    public SingleStackHandlerUpgrades upgrades;
    IResonatorRecipe currentRecipe;
    int progress;
    ItemStack displayStack;
    private SingleStackHandler OUTPUT;
    private ItemStackHandler INPUT;
    private IItemHandler handler;
    
    public TileResonator() {
        this.upgrades = this.registerNBT("upgrades", new SingleStackHandlerUpgrades((EnumSet)EnumSet.of(Upgrade.SPEED)) {
            @Override
            protected void onContentsChanged() {
                TileResonator.this.func_70296_d();
                PowerManager.instance.markDirty(TileResonator.this);
            }
        });
        this.currentRecipe = null;
        this.progress = 0;
        this.OUTPUT = new SingleStackHandler() {
            @Override
            protected void onContentsChanged() {
                TileResonator.this.onInputChanged();
            }
        };
        this.INPUT = new XUTileItemStackHandler(1, (XUTile)this) {
            @Override
            protected void onContentsChanged(final int slot) {
                super.onContentsChanged(slot);
                TileResonator.this.onInputChanged();
            }
            
            protected int getStackLimit(final int slot, @Nonnull final ItemStack stack) {
                if (!StackHelper.isNull(stack)) {
                    for (final IResonatorRecipe resonatorRecipe : TileResonator.resonatorRecipes) {
                        if (resonatorRecipe.matches(stack) && StackHelper.getStacksize(stack) >= resonatorRecipe.getNumberOfInputsToConsume(stack)) {
                            return super.getStackLimit(slot, stack);
                        }
                    }
                }
                return 0;
            }
        };
        this.handler = ConcatItemHandler.concatNonNull((IItemHandler)new PublicWrapper.Insert((IItemHandlerModifiable)this.INPUT), (IItemHandler)new PublicWrapper.Extract((IItemHandlerModifiable)this.OUTPUT));
    }
    
    public static void register(final ItemStack input, final ItemStack output, final int energy) {
        register(input, output, energy, false);
    }
    
    public static void register(final ItemStack input, final ItemStack output, final int energy, final boolean addOwnerTag) {
        final ResonatorRecipe recipe = new ResonatorRecipe(input, output, energy, addOwnerTag);
        register(recipe);
    }
    
    public static boolean register(final IResonatorRecipe recipe) {
        TileResonator.resonatorRecipes.add(recipe);
        return true;
    }
    
    protected Iterable<ItemStack> getDropHandler() {
        return Iterables.concat((Iterable)InventoryHelper.getItemHandlerIterator(this.handler), (Iterable)InventoryHelper.getItemHandlerIterator((IItemHandler)this.upgrades));
    }
    
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return this.handler;
    }
    
    private void onInputChanged() {
        this.currentRecipe = this.getPotentialOutput();
        this.func_70296_d();
        if (this.currentRecipe == null) {
            this.progress = 0;
            return;
        }
        if (!this.OUTPUT.isEmpty() && StackHelper.isNonNull(this.OUTPUT.insertItem(0, this.getOutputStack(), true))) {
            this.currentRecipe = null;
            this.progress = 0;
        }
    }
    
    public IResonatorRecipe getPotentialOutput() {
        final ItemStack input = this.INPUT.getStackInSlot(0);
        if (StackHelper.isNonNull(input)) {
            for (final IResonatorRecipe resonatorRecipe : TileResonator.resonatorRecipes) {
                if (resonatorRecipe.matches(input)) {
                    return resonatorRecipe;
                }
            }
        }
        return null;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K || !this.active || this.currentRecipe == null) {
            return;
        }
        final ItemStack inputStack = this.INPUT.getStackInSlot(0);
        if (!this.currentRecipe.shouldProgress(this, this.frequency(), inputStack)) {
            return;
        }
        this.progress += 4 * (1 + this.upgrades.getLevel(Upgrade.SPEED));
        this.func_70296_d();
        if (this.progress >= this.currentRecipe.getEnergy(inputStack)) {
            final ItemStack stack = this.getOutputStack();
            this.INPUT.extractItem(0, this.currentRecipe.getNumberOfInputsToConsume(inputStack), false);
            this.OUTPUT.insertItem(0, stack, false);
            this.progress = 0;
        }
    }
    
    private ItemStack getOutputStack() {
        final ItemStack stack = this.currentRecipe.getOutput(this.INPUT.getStackInSlot(0)).func_77946_l();
        if (this.currentRecipe.shouldAddOwnerTag()) {
            NBTHelper.getOrInitTagCompound(stack).func_74768_a("Freq", this.frequency);
        }
        return stack;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        compound.func_74782_a("Input", (NBTBase)this.INPUT.serializeNBT());
        compound.func_74782_a("Output", (NBTBase)this.OUTPUT.serializeNBT());
        compound.func_74768_a("Progress", this.progress);
        return compound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.INPUT.deserializeNBT(compound.func_74775_l("Input"));
        this.OUTPUT.deserializeNBT(compound.func_74775_l("Output"));
        this.progress = compound.func_74762_e("Progress");
        this.onInputChanged();
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    public float getPower() {
        return 1.0f;
    }
    
    @Override
    public IWorldPowerMultiplier getMultiplier() {
        return this;
    }
    
    public float multiplier(final World world) {
        final int level = this.upgrades.getLevel(Upgrade.SPEED);
        if (level == 0) {
            return this.progress * 0.01f;
        }
        return this.progress * 0.01f * (1 + level) + Upgrade.SPEED.getPowerUse(level);
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerResonator(player.field_71071_by);
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        super.addToDescriptionPacket(packet);
        final IResonatorRecipe recipe = this.getPotentialOutput();
        final ItemStack outStack = (recipe != null) ? recipe.getOutput(this.INPUT.getStackInSlot(0)) : null;
        packet.writeItemStack(outStack);
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        super.handleDescriptionPacket(packet);
        this.displayStack = packet.readItemStack();
    }
    
    public static IResonatorRecipe removeRecipe(final ItemStack stack) {
        final Iterator<IResonatorRecipe> iterator = TileResonator.resonatorRecipes.iterator();
        while (iterator.hasNext()) {
            final IResonatorRecipe resonatorRecipe = iterator.next();
            if (resonatorRecipe.matches(stack)) {
                iterator.remove();
                return resonatorRecipe;
            }
        }
        return null;
    }
    
    static {
        resonatorRecipes = new ArrayList<IResonatorRecipe>();
    }
    
    public class ContainerResonator extends DynamicContainerTile
    {
        public ContainerResonator(final InventoryPlayer inventory) {
            super(TileResonator.this, 30, 64);
            this.addTitle(Lang.getItemName(TileResonator.this.getXUBlock()), false);
            final WidgetProgressArrowTimer arrowTimer = new WidgetProgressArrowTimer(74, 52) {
                @Override
                protected float getTime() {
                    return TileResonator.this.progress / (float)(1 + TileResonator.this.upgrades.getLevel(Upgrade.SPEED));
                }
                
                @Override
                protected float getMaxTime() {
                    if (!TileResonator.this.active) {
                        return -1.0f;
                    }
                    final IResonatorRecipe recipe = TileResonator.this.currentRecipe;
                    if (recipe == null) {
                        return 0.0f;
                    }
                    return recipe.getEnergy(TileResonator.this.INPUT.getStackInSlot(0)) / (float)(1 + TileResonator.this.upgrades.getLevel(Upgrade.SPEED));
                }
                
                @Override
                public List<String> getToolTip() {
                    if (TileResonator.this.currentRecipe != null && !StringHelper.isBlank(TileResonator.this.currentRecipe.getRequirementText())) {
                        return (List<String>)ImmutableList.builder().add((Object)TileResonator.this.currentRecipe.getRequirementText()).addAll((Iterable)super.getToolTip()).build();
                    }
                    return super.getToolTip();
                }
                
                @Override
                public List<String> getErrorMessage() {
                    return (List<String>)ImmutableList.of((Object)Lang.translate("Grid is overloaded"));
                }
            };
            this.addWidget(arrowTimer);
            this.addWidget(arrowTimer.getJEIWidget("extrautils2.resonator"));
            this.addWidget(new WidgetSlotItemHandler((IItemHandler)TileResonator.this.INPUT, 0, 50, 52));
            this.addWidget(new WidgetSlotItemHandler(TileResonator.this.OUTPUT, 0, 102, 52) {
                public boolean func_75214_a(final ItemStack stack) {
                    return false;
                }
            });
            this.addWidget(TileResonator.this.upgrades.getSpeedUpgradeSlot(148, 52));
            this.addWidget(new WidgetTextData(8, 20, 160) {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    final IResonatorRecipe recipe = TileResonator.this.currentRecipe;
                    if (recipe == null) {
                        packet.writeBoolean(false);
                    }
                    else {
                        packet.writeBoolean(true);
                        packet.writeInt(TileResonator.this.progress);
                        packet.writeInt(recipe.getEnergy(TileResonator.this.INPUT.getStackInSlot(0)));
                    }
                }
                
                @Override
                protected String constructText(final XUPacketBuffer packet) {
                    this.align = 0;
                    if (packet.readBoolean()) {
                        final int progress = packet.readInt();
                        final int level = TileResonator.this.upgrades.getLevel(Upgrade.SPEED);
                        TileResonator.this.progress = progress;
                        return Lang.translateArgs("Power: %s / %s GP", StringHelper.format(progress * 0.01f * (1 + level)), StringHelper.format(packet.readInt() * 0.01f * (1 + level)));
                    }
                    return null;
                }
            });
            this.cropAndAddPlayerSlots(inventory);
            this.validate();
        }
    }
}
