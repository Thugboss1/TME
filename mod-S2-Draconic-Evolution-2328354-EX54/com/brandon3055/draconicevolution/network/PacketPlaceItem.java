// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network;

import net.minecraftforge.event.world.BlockEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.PlacedItem;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.util.EnumHand;
import net.minecraft.inventory.IInventory;
import codechicken.lib.inventory.InventoryUtils;
import com.brandon3055.draconicevolution.blocks.tileentity.TilePlacedItem;
import com.brandon3055.brandonscore.handlers.HandHelper;
import net.minecraft.util.math.RayTraceResult;
import codechicken.lib.raytracer.RayTracer;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.brandon3055.brandonscore.network.MessageHandlerWrapper;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketPlaceItem implements IMessage
{
    public void fromBytes(final ByteBuf buf) {
    }
    
    public void toBytes(final ByteBuf buf) {
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketPlaceItem, IMessage>
    {
        public IMessage handleMessage(final PacketPlaceItem message, final MessageContext ctx) {
            if (!DEFeatures.placedItem.isBlockEnabled()) {
                return null;
            }
            final EntityPlayer player = (EntityPlayer)ctx.getServerHandler().field_147369_b;
            final RayTraceResult traceResult = RayTracer.retrace(player);
            final World world = player.field_70170_p;
            if (traceResult != null && traceResult.field_72313_a == RayTraceResult.Type.BLOCK) {
                final BlockPos posHit = traceResult.func_178782_a();
                final TileEntity tileHit = world.func_175625_s(posHit);
                final TileEntity tileOnSide = world.func_175625_s(posHit.func_177972_a(traceResult.field_178784_b));
                final ItemStack stack = HandHelper.getMainFirst(player);
                if (stack.func_190926_b()) {
                    return null;
                }
                if (tileHit instanceof TilePlacedItem && InventoryUtils.insertItem((IInventory)((TilePlacedItem)tileHit).inventory, stack, true) == 0) {
                    final PlayerInteractEvent event = (PlayerInteractEvent)new PlayerInteractEvent.RightClickBlock(player, EnumHand.MAIN_HAND, posHit, traceResult.field_178784_b, traceResult.field_72307_f);
                    MinecraftForge.EVENT_BUS.post((Event)event);
                    if (event.isCanceled()) {
                        return null;
                    }
                    InventoryUtils.insertItem((IInventory)((TilePlacedItem)tileHit).inventory, stack, false);
                    player.field_71071_by.func_184437_d(stack);
                }
                else if (tileOnSide instanceof TilePlacedItem && InventoryUtils.insertItem((IInventory)((TilePlacedItem)tileOnSide).inventory, stack, true) == 0) {
                    final PlayerInteractEvent event = (PlayerInteractEvent)new PlayerInteractEvent.RightClickBlock(player, EnumHand.MAIN_HAND, posHit, traceResult.field_178784_b, traceResult.field_72307_f);
                    MinecraftForge.EVENT_BUS.post((Event)event);
                    if (event.isCanceled()) {
                        return null;
                    }
                    InventoryUtils.insertItem((IInventory)((TilePlacedItem)tileOnSide).inventory, stack, false);
                    player.field_71071_by.func_184437_d(stack);
                }
                else if (world.func_175623_d(posHit.func_177972_a(traceResult.field_178784_b))) {
                    final BlockPos pos = posHit.func_177972_a(traceResult.field_178784_b);
                    final BlockEvent.PlaceEvent event2 = ForgeEventFactory.onPlayerBlockPlace(player, new BlockSnapshot(world, pos, DEFeatures.placedItem.func_176223_P()), traceResult.field_178784_b, player.func_184600_cs());
                    if (event2.isCanceled() || ctx.getServerHandler().field_147369_b.func_184102_h().func_175579_a(world, pos, player)) {
                        return null;
                    }
                    world.func_175656_a(traceResult.func_178782_a().func_177972_a(traceResult.field_178784_b), DEFeatures.placedItem.func_176223_P().func_177226_a((IProperty)PlacedItem.FACING, (Comparable)traceResult.field_178784_b.func_176734_d()));
                    final TileEntity tile = world.func_175625_s(traceResult.func_178782_a().func_177972_a(traceResult.field_178784_b));
                    if (tile instanceof TilePlacedItem) {
                        ((TilePlacedItem)tile).facing = traceResult.field_178784_b.func_176734_d();
                        ((TilePlacedItem)tile).inventory.func_70299_a(0, stack);
                        player.field_71071_by.func_184437_d(stack);
                    }
                }
            }
            return null;
        }
    }
}
