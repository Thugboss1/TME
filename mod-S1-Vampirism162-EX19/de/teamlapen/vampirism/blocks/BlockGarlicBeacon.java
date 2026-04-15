// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.util.IStringSerializable;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.Block;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.BlockRenderLayer;
import de.teamlapen.vampirism.tileentity.TileGarlicBeacon;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyEnum;

public class BlockGarlicBeacon extends VampirismBlockContainer
{
    public static final String regName = "garlic_beacon";
    public static final PropertyEnum<Type> TYPE;
    private static final AxisAlignedBB BOUNDING_BOX;
    private static final AxisAlignedBB COLLISION_BOX_1;
    private static final AxisAlignedBB COLLISION_BOX_2;
    
    public BlockGarlicBeacon() {
        super("garlic_beacon", Material.field_151576_e);
        this.setHasFacing();
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockGarlicBeacon.FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)BlockGarlicBeacon.TYPE, (Comparable)Type.NORMAL));
        this.func_149711_c(3.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public void func_185477_a(final IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean p_185477_7_) {
        func_185492_a(pos, entityBox, (List)collidingBoxes, BlockGarlicBeacon.COLLISION_BOX_1);
        func_185492_a(pos, entityBox, (List)collidingBoxes, BlockGarlicBeacon.COLLISION_BOX_2);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World player, final List<String> tooltip, final ITooltipFlag advanced) {
        if (stack.func_77960_j() > 0) {
            tooltip.add(TextFormatting.AQUA + UtilLib.translate(this.func_149739_a() + "." + fromId(stack.func_77960_j()).func_176610_l()));
        }
        tooltip.add(UtilLib.translateFormatted(this.func_149739_a() + ".tooltip1", new Object[0]));
        final int c = 1 + 2 * ((stack.func_77960_j() == Type.IMPROVED.getId()) ? Balance.hps.GARLIC_DIFFUSOR_ENHANCED_DISTANCE : ((stack.func_77960_j() == Type.WEAK.getId()) ? Balance.hps.GARLIC_DIFFUSOR_WEAK_DISTANCE : Balance.hps.GARLIC_DIFFUSOR_NORMAL_DISTANCE));
        tooltip.add(UtilLib.translateFormatted(this.func_149739_a() + ".tooltip2", c, c));
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        final TileGarlicBeacon tile = new TileGarlicBeacon();
        tile.setType(fromId(meta >> 2));
        return tile;
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockGarlicBeacon.TYPE)).id;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockGarlicBeacon.BOUNDING_BOX;
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockGarlicBeacon.FACING)).func_176736_b() | ((Type)state.func_177229_b((IProperty)BlockGarlicBeacon.TYPE)).id << 2;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)ModBlocks.garlic_beacon, 1, ((Type)state.func_177229_b((IProperty)BlockGarlicBeacon.TYPE)).getId());
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)BlockGarlicBeacon.FACING, (Comparable)placer.func_174811_aO().func_176734_d()).func_177226_a((IProperty)BlockGarlicBeacon.TYPE, (Comparable)fromId(placer.func_184586_b(hand).func_77960_j()));
    }
    
    public IBlockState func_176203_a(final int meta) {
        final EnumFacing face = EnumFacing.func_176731_b(meta);
        final Type t = fromId(meta >> 2);
        return this.func_176223_P().func_177226_a((IProperty)BlockGarlicBeacon.FACING, (Comparable)face).func_177226_a((IProperty)BlockGarlicBeacon.TYPE, (Comparable)t);
    }
    
    public void func_149666_a(final CreativeTabs itemIn, final NonNullList<ItemStack> items) {
        for (final Type t : Type.values()) {
            items.add((Object)new ItemStack((Block)this, 1, t.id));
        }
    }
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, @Nullable final TileEntity te, @Nullable final ItemStack stack) {
        super.func_180657_a(worldIn, player, pos, state, te, stack);
        if (te != null && te instanceof TileGarlicBeacon) {
            ((TileGarlicBeacon)te).onTouched(player);
        }
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing faing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack heldItem = playerIn.func_184586_b(hand);
        if (!heldItem.func_190926_b() && ModItems.purified_garlic.equals(heldItem.func_77973_b())) {
            if (!worldIn.field_72995_K) {
                final TileGarlicBeacon t = this.getTile((IBlockAccess)worldIn, pos);
                if (t != null) {
                    if (t.getFuelTime() > 0) {
                        playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("tile.vampirism.garlic_beacon.already_fueled", new Object[0]));
                    }
                    else {
                        t.onFueled();
                        if (!playerIn.field_71075_bZ.field_75098_d) {
                            heldItem.func_190918_g(1);
                        }
                        playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("tile.vampirism.garlic_beacon.successfully_fueled", new Object[0]));
                    }
                }
            }
            return true;
        }
        return false;
    }
    
    public void func_180649_a(final World worldIn, final BlockPos pos, final EntityPlayer playerIn) {
        final TileGarlicBeacon tile = this.getTile((IBlockAccess)worldIn, pos);
        if (tile != null) {
            tile.onTouched(playerIn);
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockGarlicBeacon.FACING, (IProperty)BlockGarlicBeacon.TYPE });
    }
    
    @Nullable
    private TileGarlicBeacon getTile(final IBlockAccess world, final BlockPos pos) {
        final TileEntity t = world.func_175625_s(pos);
        if (t instanceof TileGarlicBeacon) {
            return (TileGarlicBeacon)t;
        }
        return null;
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)Type.class);
        BOUNDING_BOX = new AxisAlignedBB(0.07, 0.0, 0.07, 0.93, 0.75, 0.93);
        COLLISION_BOX_1 = new AxisAlignedBB(0.19, 0.0, 0.19, 0.81, 0.75, 0.81);
        COLLISION_BOX_2 = new AxisAlignedBB(0.07, 0.0, 0.07, 0.93, 0.19, 0.93);
    }
    
    public enum Type implements IStringSerializable
    {
        NORMAL("standard", 0), 
        IMPROVED("improved", 1), 
        WEAK("weak", 2);
        
        private final String name;
        private final int id;
        
        private static Type fromId(final int id) {
            for (final Type t : values()) {
                if (t.id == id) {
                    return t;
                }
            }
            return Type.NORMAL;
        }
        
        private Type(final String name, final int id) {
            this.name = name;
            this.id = id;
        }
        
        public int getId() {
            return this.id;
        }
        
        public String func_176610_l() {
            return this.name;
        }
    }
}
