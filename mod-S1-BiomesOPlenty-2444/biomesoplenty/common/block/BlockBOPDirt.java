// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.Locale;
import biomesoplenty.api.enums.IPagedVariants;
import net.minecraft.util.IStringSerializable;
import biomesoplenty.api.block.BOPBlocks;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.Block;

public class BlockBOPDirt extends Block implements IBOPBlock, ISustainsPlantType
{
    public static final PropertyEnum VARIANT;
    public static final PropertyBool COARSE;
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPDirt.COARSE, (IProperty)BlockBOPDirt.VARIANT });
    }
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { (IProperty)BlockBOPDirt.COARSE, (IProperty)BlockBOPDirt.VARIANT };
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return (Boolean.TRUE.equals(state.func_177229_b((IProperty)BlockBOPDirt.COARSE)) ? "coarse_" : "") + ((BOPDirtType)state.func_177229_b((IProperty)BlockBOPDirt.VARIANT)).func_176610_l() + "_dirt";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public BlockBOPDirt() {
        super(Material.field_151578_c);
        this.func_149675_a(true);
        this.func_149711_c(0.5f);
        this.setHarvestLevel("shovel", 0);
        this.func_149672_a(SoundType.field_185849_b);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPDirt.COARSE, (Comparable)false).func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BOPDirtType.LOAMY));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.COARSE, (Comparable)((meta & 0x8) > 0)).func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BOPDirtType.values()[Math.min(2, meta & 0x7)]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (Boolean.TRUE.equals(state.func_177229_b((IProperty)BlockBOPDirt.COARSE)) ? 8 : 0) | ((BOPDirtType)state.func_177229_b((IProperty)BlockBOPDirt.VARIANT)).ordinal();
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public boolean canSustainPlantType(final IBlockAccess world, final BlockPos pos, final EnumPlantType plantType) {
        return plantType == EnumPlantType.Desert || plantType == EnumPlantType.Plains || plantType == EnumPlantType.Cave || (plantType == EnumPlantType.Beach && (world.func_180495_p(pos.func_177974_f()).func_185904_a() == Material.field_151586_h || world.func_180495_p(pos.func_177976_e()).func_185904_a() == Material.field_151586_h || world.func_180495_p(pos.func_177978_c()).func_185904_a() == Material.field_151586_h || world.func_180495_p(pos.func_177968_d()).func_185904_a() == Material.field_151586_h));
    }
    
    public boolean canSustainPlant(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing direction, final IPlantable plantable) {
        return plantable == Blocks.field_150394_bc || plantable == Blocks.field_150393_bb || this.canSustainPlantType(world, pos, plantable.getPlantType(world, pos.func_177972_a(direction)));
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        final IBlockState grassState = getGrassBlockState(state);
        if (grassState != null) {
            this.pullGrassFromNeighbors(world, pos, grassState, rand, 4, 1, 3, 1);
        }
    }
    
    public void pullGrassFromNeighbors(final World world, final BlockPos pos, final IBlockState grassState, final Random rand, final int tries, final int xzSpread, final int downSpread, final int upSpread) {
        final IBlockState upState = world.func_180495_p(pos.func_177984_a());
        if (world.func_175671_l(pos.func_177984_a()) < 4 || upState.getLightOpacity((IBlockAccess)world, pos.func_177984_a()) > 2) {
            return;
        }
        int numNearbyGrassSpreadingBlocks = 0;
        for (int dy = -downSpread; dy <= upSpread; ++dy) {
            for (int dx = -xzSpread; dx <= xzSpread; ++dx) {
                for (int dz = -xzSpread; dz <= xzSpread; ++dz) {
                    final BlockPos pos2 = pos.func_177982_a(dx, dy, dz);
                    if (world.func_180495_p(pos2).func_177230_c() == Blocks.field_150349_c && world.func_175671_l(pos2.func_177984_a()) >= 9) {
                        ++numNearbyGrassSpreadingBlocks;
                    }
                }
            }
        }
        if (numNearbyGrassSpreadingBlocks == 0) {
            return;
        }
        final int vol = (xzSpread * 2 + 1) * (xzSpread * 2 + 1) * (upSpread + downSpread + 1);
        final double chanceOfSpread = 1.0 - Math.pow(1.0 - 1.0 / vol, tries * numNearbyGrassSpreadingBlocks);
        if (rand.nextDouble() < chanceOfSpread) {
            world.func_175656_a(pos, grassState);
        }
    }
    
    public static IBlockState getGrassBlockState(final IBlockState state) {
        if (Boolean.TRUE.equals(state.func_177229_b((IProperty)BlockBOPDirt.COARSE))) {
            return null;
        }
        switch ((BOPDirtType)state.func_177229_b((IProperty)BlockBOPDirt.VARIANT)) {
            case LOAMY: {
                return BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.LOAMY);
            }
            case SANDY: {
                return BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.SANDY);
            }
            case SILTY: {
                return BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.SILTY);
            }
            default: {
                return Blocks.field_150349_c.func_176223_P();
            }
        }
    }
    
    public Block getGrassBlock(final IBlockState state) {
        return getGrassBlockState(state).func_177230_c();
    }
    
    public int getGrassBlockMeta(final IBlockState state) {
        return this.getGrassBlock(state).func_176201_c(getGrassBlockState(state));
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)BOPDirtType.class);
        COARSE = PropertyBool.func_177716_a("coarse");
    }
    
    public enum BOPDirtType implements IStringSerializable, IPagedVariants
    {
        LOAMY, 
        SANDY, 
        SILTY;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
}
