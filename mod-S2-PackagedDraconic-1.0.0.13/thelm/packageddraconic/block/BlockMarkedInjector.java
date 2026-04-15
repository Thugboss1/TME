// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.block;

import net.minecraft.item.ItemBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import thelm.packageddraconic.tile.TileMarkedInjector;
import thelm.packagedauto.tile.TileBase;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import thelm.packageddraconic.PackagedDraconic;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.Item;
import thelm.packagedauto.block.BlockBase;

public class BlockMarkedInjector extends BlockBase
{
    public static final BlockMarkedInjector BASIC;
    public static final BlockMarkedInjector WYVERN;
    public static final BlockMarkedInjector DRACONIC;
    public static final BlockMarkedInjector CHAOTIC;
    public static final Item BASIC_ITEM;
    public static final Item WYVERN_ITEM;
    public static final Item DRACONIC_ITEM;
    public static final Item CHAOTIC_ITEM;
    public static final AxisAlignedBB AABB_DOWN;
    public static final AxisAlignedBB AABB_UP;
    public static final AxisAlignedBB AABB_NORTH;
    public static final AxisAlignedBB AABB_SOUTH;
    public static final AxisAlignedBB AABB_WEST;
    public static final AxisAlignedBB AABB_EAST;
    public final int tier;
    
    public BlockMarkedInjector(final int tier, final String name) {
        super(Material.field_151573_f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockDirectional.field_176387_N, (Comparable)EnumFacing.UP));
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149663_c(name.replace(':', '.'));
        this.setRegistryName(name);
        this.func_149647_a(PackagedDraconic.CREATIVE_TAB);
        this.tier = tier;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockDirectional.field_176387_N });
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockDirectional.field_176387_N, (Comparable)EnumFacing.func_82600_a(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockDirectional.field_176387_N)).func_176745_a();
    }
    
    public TileBase createNewTileEntity(final World worldIn, final int meta) {
        return new TileMarkedInjector();
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)BlockDirectional.field_176387_N, (Comparable)EnumFacing.func_190914_a(pos, placer));
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockDirectional.field_176387_N);
        switch (facing) {
            case DOWN: {
                return BlockMarkedInjector.AABB_DOWN;
            }
            case UP: {
                return BlockMarkedInjector.AABB_UP;
            }
            case NORTH: {
                return BlockMarkedInjector.AABB_NORTH;
            }
            case SOUTH: {
                return BlockMarkedInjector.AABB_SOUTH;
            }
            case WEST: {
                return BlockMarkedInjector.AABB_WEST;
            }
            case EAST: {
                return BlockMarkedInjector.AABB_EAST;
            }
            default: {
                return super.func_185496_a(state, source, pos);
            }
        }
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), 0, new ModelResourceLocation(this.getRegistryName(), "facing=up"));
    }
    
    static {
        BASIC = new BlockMarkedInjector(0, "packageddraconic:marked_basic_injector");
        WYVERN = new BlockMarkedInjector(1, "packageddraconic:marked_wyvern_injector");
        DRACONIC = new BlockMarkedInjector(2, "packageddraconic:marked_draconic_injector");
        CHAOTIC = new BlockMarkedInjector(3, "packageddraconic:marked_chaotic_injector");
        BASIC_ITEM = (Item)new ItemBlock((Block)BlockMarkedInjector.BASIC).setRegistryName("packageddraconic:marked_basic_injector");
        WYVERN_ITEM = (Item)new ItemBlock((Block)BlockMarkedInjector.WYVERN).setRegistryName("packageddraconic:marked_wyvern_injector");
        DRACONIC_ITEM = (Item)new ItemBlock((Block)BlockMarkedInjector.DRACONIC).setRegistryName("packageddraconic:marked_draconic_injector");
        CHAOTIC_ITEM = (Item)new ItemBlock((Block)BlockMarkedInjector.CHAOTIC).setRegistryName("packageddraconic:marked_chaotic_injector");
        AABB_DOWN = new AxisAlignedBB(0.0625, 0.375, 0.0625, 0.9375, 1.0, 0.9375);
        AABB_UP = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.625, 0.9375);
        AABB_NORTH = new AxisAlignedBB(0.0625, 0.0625, 0.375, 0.9375, 0.9375, 1.0);
        AABB_SOUTH = new AxisAlignedBB(0.0625, 0.0625, 0.0, 0.9375, 0.9375, 0.625);
        AABB_WEST = new AxisAlignedBB(0.375, 0.0625, 0.0625, 1.0, 0.9375, 0.9375);
        AABB_EAST = new AxisAlignedBB(0.0, 0.0625, 0.0625, 0.625, 0.9375, 0.9375);
    }
}
