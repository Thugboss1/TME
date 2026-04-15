// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor;

import vazkii.botania.client.core.handler.ModelHandler;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.common.Botania;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.BlockDirt;
import net.minecraft.init.Blocks;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumDyeColor;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import net.minecraft.block.SoundType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.common.Optional;
import vazkii.botania.api.recipe.IFlowerComponent;
import vazkii.botania.client.render.IModelRegister;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.item.IHornHarvestable;
import thaumcraft.api.crafting.IInfusionStabiliser;
import net.minecraft.block.BlockMushroom;

@Optional.Interface(modid = "thaumcraft", iface = "thaumcraft.api.crafting.IInfusionStabiliser", striprefs = true)
public class BlockModMushroom extends BlockMushroom implements IInfusionStabiliser, IHornHarvestable, ILexiconable, IModelRegister, IFlowerComponent
{
    private static final AxisAlignedBB AABB;
    
    public BlockModMushroom() {
        this.setRegistryName(new ResourceLocation("botania", "mushroom"));
        this.func_149663_c("mushroom");
        this.func_149715_a(0.2f);
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149675_a(false);
        this.func_149647_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.WHITE));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.COLOR });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumDyeColor)state.func_177229_b((IProperty)BotaniaStateProps.COLOR)).func_176765_a();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= EnumDyeColor.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.func_176764_b(meta));
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockModMushroom.AABB;
    }
    
    public void func_180650_b(@Nonnull final World world, @Nonnull final BlockPos pos, final IBlockState state, final Random rand) {
    }
    
    public boolean func_180671_f(@Nonnull final World worldIn, final BlockPos pos, final IBlockState state) {
        if (pos.func_177956_o() >= 0 && pos.func_177956_o() < 256) {
            final IBlockState iblockstate = worldIn.func_180495_p(pos.func_177977_b());
            return iblockstate.func_177230_c() == Blocks.field_150391_bh || (iblockstate.func_177230_c() == Blocks.field_150346_d && iblockstate.func_177229_b((IProperty)BlockDirt.field_176386_a) == BlockDirt.DirtType.PODZOL) || iblockstate.func_177230_c().canSustainPlant(iblockstate, (IBlockAccess)worldIn, pos.func_177977_b(), EnumFacing.UP, (IPlantable)this);
        }
        return false;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> stacks) {
        for (int i = 0; i < 16; ++i) {
            stacks.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        final int hex = ((EnumDyeColor)state.func_177229_b((IProperty)BotaniaStateProps.COLOR)).func_193350_e();
        final int r = (hex & 0xFF0000) >> 16;
        final int g = (hex & 0xFF00) >> 8;
        final int b = hex & 0xFF;
        if (rand.nextDouble() < ConfigHandler.flowerParticleFrequency * 0.25) {
            Botania.proxy.sparkleFX(pos.func_177958_n() + 0.3 + rand.nextFloat() * 0.5, pos.func_177956_o() + 0.5 + rand.nextFloat() * 0.5, pos.func_177952_p() + 0.3 + rand.nextFloat() * 0.5, r / 255.0f, g / 255.0f, b / 255.0f, rand.nextFloat(), 5);
        }
    }
    
    public boolean canStabaliseInfusion(final World world, final BlockPos pos) {
        return ConfigHandler.enableThaumcraftStablizers;
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.mushrooms;
    }
    
    public boolean canHornHarvest(final World world, final BlockPos pos, final ItemStack stack, final EnumHornType hornType) {
        return false;
    }
    
    public boolean hasSpecialHornHarvest(final World world, final BlockPos pos, final ItemStack stack, final EnumHornType hornType) {
        return false;
    }
    
    public void harvestByHorn(final World world, final BlockPos pos, final ItemStack stack, final EnumHornType hornType) {
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelHandler.registerCustomItemblock((Block)this, EnumDyeColor.values().length, i -> "mushroom_" + EnumDyeColor.func_176764_b(i).func_176610_l());
    }
    
    public int getParticleColor(final ItemStack stack) {
        return EnumDyeColor.func_176764_b(stack.func_77952_i()).field_193351_w;
    }
    
    static {
        AABB = new AxisAlignedBB(0.3, 0.0, 0.3, 0.8, 1.0, 0.8);
    }
}
