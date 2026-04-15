// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.Rotation;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.properties.IProperty;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import forestry.arboriculture.ModuleCharcoal;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyEnum;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.BlockRotatedPillar;

public class BlockDecorativeWoodPile extends BlockRotatedPillar implements IItemModelRegister
{
    public static final PropertyEnum<EnumFacing.Axis> AXIS;
    
    public BlockDecorativeWoodPile() {
        super(Material.field_151575_d);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149711_c(1.5f);
        this.func_149647_a(ModuleCharcoal.getTag());
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149721_r(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 12;
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return true;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 25;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (int i = 0; i < 3; ++i) {
            manager.registerItemModel(item, i, "wood_pile");
        }
    }
    
    public boolean rotateBlock(final World world, final BlockPos pos, final EnumFacing axis) {
        final IBlockState state = world.func_180495_p(pos);
        for (final IProperty<?> prop : state.func_177228_b().keySet()) {
            if (prop.func_177701_a().equals("axis")) {
                world.func_175656_a(pos, state.func_177231_a((IProperty)prop));
                return true;
            }
        }
        return false;
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        switch (rot) {
            case COUNTERCLOCKWISE_90:
            case CLOCKWISE_90: {
                switch ((EnumFacing.Axis)state.func_177229_b((IProperty)BlockDecorativeWoodPile.AXIS)) {
                    case X: {
                        return state.func_177226_a((IProperty)BlockDecorativeWoodPile.AXIS, (Comparable)EnumFacing.Axis.Z);
                    }
                    case Z: {
                        return state.func_177226_a((IProperty)BlockDecorativeWoodPile.AXIS, (Comparable)EnumFacing.Axis.X);
                    }
                    default: {
                        return state;
                    }
                }
                break;
            }
            default: {
                return state;
            }
        }
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockDecorativeWoodPile.AXIS, (Comparable)EnumFacing.Axis.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing.Axis)state.func_177229_b((IProperty)BlockDecorativeWoodPile.AXIS)).ordinal();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockDecorativeWoodPile.AXIS });
    }
    
    protected ItemStack func_180643_i(final IBlockState state) {
        return new ItemStack(Item.func_150898_a((Block)this));
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return super.func_180642_a(worldIn, pos, facing, hitX, hitY, hitZ, meta, placer).func_177226_a((IProperty)BlockDecorativeWoodPile.AXIS, (Comparable)facing.func_176740_k());
    }
    
    static {
        AXIS = PropertyEnum.func_177709_a("axis", (Class)EnumFacing.Axis.class);
    }
}
