// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.relic;

import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import vazkii.botania.common.item.ModItems;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import com.google.common.collect.ImmutableList;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.item.ISequentialBreaker;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.Item;
import java.util.Iterator;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.math.Vec3i;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.entity.Entity;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import baubles.api.BaublesApi;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.api.item.IWireframeCoordinateListProvider;

@Mod.EventBusSubscriber(modid = "botania")
public class ItemLokiRing extends ItemRelicBauble implements IWireframeCoordinateListProvider, IManaUsingItem
{
    private static final String TAG_CURSOR_LIST = "cursorList";
    private static final String TAG_CURSOR_PREFIX = "cursor";
    private static final String TAG_CURSOR_COUNT = "cursorCount";
    private static final String TAG_X_OFFSET = "xOffset";
    private static final String TAG_Y_OFFSET = "yOffset";
    private static final String TAG_Z_OFFSET = "zOffset";
    private static final String TAG_X_ORIGIN = "xOrigin";
    private static final String TAG_Y_ORIGIN = "yOrigin";
    private static final String TAG_Z_ORIGIN = "zOrigin";
    
    public ItemLokiRing() {
        super("lokiRing");
    }
    
    @SubscribeEvent
    public static void onPlayerInteract(final PlayerInteractEvent.RightClickBlock event) {
        final EntityPlayer player = event.getEntityPlayer();
        final ItemStack lokiRing = getLokiRing(player);
        if (lokiRing.func_190926_b() || !player.func_70093_af()) {
            return;
        }
        int slot = -1;
        final IItemHandler inv = (IItemHandler)BaublesApi.getBaublesHandler(player);
        for (int i = 0; i < inv.getSlots(); ++i) {
            final ItemStack stack = inv.getStackInSlot(i);
            if (stack == lokiRing) {
                slot = i;
                break;
            }
        }
        final ItemStack heldItemStack = event.getItemStack();
        final BlockPos originCoords = getOriginPos(lokiRing);
        final RayTraceResult lookPos = ToolCommons.raytraceFromEntity(player.field_70170_p, (Entity)player, true, 10.0);
        final List<BlockPos> cursors = getCursorList(lokiRing);
        final int cost = Math.min(cursors.size(), (int)Math.pow(2.718281828459045, cursors.size() * 0.25));
        if (lookPos == null || lookPos.func_178782_a() == null) {
            return;
        }
        if (heldItemStack.func_190926_b()) {
            Label_0372: {
                if (!event.getWorld().field_72995_K) {
                    if (originCoords.func_177956_o() == -1) {
                        setOriginPos(lokiRing, lookPos.func_178782_a());
                        setCursorList(lokiRing, null);
                        BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, slot);
                    }
                    else if (originCoords.equals((Object)lookPos.func_178782_a())) {
                        setOriginPos(lokiRing, new BlockPos(0, -1, 0));
                        BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, slot);
                    }
                    else {
                        final BlockPos relPos = lookPos.func_178782_a().func_177971_a((Vec3i)new BlockPos(-originCoords.func_177958_n(), -originCoords.func_177956_o(), -originCoords.func_177952_p()));
                        for (final BlockPos cursor : cursors) {
                            if (cursor.equals((Object)relPos)) {
                                cursors.remove(cursor);
                                setCursorList(lokiRing, cursors);
                                BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, slot);
                                break Label_0372;
                            }
                        }
                        addCursor(lokiRing, relPos);
                        BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, slot);
                    }
                }
            }
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.SUCCESS);
        }
        else {
            for (final BlockPos cursor2 : cursors) {
                final BlockPos pos = lookPos.func_178782_a().func_177971_a((Vec3i)cursor2);
                final Item item = heldItemStack.func_77973_b();
                if (player.field_70170_p.func_175623_d(pos) && ManaItemHandler.requestManaExact(lokiRing, player, cost, true)) {
                    final ItemStack saveHeld = heldItemStack.func_77946_l();
                    item.func_180614_a(player, player.field_70170_p, pos, event.getHand(), lookPos.field_178784_b, (float)lookPos.field_72307_f.field_72450_a - pos.func_177958_n(), (float)lookPos.field_72307_f.field_72448_b - pos.func_177956_o(), (float)lookPos.field_72307_f.field_72449_c - pos.func_177952_p());
                    if (!player.func_184812_l_()) {
                        continue;
                    }
                    player.func_184611_a(event.getHand(), saveHeld);
                }
            }
        }
    }
    
    public static void breakOnAllCursors(final EntityPlayer player, final Item item, final ItemStack stack, final BlockPos pos, final EnumFacing side) {
        final ItemStack lokiRing = getLokiRing(player);
        if (lokiRing.func_190926_b() || player.field_70170_p.field_72995_K || !(item instanceof ISequentialBreaker)) {
            return;
        }
        final List<BlockPos> cursors = getCursorList(lokiRing);
        final ISequentialBreaker breaker = (ISequentialBreaker)item;
        final boolean dispose = breaker.disposeOfTrashBlocks(stack);
        for (final BlockPos offset : cursors) {
            final BlockPos coords = pos.func_177971_a((Vec3i)offset);
            final IBlockState state = player.field_70170_p.func_180495_p(coords);
            breaker.breakOtherBlock(player, stack, coords, pos, side);
            ToolCommons.removeBlockWithDrops(player, stack, player.field_70170_p, coords, s -> s.func_177230_c() == state.func_177230_c() && s.func_185904_a() == state.func_185904_a(), dispose);
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
    
    @Override
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        setCursorList(stack, null);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BlockPos> getWireframesToDraw(final EntityPlayer player, final ItemStack stack) {
        if (getLokiRing(player) != stack) {
            return (List<BlockPos>)ImmutableList.of();
        }
        final RayTraceResult lookPos = Minecraft.func_71410_x().field_71476_x;
        if (lookPos != null && lookPos.func_178782_a() != null && !player.field_70170_p.func_175623_d(lookPos.func_178782_a()) && lookPos.field_72308_g == null) {
            final List<BlockPos> list = getCursorList(stack);
            final BlockPos origin = getOriginPos(stack);
            for (int i = 0; i < list.size(); ++i) {
                if (origin.func_177956_o() != -1) {
                    list.set(i, list.get(i).func_177971_a((Vec3i)origin));
                }
                else {
                    list.set(i, list.get(i).func_177971_a((Vec3i)lookPos.func_178782_a()));
                }
            }
            return list;
        }
        return (List<BlockPos>)ImmutableList.of();
    }
    
    @Override
    public BlockPos getSourceWireframe(final EntityPlayer player, final ItemStack stack) {
        return (getLokiRing(player) == stack) ? getOriginPos(stack) : null;
    }
    
    private static ItemStack getLokiRing(final EntityPlayer player) {
        final IItemHandler baubles = (IItemHandler)BaublesApi.getBaublesHandler(player);
        final int slot = BaublesApi.isBaubleEquipped(player, ModItems.lokiRing);
        if (slot < 0) {
            return ItemStack.field_190927_a;
        }
        return baubles.getStackInSlot(slot);
    }
    
    private static BlockPos getOriginPos(final ItemStack stack) {
        final int x = ItemNBTHelper.getInt(stack, "xOrigin", 0);
        final int y = ItemNBTHelper.getInt(stack, "yOrigin", -1);
        final int z = ItemNBTHelper.getInt(stack, "zOrigin", 0);
        return new BlockPos(x, y, z);
    }
    
    private static void setOriginPos(final ItemStack stack, final BlockPos pos) {
        ItemNBTHelper.setInt(stack, "xOrigin", pos.func_177958_n());
        ItemNBTHelper.setInt(stack, "yOrigin", pos.func_177956_o());
        ItemNBTHelper.setInt(stack, "zOrigin", pos.func_177952_p());
    }
    
    private static List<BlockPos> getCursorList(final ItemStack stack) {
        final NBTTagCompound cmp = ItemNBTHelper.getCompound(stack, "cursorList", false);
        final List<BlockPos> cursors = new ArrayList<BlockPos>();
        for (int count = cmp.func_74762_e("cursorCount"), i = 0; i < count; ++i) {
            final NBTTagCompound cursorCmp = cmp.func_74775_l("cursor" + i);
            final int x = cursorCmp.func_74762_e("xOffset");
            final int y = cursorCmp.func_74762_e("yOffset");
            final int z = cursorCmp.func_74762_e("zOffset");
            cursors.add(new BlockPos(x, y, z));
        }
        return cursors;
    }
    
    private static void setCursorList(final ItemStack stack, final List<BlockPos> cursors) {
        if (stack == null) {
            return;
        }
        final NBTTagCompound cmp = new NBTTagCompound();
        if (cursors != null) {
            int i = 0;
            for (final BlockPos cursor : cursors) {
                final NBTTagCompound cursorCmp = cursorToCmp(cursor);
                cmp.func_74782_a("cursor" + i, (NBTBase)cursorCmp);
                ++i;
            }
            cmp.func_74768_a("cursorCount", i);
        }
        ItemNBTHelper.setCompound(stack, "cursorList", cmp);
    }
    
    private static NBTTagCompound cursorToCmp(final BlockPos pos) {
        final NBTTagCompound cmp = new NBTTagCompound();
        cmp.func_74768_a("xOffset", pos.func_177958_n());
        cmp.func_74768_a("yOffset", pos.func_177956_o());
        cmp.func_74768_a("zOffset", pos.func_177952_p());
        return cmp;
    }
    
    private static void addCursor(final ItemStack stack, final BlockPos pos) {
        final NBTTagCompound cmp = ItemNBTHelper.getCompound(stack, "cursorList", false);
        final int count = cmp.func_74762_e("cursorCount");
        cmp.func_74782_a("cursor" + count, (NBTBase)cursorToCmp(pos));
        cmp.func_74768_a("cursorCount", count + 1);
        ItemNBTHelper.setCompound(stack, "cursorList", cmp);
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @Override
    public ResourceLocation getAdvancement() {
        return new ResourceLocation("botania", "challenge/loki_ring");
    }
}
