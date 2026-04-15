// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import java.util.Iterator;
import java.util.List;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.item.IAvatarTile;
import net.minecraft.block.Block;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.Item;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import vazkii.botania.common.block.tile.TileBifrost;
import vazkii.botania.api.item.IManaProficiencyArmor;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.item.IAvatarWieldable;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.common.item.ItemMod;

public class ItemRainbowRod extends ItemMod implements IManaUsingItem, IAvatarWieldable
{
    private static final ResourceLocation avatarOverlay;
    private static final int MANA_COST = 750;
    private static final int MANA_COST_AVATAR = 10;
    private static final int TIME = 600;
    
    public ItemRainbowRod() {
        super("rainbowRod");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K && ManaItemHandler.requestManaExactForTool(stack, player, 750, false)) {
            final Block place = ModBlocks.bifrost;
            final Vector3 vector = new Vector3(player.func_70040_Z()).normalize();
            double x = player.field_70165_t;
            double y = player.field_70163_u;
            double z = player.field_70161_v;
            final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos((int)x, (int)y, (int)z);
            double lastX = 0.0;
            double lastY = -1.0;
            double lastZ = 0.0;
            final BlockPos.MutableBlockPos lastChecker = new BlockPos.MutableBlockPos();
            int count = 0;
            final boolean prof = IManaProficiencyArmor.Helper.hasProficiency(player, stack);
            final int maxlen = prof ? 160 : 100;
            final int time = prof ? 960 : 600;
            final BlockPos.MutableBlockPos placePos = new BlockPos.MutableBlockPos();
            while (count < maxlen) {
                lastChecker.func_189532_c(lastX, lastY, lastZ);
                if (!lastChecker.equals((Object)pos)) {
                    if (y >= world.func_72800_K() || y <= 0.0) {
                        break;
                    }
                    if (!world.func_175623_d((BlockPos)pos) && world.func_180495_p((BlockPos)pos).func_177230_c() != place) {
                        break;
                    }
                    for (int i = -2; i < 1; ++i) {
                        for (int j = -2; j < 1; ++j) {
                            placePos.func_181079_c(pos.func_177958_n() + i, pos.func_177956_o(), pos.func_177952_p() + j);
                            if (world.func_175623_d((BlockPos)placePos) || world.func_180495_p((BlockPos)placePos).func_177230_c() == place) {
                                world.func_180501_a((BlockPos)placePos, place.func_176223_P(), 2);
                                final TileBifrost tile = (TileBifrost)world.func_175625_s((BlockPos)placePos);
                                if (tile != null) {
                                    tile.ticks = time;
                                }
                            }
                        }
                    }
                    ++count;
                }
                lastX = x;
                lastY = y;
                lastZ = z;
                x += vector.x;
                y += vector.y;
                z += vector.z;
                pos.func_189532_c(x, y, z);
            }
            if (count > 0) {
                world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.bifrostRod, SoundCategory.PLAYERS, 0.5f, 0.25f);
                ManaItemHandler.requestManaExactForTool(stack, player, 750, false);
                player.func_184811_cZ().func_185145_a((Item)this, 600);
                if (stack.func_77952_i() > 0) {
                    stack.func_77964_b(0);
                }
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @Nonnull
    public ItemStack getContainerItem(@Nonnull final ItemStack itemStack) {
        return itemStack.func_77946_l();
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return !this.getContainerItem(stack).func_190926_b();
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void onAvatarUpdate(final IAvatarTile tile, final ItemStack stack) {
        final TileEntity te = (TileEntity)tile;
        final World world = te.func_145831_w();
        if (world.field_72995_K || tile.getCurrentMana() < 250 || !tile.isEnabled()) {
            return;
        }
        final BlockPos tePos = te.func_174877_v();
        final int w = 1;
        final int h = 1;
        final int l = 20;
        AxisAlignedBB axis = null;
        switch ((EnumFacing)world.func_180495_p(tePos).func_177229_b((IProperty)BotaniaStateProps.CARDINALS)) {
            case NORTH: {
                axis = new AxisAlignedBB(tePos.func_177982_a(-w, -h, -l), tePos.func_177982_a(w + 1, h, 0));
                break;
            }
            case SOUTH: {
                axis = new AxisAlignedBB(tePos.func_177982_a(-w, -h, 1), tePos.func_177982_a(w + 1, h, l + 1));
                break;
            }
            case WEST: {
                axis = new AxisAlignedBB(tePos.func_177982_a(-l, -h, -w), tePos.func_177982_a(0, h, w + 1));
                break;
            }
            case EAST: {
                axis = new AxisAlignedBB(tePos.func_177982_a(1, -h, -w), tePos.func_177982_a(l + 1, h, w + 1));
                break;
            }
        }
        final List<EntityPlayer> players = world.func_72872_a((Class)EntityPlayer.class, axis);
        for (final EntityPlayer p : players) {
            final int px = MathHelper.func_76128_c(p.field_70165_t);
            final int py = MathHelper.func_76128_c(p.field_70163_u) - 1;
            final int pz = MathHelper.func_76128_c(p.field_70161_v);
            final int dist = 5;
            final int diff = dist / 2;
            for (int i = 0; i < dist; ++i) {
                for (int j = 0; j < dist; ++j) {
                    final int ex = px + i - diff;
                    final int ez = pz + j - diff;
                    if (axis.func_72318_a(new Vec3d(ex + 0.5, (double)(py + 1), ez + 0.5))) {
                        final BlockPos pos = new BlockPos(ex, py, ez);
                        final Block block = world.func_180495_p(pos).func_177230_c();
                        if (block.isAir(world.func_180495_p(pos), (IBlockAccess)world, pos)) {
                            world.func_175656_a(pos, ModBlocks.bifrost.func_176223_P());
                            final TileBifrost tileBifrost = (TileBifrost)world.func_175625_s(pos);
                            tileBifrost.ticks = 10;
                            tile.recieveMana(-10);
                        }
                        else if (block == ModBlocks.bifrost) {
                            final TileBifrost tileBifrost = (TileBifrost)world.func_175625_s(pos);
                            if (tileBifrost.ticks < 2) {
                                tileBifrost.ticks = 10;
                                tile.recieveMana(-10);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public ResourceLocation getOverlayResource(final IAvatarTile tile, final ItemStack stack) {
        return ItemRainbowRod.avatarOverlay;
    }
    
    static {
        avatarOverlay = new ResourceLocation("botania:textures/model/avatar_rainbow.png");
    }
}
