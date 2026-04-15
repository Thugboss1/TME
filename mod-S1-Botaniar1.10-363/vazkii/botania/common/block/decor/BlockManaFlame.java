// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor;

import net.minecraft.block.state.BlockFaceShape;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.init.Items;
import java.util.Random;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import vazkii.botania.common.Botania;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fml.common.Optional;
import vazkii.botania.common.block.tile.TileManaFlame;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.common.block.BlockMod;

public class BlockManaFlame extends BlockMod implements ILexiconable
{
    private static final AxisAlignedBB AABB;
    
    public BlockManaFlame() {
        super(Material.field_151580_n, "manaFlame");
        this.func_149672_a(SoundType.field_185854_g);
        this.func_149715_a(1.0f);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockManaFlame.AABB;
    }
    
    public boolean registerInCreative() {
        return false;
    }
    
    @Optional.Method(modid = "easycoloredlights")
    public int getLightValue(@Nonnull final IBlockState state, final IBlockAccess world, @Nonnull final BlockPos pos) {
        if (world.func_180495_p(pos).func_177230_c() != this) {
            return world.func_180495_p(pos).getLightValue(world, pos);
        }
        return ((TileManaFlame)world.func_175625_s(pos)).getLightColor();
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176205_b(final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        return BlockManaFlame.field_185506_k;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing s, final float xs, final float ys, final float zs) {
        if (Botania.gardenOfGlassLoaded) {
            final ItemStack stack = player.func_184586_b(hand);
            if (!stack.func_190926_b() && stack.func_77973_b() == Item.func_150898_a(Blocks.field_150345_g) && !player.field_71071_by.func_70431_c(new ItemStack(ModItems.lexicon))) {
                if (!world.field_72995_K) {
                    stack.func_190918_g(1);
                    ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(ModItems.lexicon));
                }
                return true;
            }
        }
        return false;
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, @Nonnull final Random rand, final int fortune) {
        return Items.field_190931_a;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileManaFlame();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.lenses;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        AABB = new AxisAlignedBB(0.25, 0.25, 0.25, 0.75, 0.75, 0.75);
    }
}
