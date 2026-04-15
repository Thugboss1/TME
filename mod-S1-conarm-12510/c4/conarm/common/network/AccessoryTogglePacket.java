// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.network;

import io.netty.buffer.ByteBuf;
import slimeknights.tconstruct.library.traits.ITrait;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;
import c4.conarm.lib.modifiers.AccessoryModifier;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.client.network.NetHandlerPlayClient;
import slimeknights.mantle.network.AbstractPacketThreadsafe;

public class AccessoryTogglePacket extends AbstractPacketThreadsafe
{
    public int slot;
    
    public AccessoryTogglePacket() {
    }
    
    public AccessoryTogglePacket(final int slotIn) {
        this.slot = slotIn;
    }
    
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        throw new UnsupportedOperationException("Server side only!");
    }
    
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        final EntityEquipmentSlot actualSlot = this.getSlotFromIndex(this.slot);
        if (actualSlot != null) {
            final ItemStack stack = netHandler.field_147369_b.func_184582_a(actualSlot);
            if (!ToolHelper.isBroken(stack)) {
                final NBTTagList list = TagUtil.getTraitsTagList(stack);
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                    if (trait != null && trait instanceof AccessoryModifier) {
                        ((AccessoryModifier)trait).onKeybinding(stack, (EntityPlayer)netHandler.field_147369_b);
                        break;
                    }
                }
            }
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.slot = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.slot);
    }
    
    private EntityEquipmentSlot getSlotFromIndex(final int slot) {
        switch (slot) {
            case 0: {
                return EntityEquipmentSlot.FEET;
            }
            case 1: {
                return EntityEquipmentSlot.LEGS;
            }
            case 2: {
                return EntityEquipmentSlot.CHEST;
            }
            case 3: {
                return EntityEquipmentSlot.HEAD;
            }
            default: {
                return null;
            }
        }
    }
}
