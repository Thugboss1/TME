// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.mana;

import net.minecraft.block.state.IBlockState;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import javax.annotation.Nonnull;
import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.ITinyPlanetExcempt;
import vazkii.botania.api.mana.ILens;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.common.block.tile.TileSimpleInventory;

public class TilePrism extends TileSimpleInventory
{
    public void onBurstCollision(final IManaBurst burst) {
        final ItemStack lens = this.itemHandler.getStackInSlot(0);
        final boolean active = !(boolean)this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.POWERED);
        final boolean valid = !lens.func_190926_b() && lens.func_77973_b() instanceof ILens && (!(lens.func_77973_b() instanceof ITinyPlanetExcempt) || ((ITinyPlanetExcempt)lens.func_77973_b()).shouldPull(lens));
        if (active) {
            burst.setSourceLens(valid ? lens.func_77946_l() : ItemStack.field_190927_a);
            burst.setColor(16777215);
            burst.setGravity(0.0f);
            if (valid) {
                final Entity burstEntity = (Entity)burst;
                final BurstProperties properties = new BurstProperties(burst.getStartingMana(), burst.getMinManaLoss(), burst.getManaLossPerTick(), burst.getGravity(), 1.0f, burst.getColor());
                ((ILens)lens.func_77973_b()).apply(lens, properties);
                burst.setColor(properties.color);
                burst.setStartingMana(properties.maxMana);
                burst.setMinManaLoss(properties.ticksBeforeManaLoss);
                burst.setManaLossPerTick(properties.manaLossPerTick);
                burst.setGravity(properties.gravity);
                burst.setMotion(burstEntity.field_70159_w * properties.motionModifier, burstEntity.field_70181_x * properties.motionModifier, burstEntity.field_70179_y * properties.motionModifier);
            }
        }
    }
    
    @Override
    public int getSizeInventory() {
        return 1;
    }
    
    @Override
    protected SimpleItemStackHandler createItemHandler() {
        return new SimpleItemStackHandler(this, true) {
            @Nonnull
            @Override
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ILens) {
                    return super.insertItem(slot, stack, simulate);
                }
                return stack;
            }
        };
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this);
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            final boolean hasLens = !this.itemHandler.getStackInSlot(0).func_190926_b();
            if (state.func_177230_c() != ModBlocks.prism || (boolean)state.func_177229_b((IProperty)BotaniaStateProps.HAS_LENS) != hasLens) {
                final IBlockState base = (state.func_177230_c() == ModBlocks.prism) ? state : ModBlocks.prism.func_176223_P();
                this.field_145850_b.func_175656_a(this.field_174879_c, base.func_177226_a((IProperty)BotaniaStateProps.HAS_LENS, (Comparable)hasLens));
            }
        }
    }
}
