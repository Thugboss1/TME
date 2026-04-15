// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraftforge.items.IItemHandler;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IAvatarWieldable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import vazkii.botania.api.item.IAvatarTile;

public class TileAvatar extends TileSimpleInventory implements IAvatarTile, ITickable
{
    private static final int MAX_MANA = 6400;
    private static final String TAG_ENABLED = "enabled";
    private static final String TAG_TICKS_ELAPSED = "ticksElapsed";
    private static final String TAG_MANA = "ticksElapsed";
    boolean enabled;
    int ticksElapsed;
    int mana;
    
    public void func_73660_a() {
        this.enabled = true;
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            final int redstoneSide = this.field_145850_b.func_175651_c(this.field_174879_c.func_177972_a(dir), dir);
            if (redstoneSide > 0) {
                this.enabled = false;
                break;
            }
        }
        final ItemStack stack = this.itemHandler.getStackInSlot(0);
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof IAvatarWieldable) {
            final IAvatarWieldable wieldable = (IAvatarWieldable)stack.func_77973_b();
            wieldable.onAvatarUpdate(this, stack);
        }
        if (this.enabled) {
            ++this.ticksElapsed;
        }
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound par1nbtTagCompound) {
        super.writePacketNBT(par1nbtTagCompound);
        par1nbtTagCompound.func_74757_a("enabled", this.enabled);
        par1nbtTagCompound.func_74768_a("ticksElapsed", this.ticksElapsed);
        par1nbtTagCompound.func_74768_a("ticksElapsed", this.mana);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound par1nbtTagCompound) {
        super.readPacketNBT(par1nbtTagCompound);
        this.enabled = par1nbtTagCompound.func_74767_n("enabled");
        this.ticksElapsed = par1nbtTagCompound.func_74762_e("ticksElapsed");
        this.mana = par1nbtTagCompound.func_74762_e("ticksElapsed");
    }
    
    @Override
    public int getSizeInventory() {
        return 1;
    }
    
    @Override
    protected SimpleItemStackHandler createItemHandler() {
        return new SimpleItemStackHandler(this, false) {
            protected int getStackLimit(final int slot, @Nonnull final ItemStack stack) {
                return 1;
            }
        };
    }
    
    public boolean isFull() {
        return this.mana >= 6400;
    }
    
    public void recieveMana(final int mana) {
        this.mana = Math.min(6400, this.mana + mana);
    }
    
    public boolean canRecieveManaFromBursts() {
        return !this.itemHandler.getStackInSlot(0).func_190926_b();
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    @Override
    public IItemHandler getInventory() {
        return (IItemHandler)this.getItemHandler();
    }
    
    @Override
    public EnumFacing getAvatarFacing() {
        return (EnumFacing)this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.CARDINALS);
    }
    
    @Override
    public int getElapsedFunctionalTicks() {
        return this.ticksElapsed;
    }
    
    @Override
    public boolean isEnabled() {
        return this.enabled;
    }
}
