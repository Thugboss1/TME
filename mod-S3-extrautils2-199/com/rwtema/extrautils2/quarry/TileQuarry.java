// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.quarry;

import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.gui.backend.WidgetTextData;
import net.minecraftforge.energy.IEnergyStorage;
import com.rwtema.extrautils2.gui.backend.WidgetEnergyStorage;
import com.rwtema.extrautils2.items.ItemIngredients;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.IWidget;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import java.util.List;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.LinkedList;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.util.math.Vec3i;
import com.rwtema.extrautils2.utils.datastructures.ListRandomOffset;
import com.google.common.base.Throwables;
import com.rwtema.extrautils2.eventhandlers.XPCaptureHandler;
import com.rwtema.extrautils2.eventhandlers.ItemCaptureHandler;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.init.Enchantments;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import com.google.common.collect.Iterables;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import net.minecraft.nbt.NBTBase;
import com.rwtema.extrautils2.dimensions.workhousedim.WorldProviderSpecialDim;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Items;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.fakeplayer.XUFakePlayer;
import com.rwtema.extrautils2.itemhandler.SingleStackHandler;
import com.rwtema.extrautils2.tile.RedstoneState;
import com.rwtema.extrautils2.items.ItemBiomeMarker;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import net.minecraft.util.math.ChunkPos;
import com.rwtema.extrautils2.power.energy.XUEnergyStorage;
import net.minecraft.world.biome.Biome;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerFilter;
import com.rwtema.extrautils2.itemhandler.StackDump;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import java.util.HashMap;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.ITickable;
import com.rwtema.extrautils2.tile.TilePower;

public class TileQuarry extends TilePower implements ITickable, IDynamicHandler
{
    static final ArrayList<BlockPos> offset;
    static final HashMap<BlockPos, ArrayList<EnumFacing>> offset_sides;
    private static final ItemStack genericDigger;
    public static int ENERGY_PER_OPERATION;
    private final StackDump extraStacks;
    public boolean redstoneDirty;
    public boolean redstoneActive;
    protected SingleStackHandlerFilter.ItemFilter filter;
    Biome lastBiome;
    XUEnergyStorage energy;
    ChunkPos posKey;
    ChunkPos chunkPos;
    NBTSerializable.Int curBlockLocation;
    long last_tick_time;
    int num_ticks;
    NBTSerializable.Long blocksMined;
    BlockPos.MutableBlockPos digPos;
    boolean needsToCheckNearbyBlocks;
    boolean hasNearbyBlocks;
    private ItemBiomeMarker.ItemBiomeHandler biomeHandler;
    private NBTSerializable.NBTEnum<RedstoneState> redstone_state;
    private ItemStack diggerTool;
    private final SingleStackHandler enchants;
    private XUFakePlayer fakePlayer;
    
    public TileQuarry() {
        this.extraStacks = this.registerNBT("extrastacks", new StackDump());
        this.redstoneDirty = true;
        this.filter = this.registerNBT("filter", new SingleStackHandlerFilter.ItemFilter() {
            @Override
            protected void onContentsChanged() {
                TileQuarry.this.func_70296_d();
            }
        });
        this.lastBiome = null;
        this.energy = this.registerNBT("energy", new XUEnergyStorage(TileQuarry.ENERGY_PER_OPERATION * 10));
        this.posKey = null;
        this.chunkPos = null;
        this.curBlockLocation = this.registerNBT("location", new NBTSerializable.Int(0));
        this.last_tick_time = -1L;
        this.num_ticks = 0;
        this.blocksMined = this.registerNBT("mined", new NBTSerializable.Long());
        this.digPos = new BlockPos.MutableBlockPos();
        this.needsToCheckNearbyBlocks = true;
        this.hasNearbyBlocks = false;
        this.biomeHandler = this.registerNBT("biome_marker", new ItemBiomeMarker.ItemBiomeHandler() {
            @Override
            protected void onContentsChanged() {
                final Biome biome = this.getBiome();
                if (biome != null && TileQuarry.this.lastBiome != null && biome != TileQuarry.this.lastBiome && TileQuarry.this.chunkPos != null && TileQuarry.this.posKey != null) {
                    TileQuarry.this.lastBiome = biome;
                    TileQuarry.this.getNewChunk();
                }
                TileQuarry.this.func_70296_d();
            }
        });
        this.redstone_state = this.registerNBT("redstone_state", new NBTSerializable.NBTEnum<RedstoneState>(RedstoneState.OPERATE_ALWAYS));
        this.enchants = this.registerNBT("enchants", new SingleStackHandler() {
            @Override
            protected int getStackLimit(@Nonnull final ItemStack stack) {
                if (stack.func_77973_b() != Items.field_151134_bR) {
                    return 0;
                }
                final Map<Enchantment, Integer> map = EnchantmentHelper.func_82781_a(stack);
                if (map.isEmpty()) {
                    return 0;
                }
                for (final Enchantment enchantment : map.keySet()) {
                    if (enchantment.func_92089_a(TileQuarry.genericDigger)) {
                        return 1;
                    }
                }
                return 0;
            }
            
            @Override
            protected void onContentsChanged() {
                TileQuarry.this.func_70296_d();
                TileQuarry.this.diggerTool = null;
            }
        });
        this.registerNBT("pos_key_2", new INBTSerializable<NBTTagCompound>() {
            public NBTTagCompound serializeNBT() {
                final NBTTagCompound tags = new NBTTagCompound();
                if (TileQuarry.this.posKey != null && TileQuarry.this.chunkPos != null) {
                    tags.func_74768_a("x", TileQuarry.this.posKey.field_77276_a);
                    tags.func_74768_a("z", TileQuarry.this.posKey.field_77275_b);
                }
                return tags;
            }
            
            public void deserializeNBT(final NBTTagCompound nbt) {
                if (nbt.func_82582_d()) {
                    TileQuarry.this.posKey = null;
                    TileQuarry.this.chunkPos = null;
                }
                else {
                    TileQuarry.this.posKey = new ChunkPos(nbt.func_74762_e("x"), nbt.func_74762_e("z"));
                    TileQuarry.this.chunkPos = WorldProviderSpecialDim.adjustChunkRef(TileQuarry.this.posKey);
                }
            }
        });
    }
    
    protected Iterable<ItemStack> getDropHandler() {
        return Iterables.concat((Iterable)InventoryHelper.getItemHandlerIterator((IItemHandler)this.filter), (Iterable)InventoryHelper.getItemHandlerIterator((IItemHandler)this.enchants), (Iterable)InventoryHelper.getItemHandlerIterator((IItemHandler)this.biomeHandler));
    }
    
    public void breakBlock(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.breakBlock(worldIn, pos, state);
        if (this.posKey != null) {
            WorldProviderSpecialDim.releaseChunk(this.posKey);
        }
    }
    
    public float getPower() {
        return Float.NaN;
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    public boolean hasNearbyBlocks() {
        if (this.needsToCheckNearbyBlocks || this.field_145850_b.field_72995_K) {
            this.needsToCheckNearbyBlocks = false;
            this.hasNearbyBlocks = true;
            for (final EnumFacing facing : EnumFacing.values()) {
                final TileEntity tileEntity = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
                if (!(tileEntity instanceof TileQuarryProxy) || ((TileQuarryProxy)tileEntity).facing.value != facing.func_176734_d()) {
                    this.hasNearbyBlocks = false;
                    break;
                }
            }
        }
        return this.hasNearbyBlocks;
    }
    
    @Override
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return this.hasNearbyBlocks() && super.onBlockActivated(worldIn, pos, state, playerIn, hand, heldItem, side, hitX, hitY, hitZ);
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (!this.hasNearbyBlocks()) {
            return;
        }
        if (this.redstoneDirty) {
            this.redstoneDirty = false;
            this.redstoneActive = false;
            for (final EnumFacing facing : EnumFacing.values()) {
                final TileEntity tileEntity = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
                if (tileEntity instanceof TileQuarryProxy && ((TileQuarryProxy)tileEntity).facing.value == facing.func_176734_d() && ((TileQuarryProxy)tileEntity).isPowered()) {
                    this.redstoneActive = true;
                    break;
                }
            }
        }
        if (!this.redstone_state.value.acceptableValue(this.redstoneActive)) {
            return;
        }
        final long time = this.field_145850_b.func_82737_E();
        if (this.last_tick_time == -1L || time != this.last_tick_time) {
            this.last_tick_time = time;
            if (this.num_ticks > 0) {
                if (this.field_145850_b.field_73012_v.nextInt(20) == 0) {
                    --this.num_ticks;
                }
                else {
                    for (final EnumFacing enumFacing : EnumFacing.values()) {
                        if (this.field_145850_b.field_73012_v.nextInt(200) < this.num_ticks) {
                            this.field_145850_b.func_175718_b(2004, this.field_174879_c.func_177972_a(enumFacing), 0);
                        }
                    }
                    if (this.num_ticks > 200) {
                        this.field_145850_b.func_72876_a((Entity)null, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, 6.0f, true);
                    }
                }
            }
        }
        else {
            ++this.num_ticks;
        }
        int numOps = 1;
        final ItemStack enchantsStack = this.enchants.getStack();
        if (StackHelper.isNonNull(enchantsStack)) {
            final Map<Enchantment, Integer> enchantments = EnchantmentHelper.func_82781_a(enchantsStack);
            final Integer integer = enchantments.get(Enchantments.field_185305_q);
            if (integer != null) {
                numOps += integer;
            }
        }
        for (int rep_i = 0; rep_i < numOps; ++rep_i) {
            if (this.extraStacks.stacks.isEmpty() && this.energy.extractEnergy(TileQuarry.ENERGY_PER_OPERATION, true) == TileQuarry.ENERGY_PER_OPERATION) {
                final WorldServer miningWorld = WorldProviderSpecialDim.getWorld();
                if (this.posKey == null) {
                    this.getNextChunk();
                }
                if (this.fakePlayer == null) {
                    this.fakePlayer = new XUFakePlayer(miningWorld, this.owner, Lang.getItemName(this.getXUBlock()));
                }
                if (StackHelper.isNull(this.diggerTool)) {
                    this.diggerTool = TileQuarry.genericDigger.func_77946_l();
                    if (StackHelper.isNonNull(enchantsStack)) {
                        EnchantmentHelper.func_82782_a(EnchantmentHelper.func_82781_a(enchantsStack), this.diggerTool);
                    }
                }
                IBlockState state;
                while (true) {
                    this.setBlockPos();
                    state = miningWorld.func_180495_p((BlockPos)this.digPos);
                    if (state.func_177230_c().isAir(state, (IBlockAccess)miningWorld, (BlockPos)this.digPos)) {
                        this.advance();
                    }
                    else {
                        final float hardness = state.func_185904_a().func_76224_d() ? 0.0f : state.func_185903_a((EntityPlayer)this.fakePlayer, (World)miningWorld, (BlockPos)this.digPos);
                        if (hardness > 0.0f) {
                            break;
                        }
                        this.advance();
                    }
                }
                this.lastBiome = miningWorld.getBiomeForCoordsBody((BlockPos)this.digPos);
                final float hardness = state.func_185904_a().func_76224_d() ? 0.0f : state.func_185903_a((EntityPlayer)this.fakePlayer, (World)miningWorld, (BlockPos)this.digPos);
                if (hardness > 0.0f) {
                    this.fakePlayer.func_184611_a(EnumHand.MAIN_HAND, this.diggerTool.func_77946_l());
                    this.fakePlayer.setLocationEdge((BlockPos)this.digPos, EnumFacing.DOWN);
                    ItemCaptureHandler.startCapturing();
                    XPCaptureHandler.startCapturing();
                    try {
                        this.fakePlayer.field_71134_c.func_180237_b((BlockPos)this.digPos);
                    }
                    catch (final Throwable err) {
                        XPCaptureHandler.stopCapturing();
                        ItemCaptureHandler.stopCapturing();
                        throw Throwables.propagate(err);
                    }
                    final NBTSerializable.Long blocksMined = this.blocksMined;
                    ++blocksMined.value;
                    XPCaptureHandler.stopCapturing();
                    final LinkedList<ItemStack> stacks = ItemCaptureHandler.stopCapturing();
                    for (final ItemStack stack : stacks) {
                        if (this.filter.matches(stack)) {
                            this.extraStacks.addStack(stack);
                        }
                    }
                    this.fakePlayer.func_184611_a(EnumHand.MAIN_HAND, StackHelper.empty());
                    final InventoryPlayer inventory = this.fakePlayer.field_71071_by;
                    for (int i = 0; i < inventory.func_70302_i_(); ++i) {
                        final ItemStack stack2 = inventory.func_70301_a(i);
                        if (StackHelper.isNonNull(stack2) && StackHelper.getStacksize(stack2) > 0 && this.filter.matches(stack2)) {
                            this.extraStacks.addStack(stack2);
                        }
                    }
                    this.fakePlayer.clearInventory();
                    this.energy.extractEnergy(TileQuarry.ENERGY_PER_OPERATION, false);
                }
                this.advance();
            }
            if (!this.extraStacks.stacks.isEmpty()) {
                for (final BlockPos offset_pos : new ListRandomOffset(TileQuarry.offset)) {
                    final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)offset_pos));
                    if (tile != null) {
                        for (final EnumFacing facing2 : new ListRandomOffset(TileQuarry.offset_sides.get(offset_pos))) {
                            final IItemHandler handler = CapGetter.ItemHandler.getInterface((ICapabilityProvider)tile, facing2);
                            if (handler != null) {
                                this.extraStacks.attemptDump(handler);
                            }
                        }
                    }
                }
            }
        }
    }
    
    public void onNeighborBlockChange(final World worldIn, final BlockPos pos, final IBlockState state, final Block neighborBlock) {
        super.onNeighborBlockChange(worldIn, pos, state, neighborBlock);
        this.needsToCheckNearbyBlocks = true;
    }
    
    private void setBlockPos() {
        final int value = this.curBlockLocation.value;
        final int y = this.getY(value);
        final int x = this.getX(value);
        final int z = this.getZ(value);
        this.digPos.func_181079_c((this.chunkPos.field_77276_a << 4) + x, y, (this.chunkPos.field_77275_b << 4) + z);
    }
    
    private int getZ(final int value) {
        return value >> 12 & 0xF;
    }
    
    private int getX(final int value) {
        return value >> 8 & 0xF;
    }
    
    private void advance() {
        final int value = this.curBlockLocation.value;
        final NBTSerializable.Int curBlockLocation = this.curBlockLocation;
        ++curBlockLocation.value;
        final int y = this.getY(value);
        if (y > 0) {
            return;
        }
        final int x = this.getX(value);
        final int z = this.getZ(value);
        if (y < 0 || (y == 0 && x == 15 && z == 15)) {
            this.getNewChunk();
        }
    }
    
    private void getNewChunk() {
        WorldProviderSpecialDim.releaseChunk(this.posKey);
        this.curBlockLocation.value = 0;
        this.posKey = null;
        this.chunkPos = null;
        this.getNextChunk();
    }
    
    private int getY(final int value) {
        return 255 - (value & 0xFF);
    }
    
    private void getNextChunk() {
        this.posKey = WorldProviderSpecialDim.prepareNewChunk(this.biomeHandler.getBiome());
        this.chunkPos = WorldProviderSpecialDim.adjustChunkRef(this.posKey);
        this.curBlockLocation.value = 0;
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerQuarry(player);
    }
    
    static {
        offset = new ArrayList<BlockPos>();
        offset_sides = new HashMap<BlockPos, ArrayList<EnumFacing>>();
        genericDigger = new ItemStack(Items.field_151046_w, 1);
        TileQuarry.ENERGY_PER_OPERATION = 16000;
        final BlockPos origin = BlockPos.field_177992_a;
        for (final EnumFacing facing1 : EnumFacing.values()) {
            final BlockPos offset2 = origin.func_177972_a(facing1);
            for (final EnumFacing facing2 : EnumFacing.values()) {
                if (facing1 != facing2.func_176734_d()) {
                    final BlockPos offset3 = offset2.func_177972_a(facing2);
                    if (!TileQuarry.offset.contains(offset3)) {
                        TileQuarry.offset.add(offset3);
                    }
                    TileQuarry.offset_sides.computeIfAbsent(offset3, t -> new ArrayList()).add(facing2.func_176734_d());
                }
            }
        }
    }
    
    public class ContainerQuarry extends DynamicContainerTile
    {
        public ContainerQuarry(final EntityPlayer player) {
            super(TileQuarry.this);
            this.addTitle("Quantum Quarry");
            this.addWidget(new SingleStackHandlerFilter.WidgetSlotFilter(TileQuarry.this.filter, 4, 20) {
                @SideOnly(Side.CLIENT)
                @Override
                public List<String> getToolTip() {
                    if (!this.func_75216_d()) {
                        return Minecraft.func_71410_x().field_71466_p.func_78271_c(Lang.translate("If present, the quarry will auto-destroy any items that do NOT match the filter."), 120);
                    }
                    return null;
                }
            });
            this.addWidget(new WidgetSlotItemHandler(TileQuarry.this.enchants, 0, 4, 38) {
                @SideOnly(Side.CLIENT)
                @Override
                public List<String> getToolTip() {
                    if (!this.func_75216_d()) {
                        return (List<String>)ImmutableList.of((Object)Lang.translate("Enchanted Book"));
                    }
                    return null;
                }
                
                @SideOnly(Side.CLIENT)
                @Override
                public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                    super.renderBackground(manager, gui, guiLeft, guiTop);
                    if (!this.func_75216_d()) {
                        final ItemStack stack = ItemIngredients.Type.ENCHANTED_BOOK_SKELETON.newStack();
                        gui.renderStack(stack, guiLeft + this.getX() + 1, guiTop + this.getY() + 1, "");
                    }
                }
            });
            this.addWidget(TileQuarry.this.biomeHandler.getSlot(4, 56));
            this.addWidget(new WidgetEnergyStorage(140, 20, (IEnergyStorage)TileQuarry.this.energy));
            this.addWidget(RedstoneState.getRSWidget(4, 75, TileQuarry.this.redstone_state));
            this.crop();
            this.addWidget(new WidgetTextData(26, 20, 110, 54, 1, 4210752) {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    packet.writeInt(TileQuarry.this.getY(TileQuarry.this.curBlockLocation.value));
                    packet.writeLong(TileQuarry.this.blocksMined.value);
                    packet.writeInt((TileQuarry.this.lastBiome != null) ? Biome.field_185377_q.func_148757_b((Object)TileQuarry.this.lastBiome) : -1);
                }
                
                @Override
                protected String constructText(final XUPacketBuffer packet) {
                    final int y = packet.readInt();
                    final long mined = packet.readLong();
                    final int biomeID = packet.readInt();
                    final Biome biome = (biomeID != -1) ? ((Biome)Biome.field_185377_q.func_148754_a(biomeID)) : null;
                    return Lang.translateArgs("Quarry Level: %s", y) + "\n" + Lang.translateArgs("Blocks Mined: %s", mined) + ((biome != null) ? ("\n" + Lang.translateArgs("Biome: %s", biome.func_185359_l())) : "");
                }
            });
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
