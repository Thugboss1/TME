// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.ForgeHooksClient;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.block.state.BlockFaceShape;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import vazkii.botania.common.block.tile.TileTeruTeruBozu;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockTeruTeruBozu extends BlockMod implements ILexiconable
{
    private static final AxisAlignedBB AABB;
    
    public BlockTeruTeruBozu() {
        super(Material.field_151580_n, "teruTeruBozu");
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockTeruTeruBozu.AABB;
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity e) {
        if (!world.field_72995_K && e instanceof EntityItem) {
            final EntityItem item = (EntityItem)e;
            final ItemStack stack = item.func_92059_d();
            if ((this.isSunflower(stack) && this.removeRain(world)) || (this.isBlueOrchid(stack) && this.startRain(world))) {
                stack.func_190918_g(1);
            }
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing s, final float xs, final float ys, final float zs) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!stack.func_190926_b() && ((this.isSunflower(stack) && this.removeRain(world)) || (this.isBlueOrchid(stack) && this.startRain(world)))) {
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
            }
            return true;
        }
        return false;
    }
    
    private boolean isSunflower(final ItemStack stack) {
        return stack.func_77973_b() == Item.func_150898_a((Block)Blocks.field_150398_cm) && stack.func_77952_i() == 0;
    }
    
    private boolean isBlueOrchid(final ItemStack stack) {
        return stack.func_77973_b() == Item.func_150898_a((Block)Blocks.field_150328_O) && stack.func_77952_i() == 1;
    }
    
    private boolean removeRain(final World world) {
        if (world.func_72896_J()) {
            world.func_72912_H().func_76084_b(false);
            TileTeruTeruBozu.resetRainTime(world);
            return true;
        }
        return false;
    }
    
    private boolean startRain(final World world) {
        if (!world.func_72896_J()) {
            if (world.field_73012_v.nextInt(10) == 0) {
                world.func_72912_H().func_76084_b(true);
                TileTeruTeruBozu.resetRainTime(world);
            }
            return true;
        }
        return false;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        return world.func_72896_J() ? 15 : 0;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileTeruTeruBozu();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.teruTeruBozu;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerCustomItemblock(this, "teru_teru_bozu");
        ForgeHooksClient.registerTESRItemStack(Item.func_150898_a((Block)this), 0, (Class)TileTeruTeruBozu.class);
    }
    
    static {
        AABB = new AxisAlignedBB(0.25, 0.01, 0.25, 0.75, 0.99, 0.75);
    }
}
