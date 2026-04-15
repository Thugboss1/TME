// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.BlockDirt;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.api.block.BOPBlocks;
import java.util.Random;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.Explosion;
import net.minecraft.block.material.Material;
import net.minecraft.block.SoundType;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.BlockGrass;

public class BlockBOPGrass extends BlockGrass implements IBOPBlock, ISustainsPlantType
{
    public static final PropertyEnum VARIANT;
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPGrass.field_176498_a, (IProperty)BlockBOPGrass.VARIANT });
    }
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { (IProperty)BlockBOPGrass.VARIANT };
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        final BOPGrassType grassType = (BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT);
        switch (grassType) {
            case SPECTRAL_MOSS:
            case OVERGROWN_NETHERRACK:
            case OVERGROWN_STONE:
            case MYCELIAL_NETHERRACK: {
                return grassType.func_176610_l();
            }
            default: {
                return grassType.func_176610_l() + "_grass_block";
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return BlockColoring.GRASS_COLORING;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return BlockColoring.BLOCK_ITEM_COLORING;
    }
    
    public BlockBOPGrass() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPGrass.field_176498_a, (Comparable)false).func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BOPGrassType.LOAMY));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BOPGrassType.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)).ordinal();
    }
    
    public SoundType getSoundType(final IBlockState state, final World world, final BlockPos pos, @Nullable final Entity entity) {
        switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
            case SPECTRAL_MOSS:
            case OVERGROWN_NETHERRACK:
            case OVERGROWN_STONE:
            case MYCELIAL_NETHERRACK: {
                return SoundType.field_185851_d;
            }
            default: {
                return SoundType.field_185850_c;
            }
        }
    }
    
    public Material func_149688_o(final IBlockState state) {
        switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
            case SPECTRAL_MOSS:
            case OVERGROWN_NETHERRACK:
            case OVERGROWN_STONE:
            case MYCELIAL_NETHERRACK: {
                return Material.field_151576_e;
            }
            default: {
                return Material.field_151577_b;
            }
        }
    }
    
    public int getHarvestLevel(final IBlockState state) {
        return 0;
    }
    
    public String getHarvestTool(final IBlockState state) {
        switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
            case SPECTRAL_MOSS:
            case OVERGROWN_NETHERRACK:
            case OVERGROWN_STONE:
            case MYCELIAL_NETHERRACK: {
                return "pickaxe";
            }
            default: {
                return "shovel";
            }
        }
    }
    
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
            case OVERGROWN_NETHERRACK:
            case MYCELIAL_NETHERRACK: {
                return 0.4f;
            }
            case OVERGROWN_STONE: {
                return 1.5f;
            }
            case SPECTRAL_MOSS: {
                return 3.0f;
            }
            default: {
                return 0.6f;
            }
        }
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final IBlockState state = world.func_180495_p(pos);
        switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
            case OVERGROWN_NETHERRACK:
            case MYCELIAL_NETHERRACK: {
                return 0.1f;
            }
            case OVERGROWN_STONE: {
                return 2.0f;
            }
            case SPECTRAL_MOSS: {
                return 3.0f;
            }
            default: {
                return 0.12f;
            }
        }
    }
    
    public boolean canSustainPlantType(final IBlockAccess world, final BlockPos pos, final EnumPlantType plantType) {
        final IBlockState state = world.func_180495_p(pos);
        switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
            case OVERGROWN_NETHERRACK:
            case MYCELIAL_NETHERRACK: {
                if (plantType == EnumPlantType.Nether) {
                    return true;
                }
                break;
            }
        }
        return plantType == EnumPlantType.Desert || plantType == EnumPlantType.Plains || plantType == EnumPlantType.Cave || (plantType == EnumPlantType.Beach && ((!world.func_175623_d(pos.func_177974_f()) && world.func_180495_p(pos.func_177974_f()).func_185904_a() == Material.field_151586_h) || (!world.func_175623_d(pos.func_177976_e()) && world.func_180495_p(pos.func_177976_e()).func_185904_a() == Material.field_151586_h) || (!world.func_175623_d(pos.func_177978_c()) && world.func_180495_p(pos.func_177978_c()).func_185904_a() == Material.field_151586_h) || (!world.func_175623_d(pos.func_177968_d()) && world.func_180495_p(pos.func_177968_d()).func_185904_a() == Material.field_151586_h)));
    }
    
    public boolean canSustainPlant(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing direction, final IPlantable plantable) {
        return plantable == Blocks.field_150394_bc || plantable == Blocks.field_150393_bb || this.canSustainPlantType(world, pos, plantable.getPlantType(world, pos));
    }
    
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        final IBlockState state = this.func_176203_a(meta);
        switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
        }
        return state;
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        this.spreadGrass(world, pos, state, rand, 4, 1, 3, 1);
    }
    
    public void spreadGrass(final World world, final BlockPos pos, final IBlockState state, final Random rand, final int tries, final int xzSpread, final int downSpread, final int upSpread) {
        if (world.func_175671_l(pos.func_177984_a()) < 4 && world.func_180495_p(pos.func_177984_a()).getLightOpacity((IBlockAccess)world, pos.func_177984_a()) > 2) {
            world.func_175656_a(pos, getDirtBlockState(state));
        }
        else if (world.func_175671_l(pos.func_177984_a()) >= 9) {
            for (int i = 0; i < tries; ++i) {
                final BlockPos pos2 = pos.func_177982_a(rand.nextInt(xzSpread * 2 + 1) - xzSpread, rand.nextInt(downSpread + upSpread + 1) - downSpread, rand.nextInt(xzSpread * 2 + 1) - xzSpread);
                final IBlockState target = world.func_180495_p(pos2);
                final IBlockState blockAboveTarget = world.func_180495_p(pos2.func_177984_a());
                final IBlockState targetGrass = spreadsToGrass(state, target);
                if (targetGrass == null) {
                    break;
                }
                if (world.func_175671_l(pos2.func_177984_a()) >= 4 && blockAboveTarget.getLightOpacity((IBlockAccess)world, pos2.func_177984_a()) <= 2) {
                    world.func_175656_a(pos2, targetGrass);
                }
            }
        }
    }
    
    public boolean func_176473_a(final World worldIn, final BlockPos pos, final IBlockState state, final boolean isClient) {
        switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
            case SPECTRAL_MOSS:
            case MYCELIAL_NETHERRACK: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    public boolean func_180670_a(final World worldIn, final Random rand, final BlockPos pos, final IBlockState state) {
        switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
            case SPECTRAL_MOSS:
            case MYCELIAL_NETHERRACK: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    public void func_176474_b(final World worldIn, final Random rand, final BlockPos pos, final IBlockState state) {
        final BlockPos startPos = pos.func_177984_a();
        for (int i = 0; i < 128; ++i) {
            final int walkLength = i / 16;
            BlockPos currPos = startPos;
            boolean walkOk = true;
            for (int j = 0; j < walkLength; ++j) {
                currPos = currPos.func_177982_a(rand.nextInt(3) - 1, (rand.nextInt(3) - 1) * rand.nextInt(3) / 2, rand.nextInt(3) - 1);
                final Block currBlockBelow = worldIn.func_180495_p(currPos.func_177977_b()).func_177230_c();
                if ((currBlockBelow != Blocks.field_150349_c && currBlockBelow != BOPBlocks.grass) || worldIn.func_180495_p(currPos).func_185915_l()) {
                    walkOk = false;
                    break;
                }
            }
            if (walkOk && worldIn.func_175623_d(currPos)) {
                if (rand.nextInt(8) == 0) {
                    worldIn.func_180494_b(currPos).plantFlower(worldIn, rand, currPos);
                }
                else {
                    final IBlockState tallgrassState = Blocks.field_150329_H.func_176223_P().func_177226_a((IProperty)BlockTallGrass.field_176497_a, (Comparable)BlockTallGrass.EnumType.GRASS);
                    if (Blocks.field_150329_H.func_180671_f(worldIn, currPos, tallgrassState)) {
                        worldIn.func_175656_a(currPos, tallgrassState);
                    }
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addDestroyEffects(final World world, final BlockPos pos, final ParticleManager effectRenderer) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == this) {
            switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
                case LOAMY:
                case SANDY:
                case SILTY: {
                    effectRenderer.func_180533_a(pos, getDirtBlockState(state));
                    return true;
                }
            }
        }
        return false;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, this.func_176201_c(state));
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
            case OVERGROWN_STONE: {
                return Item.func_150898_a(Blocks.field_150347_e.func_176223_P().func_177230_c());
            }
            default: {
                return Item.func_150898_a(getDirtBlock(state));
            }
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
            case OVERGROWN_STONE: {
                return 0;
            }
            default: {
                return getDirtBlockMeta(state);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        super.func_180655_c(state, world, pos, rand);
        if (state.func_177229_b((IProperty)BlockBOPGrass.VARIANT) == BOPGrassType.MYCELIAL_NETHERRACK && rand.nextInt(10) == 0) {
            world.func_175688_a(EnumParticleTypes.TOWN_AURA, (double)(pos.func_177958_n() + rand.nextFloat()), (double)(pos.func_177956_o() + 1.1f), (double)(pos.func_177952_p() + rand.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    public static IBlockState getDirtBlockState(final IBlockState state) {
        switch ((BOPGrassType)state.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
            case SPECTRAL_MOSS: {
                return Blocks.field_150377_bs.func_176223_P();
            }
            case LOAMY: {
                return BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.LOAMY);
            }
            case SANDY: {
                return BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.SANDY);
            }
            case SILTY: {
                return BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.SILTY);
            }
            case OVERGROWN_NETHERRACK:
            case MYCELIAL_NETHERRACK: {
                return Blocks.field_150424_aL.func_176223_P();
            }
            case OVERGROWN_STONE: {
                return Blocks.field_150348_b.func_176223_P();
            }
            default: {
                return Blocks.field_150346_d.func_176203_a(BlockDirt.DirtType.DIRT.func_176925_a());
            }
        }
    }
    
    public static Block getDirtBlock(final IBlockState state) {
        return getDirtBlockState(state).func_177230_c();
    }
    
    public static int getDirtBlockMeta(final IBlockState state) {
        return getDirtBlock(state).func_176201_c(getDirtBlockState(state));
    }
    
    public static IBlockState spreadsToGrass(final IBlockState source, final IBlockState target) {
        switch ((BOPGrassType)source.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
            case LOAMY:
            case SANDY:
            case SILTY: {
                if (target.func_177230_c() == Blocks.field_150346_d && target.func_177229_b((IProperty)BlockDirt.field_176386_a) == BlockDirt.DirtType.DIRT) {
                    return Blocks.field_150349_c.func_176223_P();
                }
                if (target.func_177230_c() == BOPBlocks.dirt) {
                    return BlockBOPDirt.getGrassBlockState(target);
                }
                break;
            }
            case ORIGIN: {
                if ((target.func_177230_c() == Blocks.field_150346_d && target.func_177229_b((IProperty)BlockDirt.field_176386_a) == BlockDirt.DirtType.DIRT) || (target.func_177230_c() == BOPBlocks.dirt && Boolean.FALSE.equals(target.func_177229_b((IProperty)BlockBOPDirt.COARSE)))) {
                    return BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BOPGrassType.ORIGIN);
                }
                break;
            }
            case DAISY: {
                if ((target.func_177230_c() == Blocks.field_150346_d && target.func_177229_b((IProperty)BlockDirt.field_176386_a) == BlockDirt.DirtType.DIRT) || (target.func_177230_c() == BOPBlocks.dirt && Boolean.FALSE.equals(target.func_177229_b((IProperty)BlockBOPDirt.COARSE)))) {
                    return BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BOPGrassType.DAISY);
                }
                break;
            }
        }
        return null;
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)BOPGrassType.class);
    }
    
    public enum BOPGrassType implements IStringSerializable
    {
        SPECTRAL_MOSS, 
        OVERGROWN_STONE, 
        LOAMY, 
        SANDY, 
        SILTY, 
        ORIGIN, 
        OVERGROWN_NETHERRACK, 
        DAISY, 
        MYCELIAL_NETHERRACK;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
}
