// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.EnumHand;
import java.util.Collection;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.BlockStateContainer;
import com.buuz135.industrial.utils.RayTraceUtils;
import net.minecraft.util.math.Vec3d;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraftforge.common.property.IUnlistedProperty;
import com.buuz135.industrial.proxy.client.model.ConveyorModelData;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import com.buuz135.industrial.registry.IFRegistries;
import com.buuz135.industrial.api.conveyor.ConveyorUpgrade;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import java.util.HashMap;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.buuz135.industrial.proxy.client.render.FluidConveyorTESR;
import com.buuz135.industrial.proxy.block.tile.TileEntityConveyor;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyDirection;

public class BlockConveyor extends BlockBase
{
    public static final PropertyDirection FACING;
    public static final PropertyEnum<EnumType> TYPE;
    public static final PropertyEnum<EnumSides> SIDES;
    private static String[] dyes;
    private ConveyorItem item;
    
    public BlockConveyor() {
        super("conveyor");
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockConveyor.FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)BlockConveyor.SIDES, (Comparable)EnumSides.NONE));
        this.item = new ConveyorItem(this);
        this.func_149647_a(IndustrialForegoing.creativeTab);
        this.func_149711_c(2.0f);
    }
    
    @Override
    public void registerItem(final IForgeRegistry<Item> items) {
        items.register((IForgeRegistryEntry)this.item);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerRender() {
        for (int i = 0; i < EnumDyeColor.values().length; ++i) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), i, new ModelResourceLocation(this.getRegistryName(), "inventory"));
        }
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityConveyor.class, (TileEntitySpecialRenderer)new FluidConveyorTESR());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this, 4, 0), "ppp", "iri", "ppp", 'p', ItemRegistry.plastic, 'i', "ingotIron", 'r', Items.field_151137_ax);
        for (int i = 0; i < BlockConveyor.dyes.length; ++i) {
            RecipeUtils.addShapedRecipe(new ItemStack((Block)this, 8, 15 - i), "_" + BlockConveyor.dyes[i].toLowerCase(), new HashMap<String, Object>(), "ccc", "cdc", "ccc", 'c', new ItemStack((Block)this, 1, 32767), 'd', "dye" + BlockConveyor.dyes[i]);
        }
    }
    
    public IBlockState func_176203_a(final int meta) {
        EnumFacing enumfacing = EnumFacing.func_82600_a(meta);
        if (enumfacing.func_176740_k() == EnumFacing.Axis.Y) {
            enumfacing = EnumFacing.NORTH;
        }
        return this.func_176223_P().func_177226_a((IProperty)BlockConveyor.FACING, (Comparable)enumfacing);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockConveyor.FACING)).func_176745_a();
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileEntityConveyor) {
            return ((TileEntityConveyor)tileEntity).getPower();
        }
        return super.func_180656_a(blockState, world, pos, side);
    }
    
    public int func_176211_b(final IBlockState blockState, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileEntityConveyor) {
            return (side == EnumFacing.UP) ? ((TileEntityConveyor)tileEntity).getPower() : 0;
        }
        return super.func_176211_b(blockState, world, pos, side);
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileEntityConveyor) {
            if (target instanceof DistanceRayTraceResult) {
                final ConveyorUpgrade upgrade = ((TileEntityConveyor)tileEntity).getUpgradeMap().get(EnumFacing.func_82600_a(((Cuboid)target.hitInfo).identifier));
                if (upgrade != null) {
                    return new ItemStack((Item)ItemRegistry.conveyorUpgradeItem, 1, IFRegistries.CONVEYOR_UPGRADE_REGISTRY.getID((IForgeRegistryEntry)upgrade.getFactory()) - 1);
                }
            }
            return new ItemStack((Block)this, 1, 15 - ((TileEntityConveyor)tileEntity).getColor());
        }
        return super.getPickBlock(state, target, world, pos, player);
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntity tileEntity = worldIn.func_175625_s(pos);
        if (tileEntity instanceof TileEntityConveyor) {
            state = state.func_177226_a((IProperty)BlockConveyor.FACING, (Comparable)((TileEntityConveyor)tileEntity).getFacing()).func_177226_a((IProperty)BlockConveyor.TYPE, (Comparable)((TileEntityConveyor)tileEntity).getType());
        }
        if (((EnumType)state.func_177229_b((IProperty)BlockConveyor.TYPE)).equals(EnumType.FLAT) || ((EnumType)state.func_177229_b((IProperty)BlockConveyor.TYPE)).equals(EnumType.FLAT_FAST)) {
            final EnumFacing right = ((EnumFacing)state.func_177229_b((IProperty)BlockConveyor.FACING)).func_176746_e();
            final EnumFacing left = ((EnumFacing)state.func_177229_b((IProperty)BlockConveyor.FACING)).func_176735_f();
            if ((this.isConveyorAndFacing(pos.func_177972_a(right), worldIn, left) && this.isConveyorAndFacing(pos.func_177972_a(left), worldIn, right)) || (this.isConveyorAndFacing(pos.func_177972_a(right).func_177977_b(), worldIn, left) && this.isConveyorAndFacing(pos.func_177972_a(left).func_177977_b(), worldIn, right))) {
                state = state.func_177226_a((IProperty)BlockConveyor.SIDES, (Comparable)EnumSides.BOTH);
            }
            else if (this.isConveyorAndFacing(pos.func_177972_a(right), worldIn, left) || this.isConveyorAndFacing(pos.func_177972_a(right).func_177977_b(), worldIn, left)) {
                state = state.func_177226_a((IProperty)BlockConveyor.SIDES, (Comparable)EnumSides.RIGHT);
            }
            else if (this.isConveyorAndFacing(pos.func_177972_a(left), worldIn, right) || this.isConveyorAndFacing(pos.func_177972_a(left).func_177977_b(), worldIn, right)) {
                state = state.func_177226_a((IProperty)BlockConveyor.SIDES, (Comparable)EnumSides.LEFT);
            }
            else {
                state = state.func_177226_a((IProperty)BlockConveyor.SIDES, (Comparable)EnumSides.NONE);
            }
        }
        return state;
    }
    
    public void func_185477_a(final IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean isActualState) {
        final TileEntity entity = worldIn.func_175625_s(pos);
        if (entity instanceof TileEntityConveyor) {
            ((TileEntityConveyor)entity).getUpgradeMap().values().forEach(upgrade -> {
                if (upgrade.getBoundingBox().collidable) {
                    func_185492_a(pos, entityBox, collidingBoxes, upgrade.getBoundingBox().aabb());
                }
                return;
            });
            if (!((TileEntityConveyor)entity).getType().isVertical()) {
                super.func_185477_a(state, worldIn, pos, entityBox, (List)collidingBoxes, entityIn, isActualState);
                return;
            }
            ((TileEntityConveyor)entity).getCollisionBoxes().forEach(axisAlignedBB -> func_185492_a(pos, entityBox, collidingBoxes, axisAlignedBB));
        }
    }
    
    private boolean isConveyorAndFacing(final BlockPos pos, final IBlockAccess world, final EnumFacing toFace) {
        return world.func_180495_p(pos).func_177230_c() instanceof BlockConveyor && (toFace == null || ((EnumFacing)world.func_180495_p(pos).func_177229_b((IProperty)BlockConveyor.FACING)).equals((Object)toFace));
    }
    
    public void func_149666_a(final CreativeTabs itemIn, final NonNullList<ItemStack> items) {
        for (int i = 0; i < EnumDyeColor.values().length; ++i) {
            items.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (state instanceof IExtendedBlockState) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileEntityConveyor) {
                return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)ConveyorModelData.UPGRADE_PROPERTY, (Object)new ConveyorModelData(((TileEntityConveyor)tile).getUpgradeMap()));
            }
        }
        return super.getExtendedState(state, world, pos);
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return ((EnumType)state.func_177229_b((IProperty)BlockConveyor.TYPE)).isVertical() ? BlockFaceShape.UNDEFINED : ((face == EnumFacing.DOWN) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED);
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        return !worldIn.func_180495_p(pos.func_177977_b()).func_177230_c().equals(this);
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        super.func_189540_a(state, worldIn, pos, blockIn, fromPos);
    }
    
    @Override
    public List<Cuboid> getBoundingBoxes(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final List<Cuboid> cuboids = new ArrayList<Cuboid>();
        cuboids.add(new Cuboid(this.func_185496_a(state, source, pos)));
        final TileEntity tile = source.func_175625_s(pos);
        if (tile instanceof TileEntityConveyor) {
            for (final ConveyorUpgrade upgrade : ((TileEntityConveyor)tile).getUpgradeMap().values()) {
                if (upgrade != null) {
                    cuboids.add(upgrade.getBoundingBox());
                }
            }
        }
        return cuboids;
    }
    
    @Nullable
    @Override
    public RayTraceResult func_180636_a(final IBlockState blockState, final World worldIn, final BlockPos pos, final Vec3d start, final Vec3d end) {
        return RayTraceUtils.rayTraceBoxesClosest(start, end, pos, this.getBoundingBoxes(blockState, (IBlockAccess)worldIn, pos));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)BlockConveyor.FACING, (IProperty)BlockConveyor.SIDES, (IProperty)BlockConveyor.TYPE }).add(new IUnlistedProperty[] { (IUnlistedProperty)ConveyorModelData.UPGRADE_PROPERTY }).build();
    }
    
    public boolean func_149716_u() {
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(worldIn, pos, state, placer, stack);
        final TileEntity tileEntity = this.createTileEntity(worldIn, state);
        worldIn.func_175690_a(pos, tileEntity);
        final EnumFacing direction = placer.func_174811_aO();
        ((TileEntityConveyor)tileEntity).setFacing(direction);
        ((TileEntityConveyor)tileEntity).setColor(EnumDyeColor.values()[stack.func_77960_j()]);
        this.updateConveyorPlacing(worldIn, pos, state, true);
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        this.getDrops(list, (IBlockAccess)world, pos, state, 0);
        for (final ItemStack stack : list) {
            final float f = 0.7f;
            final float d0 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5f;
            final float d2 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5f;
            final float d3 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5f;
            final EntityItem entityitem = new EntityItem(world, (double)(pos.func_177958_n() + d0), (double)(pos.func_177956_o() + d2), (double)(pos.func_177952_p() + d3), stack);
            world.func_72838_d((Entity)entityitem);
        }
        super.func_180663_b(world, pos, state);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final TileEntity entity = world.func_175625_s(pos);
        if (entity instanceof TileEntityConveyor) {
            drops.add((Object)new ItemStack((Block)this, 1, EnumDyeColor.func_176766_a(((TileEntityConveyor)entity).getColor()).func_176765_a()));
            for (final ConveyorUpgrade upgrade : ((TileEntityConveyor)entity).getUpgradeMap().values()) {
                drops.addAll((Collection)upgrade.getDrops());
            }
            if (((TileEntityConveyor)entity).getType().isFast()) {
                drops.add((Object)new ItemStack(Items.field_151114_aO, 1));
            }
            if (((TileEntityConveyor)entity).isSticky()) {
                drops.add((Object)new ItemStack((Item)ItemRegistry.plastic, 1));
            }
        }
    }
    
    private void updateConveyorPlacing(final World worldIn, final BlockPos pos, final IBlockState state, final boolean first) {
        final TileEntity entity = worldIn.func_175625_s(pos);
        if (entity instanceof TileEntityConveyor) {
            final EnumFacing direction = ((TileEntityConveyor)entity).getFacing();
            final EnumFacing right = ((EnumFacing)state.func_177229_b((IProperty)BlockConveyor.FACING)).func_176746_e();
            final EnumFacing left = ((EnumFacing)state.func_177229_b((IProperty)BlockConveyor.FACING)).func_176735_f();
            if (((TileEntityConveyor)entity).getUpgradeMap().isEmpty()) {
                if (this.isConveyorAndFacing(pos.func_177984_a().func_177972_a(direction), (IBlockAccess)worldIn, null)) {
                    ((TileEntityConveyor)entity).setType(((TileEntityConveyor)entity).getType().getVertical(EnumFacing.UP));
                }
                else if (this.isConveyorAndFacing(pos.func_177984_a().func_177972_a(direction.func_176734_d()), (IBlockAccess)worldIn, null)) {
                    ((TileEntityConveyor)entity).setType(((TileEntityConveyor)entity).getType().getVertical(EnumFacing.DOWN));
                }
            }
            if (!first) {
                return;
            }
            if (this.isConveyorAndFacing(pos.func_177972_a(direction.func_176734_d()).func_177977_b(), (IBlockAccess)worldIn, direction)) {
                this.updateConveyorPlacing(worldIn, pos.func_177972_a(direction.func_176734_d()).func_177977_b(), state, false);
            }
            if (this.isConveyorAndFacing(pos.func_177972_a(left).func_177977_b(), (IBlockAccess)worldIn, right)) {
                this.updateConveyorPlacing(worldIn, pos.func_177972_a(left).func_177977_b(), state, false);
            }
            if (this.isConveyorAndFacing(pos.func_177972_a(right).func_177977_b(), (IBlockAccess)worldIn, left)) {
                this.updateConveyorPlacing(worldIn, pos.func_177972_a(right).func_177977_b(), state, false);
            }
            if (this.isConveyorAndFacing(pos.func_177972_a(direction).func_177977_b(), (IBlockAccess)worldIn, direction)) {
                this.updateConveyorPlacing(worldIn, pos.func_177972_a(direction).func_177977_b(), state, false);
            }
            worldIn.func_184138_a(pos, state, state, 3);
        }
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tileEntity = worldIn.func_175625_s(pos);
        final ItemStack handStack = playerIn.func_184586_b(hand);
        if (!(tileEntity instanceof TileEntityConveyor)) {
            return super.func_180639_a(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
        }
        if (playerIn.func_70093_af()) {
            final Cuboid hit = this.getCuboidHit(worldIn, pos, playerIn);
            if (hit != null) {
                final EnumFacing upgradeFacing = EnumFacing.func_82600_a(hit.identifier);
                ((TileEntityConveyor)tileEntity).removeUpgrade(upgradeFacing, true);
                return true;
            }
            return false;
        }
        else {
            final Cuboid hit = this.getCuboidHit(worldIn, pos, playerIn);
            if (hit != null) {
                if (hit.identifier == -1) {
                    if (handStack.func_77973_b().equals(Items.field_151114_aO) && !((TileEntityConveyor)tileEntity).getType().isFast()) {
                        ((TileEntityConveyor)tileEntity).setType(((TileEntityConveyor)tileEntity).getType().getFast());
                        handStack.func_190918_g(1);
                        return true;
                    }
                    if (handStack.func_77973_b().equals(ItemRegistry.plastic) && !((TileEntityConveyor)tileEntity).isSticky()) {
                        ((TileEntityConveyor)tileEntity).setSticky(true);
                        handStack.func_190918_g(1);
                        return true;
                    }
                }
                else {
                    final EnumFacing upgradeFacing = EnumFacing.func_82600_a(hit.identifier);
                    if (((TileEntityConveyor)tileEntity).hasUpgrade(upgradeFacing)) {
                        final ConveyorUpgrade upgrade = ((TileEntityConveyor)tileEntity).getUpgradeMap().get(upgradeFacing);
                        if (upgrade.onUpgradeActivated(playerIn, hand)) {
                            return true;
                        }
                        if (upgrade.hasGui()) {
                            playerIn.openGui((Object)IndustrialForegoing.instance, 1, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                            return true;
                        }
                    }
                }
                return false;
            }
            return false;
        }
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        final TileEntityConveyor tile = new TileEntityConveyor();
        tile.func_145834_a(world);
        return tile;
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)BlockConveyor.FACING, (Comparable)placer.func_174811_aO());
    }
    
    @Override
    public void registerBlock(final IForgeRegistry<Block> blocks) {
        super.registerBlock(blocks);
        GameRegistry.registerTileEntity((Class)TileEntityConveyor.class, "conveyor_tile");
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final TileEntity entity = source.func_175625_s(pos);
        if (!(entity instanceof TileEntityConveyor)) {
            return BlockConveyor.field_185505_j;
        }
        if (((TileEntityConveyor)entity).getType().isVertical()) {
            return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.4, 1.0);
        }
        return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0);
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer getBlockLayer() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        super.func_180634_a(worldIn, pos, state, entityIn);
        final TileEntity entity = worldIn.func_175625_s(pos);
        if (entity instanceof TileEntityConveyor) {
            ((TileEntityConveyor)entity).handleEntityMovement(entityIn);
        }
    }
    
    public boolean canCreatureSpawn(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return true;
    }
    
    public boolean func_181623_g() {
        return true;
    }
    
    public boolean func_189872_a(final IBlockState state, final Entity entityIn) {
        return true;
    }
    
    public ConveyorItem getItem() {
        return this.item;
    }
    
    static {
        FACING = BlockHorizontal.field_185512_D;
        TYPE = PropertyEnum.func_177709_a("type", (Class)EnumType.class);
        SIDES = PropertyEnum.func_177709_a("sides", (Class)EnumSides.class);
        BlockConveyor.dyes = new String[] { "Black", "Red", "Green", "Brown", "Blue", "Purple", "Cyan", "LightGray", "Gray", "Pink", "Lime", "Yellow", "LightBlue", "Magenta", "Orange", "White" };
    }
    
    public enum EnumType implements IStringSerializable
    {
        FLAT(false), 
        UP(false), 
        DOWN(false), 
        FLAT_FAST(true), 
        UP_FAST(true), 
        DOWN_FAST(true);
        
        private boolean fast;
        
        private EnumType(final boolean fast) {
            this.fast = fast;
        }
        
        public static EnumType getFromName(final String name) {
            for (final EnumType type : values()) {
                if (type.func_176610_l().equalsIgnoreCase(name)) {
                    return type;
                }
            }
            return EnumType.FLAT;
        }
        
        public boolean isFast() {
            return this.fast;
        }
        
        public EnumType getFast() {
            switch (this) {
                case FLAT: {
                    return EnumType.FLAT_FAST;
                }
                case UP: {
                    return EnumType.UP_FAST;
                }
                case DOWN: {
                    return EnumType.DOWN_FAST;
                }
                default: {
                    return this;
                }
            }
        }
        
        public EnumType getVertical(final EnumFacing facing) {
            if (this.isFast()) {
                if (facing == EnumFacing.UP) {
                    return EnumType.UP_FAST;
                }
                if (facing == EnumFacing.DOWN) {
                    return EnumType.DOWN_FAST;
                }
                return EnumType.FLAT_FAST;
            }
            else {
                if (facing == EnumFacing.UP) {
                    return EnumType.UP;
                }
                if (facing == EnumFacing.DOWN) {
                    return EnumType.DOWN;
                }
                return EnumType.FLAT_FAST;
            }
        }
        
        public boolean isVertical() {
            return this.isDown() || this.isUp();
        }
        
        public boolean isUp() {
            return this.equals(EnumType.UP) || this.equals(EnumType.UP_FAST);
        }
        
        public boolean isDown() {
            return this.equals(EnumType.DOWN) || this.equals(EnumType.DOWN_FAST);
        }
        
        public String func_176610_l() {
            return this.toString().toLowerCase();
        }
    }
    
    public enum EnumSides implements IStringSerializable
    {
        NONE, 
        LEFT, 
        RIGHT, 
        BOTH;
        
        public String func_176610_l() {
            return this.toString().toLowerCase();
        }
    }
    
    private class ConveyorItem extends ItemBlock
    {
        public ConveyorItem(final Block block) {
            super(block);
            this.setRegistryName(block.getRegistryName());
            this.func_77627_a(true);
            this.func_77637_a(IndustrialForegoing.creativeTab);
        }
        
        public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
            if (this.func_194125_a(tab)) {
                for (int i = 0; i < EnumDyeColor.values().length; ++i) {
                    items.add((Object)new ItemStack((Item)this, 1, i));
                }
            }
        }
        
        public String func_77653_i(final ItemStack stack) {
            return new TextComponentTranslation("item.fireworksCharge." + EnumDyeColor.func_176764_b(stack.func_77960_j()).func_176762_d().replaceAll("_", ""), new Object[0]).func_150254_d() + " " + super.func_77653_i(stack);
        }
    }
}
