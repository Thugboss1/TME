// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.tiles;

import net.minecraft.inventory.Container;
import javax.annotation.Nullable;
import net.minecraft.client.gui.inventory.GuiContainer;
import forestry.core.render.ParticleRender;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.fuels.RainSubstrate;
import forestry.api.fuels.FuelManager;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.inventory.IInventoryAdapter;
import forestry.factory.inventory.InventoryRainmaker;
import forestry.core.tiles.TileMill;

public class TileMillRainmaker extends TileMill
{
    private int duration;
    private boolean reverse;
    
    public TileMillRainmaker() {
        this.speed = 0.01f;
        this.setInternalInventory(new InventoryRainmaker(this));
    }
    
    @Override
    public void openGui(final EntityPlayer player, final ItemStack heldItem) {
        if (!player.field_70170_p.field_72995_K && !heldItem.func_190926_b()) {
            if (FuelManager.rainSubstrate.containsKey(heldItem) && this.charge == 0) {
                final RainSubstrate substrate = FuelManager.rainSubstrate.get(heldItem);
                if (substrate.getItem().func_77969_a(heldItem)) {
                    this.addCharge(substrate);
                    heldItem.func_190918_g(1);
                }
            }
            this.sendNetworkUpdate();
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.charge = nbttagcompound.func_74762_e("Charge");
        this.progress = nbttagcompound.func_74760_g("Progress");
        this.stage = nbttagcompound.func_74762_e("Stage");
        this.duration = nbttagcompound.func_74762_e("Duration");
        this.reverse = nbttagcompound.func_74767_n("Reverse");
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        nbttagcompound.func_74768_a("Charge", this.charge);
        nbttagcompound.func_74776_a("Progress", this.progress);
        nbttagcompound.func_74768_a("Stage", this.stage);
        nbttagcompound.func_74768_a("Duration", this.duration);
        nbttagcompound.func_74757_a("Reverse", this.reverse);
        return nbttagcompound;
    }
    
    public void addCharge(final RainSubstrate substrate) {
        this.charge = 1;
        this.speed = substrate.getSpeed();
        this.duration = substrate.getDuration();
        this.reverse = substrate.isReverse();
        this.sendNetworkUpdate();
    }
    
    public void activate() {
        if (this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.func_174877_v(), SoundEvents.field_187754_de, SoundCategory.WEATHER, 10000.0f, 0.8f + this.field_145850_b.field_73012_v.nextFloat() * 0.2f);
            final float f = this.func_174877_v().func_177958_n() + 0.5f;
            final float f2 = this.func_174877_v().func_177956_o() + 0.0f + this.field_145850_b.field_73012_v.nextFloat() * 6.0f / 16.0f;
            final float f3 = this.func_174877_v().func_177952_p() + 0.5f;
            final float f4 = 0.52f;
            final float f5 = this.field_145850_b.field_73012_v.nextFloat() * 0.6f - 0.3f;
            ParticleRender.addEntityExplodeFX(this.field_145850_b, f - f4, f2, f3 + f5);
            ParticleRender.addEntityExplodeFX(this.field_145850_b, f + f4, f2, f3 + f5);
            ParticleRender.addEntityExplodeFX(this.field_145850_b, f + f5, f2, f3 - f4);
            ParticleRender.addEntityExplodeFX(this.field_145850_b, f + f5, f2, f3 + f4);
        }
        else {
            if (this.reverse) {
                this.field_145850_b.func_72912_H().func_76084_b(false);
            }
            else {
                this.field_145850_b.func_72912_H().func_76084_b(true);
                this.field_145850_b.func_72912_H().func_76080_g(this.duration);
            }
            this.charge = 0;
            this.duration = 0;
            this.reverse = false;
            this.sendNetworkUpdate();
        }
    }
    
    @Nullable
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return null;
    }
    
    @Nullable
    public Container getContainer(final EntityPlayer player, final int data) {
        return null;
    }
}
