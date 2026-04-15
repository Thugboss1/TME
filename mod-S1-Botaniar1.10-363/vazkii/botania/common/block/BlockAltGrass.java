// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.client.core.handler.ModelHandler;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.common.Botania;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.block.BlockStem;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IPlantable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.Item;
import net.minecraft.block.BlockDirt;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemHoe;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.AltGrassVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockAltGrass extends BlockMod implements ILexiconable
{
    public BlockAltGrass() {
        super(Material.field_151577_b, "altGrass");
        this.func_149711_c(0.6f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149675_a(true);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.ALTGRASS_VARIANT, (Comparable)AltGrassVariant.DRY));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.ALTGRASS_VARIANT });
    }
    
    public boolean isToolEffective(final String type, @Nonnull final IBlockState state) {
        return type.equals("shovel");
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((AltGrassVariant)state.func_177229_b((IProperty)BotaniaStateProps.ALTGRASS_VARIANT)).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.ALTGRASS_VARIANT, (Comparable)AltGrassVariant.values()[meta]);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (int i = 0; i < 6; ++i) {
            list.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack held = player.func_184586_b(hand);
        if (held.func_77973_b() instanceof ItemHoe && world.func_175623_d(pos.func_177984_a())) {
            held.func_77972_a(1, (EntityLivingBase)player);
            world.func_180501_a(pos, Blocks.field_150458_ak.func_176223_P(), 3);
            return true;
        }
        return false;
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (!world.field_72995_K && state.func_177230_c() == this && world.func_175699_k(pos.func_177984_a()) >= 9) {
            final AltGrassVariant variant = (AltGrassVariant)state.func_177229_b((IProperty)BotaniaStateProps.ALTGRASS_VARIANT);
            for (int l = 0; l < 4; ++l) {
                final BlockPos pos2 = pos.func_177982_a(rand.nextInt(3) - 1, rand.nextInt(5) - 3, rand.nextInt(3) - 1);
                world.func_180495_p(pos2.func_177984_a()).func_177230_c();
                if (world.func_180495_p(pos2).func_177230_c() == Blocks.field_150346_d && world.func_180495_p(pos2).func_177229_b((IProperty)BlockDirt.field_176386_a) == BlockDirt.DirtType.DIRT && world.func_175699_k(pos2.func_177984_a()) >= 4 && world.getBlockLightOpacity(pos2.func_177984_a()) <= 2) {
                    world.func_180501_a(pos2, this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.ALTGRASS_VARIANT, (Comparable)variant), 3);
                }
            }
        }
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Blocks.field_150346_d.func_180660_a(state, rand, fortune);
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, this.func_176201_c(world.func_180495_p(pos)));
    }
    
    public boolean canSustainPlant(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, final BlockPos pos, @Nonnull final EnumFacing direction, final IPlantable plantable) {
        final EnumPlantType type = plantable.getPlantType(world, pos.func_177977_b());
        return type == EnumPlantType.Plains || type == EnumPlantType.Beach || plantable instanceof BlockStem;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random r) {
        if (state.func_177230_c() != this) {
            return;
        }
        final AltGrassVariant variant = (AltGrassVariant)state.func_177229_b((IProperty)BotaniaStateProps.ALTGRASS_VARIANT);
        switch (variant) {
            case DRY: {}
            case GOLDEN: {}
            case SCORCHED: {
                if (r.nextInt(80) == 0) {
                    world.func_175688_a(EnumParticleTypes.FLAME, (double)(pos.func_177958_n() + r.nextFloat()), pos.func_177956_o() + 1.1, (double)(pos.func_177952_p() + r.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                break;
            }
            case INFUSED: {
                if (r.nextInt(100) == 0) {
                    Botania.proxy.sparkleFX(pos.func_177958_n() + r.nextFloat(), pos.func_177956_o() + 1.05, pos.func_177952_p() + r.nextFloat(), 0.0f, 1.0f, 1.0f, r.nextFloat() * 0.2f + 1.0f, 5);
                    break;
                }
                break;
            }
            case MUTATED: {
                if (r.nextInt(100) != 0) {
                    break;
                }
                if (r.nextInt(100) > 25) {
                    Botania.proxy.sparkleFX(pos.func_177958_n() + r.nextFloat(), pos.func_177956_o() + 1.05, pos.func_177952_p() + r.nextFloat(), 1.0f, 0.0f, 1.0f, r.nextFloat() * 0.2f + 1.0f, 5);
                    break;
                }
                Botania.proxy.sparkleFX(pos.func_177958_n() + r.nextFloat(), pos.func_177956_o() + 1.05, pos.func_177952_p() + r.nextFloat(), 1.0f, 1.0f, 0.0f, r.nextFloat() * 0.2f + 1.0f, 5);
                break;
            }
        }
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.grassSeeds;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, AltGrassVariant.values().length);
    }
}
