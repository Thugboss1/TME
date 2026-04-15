// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.EnumFacing;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.common.Botania;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.NonNullList;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.stats.StatList;
import net.minecraft.init.Blocks;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.SoundType;
import vazkii.botania.client.render.IModelRegister;
import vazkii.botania.api.lexicon.ILexiconable;
import net.minecraft.block.BlockDoublePlant;

public abstract class BlockModDoubleFlower extends BlockDoublePlant implements ILexiconable, IModelRegister
{
    private static final int COUNT = 8;
    private final boolean second;
    
    public BlockModDoubleFlower(final boolean second) {
        this.second = second;
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185850_c);
        final String name = "doubleFlower" + (second ? 2 : 1);
        this.func_180632_j(this.pickDefaultState());
        this.setRegistryName(new ResourceLocation("botania", name));
        this.func_149663_c(name);
        this.func_149711_c(0.0f);
        this.func_149675_a(false);
        this.func_149647_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
    }
    
    @Nonnull
    public abstract BlockStateContainer func_180661_e();
    
    protected abstract IBlockState pickDefaultState();
    
    public abstract int func_176201_c(final IBlockState p0);
    
    @Nonnull
    public abstract IBlockState func_176203_a(final int p0);
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, @Nonnull final Random rand, final int fortune) {
        return Items.field_190931_a;
    }
    
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
    
    public boolean func_176473_a(@Nonnull final World world, @Nonnull final BlockPos pos, final IBlockState state, final boolean fuckifiknow) {
        return false;
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final EntityPlayer player) {
        return false;
    }
    
    public boolean func_180670_a(final World worldIn, final Random rand, final BlockPos pos, final IBlockState state) {
        return true;
    }
    
    public void func_176208_a(final World world, final BlockPos pos, final IBlockState state, @Nonnull final EntityPlayer player) {
        if (state.func_177229_b((IProperty)BlockModDoubleFlower.field_176492_b) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            if (world.func_180495_p(pos.func_177977_b()).func_177230_c() == this) {
                if (!player.field_71075_bZ.field_75098_d) {
                    world.func_175698_g(pos.func_177977_b());
                }
                else {
                    world.func_175698_g(pos.func_177977_b());
                }
            }
        }
        else if (player.field_71075_bZ.field_75098_d && world.func_180495_p(pos.func_177984_a()).func_177230_c() == this) {
            world.func_180501_a(pos.func_177984_a(), Blocks.field_150350_a.func_176223_P(), 2);
        }
        player.func_71029_a(StatList.func_188055_a((Block)this));
    }
    
    public boolean isShearable(final ItemStack item, final IBlockAccess world, @Nonnull final BlockPos pos) {
        return true;
    }
    
    @Nonnull
    public List<ItemStack> onSheared(final ItemStack item, final IBlockAccess world, @Nonnull final BlockPos pos, final int fortune) {
        final ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
        final IBlockState state = world.func_180495_p(pos);
        final IBlockState stateBelow = world.func_180495_p(pos.func_177977_b());
        if (stateBelow.func_177230_c() == this && stateBelow.func_177229_b((IProperty)BlockModDoubleFlower.field_176492_b) == BlockDoublePlant.EnumBlockHalf.LOWER && state.func_177229_b((IProperty)BlockModDoubleFlower.field_176492_b) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            ret.add(new ItemStack((Block)this, 1, this.func_176201_c(world.func_180495_p(pos.func_177977_b()))));
        }
        if (state.func_177229_b((IProperty)BlockModDoubleFlower.field_176492_b) == BlockDoublePlant.EnumBlockHalf.LOWER) {
            ret.add(new ItemStack((Block)this, 1, this.func_176201_c(state)));
        }
        return ret;
    }
    
    public void func_149666_a(final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        for (int i = 0; i < 8; ++i) {
            stacks.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(IBlockState state, final World world, final BlockPos pos, final Random rand) {
        state = this.func_176221_a(state, (IBlockAccess)world, pos);
        final int hex = ((EnumDyeColor)state.func_177229_b((IProperty)(this.second ? BotaniaStateProps.DOUBLEFLOWER_VARIANT_2 : BotaniaStateProps.DOUBLEFLOWER_VARIANT_1))).func_193350_e();
        final int r = (hex & 0xFF0000) >> 16;
        final int g = (hex & 0xFF00) >> 8;
        final int b = hex & 0xFF;
        if (rand.nextDouble() < ConfigHandler.flowerParticleFrequency) {
            Botania.proxy.sparkleFX(pos.func_177958_n() + 0.3 + rand.nextFloat() * 0.5, pos.func_177956_o() + 0.5 + rand.nextFloat() * 0.5, pos.func_177952_p() + 0.3 + rand.nextFloat() * 0.5, r / 255.0f, g / 255.0f, b / 255.0f, rand.nextFloat(), 5);
        }
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.flowers;
    }
    
    @Nonnull
    public IBlockState func_176221_a(IBlockState state, @Nonnull final IBlockAccess worldIn, @Nonnull final BlockPos pos) {
        if (state.func_177229_b((IProperty)BlockModDoubleFlower.field_176492_b) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            final IBlockState iblockstate = worldIn.func_180495_p(pos.func_177977_b());
            if (iblockstate.func_177230_c() == this) {
                final PropertyEnum<EnumDyeColor> prop = this.second ? BotaniaStateProps.DOUBLEFLOWER_VARIANT_2 : BotaniaStateProps.DOUBLEFLOWER_VARIANT_1;
                state = state.func_177226_a((IProperty)prop, iblockstate.func_177229_b((IProperty)prop));
            }
        }
        return state.func_177226_a((IProperty)BlockModDoubleFlower.field_176493_a, (Comparable)BlockDoublePlant.EnumPlantType.SUNFLOWER).func_177226_a((IProperty)BlockModDoubleFlower.field_181084_N, (Comparable)EnumFacing.SOUTH);
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        state = state.func_177230_c().func_176221_a(state, (IBlockAccess)world, pos);
        final PropertyEnum<EnumDyeColor> prop = this.second ? BotaniaStateProps.DOUBLEFLOWER_VARIANT_2 : BotaniaStateProps.DOUBLEFLOWER_VARIANT_1;
        return new ItemStack(Item.func_150898_a(state.func_177230_c()), 1, ((EnumDyeColor)state.func_177229_b((IProperty)prop)).ordinal() - (this.second ? 8 : 0));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockDoublePlant.field_176493_a, (IProperty)BlockDoublePlant.field_181084_N }).func_178441_a());
    }
}
