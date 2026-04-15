// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts;

import appeng.api.definitions.IItems;
import appeng.core.sync.packets.PacketClick;
import net.minecraft.client.Minecraft;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import appeng.facade.IFacadeItem;
import appeng.core.AppEng;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import java.util.Optional;
import appeng.api.definitions.IBlockDefinition;
import appeng.api.parts.IFacadePart;
import appeng.api.parts.SelectedPart;
import java.util.List;
import net.minecraft.util.math.RayTraceResult;
import appeng.util.LookDirection;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import appeng.api.AEApi;
import appeng.api.parts.IPartItem;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.player.PlayerDestroyItemEvent;
import net.minecraftforge.common.MinecraftForge;
import appeng.api.util.AEPartLocation;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketPartPlacement;
import appeng.core.sync.network.NetworkHandler;
import appeng.api.parts.PartItemStack;
import java.util.ArrayList;
import appeng.api.parts.IPartHost;
import appeng.api.util.DimensionalCoord;
import appeng.util.Platform;
import net.minecraft.util.EnumActionResult;
import net.minecraft.world.World;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;

public class PartPlacement
{
    private static float eyeHeight;
    private final ThreadLocal<Object> placing;
    private boolean wasCanceled;
    
    public PartPlacement() {
        this.placing = new ThreadLocal<Object>();
        this.wasCanceled = false;
    }
    
    public static EnumActionResult place(final ItemStack held, final BlockPos pos, EnumFacing side, final EntityPlayer player, final EnumHand hand, final World world, PlaceType pass, final int depth) {
        if (depth > 3) {
            return EnumActionResult.FAIL;
        }
        if (!held.func_190926_b() && Platform.isWrench(player, held, pos) && player.func_70093_af()) {
            if (!Platform.hasPermissions(new DimensionalCoord(world, pos), player)) {
                return EnumActionResult.FAIL;
            }
            final Block block = world.func_180495_p(pos).func_177230_c();
            final TileEntity tile = world.func_175625_s(pos);
            IPartHost host = null;
            if (tile instanceof IPartHost) {
                host = (IPartHost)tile;
            }
            if (host != null) {
                if (!world.field_72995_K) {
                    final LookDirection dir = Platform.getPlayerRay(player, getEyeOffset(player));
                    final RayTraceResult mop = block.func_180636_a(world.func_180495_p(pos), world, pos, dir.getA(), dir.getB());
                    if (mop != null) {
                        final List<ItemStack> is = new ArrayList<ItemStack>();
                        final SelectedPart sp = selectPart(player, host, mop.field_72307_f.func_72441_c((double)(-mop.func_178782_a().func_177958_n()), (double)(-mop.func_178782_a().func_177956_o()), (double)(-mop.func_178782_a().func_177952_p())));
                        if (sp.part != null) {
                            is.add(sp.part.getItemStack(PartItemStack.WRENCH));
                            sp.part.getDrops(is, true);
                            host.removePart(sp.side, false);
                        }
                        if (sp.facade != null) {
                            is.add(sp.facade.getItemStack());
                            host.getFacadeContainer().removeFacade(host, sp.side);
                            Platform.notifyBlocksOfNeighbors(world, pos);
                        }
                        if (host.isEmpty()) {
                            host.cleanup();
                        }
                        if (!is.isEmpty()) {
                            Platform.spawnDrops(world, pos, is);
                        }
                    }
                }
                else {
                    player.func_184609_a(hand);
                    NetworkHandler.instance().sendToServer(new PacketPartPlacement(pos, side, getEyeOffset(player), hand));
                }
                return EnumActionResult.SUCCESS;
            }
            return EnumActionResult.PASS;
        }
        else {
            TileEntity tile2 = world.func_175625_s(pos);
            IPartHost host2 = null;
            if (tile2 instanceof IPartHost) {
                host2 = (IPartHost)tile2;
            }
            if (!held.func_190926_b()) {
                final IFacadePart fp = isFacade(held, AEPartLocation.fromFacing(side));
                if (fp != null) {
                    if (host2 != null) {
                        if (world.field_72995_K) {
                            player.func_184609_a(hand);
                            NetworkHandler.instance().sendToServer(new PacketPartPlacement(pos, side, getEyeOffset(player), hand));
                            return EnumActionResult.SUCCESS;
                        }
                        if (host2.getPart(AEPartLocation.INTERNAL) == null) {
                            return EnumActionResult.FAIL;
                        }
                        if (host2.canAddPart(held, AEPartLocation.fromFacing(side)) && host2.getFacadeContainer().addFacade(fp)) {
                            host2.markForSave();
                            host2.markForUpdate();
                            if (!player.field_71075_bZ.field_75098_d) {
                                held.func_190917_f(-1);
                                if (held.func_190916_E() == 0) {
                                    player.field_71071_by.field_70462_a.set(player.field_71071_by.field_70461_c, (Object)ItemStack.field_190927_a);
                                    MinecraftForge.EVENT_BUS.post((Event)new PlayerDestroyItemEvent(player, held, hand));
                                }
                            }
                            return EnumActionResult.SUCCESS;
                        }
                    }
                    return EnumActionResult.FAIL;
                }
            }
            if (held.func_190926_b()) {
                final Block block2 = world.func_180495_p(pos).func_177230_c();
                if (host2 != null && player.func_70093_af() && block2 != null) {
                    final LookDirection dir = Platform.getPlayerRay(player, getEyeOffset(player));
                    final RayTraceResult mop = block2.func_180636_a(world.func_180495_p(pos), world, pos, dir.getA(), dir.getB());
                    if (mop != null) {
                        mop.field_72307_f = mop.field_72307_f.func_72441_c((double)(-mop.func_178782_a().func_177958_n()), (double)(-mop.func_178782_a().func_177956_o()), (double)(-mop.func_178782_a().func_177952_p()));
                        final SelectedPart sPart = selectPart(player, host2, mop.field_72307_f);
                        if (sPart != null && sPart.part != null && sPart.part.onShiftActivate(player, hand, mop.field_72307_f)) {
                            if (world.field_72995_K) {
                                NetworkHandler.instance().sendToServer(new PacketPartPlacement(pos, side, getEyeOffset(player), hand));
                            }
                            return EnumActionResult.SUCCESS;
                        }
                    }
                }
            }
            if (held.func_190926_b() || !(held.func_77973_b() instanceof IPartItem)) {
                return EnumActionResult.PASS;
            }
            BlockPos te_pos = pos;
            final IBlockDefinition multiPart = AEApi.instance().definitions().blocks().multiPart();
            if (host2 == null && pass == PlaceType.PLACE_ITEM) {
                EnumFacing offset = null;
                final Block blkID = world.func_180495_p(pos).func_177230_c();
                if (blkID != null && !blkID.func_176200_f((IBlockAccess)world, pos)) {
                    offset = side;
                    if (Platform.isServer()) {
                        side = side.func_176734_d();
                    }
                }
                te_pos = ((offset == null) ? pos : pos.func_177972_a(offset));
                tile2 = world.func_175625_s(te_pos);
                if (tile2 instanceof IPartHost) {
                    host2 = (IPartHost)tile2;
                }
                final Optional<ItemStack> maybeMultiPartStack = multiPart.maybeStack(1);
                final Optional<Block> maybeMultiPartBlock = multiPart.maybeBlock();
                final Optional<ItemBlock> maybeMultiPartItemBlock = multiPart.maybeItemBlock();
                final boolean hostIsNotPresent = host2 == null;
                final boolean multiPartPresent = maybeMultiPartBlock.isPresent() && maybeMultiPartStack.isPresent() && maybeMultiPartItemBlock.isPresent();
                final boolean canMultiPartBePlaced = maybeMultiPartBlock.get().func_176196_c(world, te_pos);
                if (hostIsNotPresent && multiPartPresent && canMultiPartBePlaced && maybeMultiPartItemBlock.get().placeBlockAt((ItemStack)maybeMultiPartStack.get(), player, world, te_pos, side, 0.5f, 0.5f, 0.5f, maybeMultiPartBlock.get().func_176223_P())) {
                    if (world.field_72995_K) {
                        player.func_184609_a(hand);
                        NetworkHandler.instance().sendToServer(new PacketPartPlacement(pos, side, getEyeOffset(player), hand));
                        return EnumActionResult.SUCCESS;
                    }
                    tile2 = world.func_175625_s(te_pos);
                    if (tile2 instanceof IPartHost) {
                        host2 = (IPartHost)tile2;
                    }
                    pass = PlaceType.INTERACT_SECOND_PASS;
                }
                else if (host2 != null && !host2.canAddPart(held, AEPartLocation.fromFacing(side))) {
                    return EnumActionResult.FAIL;
                }
            }
            if (host2 == null) {
                return EnumActionResult.PASS;
            }
            if (!host2.canAddPart(held, AEPartLocation.fromFacing(side))) {
                if (pass == PlaceType.INTERACT_FIRST_PASS || pass == PlaceType.PLACE_ITEM) {
                    te_pos = pos.func_177972_a(side);
                    final Block blkID2 = world.func_180495_p(te_pos).func_177230_c();
                    if (blkID2 == null || blkID2.func_176200_f((IBlockAccess)world, te_pos) || host2 != null) {
                        return place(held, te_pos, side.func_176734_d(), player, hand, world, (pass == PlaceType.INTERACT_FIRST_PASS) ? PlaceType.INTERACT_SECOND_PASS : PlaceType.PLACE_ITEM, depth + 1);
                    }
                }
                return EnumActionResult.PASS;
            }
            if (!world.field_72995_K) {
                final IBlockState state = world.func_180495_p(pos);
                final LookDirection dir2 = Platform.getPlayerRay(player, getEyeOffset(player));
                final RayTraceResult mop2 = state.func_177230_c().func_180636_a(state, world, pos, dir2.getA(), dir2.getB());
                if (mop2 != null) {
                    final SelectedPart sp2 = selectPart(player, host2, mop2.field_72307_f.func_72441_c((double)(-mop2.func_178782_a().func_177958_n()), (double)(-mop2.func_178782_a().func_177956_o()), (double)(-mop2.func_178782_a().func_177952_p())));
                    if (sp2.part != null && !player.func_70093_af() && sp2.part.onActivate(player, hand, mop2.field_72307_f)) {
                        return EnumActionResult.FAIL;
                    }
                }
                final DimensionalCoord dc = host2.getLocation();
                if (!Platform.hasPermissions(dc, player)) {
                    return EnumActionResult.FAIL;
                }
                final AEPartLocation mySide = host2.addPart(held, AEPartLocation.fromFacing(side), player, hand);
                if (mySide != null) {
                    multiPart.maybeBlock().ifPresent(multiPartBlock -> {
                        final SoundType ss = multiPartBlock.getSoundType(state, world, pos, (Entity)player);
                        world.func_184133_a((EntityPlayer)null, pos, ss.func_185841_e(), SoundCategory.BLOCKS, (ss.func_185843_a() + 1.0f) / 2.0f, ss.func_185847_b() * 0.8f);
                        return;
                    });
                    if (!player.field_71075_bZ.field_75098_d) {
                        held.func_190917_f(-1);
                        if (held.func_190916_E() == 0) {
                            player.func_184611_a(hand, ItemStack.field_190927_a);
                            MinecraftForge.EVENT_BUS.post((Event)new PlayerDestroyItemEvent(player, held, hand));
                        }
                    }
                }
            }
            else {
                player.func_184609_a(hand);
            }
            return EnumActionResult.SUCCESS;
        }
    }
    
    private static float getEyeOffset(final EntityPlayer p) {
        if (p.field_70170_p.field_72995_K) {
            return Platform.getEyeOffset(p);
        }
        return getEyeHeight();
    }
    
    private static SelectedPart selectPart(final EntityPlayer player, final IPartHost host, final Vec3d pos) {
        AppEng.proxy.updateRenderMode(player);
        final SelectedPart sp = host.selectPart(pos);
        AppEng.proxy.updateRenderMode(null);
        return sp;
    }
    
    public static IFacadePart isFacade(final ItemStack held, final AEPartLocation side) {
        if (held.func_77973_b() instanceof IFacadeItem) {
            return ((IFacadeItem)held.func_77973_b()).createPartFromItemStack(held, side);
        }
        return null;
    }
    
    @SubscribeEvent
    public void playerInteract(final TickEvent.ClientTickEvent event) {
        this.wasCanceled = false;
    }
    
    @SubscribeEvent
    public void playerInteract(final PlayerInteractEvent event) {
        if (event.getHand() != EnumHand.MAIN_HAND) {
            return;
        }
        if (event instanceof PlayerInteractEvent.RightClickEmpty && event.getEntityPlayer().field_70170_p.field_72995_K) {
            final RayTraceResult mop = Platform.rayTrace(event.getEntityPlayer(), true, false);
            final Minecraft mc = Minecraft.func_71410_x();
            final float f = 1.0f;
            final double d0 = mc.field_71442_b.func_78757_d();
            final Vec3d vec3 = mc.func_175606_aa().func_174824_e(1.0f);
            if (mop != null && mop.field_72307_f.func_72438_d(vec3) < d0) {
                final World w = event.getEntity().field_70170_p;
                final TileEntity te = w.func_175625_s(mop.func_178782_a());
                if (te instanceof IPartHost && this.wasCanceled) {
                    event.setCanceled(true);
                }
            }
            else {
                final ItemStack held = event.getEntityPlayer().func_184586_b(event.getHand());
                final IItems items = AEApi.instance().definitions().items();
                boolean supportedItem = items.memoryCard().isSameAs(held);
                supportedItem |= items.colorApplicator().isSameAs(held);
                if (event.getEntityPlayer().func_70093_af() && !held.func_190926_b() && supportedItem) {
                    NetworkHandler.instance().sendToServer(new PacketClick(event.getPos(), event.getFace(), 0.0f, 0.0f, 0.0f, event.getHand()));
                }
            }
        }
        else if (event instanceof PlayerInteractEvent.RightClickBlock && !event.getEntityPlayer().field_70170_p.field_72995_K) {
            if (this.placing.get() != null) {
                return;
            }
            this.placing.set(event);
            final ItemStack held2 = event.getEntityPlayer().func_184586_b(event.getHand());
            if (place(held2, event.getPos(), event.getFace(), event.getEntityPlayer(), event.getHand(), event.getEntityPlayer().field_70170_p, PlaceType.INTERACT_FIRST_PASS, 0) == EnumActionResult.SUCCESS) {
                event.setCanceled(true);
                this.wasCanceled = true;
            }
            this.placing.set(null);
        }
    }
    
    private static float getEyeHeight() {
        return PartPlacement.eyeHeight;
    }
    
    public static void setEyeHeight(final float eyeHeight) {
        PartPlacement.eyeHeight = eyeHeight;
    }
    
    static {
        PartPlacement.eyeHeight = 0.0f;
    }
    
    public enum PlaceType
    {
        PLACE_ITEM, 
        INTERACT_FIRST_PASS, 
        INTERACT_SECOND_PASS;
    }
}
