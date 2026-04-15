// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.fluid;

import net.minecraft.block.material.MaterialLiquid;
import net.minecraft.block.material.MapColor;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.thermalfoundation.block.BlockStorage;
import cofh.thermalfoundation.block.BlockOre;
import cofh.thermalfoundation.init.TFBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirt;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.Blocks;
import java.util.Random;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.init.SoundEvents;
import cofh.core.util.CoreUtils;
import net.minecraft.entity.EntityLivingBase;
import cofh.core.util.helpers.MathHelper;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.material.Material;
import cofh.core.fluid.BlockFluidInteractive;

public class BlockFluidMana extends BlockFluidInteractive
{
    public static final int LEVELS = 6;
    public static final Material materialFluidMana;
    private static boolean effect;
    private static boolean enableSourceFall;
    
    public BlockFluidMana(final Fluid fluid) {
        super(fluid, BlockFluidMana.materialFluidMana, "thermalfoundation", "mana");
        this.setQuantaPerBlock(6);
        this.setTickRate(10);
        this.func_149711_c(2000.0f);
        this.func_149713_g(2);
        this.setParticleColor(0.2f, 0.0f, 0.4f);
    }
    
    public static void config() {
        final String category = "Fluid.Mana";
        String comment = "If TRUE, Fluid Mana will do...things.";
        BlockFluidMana.effect = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Effect", category, BlockFluidMana.effect, comment);
        comment = "If TRUE, Fluid Mana Source blocks will gradually fall downwards.";
        BlockFluidMana.enableSourceFall = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Fall", category, BlockFluidMana.enableSourceFall, comment);
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        if (!BlockFluidMana.effect || ServerHelper.isClientWorld(world)) {
            return;
        }
        if (world.func_82737_E() % 4L == 0L) {
            if (MathHelper.RANDOM.nextInt(100) != 0) {
                return;
            }
            final BlockPos randPos = pos.func_177982_a(8 + world.field_73012_v.nextInt(17), world.field_73012_v.nextInt(8), 8 + world.field_73012_v.nextInt(17));
            if (!world.func_180495_p(randPos).func_185904_a().func_76220_a()) {
                if (entity instanceof EntityLivingBase) {
                    CoreUtils.teleportEntityTo(entity, randPos);
                }
                else {
                    entity.func_70107_b((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
                    entity.func_184185_a(SoundEvents.field_187534_aX, 1.0f, 1.0f);
                }
            }
        }
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return BlockFluidMana.effect ? 15 : 0;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return TFFluids.fluidMana.getLuminosity();
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (BlockFluidMana.effect) {
            this.checkForInteraction(world, pos);
        }
        if (state.func_177230_c().func_176201_c(state) == 0) {
            final BlockPos offsetPos = pos.func_177982_a(0, this.densityDir, 0);
            final IBlockState offsetState = world.func_180495_p(offsetPos);
            final int bMeta = offsetState.func_177230_c().func_176201_c(offsetState);
            if (offsetState.func_177230_c() == this && bMeta != 0) {
                world.func_180501_a(offsetPos, this.func_176223_P(), 3);
                world.func_175698_g(pos);
                return;
            }
        }
        super.func_180650_b(world, pos, state, rand);
    }
    
    protected void interactWithBlock(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c().isAir(state, (IBlockAccess)world, pos) || state.func_177230_c() == this) {
            return;
        }
        if (this.hasInteraction(state)) {
            final IBlockState result = this.getInteraction(state);
            world.func_180501_a(pos, result, 3);
            this.triggerInteractionEffects(world, pos);
        }
        else if (world.isSideSolid(pos, EnumFacing.UP) && world.func_175623_d(pos.func_177972_a(EnumFacing.UP))) {
            if (MathHelper.RANDOM.nextInt(2) == 0) {
                world.func_180501_a(pos.func_177972_a(EnumFacing.UP), Blocks.field_150431_aC.func_176223_P(), 3);
            }
            else {
                world.func_180501_a(pos.func_177972_a(EnumFacing.UP), Blocks.field_150480_ab.func_176223_P(), 3);
            }
        }
    }
    
    protected void triggerInteractionEffects(final World world, final BlockPos pos) {
        if (MathHelper.RANDOM.nextInt(10) == 0) {
            world.func_184148_a((EntityPlayer)null, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187604_bf, SoundCategory.BLOCKS, 0.5f, 2.6f + (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.8f);
        }
        for (int i = 0; i < 8; ++i) {
            world.func_175688_a(EnumParticleTypes.ENCHANTMENT_TABLE, pos.func_177958_n() + Math.random() * 1.1, pos.func_177956_o() + 1.3, pos.func_177952_p() + Math.random() * 1.1, 0.0, -0.5, 0.0, new int[0]);
        }
    }
    
    public void addInteractions() {
        this.addInteraction(Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.DIRT), Blocks.field_150349_c.func_176223_P(), false);
        this.addInteraction(Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.COARSE_DIRT), Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.PODZOL), false);
        this.addInteraction(Blocks.field_150359_w, (Block)Blocks.field_150354_m);
        this.addInteraction(Blocks.field_150450_ax.func_176223_P(), Blocks.field_150439_ay.func_176223_P(), true);
        this.addInteraction(Blocks.field_150369_x.func_176223_P(), Blocks.field_150368_y.func_176223_P(), true);
        this.addInteraction(Blocks.field_150458_ak.func_176223_P(), Blocks.field_150391_bh.func_176223_P(), true);
        this.addInteraction(TFBlocks.blockOre.func_176223_P().func_177226_a((IProperty)BlockOre.VARIANT, (Comparable)BlockOre.Type.SILVER), TFBlocks.blockOre.func_176223_P().func_177226_a((IProperty)BlockOre.VARIANT, (Comparable)BlockOre.Type.MITHRIL));
        this.addInteraction(TFBlocks.blockOre.func_176223_P().func_177226_a((IProperty)BlockOre.VARIANT, (Comparable)BlockOre.Type.LEAD), Blocks.field_150352_o.func_176223_P());
        this.addInteraction(TFBlocks.blockStorage.func_176223_P().func_177226_a((IProperty)BlockStorage.VARIANT, (Comparable)BlockStorage.Type.SILVER), TFBlocks.blockStorage.func_176223_P().func_177226_a((IProperty)BlockStorage.VARIANT, (Comparable)BlockStorage.Type.MITHRIL));
        this.addInteraction(TFBlocks.blockStorage.func_176223_P().func_177226_a((IProperty)BlockStorage.VARIANT, (Comparable)BlockStorage.Type.LEAD), Blocks.field_150340_R.func_176223_P());
    }
    
    public boolean preInit() {
        this.setRegistryName("fluid_mana");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlock itemBlock = new ItemBlock((Block)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        config();
        this.addInteractions();
        return true;
    }
    
    static {
        materialFluidMana = (Material)new MaterialLiquid(MapColor.field_151678_z);
        BlockFluidMana.effect = true;
        BlockFluidMana.enableSourceFall = true;
    }
}
