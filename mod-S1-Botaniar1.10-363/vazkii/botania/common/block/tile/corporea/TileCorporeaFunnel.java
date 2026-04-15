// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.corporea;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.core.helper.InventoryHelper;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.items.ItemHandlerHelper;
import vazkii.botania.api.corporea.CorporeaHelper;
import java.util.Iterator;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import java.util.List;
import vazkii.botania.api.corporea.ICorporeaSpark;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.corporea.ICorporeaRequestor;

public class TileCorporeaFunnel extends TileCorporeaBase implements ICorporeaRequestor
{
    public void doRequest() {
        final ICorporeaSpark spark = this.getSpark();
        if (spark != null && spark.getMaster() != null) {
            final List<ItemStack> filter = this.getFilter();
            if (!filter.isEmpty()) {
                final ItemStack stack = filter.get(this.field_145850_b.field_73012_v.nextInt(filter.size()));
                if (!stack.func_190926_b()) {
                    this.doCorporeaRequest(stack, stack.func_190916_E(), spark);
                }
            }
        }
    }
    
    public List<ItemStack> getFilter() {
        final List<ItemStack> filter = new ArrayList<ItemStack>();
        final int[] rotationToStackSize = { 1, 2, 4, 8, 16, 32, 48, 64 };
        for (final EnumFacing dir : EnumFacing.field_176754_o) {
            final List<EntityItemFrame> frames = this.field_145850_b.func_72872_a((Class)EntityItemFrame.class, new AxisAlignedBB(this.field_174879_c.func_177972_a(dir), this.field_174879_c.func_177972_a(dir).func_177982_a(1, 1, 1)));
            for (final EntityItemFrame frame : frames) {
                final EnumFacing orientation = frame.field_174860_b;
                if (orientation == dir) {
                    final ItemStack stack = frame.func_82335_i();
                    if (stack.func_190926_b()) {
                        continue;
                    }
                    final ItemStack copy = stack.func_77946_l();
                    copy.func_190920_e(rotationToStackSize[frame.func_82333_j()]);
                    filter.add(copy);
                }
            }
        }
        return filter;
    }
    
    @Override
    public void doCorporeaRequest(final Object request, final int count, final ICorporeaSpark spark) {
        if (!(request instanceof ItemStack)) {
            return;
        }
        final IItemHandler inv = this.getInv();
        final List<ItemStack> stacks = CorporeaHelper.requestItem(request, count, spark, true, true);
        spark.onItemsRequested(stacks);
        for (final ItemStack reqStack : stacks) {
            if (inv != null && ItemHandlerHelper.insertItemStacked(inv, reqStack, true).func_190926_b()) {
                ItemHandlerHelper.insertItemStacked(inv, reqStack, false);
            }
            else {
                final EntityItem item = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.5, this.field_174879_c.func_177952_p() + 0.5, reqStack);
                this.field_145850_b.func_72838_d((Entity)item);
            }
        }
    }
    
    private IItemHandler getInv() {
        TileEntity te = this.field_145850_b.func_175625_s(this.field_174879_c.func_177977_b());
        IItemHandler ret = InventoryHelper.getInventory(this.field_145850_b, this.field_174879_c.func_177977_b(), EnumFacing.UP);
        if (ret == null) {
            ret = InventoryHelper.getInventory(this.field_145850_b, this.field_174879_c.func_177977_b(), null);
        }
        if (ret != null && !(te instanceof TileCorporeaFunnel)) {
            return ret;
        }
        te = this.field_145850_b.func_175625_s(this.field_174879_c.func_177979_c(2));
        ret = InventoryHelper.getInventory(this.field_145850_b, this.field_174879_c.func_177979_c(2), EnumFacing.UP);
        if (ret == null) {
            ret = InventoryHelper.getInventory(this.field_145850_b, this.field_174879_c.func_177979_c(2), null);
        }
        if (ret != null && !(te instanceof TileCorporeaFunnel)) {
            return ret;
        }
        return null;
    }
}
