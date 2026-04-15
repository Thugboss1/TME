// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.FoodStats;
import java.util.Iterator;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.item.ItemFood;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("full_stomach")
public class RitualFullStomach extends Ritual
{
    public static final String FILL_RANGE = "fillRange";
    public static final String CHEST_RANGE = "chest";
    
    public RitualFullStomach() {
        super("ritualFullStomach", 0, 100000, "ritual.bloodmagic.fullStomachRitual");
        this.addBlockRange("fillRange", new AreaDescriptor.Rectangle(new BlockPos(-25, -25, -25), 51));
        this.addBlockRange("chest", new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1));
        this.setMaximumVolumeAndDistanceOfRange("fillRange", 0, 25, 25);
        this.setMaximumVolumeAndDistanceOfRange("chest", 1, 3, 3);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        final BlockPos pos = masterRitualStone.getBlockPos();
        final int maxEffects = currentEssence / this.getRefreshCost();
        int totalEffects = 0;
        final AreaDescriptor chestRange = masterRitualStone.getBlockRange("chest");
        final TileEntity tile = world.func_175625_s((BlockPos)chestRange.getContainedPositions(pos).get(0));
        if (tile == null || !tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) {
            return;
        }
        final IItemHandler inventory = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        int lastSlot = 0;
        final AreaDescriptor fillingRange = masterRitualStone.getBlockRange("fillRange");
        final List<EntityPlayer> playerList = world.func_72872_a((Class)EntityPlayer.class, fillingRange.getAABB(pos));
        for (final EntityPlayer player : playerList) {
            final FoodStats foodStats = player.func_71024_bL();
            final float satLevel = foodStats.func_75115_e();
            for (int i = lastSlot; i < inventory.getSlots(); ++i) {
                final ItemStack stack = inventory.extractItem(i, 1, true);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemFood) {
                    final ItemFood foodItem = (ItemFood)stack.func_77973_b();
                    final int healAmount = foodItem.func_150905_g(stack);
                    final float saturationAmount = foodItem.func_150906_h(stack) * healAmount * 2.0f;
                    if (saturationAmount + satLevel <= 20.0f || satLevel < 5.0f) {
                        foodStats.func_151686_a(foodItem, stack);
                        inventory.extractItem(i, 1, false);
                        ++totalEffects;
                        lastSlot = i;
                        break;
                    }
                }
            }
            if (totalEffects >= maxEffects) {
                masterRitualStone.getOwnerNetwork().causeNausea();
                break;
            }
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost() * totalEffects));
    }
    
    @Override
    public int getRefreshTime() {
        return 20;
    }
    
    @Override
    public int getRefreshCost() {
        return 100;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addParallelRunes(components, 3, 0, EnumRuneType.FIRE);
        this.addCornerRunes(components, 1, 0, EnumRuneType.AIR);
        this.addOffsetRunes(components, 1, 2, 0, EnumRuneType.AIR);
        this.addCornerRunes(components, 4, 0, EnumRuneType.WATER);
        this.addOffsetRunes(components, 4, 3, 0, EnumRuneType.EARTH);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualFullStomach();
    }
}
