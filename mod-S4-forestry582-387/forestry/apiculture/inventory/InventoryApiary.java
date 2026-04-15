// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.inventory;

import forestry.api.apiculture.IBee;
import forestry.api.apiculture.IBeekeepingMode;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IBeeHousing;
import net.minecraft.item.Item;
import java.util.ArrayList;
import net.minecraft.util.Tuple;
import java.util.Collection;
import forestry.api.apiculture.IHiveFrame;
import forestry.core.utils.SlotUtil;
import net.minecraft.item.ItemStack;
import forestry.apiculture.InventoryBeeHousing;

public class InventoryApiary extends InventoryBeeHousing implements IApiaryInventory
{
    public static final int SLOT_FRAMES_1 = 9;
    public static final int SLOT_FRAMES_COUNT = 3;
    
    public InventoryApiary() {
        super(12);
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (SlotUtil.isSlotInRange(slotIndex, 9, 3)) {
            return itemStack.func_77973_b() instanceof IHiveFrame && this.func_70301_a(slotIndex).func_190926_b();
        }
        return super.canSlotAccept(slotIndex, itemStack);
    }
    
    @Override
    public boolean func_94041_b(final int slotIndex, final ItemStack itemStack) {
        return !SlotUtil.isSlotInRange(slotIndex, 9, 3) && super.func_94041_b(slotIndex, itemStack);
    }
    
    public Collection<Tuple<IHiveFrame, ItemStack>> getFrames() {
        final Collection<Tuple<IHiveFrame, ItemStack>> hiveFrames = new ArrayList<Tuple<IHiveFrame, ItemStack>>(3);
        for (int i = 9; i < 12; ++i) {
            final ItemStack stackInSlot = this.func_70301_a(i);
            final Item itemInSlot = stackInSlot.func_77973_b();
            if (itemInSlot instanceof IHiveFrame) {
                final IHiveFrame frame = (IHiveFrame)itemInSlot;
                hiveFrames.add((Tuple<IHiveFrame, ItemStack>)new Tuple((Object)frame, (Object)stackInSlot.func_77946_l()));
            }
        }
        return hiveFrames;
    }
    
    @Override
    public void wearOutFrames(final IBeeHousing beeHousing, final int amount) {
        final IBeekeepingMode beekeepingMode = BeeManager.beeRoot.getBeekeepingMode(beeHousing.getWorldObj());
        final int wear = Math.round(amount * beekeepingMode.getWearModifier());
        for (int i = 9; i < 12; ++i) {
            final ItemStack hiveFrameStack = this.func_70301_a(i);
            final Item hiveFrameItem = hiveFrameStack.func_77973_b();
            if (hiveFrameItem instanceof IHiveFrame) {
                final IHiveFrame hiveFrame = (IHiveFrame)hiveFrameItem;
                final ItemStack queenStack = this.getQueen();
                final IBee queen = BeeManager.beeRoot.getMember(queenStack);
                if (queen != null) {
                    final ItemStack usedFrame = hiveFrame.frameUsed(beeHousing, hiveFrameStack, queen, wear);
                    this.func_70299_a(i, usedFrame);
                }
            }
        }
    }
}
