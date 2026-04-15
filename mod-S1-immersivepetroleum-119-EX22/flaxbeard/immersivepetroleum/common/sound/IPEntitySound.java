// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.sound;

import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.items.ItemEarmuffs;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.inventory.EntityEquipmentSlot;
import blusunrize.immersiveengineering.client.ClientUtils;
import javax.annotation.Nullable;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.audio.ISound;
import net.minecraft.util.SoundCategory;
import net.minecraft.client.audio.SoundEventAccessor;
import net.minecraft.client.audio.Sound;
import net.minecraft.client.audio.ITickableSound;

public class IPEntitySound implements ITickableSound
{
    protected Sound sound;
    private SoundEventAccessor soundEvent;
    private SoundCategory category;
    public ISound.AttenuationType attenuation;
    public final ResourceLocation resource;
    public float volume;
    public float pitch;
    public Entity entity;
    public boolean canRepeat;
    public int repeatDelay;
    public float volumeAjustment;
    public boolean donePlaying;
    
    public IPEntitySound(final SoundEvent event, final float volume, final float pitch, final boolean repeat, final int repeatDelay, final Entity e, final ISound.AttenuationType attenuation, final SoundCategory category) {
        this(event.func_187503_a(), volume, pitch, repeat, repeatDelay, e, attenuation, category);
    }
    
    public IPEntitySound(final ResourceLocation sound, final float volume, final float pitch, final boolean repeat, final int repeatDelay, final Entity e, final ISound.AttenuationType attenuation, final SoundCategory category) {
        this.volumeAjustment = 1.0f;
        this.donePlaying = false;
        this.attenuation = attenuation;
        this.resource = sound;
        this.volume = volume;
        this.pitch = pitch;
        this.entity = e;
        this.canRepeat = repeat;
        this.repeatDelay = repeatDelay;
        this.category = category;
    }
    
    public ISound.AttenuationType func_147656_j() {
        return this.attenuation;
    }
    
    public ResourceLocation func_147650_b() {
        return this.resource;
    }
    
    @Nullable
    public SoundEventAccessor func_184366_a(final SoundHandler handler) {
        this.soundEvent = handler.func_184398_a(this.resource);
        if (this.soundEvent == null) {
            this.sound = SoundHandler.field_147700_a;
        }
        else {
            this.sound = this.soundEvent.func_148720_g();
        }
        return this.soundEvent;
    }
    
    public Sound func_184364_b() {
        return this.sound;
    }
    
    public SoundCategory func_184365_d() {
        return this.category;
    }
    
    public float func_147653_e() {
        return this.volume * this.volumeAjustment;
    }
    
    public float func_147655_f() {
        return this.pitch;
    }
    
    public float func_147649_g() {
        return (float)this.entity.field_70165_t;
    }
    
    public float func_147654_h() {
        return (float)this.entity.field_70163_u;
    }
    
    public float func_147651_i() {
        return (float)this.entity.field_70161_v;
    }
    
    public boolean func_147657_c() {
        return this.canRepeat;
    }
    
    public int func_147652_d() {
        return this.repeatDelay;
    }
    
    public void evaluateVolume() {
        this.volumeAjustment = 1.0f;
        if (ClientUtils.mc().field_71439_g != null && ClientUtils.mc().field_71439_g.func_184582_a(EntityEquipmentSlot.HEAD) != null) {
            ItemStack stack = ClientUtils.mc().field_71439_g.func_184582_a(EntityEquipmentSlot.HEAD);
            if (ItemNBTHelper.hasKey(stack, "IE:Earmuffs")) {
                stack = ItemNBTHelper.getItemStack(stack, "IE:Earmuffs");
            }
            if (stack != null && IEContent.itemEarmuffs.equals(stack.func_77973_b())) {
                this.volumeAjustment = ItemEarmuffs.getVolumeMod(stack);
            }
        }
        if (this.volumeAjustment > 0.1f) {
            for (int dx = (int)Math.floor(this.entity.field_70165_t - 8.0) >> 4; dx <= (int)Math.floor(this.entity.field_70165_t + 8.0) >> 4; ++dx) {
                for (int dz = (int)Math.floor(this.entity.field_70161_v - 8.0) >> 4; dz <= (int)Math.floor(this.entity.field_70161_v + 8.0) >> 4; ++dz) {
                    for (final TileEntity tile : ClientUtils.mc().field_71439_g.field_70170_p.func_72964_e(dx, dz).func_177434_r().values()) {
                        if (tile != null && tile.getClass().getName().endsWith("TileEntitySoundMuffler") && tile.func_145832_p() != 1) {
                            final double d = tile.func_145835_a(this.entity.field_70165_t, this.entity.field_70163_u, this.entity.field_70161_v);
                            if (d > 64.0 || d <= 0.0) {
                                continue;
                            }
                            this.volumeAjustment = 0.1f;
                        }
                    }
                }
            }
        }
        if (this.entity.field_70128_L) {
            this.donePlaying = true;
        }
    }
    
    public void func_73660_a() {
        if (ClientUtils.mc().field_71439_g != null && ClientUtils.mc().field_71439_g.field_70170_p.func_82737_E() % 40L == 0L) {
            this.evaluateVolume();
        }
    }
    
    public boolean func_147667_k() {
        return this.donePlaying;
    }
}
