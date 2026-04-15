// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.network.packets;

import mezz.jei.transfer.BasicRecipeTransferHandlerServer;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.network.PacketBuffer;
import mezz.jei.network.PacketIdServer;
import mezz.jei.network.IPacketId;
import java.util.List;
import java.util.Map;

public class PacketRecipeTransfer extends PacketJei
{
    public final Map<Integer, Integer> recipeMap;
    public final List<Integer> craftingSlots;
    public final List<Integer> inventorySlots;
    private final boolean maxTransfer;
    private final boolean requireCompleteSets;
    
    public PacketRecipeTransfer(final Map<Integer, Integer> recipeMap, final List<Integer> craftingSlots, final List<Integer> inventorySlots, final boolean maxTransfer, final boolean requireCompleteSets) {
        this.recipeMap = recipeMap;
        this.craftingSlots = craftingSlots;
        this.inventorySlots = inventorySlots;
        this.maxTransfer = maxTransfer;
        this.requireCompleteSets = requireCompleteSets;
    }
    
    @Override
    public IPacketId getPacketId() {
        return PacketIdServer.RECIPE_TRANSFER;
    }
    
    @Override
    public void writePacketData(final PacketBuffer buf) {
        buf.func_150787_b(this.recipeMap.size());
        for (final Map.Entry<Integer, Integer> recipeMapEntry : this.recipeMap.entrySet()) {
            buf.func_150787_b((int)recipeMapEntry.getKey());
            buf.func_150787_b((int)recipeMapEntry.getValue());
        }
        buf.func_150787_b(this.craftingSlots.size());
        for (final Integer craftingSlot : this.craftingSlots) {
            buf.func_150787_b((int)craftingSlot);
        }
        buf.func_150787_b(this.inventorySlots.size());
        for (final Integer inventorySlot : this.inventorySlots) {
            buf.func_150787_b((int)inventorySlot);
        }
        buf.writeBoolean(this.maxTransfer);
        buf.writeBoolean(this.requireCompleteSets);
    }
    
    public static void readPacketData(final PacketBuffer buf, final EntityPlayer player) {
        final int recipeMapSize = buf.func_150792_a();
        final Map<Integer, Integer> recipeMap = new HashMap<Integer, Integer>(recipeMapSize);
        for (int i = 0; i < recipeMapSize; ++i) {
            final int slotIndex = buf.func_150792_a();
            final int recipeItem = buf.func_150792_a();
            recipeMap.put(slotIndex, recipeItem);
        }
        final int craftingSlotsSize = buf.func_150792_a();
        final List<Integer> craftingSlots = new ArrayList<Integer>(craftingSlotsSize);
        for (int j = 0; j < craftingSlotsSize; ++j) {
            final int slotIndex2 = buf.func_150792_a();
            craftingSlots.add(slotIndex2);
        }
        final int inventorySlotsSize = buf.func_150792_a();
        final List<Integer> inventorySlots = new ArrayList<Integer>(inventorySlotsSize);
        for (int k = 0; k < inventorySlotsSize; ++k) {
            final int slotIndex3 = buf.func_150792_a();
            inventorySlots.add(slotIndex3);
        }
        final boolean maxTransfer = buf.readBoolean();
        final boolean requireCompleteSets = buf.readBoolean();
        BasicRecipeTransferHandlerServer.setItems(player, recipeMap, craftingSlots, inventorySlots, maxTransfer, requireCompleteSets);
    }
}
