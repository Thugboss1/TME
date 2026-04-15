// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.item.IAvatarTile;
import vazkii.botania.common.Botania;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.block.Block;
import javax.annotation.Nonnull;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.item.IAvatarWieldable;
import vazkii.botania.api.item.IBlockProvider;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.common.item.ItemMod;

public class ItemDirtRod extends ItemMod implements IManaUsingItem, IBlockProvider, IAvatarWieldable
{
    private static final ResourceLocation avatarOverlay;
    static final int COST = 75;
    
    public ItemDirtRod() {
        this("dirtRod");
    }
    
    public ItemDirtRod(final String name) {
        super(name);
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        return place(player, world, pos, hand, side, par8, par9, par10, Blocks.field_150346_d, 75, 0.35f, 0.2f, 0.05f);
    }
    
    public static EnumActionResult place(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final Block block, final int cost, final float r, final float g, final float b) {
        final ItemStack stack = player.func_184586_b(hand);
        if (ManaItemHandler.requestManaExactForTool(stack, player, cost, false)) {
            final int entities = world.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(pos.func_177972_a(side), pos.func_177972_a(side).func_177982_a(1, 1, 1))).size();
            if (entities == 0) {
                final ItemStack stackToPlace = new ItemStack(block);
                player.func_184611_a(hand, stackToPlace);
                stackToPlace.func_179546_a(player, world, pos, hand, side, hitX, hitY, hitZ);
                player.func_184611_a(hand, stack);
                if (stackToPlace.func_190926_b()) {
                    ManaItemHandler.requestManaExactForTool(stack, player, cost, true);
                    for (int i = 0; i < 6; ++i) {
                        Botania.proxy.sparkleFX(pos.func_177958_n() + side.func_82601_c() + Math.random(), pos.func_177956_o() + side.func_96559_d() + Math.random(), pos.func_177952_p() + side.func_82599_e() + Math.random(), r, g, b, 1.0f, 5);
                    }
                    return EnumActionResult.SUCCESS;
                }
            }
            return EnumActionResult.FAIL;
        }
        return EnumActionResult.PASS;
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @Override
    public boolean provideBlock(final EntityPlayer player, final ItemStack requestor, final ItemStack stack, final Block block, final int meta, final boolean doit) {
        return block == Blocks.field_150346_d && meta == 0 && (!doit || ManaItemHandler.requestManaExactForTool(requestor, player, 75, true));
    }
    
    @Override
    public int getBlockCount(final EntityPlayer player, final ItemStack requestor, final ItemStack stack, final Block block, final int meta) {
        if (block == Blocks.field_150346_d && meta == 0) {
            return -1;
        }
        return 0;
    }
    
    @Override
    public void onAvatarUpdate(final IAvatarTile tile, final ItemStack stack) {
        final TileEntity te = (TileEntity)tile;
        final World world = te.func_145831_w();
        if (!world.field_72995_K && tile.getCurrentMana() >= 75 && tile.getElapsedFunctionalTicks() % 4 == 0 && world.field_73012_v.nextInt(8) == 0 && tile.isEnabled()) {
            final BlockPos pos = ((TileEntity)tile).func_174877_v().func_177972_a(tile.getAvatarFacing());
            final IBlockState state = world.func_180495_p(pos);
            if (state.func_177230_c().isAir(state, (IBlockAccess)world, pos)) {
                world.func_175656_a(pos, Blocks.field_150346_d.func_176223_P());
                world.func_175718_b(2001, pos, Block.func_176210_f(Blocks.field_150346_d.func_176223_P()));
                tile.recieveMana(-75);
            }
        }
    }
    
    @Override
    public ResourceLocation getOverlayResource(final IAvatarTile tile, final ItemStack stack) {
        return ItemDirtRod.avatarOverlay;
    }
    
    static {
        avatarOverlay = new ResourceLocation("botania:textures/model/avatar_dirt.png");
    }
}
