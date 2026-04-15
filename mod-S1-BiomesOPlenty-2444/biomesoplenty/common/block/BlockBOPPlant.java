// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.init.Blocks;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Random;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.init.Items;
import net.minecraftforge.common.ForgeHooks;
import java.util.ArrayList;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.ColorizerGrass;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.biome.BiomeColorHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPPlant;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.util.block.VariantPagingHelper;
import net.minecraftforge.fml.common.Optional;
import vazkii.botania.api.item.IHornHarvestable;
import net.minecraftforge.common.IShearable;

@Optional.Interface(iface = "vazkii.botania.api.item.IHornHarvestable", modid = "botania")
public class BlockBOPPlant extends BlockBOPDecoration implements IShearable, IHornHarvestable
{
    public static VariantPagingHelper<BlockBOPPlant, BOPPlants> paging;
    private static IProperty currentVariantProperty;
    public IProperty variantProperty;
    
    public static void createAllPages() {
        for (int numPages = BlockBOPPlant.paging.getNumPages(), i = 0; i < numPages; ++i) {
            BlockBOPPlant.currentVariantProperty = (IProperty)BlockBOPPlant.paging.getVariantProperty(i);
            BlockBOPPlant.paging.addBlock(i, new BlockBOPPlant());
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        this.variantProperty = BlockBOPPlant.currentVariantProperty;
        return new BlockStateContainer((Block)this, new IProperty[] { this.variantProperty });
    }
    
    @Override
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPPlant.class;
    }
    
    @Override
    public IProperty[] getPresetProperties() {
        return new IProperty[] { this.variantProperty };
    }
    
    @Override
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    @Override
    public String getStateName(final IBlockState state) {
        final BOPPlants plant = (BOPPlants)state.func_177229_b(this.variantProperty);
        switch (plant) {
        }
        return plant.func_176610_l();
    }
    
    public static ColoringType getColoringType(final BOPPlants plant) {
        switch (plant) {
            case SHRUB:
            case LEAFPILE:
            case POISONIVY:
            case BUSH:
            case BERRYBUSH: {
                return ColoringType.LIKE_LEAVES;
            }
            case SHORTGRASS:
            case MEDIUMGRASS:
            case SPROUT:
            case KORU:
            case CLOVERPATCH:
            case WHEATGRASS:
            case DAMPGRASS:
            case DEVILWEED: {
                return ColoringType.LIKE_GRASS;
            }
            default: {
                return ColoringType.PLAIN;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IBlockColor getBlockColor() {
        return (IBlockColor)new IBlockColor() {
            public int func_186720_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int tintIndex) {
                final boolean inWorld = world != null && pos != null;
                switch (BlockBOPPlant.getColoringType((BOPPlants)state.func_177229_b(BlockBOPPlant.this.variantProperty))) {
                    case LIKE_LEAVES: {
                        return inWorld ? BiomeColorHelper.func_180287_b(world, pos) : ColorizerFoliage.func_77468_c();
                    }
                    case LIKE_GRASS: {
                        return inWorld ? BiomeColorHelper.func_180286_a(world, pos) : ColorizerGrass.func_77480_a(0.5, 1.0);
                    }
                    default: {
                        return 16777215;
                    }
                }
            }
        };
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IItemColor getItemColor() {
        return (stack, tintIndex) -> {
            final IBlockState state = ((ItemBlock)stack.func_77973_b()).func_179223_d().func_176203_a(stack.func_77960_j());
            switch ((BOPPlants)state.func_177229_b(this.variantProperty)) {
                case SHRUB:
                case BUSH:
                case BERRYBUSH: {
                    return 16777215;
                }
                default: {
                    return this.getBlockColor().func_186720_a(state, (IBlockAccess)null, (BlockPos)null, tintIndex);
                }
            }
        };
    }
    
    private BlockBOPPlant() {
        this.func_180632_j(this.field_176227_L.func_177621_b());
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a(this.variantProperty, (Comparable)BlockBOPPlant.paging.getVariant(this, meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        final BOPPlants plant = (BOPPlants)state.func_177229_b(this.variantProperty);
        return BlockBOPPlant.paging.getIndex(plant);
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        switch ((BOPPlants)state.func_177229_b(this.variantProperty)) {
            case DEADGRASS: {
                return MapColor.field_151650_B;
            }
            case DESERTGRASS: {
                return MapColor.field_193562_N;
            }
            case THORN: {
                return MapColor.field_193569_U;
            }
            case BARLEY: {
                return MapColor.field_151673_t;
            }
            case RAFFLESIA: {
                return MapColor.field_151645_D;
            }
            default: {
                return this.field_181083_K;
            }
        }
    }
    
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : BlockBOPPlant.RANDOM;
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        final BOPPlants plant = (BOPPlants)state.func_177229_b(this.variantProperty);
        switch (plant) {
            case SHORTGRASS:
            case MEDIUMGRASS:
            case WHEATGRASS:
            case DAMPGRASS: {
                if (rand.nextInt(8) == 0) {
                    ret.add(ForgeHooks.getGrassSeed(rand, fortune));
                    break;
                }
                break;
            }
            case SPROUT: {
                if (rand.nextInt(50) == 0) {
                    ret.add(new ItemStack((rand.nextInt(2) == 0) ? Items.field_151172_bF : Items.field_151174_bG));
                    break;
                }
                break;
            }
            case BERRYBUSH: {
                ret.add(new ItemStack(BOPItems.berries));
                break;
            }
            case WILDRICE: {
                if (rand.nextInt(5) == 0) {
                    ret.add(BlockBOPPlant.paging.getVariantItem(plant));
                    break;
                }
                break;
            }
            case BARLEY: {
                if (rand.nextInt(3) == 0) {
                    ret.add(new ItemStack(Items.field_151014_N));
                    break;
                }
                break;
            }
            case RAFFLESIA:
            case CATTAIL:
            case RIVERCANE:
            case TINYCACTUS:
            case REED:
            case ROOT: {
                ret.add(BlockBOPPlant.paging.getVariantItem(plant));
                break;
            }
        }
        return ret;
    }
    
    public boolean func_176200_f(final IBlockAccess world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        final BOPPlants plant = (BOPPlants)state.func_177229_b(this.variantProperty);
        switch (plant) {
            case THORN:
            case RAFFLESIA:
            case WILDRICE:
            case CATTAIL:
            case RIVERCANE:
            case TINYCACTUS: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final BOPPlants plant = (BOPPlants)state.func_177229_b(this.variantProperty);
        switch (plant) {
            case CLOVERPATCH:
            case RAFFLESIA: {
                return new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.4000000357627869, 0.9375);
            }
            case LEAFPILE:
            case DEADLEAFPILE: {
                return new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.09375, 0.9375);
            }
            case SHORTGRASS:
            case DESERTGRASS:
            case DESERTSPROUTS: {
                return new AxisAlignedBB(0.09999999403953552, 0.0, 0.09999999403953552, 0.8999999761581421, 0.4000000357627869, 0.8999999761581421);
            }
            case TINYCACTUS: {
                return new AxisAlignedBB(0.30000001192092896, 0.0, 0.30000001192092896, 0.699999988079071, 0.6000000238418579, 0.699999988079071);
            }
            case ROOT: {
                return new AxisAlignedBB(0.09999999403953552, 0.199999988079071, 0.09999999403953552, 0.8999999761581421, 1.0, 0.8999999761581421);
            }
            default: {
                return new AxisAlignedBB(0.09999999403953552, 0.0, 0.09999999403953552, 0.8999999761581421, 0.800000011920929, 0.8999999761581421);
            }
        }
    }
    
    @Override
    public boolean canBlockStay(final World world, final BlockPos pos, final IBlockState state) {
        final BOPPlants plant = (BOPPlants)state.func_177229_b(this.variantProperty);
        final Block blockAbove = world.func_180495_p(pos.func_177984_a()).func_177230_c();
        switch (plant) {
            case DEADGRASS:
            case DESERTGRASS: {
                return BlockQueries.litDry.matches(world, pos.func_177977_b()) || BlockQueries.sustainsNether.matches(world, pos.func_177977_b());
            }
            case TINYCACTUS:
            case DESERTSPROUTS: {
                return BlockQueries.litDry.matches(world, pos.func_177977_b()) || BlockQueries.litFertile.matches(world, pos.func_177977_b());
            }
            case DUNEGRASS: {
                return BlockQueries.litSand.matches(world, pos.func_177977_b());
            }
            case SPECTRALFERN: {
                return BlockQueries.spectralMoss.matches(world, pos.func_177977_b());
            }
            case THORN: {
                return BlockQueries.fertileOrNetherrack.matches(world, pos.func_177977_b()) || BlockQueries.sustainsNether.matches(world, pos.func_177977_b());
            }
            case CATTAIL: {
                return BlockQueries.litFertileWaterside.matches(world, pos.func_177977_b());
            }
            case RIVERCANE: {
                return BlockQueries.litFertileWaterside.matches(world, pos.func_177977_b()) || world.func_180495_p(pos.func_177977_b()) == state;
            }
            case DEVILWEED: {
                return BlockQueries.fertile.matches(world, pos.func_177977_b());
            }
            case REED: {
                return BlockQueries.suitableForReed.matches(world, pos.func_177977_b());
            }
            case ROOT: {
                return BlockQueries.fertile.matches(world, pos.func_177984_a());
            }
            case LEAFPILE:
            case DEADLEAFPILE: {
                return BlockQueries.solid.matches(world, pos.func_177977_b());
            }
            default: {
                return BlockQueries.litFertile.matches(world, pos.func_177977_b());
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        switch ((BOPPlants)state.func_177229_b(this.variantProperty)) {
            case POISONIVY: {
                if (rand.nextInt(32) == 0) {
                    world.func_175688_a(EnumParticleTypes.SPELL_MOB, (double)(pos.func_177958_n() + rand.nextFloat()), (double)(pos.func_177956_o() + 1.1f), (double)(pos.func_177952_p() + rand.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                break;
            }
        }
        super.func_180655_c(state, world, pos, rand);
    }
    
    @Override
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        super.func_180650_b(worldIn, pos, state, rand);
        switch ((BOPPlants)state.func_177229_b(this.variantProperty)) {
            case BUSH: {
                if (rand.nextInt(80) == 0 && worldIn.func_175671_l(pos.func_177984_a()) >= 9) {
                    worldIn.func_175656_a(pos, BlockBOPPlant.paging.getVariantState(BOPPlants.BERRYBUSH));
                    break;
                }
                break;
            }
        }
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        switch ((BOPPlants)state.func_177229_b(this.variantProperty)) {
            case POISONIVY: {
                if (!(entity instanceof EntityPlayer)) {
                    break;
                }
                final InventoryPlayer inventory = ((EntityPlayer)entity).field_71071_by;
                if (inventory.field_70460_b.get(0) != ItemStack.field_190927_a && inventory.field_70460_b.get(1) != ItemStack.field_190927_a) {
                    break;
                }
                ((EntityLivingBase)entity).func_70690_d(new PotionEffect(MobEffects.field_76436_u, 100));
                break;
            }
            case THORN:
            case TINYCACTUS: {
                if (!(entity instanceof EntityPlayer)) {
                    break;
                }
                final InventoryPlayer inventory = ((EntityPlayer)entity).field_71071_by;
                if (inventory.field_70460_b.get(0) != ItemStack.field_190927_a && inventory.field_70460_b.get(1) != ItemStack.field_190927_a) {
                    break;
                }
                entity.func_70097_a(DamageSource.field_76367_g, 1.0f);
                break;
            }
        }
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        switch ((BOPPlants)state.func_177229_b(this.variantProperty)) {
            case BERRYBUSH: {
                worldIn.func_175656_a(pos, BlockBOPPlant.paging.getVariantState(BOPPlants.BUSH));
                final EntityItem berries = new EntityItem(worldIn, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), new ItemStack(BOPItems.berries));
                if (!worldIn.field_72995_K) {
                    worldIn.func_72838_d((Entity)berries);
                    if (!(playerIn instanceof FakePlayer)) {
                        berries.func_70100_b_(playerIn);
                    }
                }
                return true;
            }
            default: {
                return super.func_180639_a(worldIn, pos, state, playerIn, hand, side, hitX, hitY, hitZ);
            }
        }
    }
    
    public boolean isShearable(final ItemStack item, final IBlockAccess world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        switch ((BOPPlants)state.func_177229_b(this.variantProperty)) {
            case CATTAIL:
            case RIVERCANE: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    public List<ItemStack> onSheared(final ItemStack item, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        final BOPPlants plant = (BOPPlants)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (plant) {
            case CATTAIL:
            case RIVERCANE:
            case TINYCACTUS:
            case REED:
            case ROOT: {
                break;
            }
            case BERRYBUSH: {
                ret.add(BlockBOPPlant.paging.getVariantItem(BOPPlants.BUSH));
                break;
            }
            default: {
                ret.add(BlockBOPPlant.paging.getVariantItem(plant));
                break;
            }
        }
        return ret;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final BOPPlants plant = (BOPPlants)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (plant) {
            case WILDRICE: {
                return 0;
            }
            case CATTAIL: {
                return 0;
            }
            case RIVERCANE: {
                return 0;
            }
            case DEVILWEED: {
                return 0;
            }
            case REED: {
                return 0;
            }
            case ROOT: {
                return 0;
            }
            case RAFFLESIA: {
                return 0;
            }
            default: {
                return Blocks.field_150329_H.getFlammability(world, pos, face);
            }
        }
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final BOPPlants plant = (BOPPlants)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (plant) {
            case WILDRICE: {
                return 0;
            }
            case CATTAIL: {
                return 0;
            }
            case RIVERCANE: {
                return 0;
            }
            case DEVILWEED: {
                return 0;
            }
            case REED: {
                return 0;
            }
            case ROOT: {
                return 0;
            }
            case RAFFLESIA: {
                return 0;
            }
            default: {
                return Blocks.field_150329_H.getFireSpreadSpeed(world, pos, face);
            }
        }
    }
    
    @Optional.Method(modid = "botania")
    public boolean canHornHarvest(final World world, final BlockPos pos, final ItemStack stack, final IHornHarvestable.EnumHornType hornType) {
        if (hornType != IHornHarvestable.EnumHornType.WILD) {
            return false;
        }
        final BOPPlants plant = (BOPPlants)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (plant) {
            case BUSH:
            case BERRYBUSH:
            case RIVERCANE:
            case TINYCACTUS: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    @Optional.Method(modid = "botania")
    public boolean hasSpecialHornHarvest(final World world, final BlockPos pos, final ItemStack stack, final IHornHarvestable.EnumHornType hornType) {
        return false;
    }
    
    @Optional.Method(modid = "botania")
    public void harvestByHorn(final World world, final BlockPos pos, final ItemStack stack, final IHornHarvestable.EnumHornType hornType) {
    }
    
    static {
        BlockBOPPlant.paging = new VariantPagingHelper<BlockBOPPlant, BOPPlants>(16, BOPPlants.class);
    }
    
    public enum ColoringType
    {
        PLAIN, 
        LIKE_LEAVES, 
        LIKE_GRASS;
    }
}
