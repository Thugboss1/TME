// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import java.util.HashMap;
import thaumcraft.api.aspects.AspectHelper;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.util.math.AxisAlignedBB;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aura.AuraHelper;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import java.awt.Color;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import thaumcraft.common.lib.utils.EntityUtils;
import java.util.Iterator;
import thaumcraft.common.entities.EntityFluxRift;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import thaumcraft.common.lib.utils.BlockStateUtils;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.common.lib.utils.RandomItemChooser;
import java.util.List;
import thaumcraft.api.aspects.Aspect;
import java.util.Map;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.api.aspects.IAspectContainer;
import net.minecraft.util.ITickable;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;

public class TileVoidBeacon extends TileTW implements ITickable, IAspectContainer, IEssentiaTransport
{
    private static final int CAPACITY = 100;
    private static final int PROGRESS_REQUIRED = 200;
    private static final int PLAY_EFFECTS = 4;
    private static final Map<Aspect, List<RandomItemChooser.Item>> REGISTRY;
    private static final RandomItemChooser RIC;
    protected final List<BeamSegment> beamSegments;
    protected Aspect essentiaType;
    protected int essentiaAmount;
    protected int tickCounter;
    protected boolean validPlacement;
    protected int levels;
    protected int progress;
    @SideOnly(Side.CLIENT)
    private long beamRenderCounter;
    @SideOnly(Side.CLIENT)
    private float beamRenderScale;
    
    public TileVoidBeacon() {
        this.beamSegments = new ArrayList<BeamSegment>();
        this.essentiaType = null;
        this.essentiaAmount = 0;
        this.tickCounter = 0;
        this.validPlacement = false;
        this.levels = -1;
        this.progress = 0;
    }
    
    @Nullable
    public Aspect getEssentiaType() {
        return this.essentiaType;
    }
    
    public int getEssentiaAmount() {
        return this.essentiaAmount;
    }
    
    public void clearEssentia() {
        this.essentiaType = null;
        this.essentiaAmount = 0;
        this.func_70296_d();
        this.syncTile(false);
    }
    
    public int getLevels() {
        return this.levels;
    }
    
    public int getProgress() {
        return this.progress;
    }
    
    @Override
    protected void readFromTileNBT(final NBTTagCompound compound) {
        this.essentiaType = Aspect.getAspect(compound.func_74779_i("essentiaType"));
        this.essentiaAmount = compound.func_74765_d("essentiaAmount");
        this.levels = compound.func_74765_d("levels");
        this.progress = compound.func_74765_d("progress");
    }
    
    @Override
    protected NBTTagCompound writeToTileNBT(final NBTTagCompound compound) {
        if (this.essentiaType != null) {
            compound.func_74778_a("essentiaType", this.essentiaType.getTag());
            compound.func_74777_a("essentiaAmount", (short)this.essentiaAmount);
        }
        compound.func_74777_a("levels", (short)this.levels);
        compound.func_74777_a("progress", (short)this.progress);
        return compound;
    }
    
    public void func_73660_a() {
        ++this.tickCounter;
        if (!this.field_145850_b.field_72995_K && this.tickCounter % 5 == 0) {
            this.fill();
        }
        if (this.tickCounter % 80 == 0) {
            this.updateBeam();
            this.updateLevels();
        }
        if (!this.field_145850_b.field_72995_K && this.tickCounter % 20 == 0) {
            if (this.canMakeProgress()) {
                this.drainRifts();
            }
            while (this.canConjureItem()) {
                this.eject(this.getConjuredItem(this.essentiaType));
                this.progress -= 200;
                this.essentiaAmount -= this.getRequiredEssentia();
                if (this.essentiaAmount <= 0) {
                    this.essentiaType = null;
                }
                this.func_70296_d();
                this.syncTile(false);
            }
        }
    }
    
    protected boolean canMakeProgress() {
        return this.validPlacement && BlockStateUtils.isEnabled(this.func_145832_p()) && this.hasEnoughEssentia() && this.progress < 200;
    }
    
    protected boolean canConjureItem() {
        return this.validPlacement && BlockStateUtils.isEnabled(this.func_145832_p()) && this.hasEnoughEssentia() && this.canEject() && this.progress >= 200;
    }
    
    protected boolean hasEnoughEssentia() {
        return this.essentiaType != null && this.levels >= 0 && this.essentiaAmount >= this.getRequiredEssentia();
    }
    
    protected int getRequiredEssentia() {
        switch (this.levels) {
            case 4: {
                return 1;
            }
            case 3: {
                return 2;
            }
            case 2: {
                return 5;
            }
            case 1: {
                return 10;
            }
            default: {
                return 20;
            }
        }
    }
    
    protected void eject(@Nonnull ItemStack stack) {
        if (stack.func_190926_b()) {
            return;
        }
        for (final EnumFacing face : EnumFacing.field_176754_o) {
            final BlockPos otherPos = this.field_174879_c.func_177972_a(face);
            final TileEntity te = this.field_145850_b.func_175625_s(otherPos);
            if (te != null && te.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, face.func_176734_d())) {
                final IItemHandler handler = (IItemHandler)te.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, face.func_176734_d());
                for (int slot = 0; slot < handler.getSlots(); ++slot) {
                    stack = handler.insertItem(slot, stack, false);
                    if (stack.func_190926_b()) {
                        return;
                    }
                }
            }
        }
        if (!stack.func_190926_b()) {
            ThaumicWonders.LOGGER.warn("Void beacon failed to eject {}!", (Object)stack);
        }
    }
    
    @Nonnull
    protected ItemStack getConjuredItem(final Aspect aspect) {
        final List<RandomItemChooser.Item> list = TileVoidBeacon.REGISTRY.get(aspect);
        if (list == null || list.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        final RegistryEntry entry = (RegistryEntry)TileVoidBeacon.RIC.chooseOnWeight((List)list);
        if (entry == null) {
            return ItemStack.field_190927_a;
        }
        return entry.stack.func_77946_l();
    }
    
    protected boolean canEject() {
        for (final EnumFacing face : EnumFacing.field_176754_o) {
            final BlockPos otherPos = this.field_174879_c.func_177972_a(face);
            final TileEntity te = this.field_145850_b.func_175625_s(otherPos);
            if (te != null && te.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, face.func_176734_d())) {
                final IItemHandler handler = (IItemHandler)te.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, face.func_176734_d());
                for (int slot = 0; slot < handler.getSlots(); ++slot) {
                    if (handler.getStackInSlot(slot).func_190926_b()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    protected void drainRifts() {
        final List<EntityFluxRift> riftList = this.getValidRifts();
        boolean found = false;
        for (final EntityFluxRift rift : riftList) {
            final double drained = Math.sqrt(rift.getRiftSize());
            this.progress += (int)drained;
            rift.setRiftStability(rift.getRiftStability() - (float)(drained / 15.0));
            if (this.field_145850_b.field_73012_v.nextInt(33) == 0) {
                rift.setRiftSize(rift.getRiftSize() - 1);
            }
            if (drained >= 1.0) {
                found = true;
            }
        }
        if (found) {
            this.syncTile(false);
            this.func_70296_d();
            if (this.tickCounter % 40 == 0) {
                this.field_145850_b.func_175641_c(this.field_174879_c, this.func_145838_q(), 4, this.tickCounter);
            }
        }
    }
    
    protected List<EntityFluxRift> getValidRifts() {
        final List<EntityFluxRift> retVal = new ArrayList<EntityFluxRift>();
        final List<EntityFluxRift> riftList = EntityUtils.getEntitiesInRange(this.field_145850_b, this.field_174879_c, (Entity)null, (Class)EntityFluxRift.class, 16.0);
        for (final EntityFluxRift rift : riftList) {
            if (!rift.field_70128_L && rift.getRiftSize() > 1) {
                Vec3d v1 = new Vec3d(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.0, this.field_174879_c.func_177952_p() + 0.5);
                final Vec3d v2 = new Vec3d(rift.field_70165_t, rift.field_70163_u, rift.field_70161_v);
                v1 = v1.func_178787_e(v2.func_178788_d(v1).func_72432_b());
                if (!EntityUtils.canEntityBeSeen((Entity)rift, v1.field_72450_a, v1.field_72448_b, v1.field_72449_c)) {
                    continue;
                }
                retVal.add(rift);
            }
        }
        return retVal;
    }
    
    protected void updateBeam() {
        this.beamSegments.clear();
        this.validPlacement = true;
        final Color beamColor = new Color(Aspect.ELDRITCH.getColor());
        final BeamSegment segment = new BeamSegment(beamColor.getRGBColorComponents(null));
        this.beamSegments.add(segment);
        final BlockPos.MutableBlockPos mbp = new BlockPos.MutableBlockPos();
        for (int y = this.field_174879_c.func_177956_o() + 1; y < this.field_145850_b.func_72940_L(); ++y) {
            mbp.func_181079_c(this.field_174879_c.func_177958_n(), y, this.field_174879_c.func_177952_p());
            final IBlockState blockState = this.field_145850_b.func_180495_p((BlockPos)mbp);
            if (blockState.getLightOpacity((IBlockAccess)this.field_145850_b, (BlockPos)mbp) >= 15 && blockState.func_177230_c() != Blocks.field_150357_h) {
                this.validPlacement = false;
                this.beamSegments.clear();
                break;
            }
            segment.incrementHeight();
        }
    }
    
    protected void updateLevels() {
        this.levels = 0;
        if (this.validPlacement) {
            for (int yOffset = 1; yOffset <= 4 && this.isLevelComplete(yOffset); ++yOffset) {
                ++this.levels;
            }
        }
    }
    
    protected boolean isLevelComplete(final int yOffset) {
        for (int x = this.field_174879_c.func_177958_n() - yOffset; x <= this.field_174879_c.func_177958_n() + yOffset; ++x) {
            for (int z = this.field_174879_c.func_177952_p() - yOffset; z <= this.field_174879_c.func_177952_p() + yOffset; ++z) {
                final int y = this.field_174879_c.func_177956_o() - yOffset;
                final IBlockState state = this.field_145850_b.func_180495_p(new BlockPos(x, y, z));
                if (state.func_177230_c() != BlocksTC.metalBlockVoid) {
                    return false;
                }
            }
        }
        return true;
    }
    
    protected void fill() {
        for (final EnumFacing face : EnumFacing.field_176754_o) {
            if (this.canInputFrom(face)) {
                if (this.getEssentiaAmount(face) < 100) {
                    final TileEntity te = ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, face);
                    if (te != null && te instanceof IEssentiaTransport) {
                        final IEssentiaTransport otherTile = (IEssentiaTransport)te;
                        if (otherTile.canOutputTo(face.func_176734_d())) {
                            final Aspect type = otherTile.getEssentiaType(face.func_176734_d());
                            if (type != null && otherTile.getEssentiaAmount(face.func_176734_d()) > 0 && (this.getEssentiaType(face) == null || type == this.getEssentiaType(face)) && this.getSuctionAmount(face) > otherTile.getSuctionAmount(face.func_176734_d()) && this.getSuctionAmount(face) >= otherTile.getMinimumSuction()) {
                                final int taken = otherTile.takeEssentia(type, 1, face.func_176734_d());
                                final int leftover = this.addToContainer(type, taken);
                                if (leftover > 0) {
                                    ThaumicWonders.LOGGER.info("Void beacon spilling {} essentia on fill", (Object)leftover);
                                    AuraHelper.polluteAura(this.field_145850_b, this.field_174879_c, (float)leftover, true);
                                }
                                this.syncTile(false);
                                this.func_70296_d();
                            }
                        }
                    }
                }
            }
        }
    }
    
    public int addEssentia(final Aspect aspect, final int amt, final EnumFacing face) {
        if (this.canInputFrom(face) && (this.getEssentiaType(face) == null || aspect == this.getEssentiaType(face))) {
            return amt - this.addToContainer(aspect, amt);
        }
        return 0;
    }
    
    public boolean canInputFrom(final EnumFacing face) {
        return face != EnumFacing.DOWN && face != EnumFacing.UP;
    }
    
    public boolean canOutputTo(final EnumFacing face) {
        return false;
    }
    
    public int getEssentiaAmount(final EnumFacing face) {
        return this.essentiaAmount;
    }
    
    public Aspect getEssentiaType(final EnumFacing face) {
        return this.essentiaType;
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public int getSuctionAmount(final EnumFacing face) {
        return (this.getEssentiaAmount(face) >= 100) ? 0 : 128;
    }
    
    public Aspect getSuctionType(final EnumFacing face) {
        return this.getEssentiaType(face);
    }
    
    public boolean isConnectable(final EnumFacing face) {
        return this.canInputFrom(face);
    }
    
    public void setSuction(final Aspect aspect, final int amt) {
    }
    
    public int takeEssentia(final Aspect aspect, final int amt, final EnumFacing face) {
        return 0;
    }
    
    public int addToContainer(final Aspect aspect, final int toAdd) {
        int retVal = 0;
        if (toAdd == 0) {
            return 0;
        }
        if (this.essentiaAmount < 100 && (this.essentiaType == null || this.essentiaType == aspect)) {
            final int added = Math.min(toAdd, 100 - this.essentiaAmount);
            this.essentiaAmount += added;
            this.essentiaType = aspect;
            retVal = toAdd - added;
        }
        else {
            retVal = toAdd;
        }
        this.func_70296_d();
        this.syncTile(false);
        return retVal;
    }
    
    public int containerContains(final Aspect aspect) {
        return (this.essentiaType == aspect) ? this.essentiaAmount : 0;
    }
    
    public boolean doesContainerAccept(final Aspect aspect) {
        return true;
    }
    
    public boolean doesContainerContain(final AspectList aspectList) {
        boolean satisfied = true;
        for (final Aspect aspect : aspectList.getAspects()) {
            satisfied = (satisfied && this.doesContainerContainAmount(aspect, aspectList.getAmount(aspect)));
        }
        return satisfied;
    }
    
    public boolean doesContainerContainAmount(final Aspect aspect, final int amt) {
        return this.essentiaType == aspect && this.essentiaAmount >= amt;
    }
    
    public AspectList getAspects() {
        final AspectList list = new AspectList();
        if (this.essentiaType != null) {
            list.add(this.essentiaType, this.essentiaAmount);
        }
        return list;
    }
    
    public void setAspects(final AspectList aspectList) {
        if (aspectList != null && aspectList.size() > 0) {
            this.essentiaType = aspectList.getAspectsSortedByAmount()[0];
            this.essentiaAmount = aspectList.getAmount(this.essentiaType);
            this.func_70296_d();
            this.syncTile(false);
        }
    }
    
    public boolean takeFromContainer(final AspectList aspectList) {
        if (!this.doesContainerContain(aspectList)) {
            return false;
        }
        boolean satisfied = true;
        for (final Aspect aspect : aspectList.getAspects()) {
            satisfied = (satisfied && this.takeFromContainer(aspect, aspectList.getAmount(aspect)));
        }
        return satisfied;
    }
    
    public boolean takeFromContainer(final Aspect aspect, final int amt) {
        if (this.essentiaType == aspect && this.essentiaAmount >= amt) {
            this.essentiaAmount -= amt;
            if (this.essentiaAmount <= 0) {
                this.essentiaType = null;
            }
            this.func_70296_d();
            this.syncTile(false);
            return true;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public List<BeamSegment> getBeamSegments() {
        return this.beamSegments;
    }
    
    @SideOnly(Side.CLIENT)
    public float shouldBeamRender() {
        if (!this.validPlacement || !BlockStateUtils.isEnabled(this.func_145832_p())) {
            return 0.0f;
        }
        final int i = (int)(this.field_145850_b.func_82737_E() - this.beamRenderCounter);
        this.beamRenderCounter = this.field_145850_b.func_82737_E();
        if (i > 1) {
            this.beamRenderScale -= i / 40.0f;
            if (this.beamRenderScale < 0.0f) {
                this.beamRenderScale = 0.0f;
            }
        }
        this.beamRenderScale += 0.025f;
        if (this.beamRenderScale > 1.0f) {
            this.beamRenderScale = 1.0f;
        }
        return this.beamRenderScale;
    }
    
    @SideOnly(Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return TileVoidBeacon.INFINITE_EXTENT_AABB;
    }
    
    public boolean func_145842_c(final int id, final int type) {
        if (id == 4) {
            if (this.field_145850_b.field_72995_K) {
                final List<EntityFluxRift> riftList = this.getValidRifts();
                for (final EntityFluxRift rift : riftList) {
                    FXDispatcher.INSTANCE.voidStreak(rift.field_70165_t, rift.field_70163_u, rift.field_70161_v, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.0, this.field_174879_c.func_177952_p() + 0.5, type, 0.04f);
                }
            }
            return true;
        }
        return super.func_145842_c(id, type);
    }
    
    public static void initRegistry() {
        TileVoidBeacon.REGISTRY.clear();
        for (final Aspect aspect : Aspect.aspects.values()) {
            TileVoidBeacon.REGISTRY.put(aspect, new ArrayList<RandomItemChooser.Item>());
        }
    }
    
    public static void registerItemStack(ItemStack stack) {
        if (stack == null || stack.func_190926_b()) {
            return;
        }
        stack = stack.func_77946_l();
        stack.func_190920_e(1);
        if (stack.func_77952_i() == 32767 && stack.func_77973_b() instanceof ItemBlock) {
            ThaumicWonders.LOGGER.warn("Wildcard meta detected for {} in void beacon registration; this can result in invalid result blocks", (Object)stack);
            final Block block = ((ItemBlock)stack.func_77973_b()).func_179223_d();
            for (final IBlockState state : block.func_176194_O().func_177619_a()) {
                registerItemStackInternal(new ItemStack(stack.func_77973_b(), 1, block.func_176201_c(state)));
            }
        }
        else {
            registerItemStackInternal(stack);
        }
    }
    
    private static void registerItemStackInternal(@Nonnull final ItemStack stack) {
        final AspectList aspects = AspectHelper.getObjectAspects(stack);
        if (aspects != null) {
            for (final Aspect aspect : aspects.getAspects()) {
                final RegistryEntry entry = new RegistryEntry(stack, aspects.getAmount(aspect));
                final List<RandomItemChooser.Item> list = TileVoidBeacon.REGISTRY.get(aspect);
                if (list != null && !list.contains(entry)) {
                    list.add((RandomItemChooser.Item)entry);
                }
            }
        }
    }
    
    public static void registerOreDict(final String oreDict) {
        final List<ItemStack> ores = ThaumcraftApiHelper.getOresWithWildCards(oreDict);
        if (ores != null && !ores.isEmpty()) {
            for (final ItemStack ore : ores) {
                registerItemStack(ore);
            }
        }
    }
    
    static {
        REGISTRY = new HashMap<Aspect, List<RandomItemChooser.Item>>();
        RIC = new RandomItemChooser();
    }
    
    public static class RegistryEntry implements RandomItemChooser.Item
    {
        public ItemStack stack;
        public int weight;
        
        protected RegistryEntry(final ItemStack stack, final int weight) {
            this.stack = stack;
            this.weight = weight;
        }
        
        public double getWeight() {
            return this.weight;
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj != null && obj instanceof RegistryEntry && ItemStack.func_77989_b(this.stack, ((RegistryEntry)obj).stack);
        }
        
        @Override
        public int hashCode() {
            return this.stack.hashCode();
        }
    }
    
    public static class BeamSegment
    {
        private final float[] colors;
        private int height;
        
        public BeamSegment(final float[] colorsIn) {
            this.colors = colorsIn;
            this.height = 1;
        }
        
        protected void incrementHeight() {
            ++this.height;
        }
        
        public float[] getColors() {
            return this.colors;
        }
        
        @SideOnly(Side.CLIENT)
        public int getHeight() {
            return this.height;
        }
    }
}
