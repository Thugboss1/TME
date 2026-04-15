// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.grindstone;

import java.util.List;
import java.util.ArrayList;
import appeng.util.InventoryAdaptor;
import appeng.util.inv.AdaptorItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.wrapper.RangedWrapper;
import appeng.api.features.IGrinderRecipe;
import appeng.api.AEApi;
import appeng.util.Platform;
import net.minecraft.item.ItemStack;
import appeng.util.inv.InvOperation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.util.inv.WrapperFilteredItemHandler;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraftforge.items.IItemHandler;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.api.implementations.tiles.ICrankable;
import appeng.tile.AEBaseInvTile;

public class TileGrinder extends AEBaseInvTile implements ICrankable
{
    private final AppEngInternalInventory inv;
    private final IItemHandler invExt;
    private int points;
    
    public TileGrinder() {
        this.inv = new AppEngInternalInventory(this, 7);
        this.invExt = (IItemHandler)new WrapperFilteredItemHandler((IItemHandler)this.inv, new GrinderFilter());
    }
    
    @Override
    public void setOrientation(final EnumFacing inForward, final EnumFacing inUp) {
        super.setOrientation(inForward, inUp);
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        this.func_145838_q().func_189540_a(state, this.field_145850_b, this.field_174879_c, state.func_177230_c(), this.field_174879_c);
    }
    
    @Override
    public IItemHandler getInternalInventory() {
        return (IItemHandler)this.inv;
    }
    
    @Override
    protected IItemHandler getItemHandlerForSide(final EnumFacing side) {
        return this.invExt;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
    }
    
    @Override
    public boolean canTurn() {
        if (Platform.isClient()) {
            return false;
        }
        if (this.inv.getStackInSlot(6).func_190926_b()) {
            for (int x = 0; x < 3; ++x) {
                ItemStack item = this.inv.getStackInSlot(x);
                if (!item.func_190926_b()) {
                    final IGrinderRecipe r = AEApi.instance().registries().grinder().getRecipeForInput(item);
                    if (r != null && item.func_190916_E() >= r.getInput().func_190916_E()) {
                        final ItemStack ais = item.func_77946_l();
                        ais.func_190920_e(r.getInput().func_190916_E());
                        item.func_190918_g(r.getInput().func_190916_E());
                        if (item.func_190916_E() <= 0) {
                            item = ItemStack.field_190927_a;
                        }
                        this.inv.setStackInSlot(x, item);
                        this.inv.setStackInSlot(6, ais);
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }
    
    @Override
    public void applyTurn() {
        if (Platform.isClient()) {
            return;
        }
        ++this.points;
        final ItemStack processing = this.inv.getStackInSlot(6);
        final IGrinderRecipe r = AEApi.instance().registries().grinder().getRecipeForInput(processing);
        if (r != null) {
            if (r.getRequiredTurns() > this.points) {
                return;
            }
            this.points = 0;
            final InventoryAdaptor sia = new AdaptorItemHandler((IItemHandler)new RangedWrapper((IItemHandlerModifiable)this.inv, 3, 6));
            this.addItem(sia, r.getOutput());
            r.getOptionalOutput().ifPresent(itemStack -> {
                final float chance = Platform.getRandomInt() % 2000 / 2000.0f;
                if (chance <= r.getOptionalChance()) {
                    this.addItem(sia, itemStack);
                }
                return;
            });
            r.getSecondOptionalOutput().ifPresent(itemStack -> {
                final float chance2 = Platform.getRandomInt() % 2000 / 2000.0f;
                if (chance2 <= r.getSecondOptionalChance()) {
                    this.addItem(sia, itemStack);
                }
                return;
            });
            this.inv.setStackInSlot(6, ItemStack.field_190927_a);
        }
    }
    
    private void addItem(final InventoryAdaptor sia, final ItemStack output) {
        if (output.func_190926_b()) {
            return;
        }
        final ItemStack notAdded = sia.addItems(output);
        if (!notAdded.func_190926_b()) {
            final List<ItemStack> out = new ArrayList<ItemStack>();
            out.add(notAdded);
            Platform.spawnDrops(this.field_145850_b, this.field_174879_c.func_177972_a(this.getForward()), out);
        }
    }
    
    @Override
    public boolean canCrankAttach(final EnumFacing directionToCrank) {
        return this.getUp() == directionToCrank;
    }
    
    private class GrinderFilter implements IAEItemFilter
    {
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slotIndex, final int amount) {
            return slotIndex >= 3 && slotIndex <= 5;
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slotIndex, final ItemStack stack) {
            return AEApi.instance().registries().grinder().getRecipeForInput(stack) != null && slotIndex >= 0 && slotIndex <= 2;
        }
    }
}
