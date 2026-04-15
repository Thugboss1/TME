// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.Botania;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.init.SoundEvents;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;

public class EntitySignalFlare extends Entity
{
    private static final String COLOR_TAG = "color";
    private static final String FIRED_Y_TAG = "firedY";
    private static final DataParameter<Integer> COLOR;
    private static final DataParameter<Integer> FIRED_Y;
    
    public EntitySignalFlare(final World world) {
        super(world);
        this.func_70105_a(0.0f, 0.0f);
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntitySignalFlare.COLOR, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySignalFlare.FIRED_Y, (Object)0);
    }
    
    public void func_70030_z() {
        super.func_70030_z();
        if (this.field_70173_aa++ >= 100) {
            this.func_70106_y();
        }
        if (!this.field_70128_L) {
            if (this.field_70173_aa % 10 == 0) {
                this.func_184185_a(SoundEvents.field_187572_ar, 1.0f, 1.0f);
            }
            final int color = this.getColor();
            if (color < 16 && color >= 0) {
                final int hex = EnumDyeColor.func_176764_b(color).field_193351_w;
                final int r = (hex & 0xFF0000) >> 16;
                final int g = (hex & 0xFF00) >> 8;
                final int b = hex & 0xFF;
                Botania.proxy.setWispFXDistanceLimit(false);
                for (int i = 0; i < 3; ++i) {
                    Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u, this.field_70161_v + 0.5, r / 255.0f, g / 255.0f, b / 255.0f, (float)Math.random() * 5.0f + 1.0f, (float)(Math.random() - 0.5), 10.0f * (float)Math.sqrt(256.0f / (256.0f - (float)this.field_70163_u)), (float)(Math.random() - 0.5));
                }
                for (int i = 0; i < 4; ++i) {
                    Botania.proxy.wispFX(this.field_70165_t + 0.5, Math.min(256, this.getFiredAt() + Botania.proxy.getClientRenderDistance() * 16), this.field_70161_v + 0.5, r / 255.0f, g / 255.0f, b / 255.0f, (float)Math.random() * 15.0f + 8.0f, (float)(Math.random() - 0.5) * 8.0f, 0.0f, (float)(Math.random() - 0.5) * 8.0f);
                }
                Botania.proxy.setWispFXDistanceLimit(true);
            }
        }
    }
    
    protected void func_70037_a(@Nonnull final NBTTagCompound nbttagcompound) {
        this.setColor(nbttagcompound.func_74762_e("color"));
        this.setFiredAt(nbttagcompound.func_74762_e("firedY"));
    }
    
    protected void func_70014_b(@Nonnull final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74768_a("color", this.getColor());
        nbttagcompound.func_74768_a("firedY", this.getFiredAt());
    }
    
    public void setColor(final int color) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySignalFlare.COLOR, (Object)color);
    }
    
    public int getColor() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySignalFlare.COLOR);
    }
    
    public void setFiredAt(final int y) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySignalFlare.FIRED_Y, (Object)y);
    }
    
    public int getFiredAt() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySignalFlare.FIRED_Y);
    }
    
    static {
        COLOR = EntityDataManager.func_187226_a((Class)EntitySignalFlare.class, DataSerializers.field_187192_b);
        FIRED_Y = EntityDataManager.func_187226_a((Class)EntitySignalFlare.class, DataSerializers.field_187192_b);
    }
}
