// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraft.block.state.BlockFaceShape;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.tileentity.TileEntity;
import java.util.Random;
import net.minecraft.item.Item;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraft.init.Items;
import vazkii.botania.common.block.tile.TileCocoon;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockCocoon extends BlockMod implements ILexiconable
{
    private static final AxisAlignedBB AABB;
    
    protected BlockCocoon() {
        super(Material.field_151580_n, "cocoon");
        this.func_149711_c(3.0f);
        this.func_149752_b(50.0f);
        this.func_149672_a(SoundType.field_185854_g);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockCocoon.AABB;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity e) {
        if (!world.field_72995_K && e instanceof EntityItem) {
            final EntityItem item = (EntityItem)e;
            final ItemStack stack = item.func_92059_d();
            this.addStack(world, pos, stack, false);
            if (stack.func_190926_b()) {
                item.func_70106_y();
            }
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing s, final float xs, final float ys, final float zs) {
        final ItemStack stack = player.func_184586_b(hand);
        return this.addStack(world, pos, stack, player.field_71075_bZ.field_75098_d);
    }
    
    private boolean addStack(final World world, final BlockPos pos, final ItemStack stack, final boolean creative) {
        final TileCocoon cocoon = (TileCocoon)world.func_175625_s(pos);
        final Item item = stack.func_77973_b();
        if (cocoon != null && (item == Items.field_151166_bC || item == Items.field_185161_cS)) {
            if (!world.field_72995_K) {
                if (item == Items.field_151166_bC && cocoon.emeraldsGiven < 20) {
                    if (!creative) {
                        stack.func_190918_g(1);
                    }
                    final TileCocoon tileCocoon = cocoon;
                    ++tileCocoon.emeraldsGiven;
                    ((WorldServer)world).func_175739_a(EnumParticleTypes.VILLAGER_HAPPY, pos.func_177958_n() + 0.5, (double)(pos.func_177956_o() + 1), pos.func_177952_p() + 0.5, 1, 0.0, 0.0, 0.0, 0.5, new int[0]);
                }
                else if (item == Items.field_185161_cS && cocoon.chorusFruitGiven < 20) {
                    if (!creative) {
                        stack.func_190918_g(1);
                    }
                    final TileCocoon tileCocoon2 = cocoon;
                    ++tileCocoon2.chorusFruitGiven;
                    ((WorldServer)world).func_175739_a(EnumParticleTypes.PORTAL, pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5, 32, 0.0, 0.0, 0.0, 0.5, new int[0]);
                }
            }
            return true;
        }
        return false;
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, @Nonnull final Random rand, final int fortune) {
        return Items.field_190931_a;
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, @Nonnull final IBlockState state, final EntityPlayer player) {
        return false;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileCocoon();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.cocoon;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return (side.func_176740_k() == EnumFacing.Axis.Y) ? BlockFaceShape.CENTER_BIG : BlockFaceShape.MIDDLE_POLE_THICK;
    }
    
    static {
        AABB = new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.875, 0.8125);
    }
}
