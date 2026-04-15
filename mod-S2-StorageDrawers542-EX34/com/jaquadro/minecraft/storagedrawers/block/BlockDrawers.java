// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import com.jaquadro.minecraft.chameleon.block.properties.UnlistedModelData;
import com.google.common.base.Predicate;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.particle.ParticleManager;
import com.jaquadro.minecraft.storagedrawers.item.EnumUpgradeStorage;
import com.jaquadro.minecraft.storagedrawers.item.ItemUpgradeStorage;
import net.minecraft.world.Explosion;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import com.jaquadro.minecraft.storagedrawers.inventory.DrawerInventoryHelper;
import com.jaquadro.minecraft.storagedrawers.item.ItemUpgradeCreative;
import net.minecraft.init.Blocks;
import net.minecraft.entity.item.EntityItem;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockChest;
import net.minecraft.block.state.BlockFaceShape;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import com.jaquadro.minecraft.storagedrawers.core.handlers.GuiHandler;
import com.jaquadro.minecraft.storagedrawers.api.security.ISecurityProvider;
import java.util.UUID;
import com.jaquadro.minecraft.storagedrawers.item.ItemPersonalKey;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.jaquadro.minecraft.storagedrawers.item.ItemUpgrade;
import com.jaquadro.minecraft.storagedrawers.item.ItemTrim;
import com.jaquadro.minecraft.storagedrawers.item.ItemKey;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.IProtectable;
import com.jaquadro.minecraft.storagedrawers.security.SecurityManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumHand;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import com.jaquadro.minecraft.storagedrawers.config.ConfigManager;
import com.jaquadro.minecraft.storagedrawers.config.PlayerConfigSetting;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.LockAttribute;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributesModifiable;
import com.jaquadro.minecraft.storagedrawers.capabilities.CapabilityDrawerAttributes;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributes;
import com.jaquadro.minecraft.storagedrawers.core.ModItems;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import com.jaquadro.minecraft.storagedrawers.api.storage.BlockType;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.SoundType;
import com.jaquadro.minecraft.storagedrawers.core.ModCreativeTabs;
import net.minecraft.block.material.Material;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.jaquadro.minecraft.storagedrawers.block.dynamic.StatusModelData;
import net.minecraft.util.math.AxisAlignedBB;
import com.jaquadro.minecraft.storagedrawers.block.modeldata.DrawerStateModelData;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.PropertyDirection;
import com.jaquadro.minecraft.storagedrawers.api.storage.INetworked;
import net.minecraft.block.BlockContainer;

public abstract class BlockDrawers extends BlockContainer implements INetworked
{
    public static final PropertyDirection FACING;
    public static final IUnlistedProperty<DrawerStateModelData> STATE_MODEL;
    private static final AxisAlignedBB AABB_NORTH_HALF;
    private static final AxisAlignedBB AABB_SOUTH_HALF;
    private static final AxisAlignedBB AABB_WEST_HALF;
    private static final AxisAlignedBB AABB_EAST_HALF;
    @SideOnly(Side.CLIENT)
    private StatusModelData[] statusInfo;
    private long ignoreEventTime;
    private static final ThreadLocal<Boolean> inTileLookup;
    
    public BlockDrawers(final String registryName, final String blockName) {
        this(Material.field_151575_d, registryName, blockName);
    }
    
    protected BlockDrawers(final Material material, final String registryName, final String blockName) {
        super(material);
        this.field_149783_u = true;
        this.func_149647_a(ModCreativeTabs.tabStorageDrawers);
        this.func_149711_c(5.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149663_c(blockName);
        this.setRegistryName(registryName);
        this.func_149713_g(255);
        this.initDefaultState();
    }
    
    protected void initDefaultState() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockDrawers.FACING, (Comparable)EnumFacing.NORTH));
    }
    
    public boolean retrimBlock(final World world, final BlockPos pos, final ItemStack prototype) {
        return false;
    }
    
    public BlockType retrimType() {
        return BlockType.Drawers;
    }
    
    public int getDrawerCount(final IBlockState state) {
        return 0;
    }
    
    public boolean isHalfDepth(final IBlockState state) {
        return false;
    }
    
    public EnumFacing getDirection(final IBlockAccess blockAccess, final BlockPos pos) {
        final TileEntityDrawers tile = this.getTileEntity(blockAccess, pos);
        return (tile != null) ? EnumFacing.func_82600_a(tile.getDirection()) : EnumFacing.NORTH;
    }
    
    @SideOnly(Side.CLIENT)
    public void initDynamic() {
    }
    
    @SideOnly(Side.CLIENT)
    public StatusModelData getStatusInfo(final IBlockState state) {
        return null;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT_MIPPED;
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT_MIPPED || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess blockAccess, final BlockPos pos) {
        final TileEntityDrawers tile = this.getTileEntity(blockAccess, pos);
        if (tile != null && this.isHalfDepth(state)) {
            switch (EnumFacing.func_82600_a(tile.getDirection())) {
                case NORTH: {
                    return BlockDrawers.AABB_NORTH_HALF;
                }
                case SOUTH: {
                    return BlockDrawers.AABB_SOUTH_HALF;
                }
                case WEST: {
                    return BlockDrawers.AABB_WEST_HALF;
                }
                case EAST: {
                    return BlockDrawers.AABB_EAST_HALF;
                }
            }
        }
        return BlockDrawers.field_185505_j;
    }
    
    public void func_185477_a(final IBlockState state, final World world, final BlockPos pos, final AxisAlignedBB aabb, final List<AxisAlignedBB> list, @Nullable final Entity entityIn, final boolean p_185477_7_) {
        func_185492_a(pos, aabb, (List)list, this.func_185496_a(state, (IBlockAccess)world, pos));
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        if (!world.field_72995_K) {
            final IBlockState blockNorth = world.func_180495_p(pos.func_177978_c());
            final IBlockState blockSouth = world.func_180495_p(pos.func_177968_d());
            final IBlockState blockWest = world.func_180495_p(pos.func_177976_e());
            final IBlockState blockEast = world.func_180495_p(pos.func_177974_f());
            EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockDrawers.FACING);
            if (facing == EnumFacing.NORTH && blockNorth.func_185913_b() && !blockSouth.func_185913_b()) {
                facing = EnumFacing.SOUTH;
            }
            if (facing == EnumFacing.SOUTH && blockSouth.func_185913_b() && !blockNorth.func_185913_b()) {
                facing = EnumFacing.NORTH;
            }
            if (facing == EnumFacing.WEST && blockWest.func_185913_b() && !blockEast.func_185913_b()) {
                facing = EnumFacing.EAST;
            }
            if (facing == EnumFacing.EAST && blockEast.func_185913_b() && !blockWest.func_185913_b()) {
                facing = EnumFacing.WEST;
            }
            final TileEntityDrawers tile = this.getTileEntitySafe(world, pos);
            tile.setDirection(facing.ordinal());
            tile.func_70296_d();
            world.func_175656_a(pos, state.func_177226_a((IProperty)BlockDrawers.FACING, (Comparable)facing));
        }
        super.func_176213_c(world, pos, state);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack itemStack) {
        final EnumFacing facing = entity.func_174811_aO().func_176734_d();
        final TileEntityDrawers tile = this.getTileEntitySafe(world, pos);
        tile.setDirection(facing.ordinal());
        tile.func_70296_d();
        if (itemStack.func_82837_s()) {
            tile.setInventoryName(itemStack.func_82833_r());
        }
        world.func_180501_a(pos, state.func_177226_a((IProperty)BlockDrawers.FACING, (Comparable)facing), 3);
        if (entity.func_184592_cb().func_77973_b() == ModItems.drawerKey) {
            final IDrawerAttributes _attrs = tile.getCapability(CapabilityDrawerAttributes.DRAWER_ATTRIBUTES_CAPABILITY, null);
            if (_attrs instanceof IDrawerAttributesModifiable) {
                final IDrawerAttributesModifiable attrs = (IDrawerAttributesModifiable)_attrs;
                attrs.setItemLocked(LockAttribute.LOCK_EMPTY, true);
                attrs.setItemLocked(LockAttribute.LOCK_POPULATED, true);
            }
        }
    }
    
    private boolean isInvertedHand(final EntityPlayer player) {
        final Map<String, PlayerConfigSetting<?>> configSettings = ConfigManager.serverPlayerConfigSettings.get(player.func_110124_au());
        boolean invertHand = StorageDrawers.config.cache.invertClick;
        if (configSettings != null) {
            final PlayerConfigSetting<Boolean> setting = configSettings.get("invertClick");
            if (setting != null) {
                invertHand = setting.value;
            }
        }
        return invertHand;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (hand == EnumHand.OFF_HAND) {
            return false;
        }
        if (!this.isInvertedHand(player)) {
            return this.insertOrApplyItem(world, pos, state, player, side, hitX, hitY, hitZ);
        }
        this.extractItem(world, pos, player, side, hitX, hitY, hitZ);
        return true;
    }
    
    public void func_180649_a(final World worldIn, final BlockPos pos, final EntityPlayer playerIn) {
        if (worldIn.field_72995_K) {
            return;
        }
        if (StorageDrawers.config.cache.debugTrace) {
            StorageDrawers.log.info("onBlockClicked");
        }
        final RayTraceResult rayResult = ForgeHooks.rayTraceEyes((EntityLivingBase)playerIn, ((EntityPlayerMP)playerIn).field_71134_c.getBlockReachDistance() + 1.0);
        if (rayResult == null) {
            return;
        }
        final EnumFacing side = rayResult.field_178784_b;
        final float hitX = (float)(rayResult.field_72307_f.field_72450_a - pos.func_177958_n());
        final float hitY = (float)(rayResult.field_72307_f.field_72448_b - pos.func_177956_o());
        final float hitZ = (float)(rayResult.field_72307_f.field_72449_c - pos.func_177952_p());
        if (!this.isInvertedHand(playerIn)) {
            if (worldIn.field_72995_K) {
                return;
            }
            this.extractItem(worldIn, pos, playerIn, side, hitX, hitY, hitZ);
        }
        else {
            this.insertOrApplyItem(worldIn, pos, worldIn.func_180495_p(pos), playerIn, side, hitX, hitY, hitZ);
        }
    }
    
    public boolean insertOrApplyItem(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack item = player.func_184586_b(EnumHand.MAIN_HAND);
        if (world.field_72995_K && Minecraft.func_71386_F() == this.ignoreEventTime) {
            this.ignoreEventTime = 0L;
            return false;
        }
        final TileEntityDrawers tileDrawers = this.getTileEntitySafe(world, pos);
        if (!SecurityManager.hasAccess(player.func_146103_bH(), tileDrawers)) {
            return false;
        }
        if (StorageDrawers.config.cache.debugTrace) {
            StorageDrawers.log.info("BlockDrawers.onBlockActivated");
            StorageDrawers.log.info(item.func_190926_b() ? "  null item" : ("  " + item.toString()));
        }
        if (!item.func_190926_b()) {
            if (item.func_77973_b() instanceof ItemKey) {
                return false;
            }
            if (item.func_77973_b() instanceof ItemTrim && player.func_70093_af()) {
                if (!this.retrimBlock(world, pos, item)) {
                    return false;
                }
                if (!player.field_71075_bZ.field_75098_d) {
                    item.func_190918_g(1);
                    if (item.func_190916_E() <= 0) {
                        player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, ItemStack.field_190927_a);
                    }
                }
                return true;
            }
            else if (item.func_77973_b() instanceof ItemUpgrade) {
                if (!tileDrawers.upgrades().canAddUpgrade(item)) {
                    if (!world.field_72995_K) {
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("storagedrawers.msg.cannotAddUpgrade", new Object[0]), true);
                    }
                    return false;
                }
                if (!tileDrawers.upgrades().addUpgrade(item)) {
                    if (!world.field_72995_K) {
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("storagedrawers.msg.maxUpgrades", new Object[0]), true);
                    }
                    return false;
                }
                world.func_184138_a(pos, state, state, 3);
                if (!player.field_71075_bZ.field_75098_d) {
                    item.func_190918_g(1);
                    if (item.func_190916_E() <= 0) {
                        player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, ItemStack.field_190927_a);
                    }
                }
                return true;
            }
            else {
                if (item.func_77973_b() instanceof ItemPersonalKey) {
                    final String securityKey = ((ItemPersonalKey)item.func_77973_b()).getSecurityProviderKey(item.func_77952_i());
                    final ISecurityProvider provider = StorageDrawers.securityRegistry.getProvider(securityKey);
                    if (tileDrawers.getOwner() == null) {
                        tileDrawers.setOwner(player.getPersistentID());
                        tileDrawers.setSecurityProvider(provider);
                    }
                    else {
                        if (!SecurityManager.hasOwnership(player.func_146103_bH(), tileDrawers)) {
                            return false;
                        }
                        tileDrawers.setOwner(null);
                        tileDrawers.setSecurityProvider(null);
                    }
                    return true;
                }
                if (item.func_77973_b() == ModItems.tape) {
                    return false;
                }
            }
        }
        else if (item.func_190926_b() && player.func_70093_af()) {
            if (tileDrawers.isSealed()) {
                tileDrawers.setIsSealed(false);
                return true;
            }
            if (StorageDrawers.config.cache.enableDrawerUI) {
                player.openGui((Object)StorageDrawers.instance, GuiHandler.drawersGuiID, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                return true;
            }
        }
        if (tileDrawers.getDirection() != side.ordinal()) {
            return false;
        }
        if (tileDrawers.isSealed()) {
            return false;
        }
        final int slot = this.getDrawerSlot(this.getDrawerCount(state), side.ordinal(), hitX, hitY, hitZ);
        tileDrawers.interactPutItemsIntoSlot(slot, player);
        if (item.func_190926_b()) {
            player.func_184611_a(EnumHand.MAIN_HAND, ItemStack.field_190927_a);
        }
        return true;
    }
    
    protected int getDrawerSlot(final int drawerCount, final int side, final float hitX, final float hitY, final float hitZ) {
        return 0;
    }
    
    protected boolean hitTop(final float hitY) {
        return hitY > 0.5;
    }
    
    protected boolean hitLeft(final int side, final float hitX, final float hitZ) {
        switch (side) {
            case 2: {
                return hitX > 0.5;
            }
            case 3: {
                return hitX < 0.5;
            }
            case 4: {
                return hitZ < 0.5;
            }
            case 5: {
                return hitZ > 0.5;
            }
            default: {
                return true;
            }
        }
    }
    
    public void extractItem(final World worldIn, final BlockPos pos, final EntityPlayer playerIn, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntityDrawers tileDrawers = this.getTileEntitySafe(worldIn, pos);
        if (tileDrawers.getDirection() != side.ordinal()) {
            return;
        }
        if (tileDrawers.isSealed()) {
            return;
        }
        if (!SecurityManager.hasAccess(playerIn.func_146103_bH(), tileDrawers)) {
            return;
        }
        final int slot = this.getDrawerSlot(this.getDrawerCount(worldIn.func_180495_p(pos)), side.ordinal(), hitX, hitY, hitZ);
        final IDrawer drawer = tileDrawers.getDrawer(slot);
        final Map<String, PlayerConfigSetting<?>> configSettings = ConfigManager.serverPlayerConfigSettings.get(playerIn.func_110124_au());
        boolean invertShift = false;
        if (configSettings != null) {
            final PlayerConfigSetting<Boolean> setting = configSettings.get("invertShift");
            if (setting != null) {
                invertShift = setting.value;
            }
        }
        ItemStack item;
        if (playerIn.func_70093_af() != invertShift) {
            item = tileDrawers.takeItemsFromSlot(slot, drawer.getStoredItemStackSize());
        }
        else {
            item = tileDrawers.takeItemsFromSlot(slot, 1);
        }
        if (StorageDrawers.config.cache.debugTrace) {
            StorageDrawers.log.info(item.func_190926_b() ? "  null item" : ("  " + item.toString()));
        }
        final IBlockState state = worldIn.func_180495_p(pos);
        if (!item.func_190926_b()) {
            if (!playerIn.field_71071_by.func_70441_a(item)) {
                this.dropItemStack(worldIn, pos.func_177972_a(side), playerIn, item);
                worldIn.func_184138_a(pos, state, state, 3);
            }
            else {
                worldIn.func_184148_a((EntityPlayer)null, (double)(pos.func_177958_n() + 0.5f), (double)(pos.func_177956_o() + 0.5f), (double)(pos.func_177952_p() + 0.5f), SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.2f, ((worldIn.field_73012_v.nextFloat() - worldIn.field_73012_v.nextFloat()) * 0.7f + 1.0f) * 2.0f);
            }
        }
    }
    
    public boolean rotateBlock(final World world, final BlockPos pos, final EnumFacing axis) {
        final TileEntityDrawers tile = this.getTileEntitySafe(world, pos);
        if (tile.isSealed()) {
            this.func_176226_b(world, pos, world.func_180495_p(pos), 0);
            world.func_175698_g(pos);
            return true;
        }
        final boolean result = super.rotateBlock(world, pos, axis);
        if (result) {
            tile.setDirection(((EnumFacing)world.func_180495_p(pos).func_177229_b((IProperty)BlockDrawers.FACING)).func_176745_a());
        }
        return result;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        final TileEntityDrawers tile = this.getTileEntity(world, pos);
        if (tile == null) {
            return BlockFaceShape.SOLID;
        }
        if (this.isHalfDepth(state)) {
            return (side.func_176734_d().ordinal() == tile.getDirection()) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
        }
        if (side == EnumFacing.DOWN) {
            final Block blockUnder = world.func_180495_p(pos.func_177977_b()).func_177230_c();
            if (blockUnder instanceof BlockChest || blockUnder instanceof BlockEnderChest) {
                return BlockFaceShape.UNDEFINED;
            }
        }
        return (side.ordinal() != tile.getDirection()) ? BlockFaceShape.SOLID : BlockFaceShape.BOWL;
    }
    
    public boolean isSideSolid(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EnumFacing side) {
        return this.func_193383_a(world, state, pos, side) == BlockFaceShape.SOLID;
    }
    
    private void dropItemStack(final World world, final BlockPos pos, final EntityPlayer player, @Nonnull final ItemStack stack) {
        final EntityItem entity = new EntityItem(world, (double)(pos.func_177958_n() + 0.5f), (double)(pos.func_177956_o() + 0.3f), (double)(pos.func_177952_p() + 0.5f), stack);
        entity.func_70024_g(-entity.field_70159_w, -entity.field_70181_x, -entity.field_70179_y);
        world.func_72838_d((Entity)entity);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        if (player.field_71075_bZ.field_75098_d) {
            float blockReachDistance = 0.0f;
            if (world.field_72995_K) {
                blockReachDistance = Minecraft.func_71410_x().field_71442_b.func_78757_d() + 1.0f;
            }
            else {
                blockReachDistance = (float)((EntityPlayerMP)player).field_71134_c.getBlockReachDistance() + 1.0f;
            }
            final RayTraceResult rayResult = ForgeHooks.rayTraceEyes((EntityLivingBase)player, (double)(blockReachDistance + 1.0f));
            if (rayResult == null || this.getDirection((IBlockAccess)world, pos) != rayResult.field_178784_b) {
                world.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), world.field_72995_K ? 11 : 3);
            }
            else {
                this.func_180649_a(world, pos, player);
            }
            return false;
        }
        return willHarvest || super.removedByPlayer(state, world, pos, player, false);
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntityDrawers tile = this.getTileEntity((IBlockAccess)world, pos);
        if (tile != null && !tile.isSealed() && !StorageDrawers.config.cache.keepContentsOnBreak) {
            for (int i = 0; i < tile.upgrades().getSlotCount(); ++i) {
                final ItemStack stack = tile.upgrades().getUpgrade(i);
                if (!stack.func_190926_b()) {
                    if (!(stack.func_77973_b() instanceof ItemUpgradeCreative)) {
                        func_180635_a(world, pos, stack);
                    }
                }
            }
            if (!tile.getDrawerAttributes().isUnlimitedVending()) {
                DrawerInventoryHelper.dropInventoryItems(world, pos, tile.getGroup());
            }
        }
        super.func_180663_b(world, pos, state);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        drops.add((Object)this.getMainDrop(world, pos, state));
    }
    
    protected ItemStack getMainDrop(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        final ItemStack drop = new ItemStack(Item.func_150898_a((Block)this), 1, state.func_177230_c().func_176201_c(state));
        final TileEntityDrawers tile = this.getTileEntity(world, pos);
        if (tile == null) {
            return drop;
        }
        NBTTagCompound data = drop.func_77978_p();
        if (data == null) {
            data = new NBTTagCompound();
        }
        boolean hasContents = false;
        if (StorageDrawers.config.cache.keepContentsOnBreak) {
            for (int i = 0; i < tile.getGroup().getDrawerCount(); ++i) {
                final IDrawer drawer = tile.getGroup().getDrawer(i);
                if (drawer != null && !drawer.isEmpty()) {
                    hasContents = true;
                }
            }
            for (int i = 0; i < tile.upgrades().getSlotCount(); ++i) {
                if (!tile.upgrades().getUpgrade(i).func_190926_b()) {
                    hasContents = true;
                }
            }
        }
        if (tile.isSealed() || (StorageDrawers.config.cache.keepContentsOnBreak && hasContents)) {
            final NBTTagCompound tiledata = new NBTTagCompound();
            tile.func_189515_b(tiledata);
            data.func_74782_a("tile", (NBTBase)tiledata);
        }
        drop.func_77982_d(data);
        return drop;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return this.getMainDrop((IBlockAccess)world, pos, state);
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, @Nonnull final ItemStack stack) {
        super.func_180657_a(world, player, pos, state, te, stack);
        world.func_175698_g(pos);
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final TileEntityDrawers tile = this.getTileEntity((IBlockAccess)world, pos);
        if (tile != null) {
            for (int slot = 0; slot < 5; ++slot) {
                final ItemStack stack = tile.upgrades().getUpgrade(slot);
                if (!stack.func_190926_b()) {
                    if (stack.func_77973_b() instanceof ItemUpgradeStorage) {
                        if (EnumUpgradeStorage.byMetadata(stack.func_77960_j()) == EnumUpgradeStorage.OBSIDIAN) {
                            return 1000.0f;
                        }
                    }
                }
            }
        }
        return super.getExplosionResistance(world, pos, exploder, explosion);
    }
    
    public TileEntityDrawers getTileEntity(final IBlockAccess blockAccess, final BlockPos pos) {
        if (BlockDrawers.inTileLookup.get()) {
            return null;
        }
        BlockDrawers.inTileLookup.set(true);
        final TileEntity tile = blockAccess.func_175625_s(pos);
        BlockDrawers.inTileLookup.set(false);
        return (tile instanceof TileEntityDrawers) ? tile : null;
    }
    
    public TileEntityDrawers getTileEntitySafe(final World world, final BlockPos pos) {
        TileEntityDrawers tile = this.getTileEntity((IBlockAccess)world, pos);
        if (tile == null) {
            tile = (TileEntityDrawers)this.func_149915_a(world, 0);
            world.func_175690_a(pos, (TileEntity)tile);
        }
        return tile;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addHitEffects(final IBlockState state, final World worldObj, final RayTraceResult target, final ParticleManager manager) {
        return this.getDirection((IBlockAccess)worldObj, target.func_178782_a()) == target.field_178784_b || super.addHitEffects(state, worldObj, target, manager);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addDestroyEffects(final World world, final BlockPos pos, final ParticleManager manager) {
        return super.addDestroyEffects(world, pos, manager);
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos, final EnumFacing side) {
        if (!this.func_149744_f(state)) {
            return 0;
        }
        final TileEntityDrawers tile = this.getTileEntity(worldIn, pos);
        if (tile == null || !tile.isRedstone()) {
            return 0;
        }
        return tile.getRedstoneLevel();
    }
    
    public int func_176211_b(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos, final EnumFacing side) {
        return (side == EnumFacing.UP) ? this.func_180656_a(state, worldIn, pos, side) : 0;
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntityDrawers tile = this.getTileEntity(worldIn, pos);
        if (tile == null) {
            return state;
        }
        EnumFacing facing = EnumFacing.func_82600_a(tile.getDirection());
        if (facing.func_176740_k() == EnumFacing.Axis.Y) {
            facing = EnumFacing.NORTH;
        }
        return state.func_177226_a((IProperty)BlockDrawers.FACING, (Comparable)facing);
    }
    
    public IBlockState getExtendedState(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = this.func_176221_a(state, world, pos);
        if (!(state instanceof IExtendedBlockState)) {
            return state;
        }
        final TileEntityDrawers tile = this.getTileEntity(world, pos);
        if (tile == null) {
            return state;
        }
        return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)BlockDrawers.STATE_MODEL, (Object)new DrawerStateModelData(tile));
    }
    
    static {
        FACING = PropertyDirection.func_177712_a("facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
        STATE_MODEL = (IUnlistedProperty)UnlistedModelData.create((Class)DrawerStateModelData.class);
        AABB_NORTH_HALF = new AxisAlignedBB(0.0, 0.0, 0.5, 1.0, 1.0, 1.0);
        AABB_SOUTH_HALF = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.5);
        AABB_WEST_HALF = new AxisAlignedBB(0.5, 0.0, 0.0, 1.0, 1.0, 1.0);
        AABB_EAST_HALF = new AxisAlignedBB(0.0, 0.0, 0.0, 0.5, 1.0, 1.0);
        inTileLookup = new ThreadLocal<Boolean>() {
            @Override
            protected Boolean initialValue() {
                return false;
            }
        };
    }
}
