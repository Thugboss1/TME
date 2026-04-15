// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.entities;

import net.minecraft.network.datasync.DataSerializer;
import forestry.core.owner.GameProfileDataSerializer;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.network.IForestryPacketServer;
import forestry.apiculture.tiles.TileBeeHousingBase;
import forestry.core.utils.NetworkUtil;
import net.minecraft.entity.Entity;
import forestry.apiculture.network.packets.PacketBeeLogicEntityRequest;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.core.owner.IOwnerHandler;
import forestry.api.core.ForestryAPI;
import forestry.api.apiculture.BeeManager;
import net.minecraft.world.World;
import forestry.core.owner.OwnerHandler;
import forestry.api.core.IErrorLogic;
import forestry.api.apiculture.IBeekeepingLogic;
import forestry.core.utils.TickHelper;
import com.mojang.authlib.GameProfile;
import java.util.Optional;
import net.minecraft.network.datasync.DataParameter;
import forestry.core.network.IStreamableGui;
import forestry.core.tiles.IClimatised;
import forestry.apiculture.gui.IGuiBeeHousingDelegate;
import forestry.core.owner.IOwnedTile;
import forestry.api.apiculture.IBeeHousing;
import forestry.core.entities.EntityMinecartContainerForestry;

public abstract class EntityMinecartBeeHousingBase extends EntityMinecartContainerForestry implements IBeeHousing, IOwnedTile, IGuiBeeHousingDelegate, IClimatised, IStreamableGui
{
    private static final DataParameter<Optional<GameProfile>> OWNER;
    private static final int beeFXInterval = 4;
    private static final int pollenFXInterval = 50;
    private final TickHelper tickHelper;
    private final IBeekeepingLogic beeLogic;
    private final IErrorLogic errorLogic;
    private final OwnerHandler ownerHandler;
    private int breedingProgressPercent;
    private boolean needsActiveUpdate;
    
    public EntityMinecartBeeHousingBase(final World world) {
        super(world);
        this.tickHelper = new TickHelper();
        this.beeLogic = BeeManager.beeRoot.createBeekeepingLogic(this);
        this.errorLogic = ForestryAPI.errorStateRegistry.createErrorLogic();
        this.ownerHandler = new OwnerHandler() {
            @Override
            public void setOwner(final GameProfile owner) {
                super.setOwner(owner);
                EntityMinecartBeeHousingBase.this.field_70180_af.func_187227_b(EntityMinecartBeeHousingBase.OWNER, (Object)Optional.of(owner));
            }
            
            @Override
            public GameProfile getOwner() {
                final Optional<GameProfile> gameProfileOptional = (Optional<GameProfile>)EntityMinecartBeeHousingBase.this.field_70180_af.func_187225_a(EntityMinecartBeeHousingBase.OWNER);
                return gameProfileOptional.orElse(null);
            }
        };
        this.breedingProgressPercent = 0;
        this.needsActiveUpdate = true;
    }
    
    public EntityMinecartBeeHousingBase(final World world, final double posX, final double posY, final double posZ) {
        super(world, posX, posY, posZ);
        this.tickHelper = new TickHelper();
        this.beeLogic = BeeManager.beeRoot.createBeekeepingLogic(this);
        this.errorLogic = ForestryAPI.errorStateRegistry.createErrorLogic();
        this.ownerHandler = new OwnerHandler() {
            @Override
            public void setOwner(final GameProfile owner) {
                super.setOwner(owner);
                EntityMinecartBeeHousingBase.this.field_70180_af.func_187227_b(EntityMinecartBeeHousingBase.OWNER, (Object)Optional.of(owner));
            }
            
            @Override
            public GameProfile getOwner() {
                final Optional<GameProfile> gameProfileOptional = (Optional<GameProfile>)EntityMinecartBeeHousingBase.this.field_70180_af.func_187225_a(EntityMinecartBeeHousingBase.OWNER);
                return gameProfileOptional.orElse(null);
            }
        };
        this.breedingProgressPercent = 0;
        this.needsActiveUpdate = true;
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityMinecartBeeHousingBase.OWNER, (Object)Optional.empty());
    }
    
    @Override
    public IOwnerHandler getOwnerHandler() {
        return this.ownerHandler;
    }
    
    @Override
    public IBeekeepingLogic getBeekeepingLogic() {
        return this.beeLogic;
    }
    
    @Override
    public EnumTemperature getTemperature() {
        return EnumTemperature.getFromBiome(this.getBiome(), this.func_180425_c());
    }
    
    @Override
    public EnumHumidity getHumidity() {
        return EnumHumidity.getFromValue(this.getBiome().func_76727_i());
    }
    
    @Override
    public float getExactTemperature() {
        return this.getBiome().func_180626_a(this.func_180425_c());
    }
    
    @Override
    public float getExactHumidity() {
        return this.getBiome().func_76727_i();
    }
    
    @Override
    public int getBlockLightValue() {
        return this.field_70170_p.func_175671_l(this.func_180425_c().func_177984_a());
    }
    
    @Override
    public boolean canBlockSeeTheSky() {
        return this.field_70170_p.func_175710_j(this.func_180425_c().func_177984_a());
    }
    
    @Override
    public boolean isRaining() {
        return this.field_70170_p.func_175727_C(this.func_180425_c().func_177984_a());
    }
    
    public World getWorldObj() {
        return this.field_70170_p;
    }
    
    public Biome getBiome() {
        return this.field_70170_p.func_180494_b(this.func_180425_c());
    }
    
    @Override
    public GameProfile getOwner() {
        return this.getOwnerHandler().getOwner();
    }
    
    public IErrorLogic getErrorLogic() {
        return this.errorLogic;
    }
    
    public BlockPos getCoordinates() {
        return this.func_180425_c();
    }
    
    @Override
    public Vec3d getBeeFXCoordinates() {
        return new Vec3d(this.field_70165_t, this.field_70163_u + 0.25, this.field_70161_v);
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
    public int getHealthScaled(final int i) {
        return this.breedingProgressPercent * i / 100;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        this.tickHelper.onTick();
        if (!this.field_70170_p.field_72995_K) {
            if (this.beeLogic.canWork()) {
                this.beeLogic.doWork();
            }
        }
        else {
            if (this.needsActiveUpdate) {
                final IForestryPacketServer packet = new PacketBeeLogicEntityRequest((Entity)this);
                NetworkUtil.sendToServer(packet);
                this.needsActiveUpdate = false;
            }
            if (this.beeLogic.canDoBeeFX()) {
                if (this.tickHelper.updateOnInterval(4)) {
                    this.beeLogic.doBeeFX();
                }
                if (this.tickHelper.updateOnInterval(50)) {
                    TileBeeHousingBase.doPollenFX(this.field_70170_p, this.field_70165_t - 0.5, this.field_70163_u - 0.1, this.field_70161_v - 0.5);
                }
            }
        }
    }
    
    @Override
    protected void func_70037_a(final NBTTagCompound nbtTagCompound) {
        super.func_70037_a(nbtTagCompound);
        this.beeLogic.readFromNBT(nbtTagCompound);
        this.ownerHandler.readFromNBT(nbtTagCompound);
    }
    
    @Override
    protected void func_70014_b(final NBTTagCompound nbtTagCompound) {
        super.func_70014_b(nbtTagCompound);
        this.beeLogic.writeToNBT(nbtTagCompound);
        this.ownerHandler.writeToNBT(nbtTagCompound);
    }
    
    static {
        OWNER = EntityDataManager.func_187226_a((Class)EntityMinecartBeeHousingBase.class, (DataSerializer)GameProfileDataSerializer.INSTANCE);
    }
}
