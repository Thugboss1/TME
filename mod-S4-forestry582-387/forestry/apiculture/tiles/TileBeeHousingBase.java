// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.tiles;

import net.minecraft.util.math.Vec3d;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.biome.Biome;
import forestry.core.network.PacketBufferForestry;
import forestry.core.render.ParticleRender;
import net.minecraft.world.World;
import forestry.api.climate.ClimateCapabilities;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.core.owner.IOwnerHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.apiculture.BeeManager;
import forestry.core.climate.ClimateListener;
import forestry.api.apiculture.IBeekeepingLogic;
import forestry.core.owner.OwnerHandler;
import forestry.core.network.IStreamableGui;
import forestry.apiculture.gui.IGuiBeeHousingDelegate;
import forestry.core.tiles.IClimatised;
import forestry.core.owner.IOwnedTile;
import forestry.api.apiculture.IBeeHousing;
import forestry.core.tiles.TileBase;

public abstract class TileBeeHousingBase extends TileBase implements IBeeHousing, IOwnedTile, IClimatised, IGuiBeeHousingDelegate, IStreamableGui
{
    private final String hintKey;
    private final OwnerHandler ownerHandler;
    private final IBeekeepingLogic beeLogic;
    protected final ClimateListener climateListener;
    private int breedingProgressPercent;
    
    protected TileBeeHousingBase(final String hintKey) {
        this.ownerHandler = new OwnerHandler();
        this.breedingProgressPercent = 0;
        this.hintKey = hintKey;
        this.beeLogic = BeeManager.beeRoot.createBeekeepingLogic(this);
        this.climateListener = new ClimateListener(this);
    }
    
    @Override
    public String getHintKey() {
        return this.hintKey;
    }
    
    @Override
    public IBeekeepingLogic getBeekeepingLogic() {
        return this.beeLogic;
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.beeLogic.writeToNBT(nbttagcompound);
        this.ownerHandler.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.beeLogic.readFromNBT(nbttagcompound);
        this.ownerHandler.readFromNBT(nbttagcompound);
    }
    
    @Override
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound updateTag = super.func_189517_E_();
        this.beeLogic.writeToNBT(updateTag);
        this.ownerHandler.writeToNBT(updateTag);
        return updateTag;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.beeLogic.readFromNBT(tag);
        this.ownerHandler.readFromNBT(tag);
    }
    
    @Override
    public IOwnerHandler getOwnerHandler() {
        return this.ownerHandler;
    }
    
    @Override
    public EnumTemperature getTemperature() {
        return this.climateListener.getTemperature();
    }
    
    @Override
    public EnumHumidity getHumidity() {
        return this.climateListener.getHumidity();
    }
    
    @Override
    public float getExactTemperature() {
        return this.climateListener.getExactTemperature();
    }
    
    @Override
    public float getExactHumidity() {
        return this.climateListener.getExactHumidity();
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == ClimateCapabilities.CLIMATE_LISTENER || super.hasCapability(capability, facing);
    }
    
    @Nullable
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == ClimateCapabilities.CLIMATE_LISTENER) {
            return (T)ClimateCapabilities.CLIMATE_LISTENER.cast((Object)this.climateListener);
        }
        return super.getCapability(capability, facing);
    }
    
    @SideOnly(Side.CLIENT)
    public void updateClientSide() {
        if (this.beeLogic.canDoBeeFX() && this.updateOnInterval(4)) {
            this.beeLogic.doBeeFX();
            if (this.updateOnInterval(50)) {
                doPollenFX(this.field_145850_b, this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p());
            }
        }
        this.climateListener.updateClientSide(true);
    }
    
    @SideOnly(Side.CLIENT)
    public static void doPollenFX(final World world, final double xCoord, final double yCoord, final double zCoord) {
        final double fxX = xCoord + 0.5;
        double fxY = yCoord + 0.25;
        final double fxZ = zCoord + 0.5;
        final float distanceFromCenter = 0.6f;
        final float leftRightSpreadFromCenter = distanceFromCenter * (world.field_73012_v.nextFloat() - 0.5f);
        final float upSpread = world.field_73012_v.nextFloat() * 6.0f / 16.0f;
        fxY += upSpread;
        ParticleRender.addEntityHoneyDustFX(world, fxX - distanceFromCenter, fxY, fxZ + leftRightSpreadFromCenter);
        ParticleRender.addEntityHoneyDustFX(world, fxX + distanceFromCenter, fxY, fxZ + leftRightSpreadFromCenter);
        ParticleRender.addEntityHoneyDustFX(world, fxX + leftRightSpreadFromCenter, fxY, fxZ - distanceFromCenter);
        ParticleRender.addEntityHoneyDustFX(world, fxX + leftRightSpreadFromCenter, fxY, fxZ + distanceFromCenter);
    }
    
    public void updateServerSide() {
        if (this.beeLogic.canWork()) {
            this.beeLogic.doWork();
        }
    }
    
    @Override
    public int getHealthScaled(final int i) {
        return this.breedingProgressPercent * i / 100;
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        data.func_150787_b(this.beeLogic.getBeeProgressPercent());
    }
    
    @Override
    public void readGuiData(final PacketBufferForestry data) {
        this.breedingProgressPercent = data.func_150792_a();
    }
    
    @Override
    public Biome getBiome() {
        return this.field_145850_b.func_180494_b(this.func_174877_v());
    }
    
    @Override
    public int getBlockLightValue() {
        return this.field_145850_b.func_175671_l(this.func_174877_v().func_177984_a());
    }
    
    @Override
    public boolean canBlockSeeTheSky() {
        return this.field_145850_b.func_175710_j(this.func_174877_v().func_177984_a());
    }
    
    @Override
    public boolean isRaining() {
        return this.field_145850_b.func_175727_C(this.func_174877_v().func_177984_a());
    }
    
    @Override
    public GameProfile getOwner() {
        return this.getOwnerHandler().getOwner();
    }
    
    @Override
    public Vec3d getBeeFXCoordinates() {
        return new Vec3d(this.func_174877_v().func_177958_n() + 0.5, this.func_174877_v().func_177956_o() + 0.5, this.func_174877_v().func_177952_p() + 0.5);
    }
}
