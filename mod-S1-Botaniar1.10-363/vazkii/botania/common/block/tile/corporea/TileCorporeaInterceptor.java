// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.corporea;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItemFrame;
import java.util.ArrayList;
import vazkii.botania.api.corporea.CorporeaHelper;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.api.corporea.InvWithLocation;
import net.minecraft.item.ItemStack;
import java.util.List;
import vazkii.botania.api.corporea.ICorporeaSpark;
import vazkii.botania.api.corporea.ICorporeaInterceptor;

public class TileCorporeaInterceptor extends TileCorporeaBase implements ICorporeaInterceptor
{
    @Override
    public void interceptRequest(final Object request, final int count, final ICorporeaSpark spark, final ICorporeaSpark source, final List<ItemStack> stacks, final List<InvWithLocation> inventories, final boolean doit) {
    }
    
    @Override
    public void interceptRequestLast(final Object request, final int count, final ICorporeaSpark spark, final ICorporeaSpark source, final List<ItemStack> stacks, final List<InvWithLocation> inventories, final boolean doit) {
        final List<ItemStack> filter = this.getFilter();
        for (final ItemStack stack : filter) {
            if (this.requestMatches(request, stack)) {
                int missing = count;
                for (final ItemStack stack_ : stacks) {
                    missing -= stack_.func_190916_E();
                }
                if (missing > 0 && !(boolean)this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.POWERED)) {
                    this.field_145850_b.func_180501_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.func_174877_v()).func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)true), 3);
                    this.field_145850_b.func_175684_a(this.func_174877_v(), this.func_145838_q(), 2);
                    final TileEntity requestor = source.getSparkInventory().world.func_175625_s(source.getSparkInventory().pos);
                    for (final EnumFacing dir : EnumFacing.field_176754_o) {
                        final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(dir));
                        if (tile != null && tile instanceof TileCorporeaRetainer) {
                            ((TileCorporeaRetainer)tile).setPendingRequest(requestor.func_174877_v(), request, count);
                        }
                    }
                    return;
                }
                continue;
            }
        }
    }
    
    public boolean requestMatches(final Object request, final ItemStack filter) {
        if (filter.func_190926_b()) {
            return false;
        }
        if (request instanceof ItemStack) {
            final ItemStack stack = (ItemStack)request;
            return !stack.func_190926_b() && stack.func_77969_a(filter) && ItemStack.func_77970_a(filter, stack);
        }
        final String name = (String)request;
        return CorporeaHelper.stacksMatch(filter, name);
    }
    
    public List<ItemStack> getFilter() {
        final List<ItemStack> filter = new ArrayList<ItemStack>();
        for (final EnumFacing dir : EnumFacing.field_176754_o) {
            final List<EntityItemFrame> frames = this.field_145850_b.func_72872_a((Class)EntityItemFrame.class, new AxisAlignedBB(this.field_174879_c.func_177972_a(dir), this.field_174879_c.func_177972_a(dir).func_177982_a(1, 1, 1)));
            for (final EntityItemFrame frame : frames) {
                final EnumFacing orientation = frame.field_174860_b;
                if (orientation == dir) {
                    filter.add(frame.func_82335_i());
                }
            }
        }
        return filter;
    }
}
