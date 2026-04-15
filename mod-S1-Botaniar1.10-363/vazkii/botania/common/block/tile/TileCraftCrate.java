// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.NetworkManager;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import java.util.Iterator;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import vazkii.botania.common.item.ModItems;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class TileCraftCrate extends TileOpenCrate
{
    public static final boolean[][] PATTERNS;
    private static final String TAG_PATTERN = "pattern";
    public int pattern;
    private int signal;
    
    public TileCraftCrate() {
        this.pattern = -1;
        this.signal = 0;
    }
    
    @Override
    public int getSizeInventory() {
        return 10;
    }
    
    @Override
    protected SimpleItemStackHandler createItemHandler() {
        return new SimpleItemStackHandler(this, true) {
            protected int getStackLimit(final int slot, @Nonnull final ItemStack stack) {
                return 1;
            }
            
            @Nonnull
            @Override
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                if (slot != 9 && !TileCraftCrate.this.isLocked(slot)) {
                    return super.insertItem(slot, stack, simulate);
                }
                return stack;
            }
        };
    }
    
    public boolean isLocked(final int slot) {
        return this.pattern != -1 && !TileCraftCrate.PATTERNS[this.pattern][slot];
    }
    
    @Override
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.canEject() && this.isFull() && this.craft(true)) {
            this.ejectAll();
        }
        int newSignal;
        for (newSignal = 0; newSignal < 9 && (this.isLocked(newSignal) || !this.itemHandler.getStackInSlot(newSignal).func_190926_b()); ++newSignal) {}
        if (newSignal != this.signal) {
            this.signal = newSignal;
            this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
        }
    }
    
    private boolean craft(final boolean fullCheck) {
        if (fullCheck && !this.isFull()) {
            return false;
        }
        final InventoryCrafting craft = new InventoryCrafting((Container)new Container() {
            public boolean func_75145_c(@Nonnull final EntityPlayer player) {
                return false;
            }
        }, 3, 3);
        for (int i = 0; i < craft.func_70302_i_(); ++i) {
            final ItemStack stack = this.itemHandler.getStackInSlot(i);
            if (!stack.func_190926_b() && !this.isLocked(i)) {
                if (stack.func_77973_b() != ModItems.manaResource || stack.func_77952_i() != 11) {
                    craft.func_70299_a(i, stack);
                }
            }
        }
        for (final IRecipe recipe : ForgeRegistries.RECIPES) {
            if (recipe.func_77569_a(craft, this.field_145850_b)) {
                this.itemHandler.setStackInSlot(9, recipe.func_77572_b(craft));
                final List<ItemStack> remainders = (List<ItemStack>)recipe.func_179532_b(craft);
                for (int j = 0; j < craft.func_70302_i_(); ++j) {
                    final ItemStack s = remainders.get(j);
                    if (this.itemHandler.getStackInSlot(j).func_190926_b() || this.itemHandler.getStackInSlot(j).func_77973_b() != ModItems.manaResource || this.itemHandler.getStackInSlot(j).func_77952_i() != 11) {
                        this.itemHandler.setStackInSlot(j, s);
                    }
                }
                return true;
            }
        }
        return false;
    }
    
    boolean isFull() {
        for (int i = 0; i < 9; ++i) {
            if (!this.isLocked(i) && this.itemHandler.getStackInSlot(i).func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    private void ejectAll() {
        for (int i = 0; i < this.getSizeInventory(); ++i) {
            final ItemStack stack = this.itemHandler.getStackInSlot(i);
            if (!stack.func_190926_b()) {
                this.eject(stack, false);
            }
            this.itemHandler.setStackInSlot(i, ItemStack.field_190927_a);
        }
        this.func_70296_d();
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound par1nbtTagCompound) {
        super.writePacketNBT(par1nbtTagCompound);
        par1nbtTagCompound.func_74768_a("pattern", this.pattern);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound par1nbtTagCompound) {
        super.readPacketNBT(par1nbtTagCompound);
        this.pattern = par1nbtTagCompound.func_74762_e("pattern");
    }
    
    @Override
    public boolean onWanded(final World world, final EntityPlayer player, final ItemStack stack) {
        if (!world.field_72995_K && this.canEject()) {
            this.craft(false);
            this.ejectAll();
        }
        return true;
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this);
    }
    
    @Override
    public int getSignal() {
        return this.signal;
    }
    
    public void onDataPacket(final NetworkManager manager, final SPacketUpdateTileEntity packet) {
        final int lastPattern = this.pattern;
        super.onDataPacket(manager, packet);
        if (this.pattern != lastPattern) {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }
    
    static {
        PATTERNS = new boolean[][] { { true, false, false, false, false, false, false, false, false }, { true, true, false, true, true, false, false, false, false }, { true, false, false, true, false, false, false, false, false }, { true, true, false, false, false, false, false, false, false }, { true, false, false, true, false, false, true, false, false }, { true, true, true, false, false, false, false, false, false }, { true, true, false, true, true, false, true, true, false }, { true, true, true, true, true, true, false, false, false }, { true, true, true, true, false, true, true, true, true } };
    }
}
