// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import net.minecraft.block.Block;
import forestry.apiculture.blocks.BlockApiculture;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import forestry.apiculture.items.ItemBeeGE;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.apiculture.tiles.TileBeeHouse;
import forestry.api.apiculture.EnumBeeType;
import net.minecraft.entity.EntityCreature;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.ai.EntityAIMoveToBlock;

public class ApiaristAI extends EntityAIMoveToBlock
{
    private final EntityVillager villager;
    private boolean hasDrone;
    private boolean hasPrincess;
    private final InventoryBasic villagerInventory;
    private static final int SLOT_PRODUCT_1 = 2;
    private static final int SLOT_PRODUCT_COUNT = 7;
    private static final int SLOT_QUEEN = 0;
    private static final int SLOT_DRONE = 1;
    
    public ApiaristAI(final EntityVillager villager, final double speed) {
        super((EntityCreature)villager, speed, 16);
        this.villager = villager;
        this.villagerInventory = villager.func_175551_co();
    }
    
    public boolean func_75250_a() {
        if (this.field_179496_a <= 0) {
            this.hasDrone = this.hasBeeType(EnumBeeType.DRONE);
            this.hasPrincess = this.hasBeeType(EnumBeeType.PRINCESS);
        }
        return super.func_75250_a();
    }
    
    public void func_75246_d() {
        super.func_75246_d();
        final BlockPos housePos = this.field_179494_b.func_177978_c().func_177984_a();
        this.villager.func_70671_ap().func_75650_a(housePos.func_177958_n() + 0.5, (double)housePos.func_177956_o(), housePos.func_177952_p() + 0.5, 10.0f, (float)this.villager.func_70646_bf());
        if (this.func_179487_f()) {
            final World world = this.villager.field_70170_p;
            final TileBeeHouse beeHouse = (TileBeeHouse)TileUtil.getTile((IBlockAccess)world, housePos);
            if (beeHouse == null) {
                return;
            }
            final InventoryBeeHousing inventory = (InventoryBeeHousing)beeHouse.getBeeInventory();
            for (final ItemStack stack : InventoryUtil.getStacks((IInventory)inventory, 2, 7)) {
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemBeeGE) {
                    final EnumBeeType type = ((ItemBeeGE)stack.func_77973_b()).getType();
                    if (inventory.func_70301_a(0).func_190926_b() && type == EnumBeeType.PRINCESS) {
                        inventory.setQueen(stack.func_77946_l());
                        stack.func_190920_e(0);
                    }
                    else {
                        if (type != EnumBeeType.DRONE) {
                            continue;
                        }
                        stack.func_190918_g(InventoryUtil.addStack((IInventory)inventory, stack, 1, 1, true));
                    }
                }
            }
            if (inventory.func_70301_a(1).func_190926_b() || inventory.func_70301_a(0).func_190926_b()) {
                boolean princessAdded = false;
                boolean droneAdded = false;
                for (final ItemStack stack2 : InventoryUtil.getStacks((IInventory)this.villagerInventory)) {
                    if (princessAdded && droneAdded) {
                        break;
                    }
                    if (stack2.func_190926_b() || !(stack2.func_77973_b() instanceof ItemBeeGE)) {
                        continue;
                    }
                    final EnumBeeType type2 = ((ItemBeeGE)stack2.func_77973_b()).getType();
                    if (type2 == EnumBeeType.DRONE && inventory.func_70301_a(1).func_190926_b()) {
                        InventoryUtil.addStack((IInventory)inventory, stack2, 1, 1, true);
                        droneAdded = true;
                    }
                    else {
                        if (type2 != EnumBeeType.PRINCESS || !inventory.func_70301_a(0).func_190926_b()) {
                            continue;
                        }
                        InventoryUtil.addStack((IInventory)inventory, stack2, 0, 1, true);
                        princessAdded = true;
                    }
                }
            }
            for (final ItemStack stack : InventoryUtil.getStacks((IInventory)inventory, 2, 7)) {
                if (stack.func_77973_b() instanceof ItemBeeGE) {
                    InventoryUtil.addStack((IInventory)this.villagerInventory, stack, true);
                }
            }
        }
        this.field_179496_a = 20;
    }
    
    public boolean hasBeeType(final EnumBeeType type) {
        if (this.villagerInventory.func_191420_l()) {
            return false;
        }
        for (final ItemStack stack : InventoryUtil.getStacks((IInventory)this.villagerInventory)) {
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemBeeGE && ((ItemBeeGE)stack.func_77973_b()).getType() == type) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean func_179488_a(final World world, BlockPos pos) {
        pos = pos.func_177978_c().func_177984_a();
        final Block block = world.func_180495_p(pos).func_177230_c();
        if (!(block instanceof BlockApiculture) || !(TileUtil.getTile((IBlockAccess)world, pos) instanceof TileBeeHouse)) {
            return false;
        }
        final TileBeeHouse beeHouse = (TileBeeHouse)TileUtil.getTile((IBlockAccess)world, pos);
        final InventoryBeeHousing inventory = (InventoryBeeHousing)beeHouse.getBeeInventory();
        if (inventory.func_191420_l()) {
            return false;
        }
        if (!inventory.func_70301_a(0).func_190926_b()) {
            final EnumBeeType type = ((ItemBeeGE)inventory.func_70301_a(0).func_77973_b()).getType();
            if (type == EnumBeeType.QUEEN) {
                return false;
            }
            if (type == EnumBeeType.PRINCESS && !inventory.func_70301_a(1).func_190926_b() && !this.hasDrone) {
                return false;
            }
        }
        boolean foundPrincess = this.hasPrincess;
        boolean foundDrone = this.hasDrone;
        if (foundDrone && foundPrincess) {
            return true;
        }
        for (final ItemStack stack : InventoryUtil.getStacks((IInventory)inventory, 2, 7)) {
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemBeeGE) {
                final EnumBeeType type2 = ((ItemBeeGE)stack.func_77973_b()).getType();
                if (type2 == EnumBeeType.PRINCESS) {
                    foundPrincess = true;
                }
                if (type2 == EnumBeeType.DRONE) {
                    foundDrone = true;
                }
                if (foundDrone && foundPrincess) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
}
