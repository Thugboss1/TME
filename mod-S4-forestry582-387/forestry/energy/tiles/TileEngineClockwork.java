// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.tiles;

import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.client.gui.inventory.GuiContainer;
import forestry.core.tiles.TemperatureState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.utils.DamageSourceForestry;
import forestry.core.tiles.TileEngine;

public class TileEngineClockwork extends TileEngine
{
    private static final float WIND_EXHAUSTION = 0.05f;
    private static final float WIND_TENSION_BASE = 0.5f;
    private static final int WIND_DELAY = 10;
    private static final int ENGINE_CLOCKWORK_HEAT_MAX = 300000;
    private static final int ENGINE_CLOCKWORK_ENERGY_PER_CYCLE = 2;
    private static final float ENGINE_CLOCKWORK_WIND_MAX = 8.0f;
    private static final DamageSourceForestry damageSourceEngineClockwork;
    private float tension;
    private short delay;
    
    public TileEngineClockwork() {
        super("", 300000, 10000);
        this.tension = 0.0f;
        this.delay = 0;
    }
    
    @Override
    public void openGui(final EntityPlayer player, final ItemStack heldItem) {
        if (!(player instanceof EntityPlayerMP)) {
            return;
        }
        if (player instanceof FakePlayer) {
            return;
        }
        if (this.tension <= 0.0f) {
            this.tension = 0.5f;
        }
        else {
            if (this.tension >= 8.5f) {
                return;
            }
            this.tension += (8.5f - this.tension) / 8.5f * 0.5f;
        }
        player.func_71020_j(0.05f);
        if (this.tension > 8.05) {
            player.func_70097_a((DamageSource)TileEngineClockwork.damageSourceEngineClockwork, 6.0f);
        }
        this.tension = ((this.tension > 8.5f) ? 8.5f : this.tension);
        this.delay = 10;
        this.setNeedsNetworkUpdate();
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.tension = nbttagcompound.func_74760_g("Wound");
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        nbttagcompound.func_74776_a("Wound", this.tension);
        return nbttagcompound;
    }
    
    public boolean isRedstoneActivated() {
        return true;
    }
    
    public int dissipateHeat() {
        return 0;
    }
    
    public int generateHeat() {
        return 0;
    }
    
    public boolean mayBurn() {
        return true;
    }
    
    public void burn() {
        this.heat = (int)(this.tension * 10000.0f);
        if (this.delay > 0) {
            --this.delay;
            return;
        }
        if (!this.isBurning()) {
            return;
        }
        if (this.tension > 0.01f) {
            this.tension *= 0.9995f;
        }
        else {
            this.tension = 0.0f;
        }
        this.energyManager.generateEnergy(2 * (int)this.tension);
        this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
    }
    
    @Override
    protected boolean isBurning() {
        return this.tension > 0.0f;
    }
    
    @Override
    public TemperatureState getTemperatureState() {
        TemperatureState state = TemperatureState.getState(this.heat / 10000, 8.0);
        if (state == TemperatureState.MELTING) {
            state = TemperatureState.OVERHEATING;
        }
        return state;
    }
    
    public float getPistonSpeed() {
        if (this.delay > 0) {
            return 0.0f;
        }
        float fromClockwork = this.tension / 8.0f * 0.08f;
        fromClockwork = Math.round(fromClockwork * 100.0f) / 100.0f;
        return fromClockwork;
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return null;
    }
    
    @Nullable
    public Container getContainer(final EntityPlayer player, final int data) {
        return null;
    }
    
    static {
        damageSourceEngineClockwork = new DamageSourceForestry("engine.clockwork");
    }
}
