// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import java.awt.Rectangle;
import codechicken.lib.data.MCDataOutput;
import java.util.Iterator;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import com.brandon3055.draconicevolution.inventory.ContainerDraconiumChest;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import com.brandon3055.brandonscore.utils.DataUtils;
import com.brandon3055.draconicevolution.blocks.DraconiumChest;
import com.brandon3055.draconicevolution.DEConfig;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.data.MCDataInput;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.draconicevolution.items.ItemCore;
import com.brandon3055.brandonscore.lib.EnergyHelper;
import net.minecraft.item.crafting.FurnaceRecipes;
import com.brandon3055.draconicevolution.lib.OreDoublingRegistry;
import codechicken.lib.inventory.InventoryRange;
import codechicken.lib.inventory.InventoryUtils;
import net.minecraft.inventory.IInventory;
import java.util.HashSet;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import java.util.Set;
import com.brandon3055.brandonscore.lib.datamanager.ManagedByte;
import com.brandon3055.brandonscore.lib.datamanager.ManagedShort;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedDouble;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.datamanager.ManagedEnum;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.util.ITickable;
import cofh.redstoneflux.api.IEnergyReceiver;
import com.brandon3055.brandonscore.blocks.TileEnergyInventoryBase;

public class TileDraconiumChest extends TileEnergyInventoryBase implements IEnergyReceiver, ITickable, ISidedInventory
{
    private NonNullList<ItemStack> craftingStacks;
    public ManagedEnum<AutoSmeltMode> autoSmeltMode;
    public ManagedEnum<EnumFacing> facing;
    public ManagedDouble burnRate;
    public ManagedDouble smeltProgress;
    public ManagedBool isSmelting;
    public ManagedBool furnaceOutputBlocked;
    public ManagedInt smeltEnergyPerTick;
    public ManagedInt colour;
    public ManagedShort numPlayersUsing;
    public ManagedByte smeltTime;
    public float prevLidAngle;
    public float lidAngle;
    private int ticksSinceSync;
    public static int LAST_CHEST_SLOT;
    public static int FIRST_FURNACE_SLOT;
    public static int LAST_FURNACE_SLOT;
    public static int CAPACITOR_SLOT;
    public static int CORE_SLOT;
    private boolean autoFeedRun;
    private boolean autoFeedScheduled;
    public SlotRegion[] slotRegions;
    int itemsSmelted;
    public boolean ioCacheValid;
    private int[][] sidedSlots;
    private boolean[][] canInsert;
    private boolean[][] canExtract;
    private Set<Integer> furnaceInputs;
    private int[] furnaceOutputs;
    
    public TileDraconiumChest() {
        this.craftingStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(10, (Object)ItemStack.field_190927_a);
        this.autoSmeltMode = (ManagedEnum<AutoSmeltMode>)this.register("autoSmeltMode", (IManagedData)new ManagedEnum((Enum)AutoSmeltMode.OFF)).syncViaContainer().saveToTile().saveToItem().finish();
        this.facing = (ManagedEnum<EnumFacing>)this.register("facing", (IManagedData)new ManagedEnum((Enum)EnumFacing.NORTH)).saveToTile().syncViaTile().finish();
        this.burnRate = (ManagedDouble)this.register("burnRate", (IManagedData)new ManagedDouble(0.0)).syncViaContainer().saveToTile().saveToItem().finish();
        this.smeltProgress = (ManagedDouble)this.register("smeltProgress", (IManagedData)new ManagedDouble(0.0)).syncViaContainer().saveToTile().saveToItem().finish();
        this.isSmelting = (ManagedBool)this.register("isSmelting", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().finish();
        this.furnaceOutputBlocked = (ManagedBool)this.register("furnaceOutputBlocked", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().finish();
        this.smeltEnergyPerTick = (ManagedInt)this.register("smeltEnergyPerTick", (IManagedData)new ManagedInt(256)).syncViaContainer().saveToTile().saveToItem().finish();
        this.colour = (ManagedInt)this.register("colour", (IManagedData)new ManagedInt(6553750)).syncViaTile().saveToTile().saveToItem().finish();
        this.numPlayersUsing = (ManagedShort)this.register("numPlayersUsing", (IManagedData)new ManagedShort(0)).syncViaTile().finish();
        this.smeltTime = (ManagedByte)this.register("smeltTime", (IManagedData)new ManagedByte(100)).syncViaContainer().saveToTile().saveToItem().finish();
        this.autoFeedRun = false;
        this.autoFeedScheduled = false;
        (this.slotRegions = new SlotRegion[7])[0] = new SlotRegion(0, 16711680, false);
        this.slotRegions[1] = new SlotRegion(1, 65280, false);
        this.slotRegions[2] = new SlotRegion(2, 255, false);
        this.slotRegions[3] = new SlotRegion(3, 16776960, false);
        this.slotRegions[4] = new SlotRegion(4, 65535, false);
        this.slotRegions[5] = new SlotRegion(5, 16711935, false);
        this.slotRegions[6] = new SlotRegion(6, 0, true);
        this.itemsSmelted = 0;
        this.ioCacheValid = false;
        this.sidedSlots = new int[6][];
        this.canInsert = new boolean[6][260];
        this.canExtract = new boolean[6][260];
        this.furnaceInputs = new HashSet<Integer>();
        this.furnaceOutputs = new int[0];
        this.setCapacityAndTransfer(1000000, 32000, 0);
        this.setInventorySize(267);
        this.setEnergySyncMode().syncViaContainer();
    }
    
    public void func_73660_a() {
        super.update();
        this.autoFeedRun = false;
        if (!this.field_145850_b.field_72995_K) {
            this.updateEnergy();
            this.updateSmelting();
            if (this.autoFeedScheduled && this.attemptAutoFeed()) {
                this.validateSmelting();
            }
            this.autoFeedScheduled = false;
        }
        this.updateModel();
    }
    
    public void updateSmelting() {
        if (this.furnaceOutputBlocked.value) {
            this.burnRate.value = 0.0;
            return;
        }
        if (!this.isSmelting.value) {
            if (this.smeltProgress.value >= 1.0) {
                final ManagedDouble smeltProgress = this.smeltProgress;
                --smeltProgress.value;
            }
            this.burnRate.value = 0.0;
            return;
        }
        if (this.smeltProgress.value < this.smeltTime.value) {
            this.burnRate.value = this.getSmeltingSpeed();
            final int energyUsage = Math.max((int)(this.burnRate.value * this.smeltEnergyPerTick.value), 8);
            final ManagedDouble smeltProgress2 = this.smeltProgress;
            smeltProgress2.value += this.burnRate.value;
            this.energyStorage.modifyEnergyStored(-energyUsage);
            return;
        }
        if (!this.smeltItems()) {
            this.furnaceOutputBlocked.value = true;
            return;
        }
        this.smeltProgress.value = 0.0;
        this.isSmelting.value = this.canSmelt();
    }
    
    private boolean smeltItems() {
        this.checkIOCache();
        for (int smeltPass = 0; smeltPass < 5; ++smeltPass) {
            for (int i = TileDraconiumChest.FIRST_FURNACE_SLOT; i <= TileDraconiumChest.LAST_FURNACE_SLOT; ++i) {
                final ItemStack stack = this.func_70301_a(i);
                final ItemStack result = this.getSmeltResult(stack);
                if (!result.func_190926_b() && (!((AutoSmeltMode)this.autoSmeltMode.value).keep1Item || stack.func_190916_E() > 1)) {
                    final InventoryRange range = new FurnaceIORange((IInventory)this, this.furnaceOutputs);
                    if (InventoryUtils.insertItem(range, result.func_77946_l(), true) > 0) {
                        return false;
                    }
                    InventoryUtils.insertItem(range, result.func_77946_l(), false);
                    stack.func_190918_g(1);
                    if (stack.func_190916_E() <= 0) {
                        this.func_70299_a(i, ItemStack.field_190927_a);
                    }
                    ++this.itemsSmelted;
                    if (this.itemsSmelted == 5) {
                        this.itemsSmelted = 0;
                        this.attemptAutoFeed();
                        return true;
                    }
                }
            }
        }
        this.attemptAutoFeed();
        return true;
    }
    
    private boolean canSmelt() {
        for (int i = TileDraconiumChest.FIRST_FURNACE_SLOT; i <= TileDraconiumChest.LAST_FURNACE_SLOT; ++i) {
            final ItemStack stack = this.func_70301_a(i);
            if (!this.getSmeltResult(stack).func_190926_b() && (!((AutoSmeltMode)this.autoSmeltMode.value).keep1Item || stack.func_190916_E() > 1)) {
                return true;
            }
        }
        return false;
    }
    
    public ItemStack getSmeltResult(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (!this.func_70301_a(TileDraconiumChest.CORE_SLOT).func_190926_b()) {
            return OreDoublingRegistry.getSmeltingResult(stack);
        }
        return FurnaceRecipes.func_77602_a().func_151395_a(stack);
    }
    
    private double getSmeltingSpeed() {
        final double eCapacity = this.getEnergyStored() / (double)this.getMaxEnergyStored();
        return (eCapacity > 0.1) ? 1.0 : (eCapacity * 10.0);
    }
    
    private void updateEnergy() {
        if (this.energyStorage.getEnergyStored() < this.energyStorage.getMaxEnergyStored() && EnergyHelper.canExtractEnergy(this.func_70301_a(TileDraconiumChest.CAPACITOR_SLOT))) {
            this.energyStorage.receiveEnergy(EnergyHelper.extractEnergy(this.func_70301_a(TileDraconiumChest.CAPACITOR_SLOT), this.energyStorage.receiveEnergy(this.energyStorage.getMaxReceive(), true), false), false);
        }
    }
    
    public void validateSmelting() {
        final ItemStack stack = this.func_70301_a(TileDraconiumChest.CORE_SLOT);
        if (stack.func_77973_b() instanceof ItemCore) {
            if (stack.func_77973_b() == DEFeatures.wyvernCore) {
                this.smeltEnergyPerTick.value = 1024;
                this.smeltTime.value = 50;
            }
            else if (stack.func_77973_b() == DEFeatures.awakenedCore) {
                this.smeltEnergyPerTick.value = 4069;
                this.smeltTime.value = 25;
            }
            else if (stack.func_77973_b() == DEFeatures.chaoticCore) {
                this.smeltEnergyPerTick.value = 16384;
                this.smeltTime.value = 2;
            }
            else {
                this.smeltEnergyPerTick.value = 256;
                this.smeltTime.value = 100;
            }
        }
        else {
            this.smeltEnergyPerTick.value = 256;
            this.smeltTime.value = 100;
        }
        this.isSmelting.value = this.canSmelt();
        this.furnaceOutputBlocked.value = false;
    }
    
    public void scheduleAutoFeed() {
        this.autoFeedScheduled = true;
    }
    
    public boolean attemptAutoFeed() {
        if (this.autoSmeltMode.value == AutoSmeltMode.OFF || this.autoFeedRun) {
            return false;
        }
        this.checkIOCache();
        this.autoFeedRun = true;
        boolean stacksInserted = false;
        for (int i = 0; i <= TileDraconiumChest.LAST_CHEST_SLOT; ++i) {
            if (this.furnaceInputs.contains(i)) {
                ItemStack stack = this.func_70301_a(i);
                if (!stack.func_190926_b() && !this.getSmeltResult(stack).func_190926_b()) {
                    int fullStacks = 0;
                    int f = TileDraconiumChest.FIRST_FURNACE_SLOT;
                    while (f <= TileDraconiumChest.LAST_FURNACE_SLOT) {
                        ItemStack stackInFernace = this.func_70301_a(f);
                        switch (this.autoSmeltMode.value) {
                            case FILL:
                            case LOCK: {
                                if (ItemStack.func_179545_c(stackInFernace, stack) && ItemStack.func_77970_a(stackInFernace, stack) && stackInFernace.func_190916_E() < stackInFernace.func_77976_d()) {
                                    final int count = Math.min(stack.func_190916_E(), stackInFernace.func_77976_d() - stackInFernace.func_190916_E());
                                    stackInFernace.func_190917_f(count);
                                    stack.func_190918_g(count);
                                    stacksInserted = true;
                                    break;
                                }
                                break;
                            }
                            case ALL: {
                                if (stackInFernace.func_190926_b()) {
                                    this.func_70299_a(f, stack.func_77946_l());
                                    stack = ItemStack.field_190927_a;
                                    stacksInserted = true;
                                    break;
                                }
                                if (ItemStack.func_179545_c(stackInFernace, stack) && ItemStack.func_77970_a(stackInFernace, stack) && stackInFernace.func_190916_E() < stackInFernace.func_77976_d()) {
                                    final int count = Math.min(stack.func_190916_E(), stackInFernace.func_77976_d() - stackInFernace.func_190916_E());
                                    stackInFernace.func_190917_f(count);
                                    stack.func_190918_g(count);
                                    stacksInserted = true;
                                    break;
                                }
                                break;
                            }
                        }
                        stackInFernace = this.func_70301_a(f);
                        if (!stackInFernace.func_190926_b() && stackInFernace.func_190916_E() == stackInFernace.func_77976_d()) {
                            ++fullStacks;
                        }
                        if (stack.func_190926_b() || stack.func_190916_E() == 0) {
                            this.func_70299_a(i, ItemStack.field_190927_a);
                            if (fullStacks == 5) {
                                return stacksInserted;
                            }
                            break;
                        }
                        else {
                            if (fullStacks == 5) {
                                return stacksInserted;
                            }
                            ++f;
                        }
                    }
                }
            }
        }
        return stacksInserted;
    }
    
    public void setAutoSmeltMode(final AutoSmeltMode mode) {
        if (this.field_145850_b.field_72995_K) {
            this.sendPacketToServer(output -> output.writeByte(mode.ordinal()), 0);
        }
    }
    
    public void setColour(final int colour) {
        if (this.field_145850_b.field_72995_K) {
            this.sendPacketToServer(output -> output.writeInt(colour), 2);
        }
    }
    
    public void setRegionState(final int region) {
        final NBTTagCompound compound = new NBTTagCompound();
        if (region >= 0 && region < this.slotRegions.length) {
            compound.func_74768_a("regionID", region);
            this.slotRegions[region].toNBT(compound);
            this.sendPacketToServer(output -> output.writeNBTTagCompound(compound), 1);
        }
        this.ioCacheValid = false;
    }
    
    public void receivePacketFromClient(final MCDataInput data, final EntityPlayerMP client, final int id) {
        if (id == 0) {
            final int index = data.readByte();
            this.autoSmeltMode.value = AutoSmeltMode.values()[index];
            this.scheduleAutoFeed();
            this.validateSmelting();
        }
        else if (id == 1) {
            final NBTTagCompound compound = data.readNBTTagCompound();
            final int region = compound.func_74771_c("regionID");
            if (region >= 0 && region < this.slotRegions.length) {
                this.slotRegions[region].fromNBT(compound);
                for (final SlotRegion r : this.slotRegions) {
                    r.validate();
                }
                this.ioCacheValid = false;
                this.func_70296_d();
                this.scheduleAutoFeed();
                this.validateSmelting();
            }
        }
        else if (id == 2) {
            this.colour.value = data.readInt();
            this.func_70296_d();
        }
    }
    
    protected void writeInventoryToNBT(final NBTTagCompound compound) {
        final NBTTagList nbttaglist = new NBTTagList();
        for (int i = 0; i < this.craftingStacks.size(); ++i) {
            final ItemStack itemstack = (ItemStack)this.craftingStacks.get(i);
            if (!itemstack.func_190926_b()) {
                final NBTTagCompound nbttagcompound = new NBTTagCompound();
                nbttagcompound.func_74774_a("Slot", (byte)i);
                itemstack.func_77955_b(nbttagcompound);
                nbttaglist.func_74742_a((NBTBase)nbttagcompound);
            }
        }
        if (!nbttaglist.func_82582_d()) {
            compound.func_74782_a("CraftingItems", (NBTBase)nbttaglist);
        }
        super.writeInventoryToNBT(compound);
    }
    
    protected void readInventoryFromNBT(final NBTTagCompound compound) {
        final NBTTagList nbttaglist = compound.func_150295_c("CraftingItems", 10);
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = nbttaglist.func_150305_b(i);
            final int j = nbttagcompound.func_74771_c("Slot") & 0xFF;
            if (j >= 0 && j < this.craftingStacks.size()) {
                this.craftingStacks.set(j, (Object)new ItemStack(nbttagcompound));
            }
        }
        super.readInventoryFromNBT(compound);
    }
    
    public boolean func_94041_b(final int index, @Nonnull final ItemStack stack) {
        if (!stack.func_190926_b() && DEConfig.chestBlacklist.contains(stack.func_77973_b().getRegistryName().toString())) {
            return false;
        }
        if (index >= TileDraconiumChest.FIRST_FURNACE_SLOT && index <= TileDraconiumChest.LAST_FURNACE_SLOT) {
            return !this.getSmeltResult(stack).func_190926_b();
        }
        if (index == TileDraconiumChest.CAPACITOR_SLOT) {
            return EnergyHelper.canExtractEnergy(stack);
        }
        if (index == TileDraconiumChest.CORE_SLOT) {
            return stack.func_77973_b() instanceof ItemCore && stack.func_77973_b() != DEFeatures.draconicCore;
        }
        return super.func_94041_b(index, stack) && DraconiumChest.isStackValid(stack);
    }
    
    public ItemStack getStackInCraftingSlot(final int i) {
        return (ItemStack)this.craftingStacks.get(i);
    }
    
    public void setInventoryCraftingSlotContents(final int i, @Nonnull final ItemStack stack) {
        this.craftingStacks.set(i, (Object)stack);
        if (stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        super.func_70299_a(index, stack);
        if ((index >= TileDraconiumChest.FIRST_FURNACE_SLOT && index <= TileDraconiumChest.LAST_FURNACE_SLOT) || index == TileDraconiumChest.CORE_SLOT) {
            this.validateSmelting();
        }
        else if (this.furnaceOutputBlocked.value) {
            this.furnaceOutputBlocked.value = false;
        }
        this.scheduleAutoFeed();
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack ret = super.func_70298_a(index, count);
        if ((index >= TileDraconiumChest.FIRST_FURNACE_SLOT && index <= TileDraconiumChest.LAST_FURNACE_SLOT) || index == TileDraconiumChest.CORE_SLOT) {
            this.validateSmelting();
        }
        else if (this.furnaceOutputBlocked.value) {
            this.furnaceOutputBlocked.value = false;
        }
        this.scheduleAutoFeed();
        return ret;
    }
    
    public ItemStack func_70304_b(final int index) {
        final ItemStack ret = super.func_70304_b(index);
        if ((index >= TileDraconiumChest.FIRST_FURNACE_SLOT && index <= TileDraconiumChest.LAST_FURNACE_SLOT) || index == TileDraconiumChest.CORE_SLOT) {
            this.validateSmelting();
        }
        else if (this.furnaceOutputBlocked.value) {
            this.furnaceOutputBlocked.value = false;
        }
        this.scheduleAutoFeed();
        return ret;
    }
    
    public void writeToItemStack(final NBTTagCompound tileCompound, final boolean willHarvest) {
        super.writeToItemStack(tileCompound, willHarvest);
        this.writeRegions(tileCompound);
        if (this.colour.value != 6553750) {
            tileCompound.func_74768_a("ChestColour", this.colour.value);
        }
    }
    
    public void readFromItemStack(final NBTTagCompound tileCompound) {
        super.readFromItemStack(tileCompound);
        this.readRegions(tileCompound);
    }
    
    public void writeExtraNBT(final NBTTagCompound compound) {
        super.writeExtraNBT(compound);
        this.writeRegions(compound);
    }
    
    public void readExtraNBT(final NBTTagCompound compound) {
        super.readExtraNBT(compound);
        this.readRegions(compound);
    }
    
    private void writeRegions(final NBTTagCompound compound) {
        final NBTTagCompound regionTag = new NBTTagCompound();
        for (final SlotRegion region : this.slotRegions) {
            region.toNBT(regionTag);
        }
        compound.func_74782_a("RegionData", (NBTBase)regionTag);
    }
    
    private void readRegions(final NBTTagCompound compound) {
        if (compound.func_74764_b("RegionData")) {
            final NBTTagCompound regionTag = compound.func_74775_l("RegionData");
            for (final SlotRegion region : this.slotRegions) {
                region.fromNBT(regionTag);
            }
        }
    }
    
    private void checkIOCache() {
        if (this.ioCacheValid) {
            return;
        }
        SlotRegion region = null;
        DataUtils.forEach((Object[])this.slotRegions, region -> region.controledSlots.clear());
        for (int i = 0; i <= TileDraconiumChest.LAST_CHEST_SLOT; ++i) {
            final SlotRegion[] slotRegions = this.slotRegions;
            for (int length = slotRegions.length, k = 0; k < length; ++k) {
                region = slotRegions[k];
                if (region.controlsSlot(i)) {
                    region.controledSlots.add(i);
                    break;
                }
            }
        }
        for (final EnumFacing worldFace : EnumFacing.values()) {
            final int faceIndex = worldFace.func_176745_a();
            final EnumFacing facing = this.getRotatedFacing(worldFace);
            final List<Integer> accessibleSlots = new ArrayList<Integer>();
            final List<Integer> insertSlots = new ArrayList<Integer>();
            final List<Integer> extractSlots = new ArrayList<Integer>();
            for (final SlotRegion region2 : this.slotRegions) {
                if (region2.isActive()) {
                    if (region2.hasIO(facing)) {
                        accessibleSlots.addAll(region2.controledSlots);
                        if (region2.canExtract(facing)) {
                            extractSlots.addAll(region2.controledSlots);
                        }
                        if (region2.canInsert(facing)) {
                            insertSlots.addAll(region2.controledSlots);
                        }
                    }
                }
            }
            this.sidedSlots[faceIndex] = DataUtils.intListToArray((List)accessibleSlots);
            for (int j = 0; j <= TileDraconiumChest.LAST_CHEST_SLOT; ++j) {
                this.canInsert[faceIndex][j] = insertSlots.contains(j);
                this.canExtract[faceIndex][j] = extractSlots.contains(j);
            }
        }
        final List<Integer> furnaceInsertSlots = new ArrayList<Integer>();
        final List<Integer> furnaceExtractSlots = new ArrayList<Integer>();
        for (final SlotRegion region3 : this.slotRegions) {
            if (region3.isActive()) {
                if (region3.hasIO(null)) {
                    if (region3.canExtract(null)) {
                        furnaceExtractSlots.addAll(region3.controledSlots);
                    }
                    if (region3.canInsert(null)) {
                        furnaceInsertSlots.addAll(region3.controledSlots);
                    }
                }
            }
        }
        this.furnaceInputs.clear();
        this.furnaceInputs.addAll(furnaceInsertSlots);
        this.furnaceOutputs = DataUtils.intListToArray((List)furnaceExtractSlots);
        this.ioCacheValid = true;
    }
    
    private EnumFacing getRotatedFacing(EnumFacing worldFacing) {
        if (worldFacing == EnumFacing.UP || worldFacing == EnumFacing.DOWN) {
            return worldFacing;
        }
        for (int rotate = (this.facing.value == EnumFacing.NORTH) ? 0 : ((this.facing.value == EnumFacing.EAST) ? 1 : ((this.facing.value == EnumFacing.SOUTH) ? 2 : 3)), i = 0; i < rotate; ++i) {
            worldFacing = worldFacing.func_176735_f();
        }
        return worldFacing;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        this.checkIOCache();
        return this.sidedSlots[side.func_176745_a()];
    }
    
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        this.checkIOCache();
        return index < 260 && this.canInsert[direction.func_176745_a()][index];
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        this.checkIOCache();
        return index < 260 && this.canExtract[direction.func_176745_a()][index];
    }
    
    private void updateModel() {
        final int xCoord = this.field_174879_c.func_177958_n();
        final int yCoord = this.field_174879_c.func_177956_o();
        final int zCoord = this.field_174879_c.func_177952_p();
        ++this.ticksSinceSync;
        if (!this.field_145850_b.field_72995_K && this.numPlayersUsing.value != 0 && (this.ticksSinceSync + xCoord + yCoord + zCoord) % 200 == 0) {
            this.numPlayersUsing.value = 0;
            for (final EntityPlayer entityplayer : this.field_145850_b.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB((double)(xCoord - 5.0f), (double)(yCoord - 5.0f), (double)(zCoord - 5.0f), (double)(xCoord + 1 + 5.0f), (double)(yCoord + 1 + 5.0f), (double)(zCoord + 1 + 5.0f)))) {
                if (entityplayer.field_71070_bA instanceof ContainerDraconiumChest) {
                    final TileDraconiumChest tile = (TileDraconiumChest)((ContainerDraconiumChest)entityplayer.field_71070_bA).tile;
                    if (tile != this) {
                        continue;
                    }
                    final ManagedShort numPlayersUsing = this.numPlayersUsing;
                    ++numPlayersUsing.value;
                }
            }
        }
        this.prevLidAngle = this.lidAngle;
        if (this.numPlayersUsing.value > 0 && this.lidAngle == 0.0f) {
            final double d1 = xCoord + 0.5;
            final double d2 = zCoord + 0.5;
            this.field_145850_b.func_184148_a((EntityPlayer)null, d1, yCoord + 0.5, d2, SoundEvents.field_187657_V, SoundCategory.BLOCKS, 0.5f, this.field_145850_b.field_73012_v.nextFloat() * 0.1f + 0.9f);
        }
        if ((this.numPlayersUsing.value == 0 && this.lidAngle > 0.0f) || (this.numPlayersUsing.value > 0 && this.lidAngle < 1.0f)) {
            final float f2 = this.lidAngle;
            if (this.numPlayersUsing.value > 0) {
                this.lidAngle += 0.1f;
            }
            else {
                this.lidAngle -= 0.1f;
            }
            if (this.lidAngle > 1.0f) {
                this.lidAngle = 1.0f;
            }
            if (this.lidAngle < 0.5f && f2 >= 0.5f) {
                final double d3 = xCoord + 0.5;
                final double d4 = zCoord + 0.5;
                this.field_145850_b.func_184148_a((EntityPlayer)null, d3, yCoord + 0.5, d4, SoundEvents.field_187651_T, SoundCategory.BLOCKS, 0.5f, this.field_145850_b.field_73012_v.nextFloat() * 0.1f + 0.9f);
            }
            if (this.lidAngle < 0.0f) {
                this.lidAngle = 0.0f;
            }
        }
    }
    
    public void func_174889_b(final EntityPlayer player) {
        if (!player.func_175149_v()) {
            if (this.numPlayersUsing.value < 0) {
                this.numPlayersUsing.value = 0;
            }
            final ManagedShort numPlayersUsing = this.numPlayersUsing;
            ++numPlayersUsing.value;
        }
    }
    
    public void func_174886_c(final EntityPlayer player) {
        if (!player.func_175149_v()) {
            final ManagedShort numPlayersUsing = this.numPlayersUsing;
            --numPlayersUsing.value;
        }
    }
    
    public boolean canRenderBreaking() {
        return true;
    }
    
    static {
        TileDraconiumChest.LAST_CHEST_SLOT = 259;
        TileDraconiumChest.FIRST_FURNACE_SLOT = 260;
        TileDraconiumChest.LAST_FURNACE_SLOT = 264;
        TileDraconiumChest.CAPACITOR_SLOT = 265;
        TileDraconiumChest.CORE_SLOT = 266;
    }
    
    public enum AutoSmeltMode
    {
        OFF(false), 
        FILL(false), 
        LOCK(true), 
        ALL(false);
        
        public final boolean keep1Item;
        
        private AutoSmeltMode(final boolean keep1Item) {
            this.keep1Item = keep1Item;
        }
    }
    
    public class SlotRegion
    {
        public int regionID;
        public int xPos;
        public int yPos;
        public int xSize;
        public int ySize;
        public boolean enabled;
        public boolean invalid;
        public int colour;
        public final boolean isDefault;
        private Rectangle rectangle;
        private byte nsweIO;
        private byte dufIO;
        public List<Integer> controledSlots;
        
        public SlotRegion(final int regionID, final int colour, final boolean isDefault) {
            this.xPos = 0;
            this.yPos = 0;
            this.xSize = 0;
            this.ySize = 0;
            this.enabled = false;
            this.invalid = false;
            this.rectangle = new Rectangle();
            this.nsweIO = -1;
            this.dufIO = -1;
            this.controledSlots = new ArrayList<Integer>();
            this.regionID = regionID;
            this.colour = colour;
            this.isDefault = isDefault;
        }
        
        public void toNBT(final NBTTagCompound compound) {
            if (!this.isDefault) {
                compound.func_74774_a("SR_" + this.regionID + "_xPos", (byte)this.xPos);
                compound.func_74774_a("SR_" + this.regionID + "_yPos", (byte)this.yPos);
                compound.func_74774_a("SR_" + this.regionID + "_xSize", (byte)this.xSize);
                compound.func_74774_a("SR_" + this.regionID + "_ySize", (byte)this.ySize);
                compound.func_74757_a("SR_" + this.regionID + "_Enabled", this.enabled);
                compound.func_74757_a("SR_" + this.regionID + "_Invalid", this.invalid);
            }
            compound.func_74774_a("SR_" + this.regionID + "_nsweIO", this.nsweIO);
            compound.func_74774_a("SR_" + this.regionID + "_dufIO", this.dufIO);
        }
        
        public void fromNBT(final NBTTagCompound compound) {
            if (!this.isDefault) {
                this.xPos = compound.func_74771_c("SR_" + this.regionID + "_xPos");
                this.yPos = compound.func_74771_c("SR_" + this.regionID + "_yPos");
                this.xSize = compound.func_74771_c("SR_" + this.regionID + "_xSize");
                this.ySize = compound.func_74771_c("SR_" + this.regionID + "_ySize");
                this.enabled = compound.func_74767_n("SR_" + this.regionID + "_Enabled");
                this.invalid = compound.func_74767_n("SR_" + this.regionID + "_Invalid");
            }
            this.nsweIO = compound.func_74771_c("SR_" + this.regionID + "_nsweIO");
            this.dufIO = compound.func_74771_c("SR_" + this.regionID + "_dufIO");
            if (this.xPos < 0 || this.xPos > 25) {
                this.xPos = 0;
            }
            if (this.yPos < 0 || this.yPos > 9) {
                this.yPos = 0;
            }
            if (this.xSize < 1 || this.xSize > 26 - this.xPos) {
                this.xSize = 0;
            }
            if (this.ySize < 1 || this.ySize > 10 - this.yPos) {
                this.ySize = 0;
            }
            this.validate();
        }
        
        public Rectangle getRectangle() {
            if (!this.isDefault) {
                this.rectangle.setBounds(this.xPos, this.yPos, this.xSize, this.ySize);
            }
            return this.rectangle;
        }
        
        public boolean isValid() {
            return this.isDefault || (!this.invalid && this.xSize > 0 && this.ySize > 0);
        }
        
        public boolean validate() {
            this.invalid = false;
            if (this.isDefault) {
                this.invalid = false;
            }
            else if (this.xSize <= 0 || this.ySize <= 0) {
                this.invalid = true;
            }
            else {
                for (final SlotRegion region : TileDraconiumChest.this.slotRegions) {
                    if (region != this && region.enabled && region.getRectangle().intersects(this.getRectangle())) {
                        this.invalid = true;
                        break;
                    }
                }
            }
            return !this.invalid;
        }
        
        public int getFaceIO(final EnumFacing facing) {
            if (facing == null) {
                return this.getFurnaceIO();
            }
            switch (facing) {
                case DOWN: {
                    return this.dufIO >> 6 & 0x3;
                }
                case UP: {
                    return this.dufIO >> 4 & 0x3;
                }
                case NORTH: {
                    return this.nsweIO >> 6 & 0x3;
                }
                case SOUTH: {
                    return this.nsweIO >> 4 & 0x3;
                }
                case WEST: {
                    return this.nsweIO >> 2 & 0x3;
                }
                case EAST: {
                    return this.nsweIO & 0x3;
                }
                default: {
                    return 0;
                }
            }
        }
        
        public int getFurnaceIO() {
            return this.dufIO >> 2 & 0x3;
        }
        
        public void setFaceIO(final EnumFacing facing, final int io) {
            if (facing == null) {
                this.setFurnaceIO(io);
                return;
            }
            switch (facing) {
                case DOWN: {
                    this.dufIO = (byte)((this.dufIO & 0x3F) | io << 6);
                    return;
                }
                case UP: {
                    this.dufIO = (byte)((this.dufIO & 0xCF) | io << 4);
                    return;
                }
                case NORTH: {
                    this.nsweIO = (byte)((this.nsweIO & 0x3F) | io << 6);
                    return;
                }
                case SOUTH: {
                    this.nsweIO = (byte)((this.nsweIO & 0xCF) | io << 4);
                    return;
                }
                case WEST: {
                    this.nsweIO = (byte)((this.nsweIO & 0xF3) | io << 2);
                    return;
                }
                case EAST: {
                    this.nsweIO = (byte)((this.nsweIO & 0xFC) | io);
                    break;
                }
            }
        }
        
        public void setFurnaceIO(final int io) {
            this.dufIO = (byte)((this.dufIO & 0xF3) | io << 2);
        }
        
        public boolean controlsSlot(final int index) {
            if (this.isDefault) {
                return true;
            }
            final int x = index % 26;
            final int y = index / 26;
            return this.enabled && this.validate() && this.getRectangle().contains(x, y);
        }
        
        public boolean isActive() {
            return this.isDefault || (this.enabled && this.isValid());
        }
        
        public boolean hasIO(final EnumFacing facing) {
            return this.getFaceIO(facing) > 0;
        }
        
        public boolean canInsert(final EnumFacing facing) {
            return (this.getFaceIO(facing) & 0x1) == 0x1;
        }
        
        public boolean canExtract(final EnumFacing facing) {
            return (this.getFaceIO(facing) & 0x2) == 0x2;
        }
    }
    
    public class FurnaceIORange extends InventoryRange
    {
        public FurnaceIORange(final IInventory inv, final int[] slots) {
            super(inv);
            this.slots = slots;
        }
        
        public boolean canExtractItem(final int slot, final ItemStack item) {
            return true;
        }
        
        public boolean canInsertItem(final int slot, final ItemStack item) {
            return true;
        }
    }
}
