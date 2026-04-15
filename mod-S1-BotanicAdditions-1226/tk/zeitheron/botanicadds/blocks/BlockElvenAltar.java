// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.block.state.BlockFaceShape;
import tk.zeitheron.botanicadds.init.LexiconBA;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.common.block.tile.TileSimpleInventory;
import vazkii.botania.common.core.helper.InventoryHelper;
import tk.zeitheron.botanicadds.blocks.tiles.TileElvenAltar;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.wand.IWandHUD;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandable;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.Block;

public class BlockElvenAltar extends Block implements ITileEntityProvider, IWandable, ILexiconable, IWandHUD
{
    private static final AxisAlignedBB AABB;
    
    public BlockElvenAltar() {
        super(Material.field_151576_e);
        this.func_149663_c("elven_altar");
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        BotaniaAPI.blacklistBlockFromMagnet((Block)this, 32767);
    }
    
    public boolean func_189539_a(final IBlockState state, final World world, final BlockPos pos, final int id, final int param) {
        System.out.println(id + " -> " + param);
        super.func_189539_a(state, world, pos, id, param);
        final TileEntity tileentity = world.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(id, param);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockElvenAltar.AABB;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float par7, final float par8, final float par9) {
        if (world.field_72995_K) {
            return true;
        }
        final TileElvenAltar altar = (TileElvenAltar)world.func_175625_s(pos);
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            if (altar.manaToGet == 0) {
                InventoryHelper.withdrawFromInventory((TileSimpleInventory)altar, player);
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers((TileEntity)altar);
                return true;
            }
        }
        else {
            if (altar.isEmpty() && stack.func_190926_b()) {
                altar.trySetLastRecipe(player);
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers((TileEntity)altar);
                return true;
            }
            if (!stack.func_190926_b()) {
                final boolean result = altar.addItem(player, stack, hand);
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers((TileEntity)altar);
                return result;
            }
        }
        return false;
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileSimpleInventory inv = (TileSimpleInventory)world.func_175625_s(pos);
        InventoryHelper.dropInventory(inv, world, state, pos);
        super.func_180663_b(world, pos, state);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TileElvenAltar altar = (TileElvenAltar)world.func_175625_s(pos);
        return altar.signal;
    }
    
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        ((TileElvenAltar)world.func_175625_s(pos)).onWanded(player, stack);
        return true;
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconBA.elven_altar;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return (side == EnumFacing.DOWN) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }
    
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return (TileEntity)new TileElvenAltar();
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileElvenAltar();
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUD(final Minecraft mc, final ScaledResolution res, final World world, final BlockPos pos) {
        ((TileElvenAltar)world.func_175625_s(pos)).renderHUD(mc, res);
    }
    
    static {
        AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.75, 1.0);
    }
}
