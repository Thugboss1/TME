// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import javax.annotation.Nonnull;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.api.brew.Brew;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.Botania;
import java.awt.Color;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.init.MobEffects;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.item.brew.ItemIncenseStick;
import net.minecraft.util.ITickable;

public class TileIncensePlate extends TileSimpleInventory implements ITickable
{
    private static final String TAG_TIME_LEFT = "timeLeft";
    private static final String TAG_BURNING = "burning";
    private static final int RANGE = 32;
    public int timeLeft;
    public boolean burning;
    public int comparatorOutput;
    
    public TileIncensePlate() {
        this.timeLeft = 0;
        this.burning = false;
        this.comparatorOutput = 0;
    }
    
    public void func_73660_a() {
        final ItemStack stack = this.itemHandler.getStackInSlot(0);
        if (!stack.func_190926_b() && this.burning) {
            final Brew brew = ((ItemIncenseStick)ModItems.incenseStick).getBrew(stack);
            final PotionEffect effect = brew.getPotionEffects(stack).get(0);
            if (this.timeLeft > 0) {
                --this.timeLeft;
                if (!this.field_145850_b.field_72995_K) {
                    final List<EntityPlayer> players = this.field_145850_b.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(this.field_174879_c.func_177958_n() + 0.5 - 32.0, this.field_174879_c.func_177956_o() + 0.5 - 32.0, this.field_174879_c.func_177952_p() + 0.5 - 32.0, this.field_174879_c.func_177958_n() + 0.5 + 32.0, this.field_174879_c.func_177956_o() + 0.5 + 32.0, this.field_174879_c.func_177952_p() + 0.5 + 32.0));
                    for (final EntityPlayer player : players) {
                        final PotionEffect currentEffect = player.func_70660_b(effect.func_188419_a());
                        final boolean nightVision = effect.func_188419_a() == MobEffects.field_76439_r;
                        if (currentEffect == null || currentEffect.func_76459_b() < (nightVision ? 205 : 3)) {
                            final PotionEffect applyEffect = new PotionEffect(effect.func_188419_a(), nightVision ? 285 : 80, effect.func_76458_c(), true, true);
                            player.func_70690_d(applyEffect);
                        }
                    }
                    if (this.field_145850_b.field_73012_v.nextInt(20) == 0) {
                        this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundEvents.field_187643_bs, SoundCategory.BLOCKS, 0.1f, 1.0f);
                    }
                }
                else {
                    final double x = this.field_174879_c.func_177958_n() + 0.5;
                    final double y = this.field_174879_c.func_177956_o() + 0.5;
                    final double z = this.field_174879_c.func_177952_p() + 0.5;
                    final Color color = new Color(brew.getColor(stack));
                    final float r = color.getRed() / 255.0f;
                    final float g = color.getGreen() / 255.0f;
                    final float b = color.getBlue() / 255.0f;
                    Botania.proxy.wispFX(x - (Math.random() - 0.5) * 0.2, y - (Math.random() - 0.5) * 0.2, z - (Math.random() - 0.5) * 0.2, r, g, b, 0.05f + (float)Math.random() * 0.02f, 0.005f - (float)Math.random() * 0.01f, 0.01f + (float)Math.random() * 0.005f, 0.005f - (float)Math.random() * 0.01f);
                    Botania.proxy.wispFX(x - (Math.random() - 0.5) * 0.2, y - (Math.random() - 0.5) * 0.2, z - (Math.random() - 0.5) * 0.2, 0.2f, 0.2f, 0.2f, 0.05f + (float)Math.random() * 0.02f, 0.005f - (float)Math.random() * 0.01f, 0.01f + (float)Math.random() * 0.001f, 0.005f - (float)Math.random() * 0.01f);
                }
            }
            else {
                this.itemHandler.setStackInSlot(0, ItemStack.field_190927_a);
                this.burning = false;
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this);
            }
        }
        else {
            this.timeLeft = 0;
        }
        int newComparator = 0;
        if (!stack.func_190926_b()) {
            newComparator = 1;
        }
        if (this.burning) {
            newComparator = 2;
        }
        if (this.comparatorOutput != newComparator) {
            this.comparatorOutput = newComparator;
            this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
        }
    }
    
    public void ignite() {
        final ItemStack stack = this.itemHandler.getStackInSlot(0);
        if (stack.func_190926_b() || this.burning) {
            return;
        }
        this.burning = true;
        final Brew brew = ((ItemIncenseStick)ModItems.incenseStick).getBrew(stack);
        this.timeLeft = brew.getPotionEffects(stack).get(0).func_76459_b() * 60;
    }
    
    @Override
    public int getSizeInventory() {
        return 1;
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound par1nbtTagCompound) {
        super.writePacketNBT(par1nbtTagCompound);
        par1nbtTagCompound.func_74768_a("timeLeft", this.timeLeft);
        par1nbtTagCompound.func_74757_a("burning", this.burning);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound par1nbtTagCompound) {
        super.readPacketNBT(par1nbtTagCompound);
        this.timeLeft = par1nbtTagCompound.func_74762_e("timeLeft");
        this.burning = par1nbtTagCompound.func_74767_n("burning");
    }
    
    public boolean acceptsItem(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() == ModItems.incenseStick && ((ItemIncenseStick)ModItems.incenseStick).getBrew(stack) != BotaniaAPI.fallbackBrew;
    }
    
    @Override
    protected SimpleItemStackHandler createItemHandler() {
        return new SimpleItemStackHandler(this, true) {
            @Nonnull
            @Override
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                if (TileIncensePlate.this.acceptsItem(stack)) {
                    return super.insertItem(slot, stack, simulate);
                }
                return stack;
            }
            
            @Nonnull
            @Override
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                return ItemStack.field_190927_a;
            }
        };
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        if (!this.field_145850_b.field_72995_K) {
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this);
        }
    }
}
