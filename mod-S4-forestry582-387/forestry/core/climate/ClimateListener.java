// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.climate;

import net.minecraft.tileentity.TileEntity;
import forestry.api.core.ILocatable;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.network.IForestryPacketClient;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.packets.PacketClimateListenerUpdate;
import forestry.core.network.packets.PacketClimateListenerUpdateEntity;
import forestry.api.core.EnumHumidity;
import forestry.api.core.BiomeHelper;
import forestry.api.core.EnumTemperature;
import net.minecraft.world.biome.Biome;
import forestry.api.climate.IClimateProvider;
import forestry.api.climate.IWorldClimateHolder;
import forestry.api.climate.ClimateManager;
import forestry.core.network.packets.PacketClimateListenerUpdateRequest;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketClimateListenerUpdateEntityRequest;
import net.minecraft.entity.Entity;
import forestry.core.render.ParticleRender;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.TickHelper;
import forestry.api.climate.IClimateState;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import forestry.api.climate.IClimateListener;

public class ClimateListener implements IClimateListener
{
    public static final int SERVER_UPDATE = 250;
    private final Object locationProvider;
    @Nullable
    protected World world;
    @Nullable
    protected BlockPos pos;
    private IClimateState cachedState;
    private IClimateState cachedClientState;
    @SideOnly(Side.CLIENT)
    private TickHelper tickHelper;
    @SideOnly(Side.CLIENT)
    protected boolean needsClimateUpdate;
    private long cacheTime;
    private long lastUpdate;
    
    public ClimateListener(final Object locationProvider) {
        this.cachedState = AbsentClimateState.INSTANCE;
        this.cachedClientState = AbsentClimateState.INSTANCE;
        this.cacheTime = 0L;
        this.lastUpdate = 0L;
        this.locationProvider = locationProvider;
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            this.tickHelper = new TickHelper();
            this.needsClimateUpdate = true;
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void updateClientSide(final boolean spawnParticles) {
        if (spawnParticles) {
            this.tickHelper.onTick();
            if (this.cachedState.isPresent() && this.tickHelper.updateOnInterval(20)) {
                final World worldObj = this.getWorldObj();
                final BlockPos coordinates = this.getCoordinates();
                ParticleRender.addTransformParticles(worldObj, coordinates, worldObj.field_73012_v);
            }
        }
        if (this.needsClimateUpdate) {
            if (this.locationProvider instanceof Entity) {
                NetworkUtil.sendToServer(new PacketClimateListenerUpdateEntityRequest((Entity)this.locationProvider));
            }
            else {
                NetworkUtil.sendToServer(new PacketClimateListenerUpdateRequest(this.getCoordinates()));
            }
            this.needsClimateUpdate = false;
        }
    }
    
    private void updateState(final boolean syncToClient) {
        final IWorldClimateHolder climateHolder = ClimateManager.climateRoot.getWorldClimate(this.getWorldObj());
        final long totalTime = this.getWorldObj().func_82737_E();
        if (this.cacheTime + 250L > totalTime && climateHolder.getLastUpdate(this.getCoordinates()) == this.lastUpdate) {
            return;
        }
        this.lastUpdate = climateHolder.getLastUpdate(this.getCoordinates());
        this.cachedState = climateHolder.getState(this.getCoordinates());
        this.cacheTime = totalTime;
        if (syncToClient) {
            this.syncToClient();
        }
    }
    
    private IClimateState getState() {
        return this.getState(true);
    }
    
    private IClimateState getState(final boolean update) {
        return this.getState(update, true);
    }
    
    private IClimateState getState(final boolean update, final boolean syncToClient) {
        final World worldObj = this.getWorldObj();
        if (!worldObj.field_72995_K && update) {
            this.updateState(syncToClient);
        }
        return this.cachedState;
    }
    
    private IClimateProvider getDefaultProvider() {
        IClimateProvider provider;
        if (this.locationProvider instanceof IClimateProvider) {
            provider = (IClimateProvider)this.locationProvider;
        }
        else {
            provider = ClimateRoot.getInstance().getDefaultClimate(this.getWorldObj(), this.getCoordinates());
        }
        return provider;
    }
    
    @Override
    public Biome getBiome() {
        final IClimateProvider provider = this.getDefaultProvider();
        return provider.getBiome();
    }
    
    @Override
    public EnumTemperature getTemperature() {
        final Biome biome = this.getBiome();
        if (BiomeHelper.isBiomeHellish(biome)) {
            return EnumTemperature.HELLISH;
        }
        return EnumTemperature.getFromValue(this.getExactTemperature());
    }
    
    @Override
    public EnumHumidity getHumidity() {
        return EnumHumidity.getFromValue(this.getExactHumidity());
    }
    
    @Override
    public float getExactTemperature() {
        final IClimateState climateState = this.getState();
        float temperature;
        if (climateState.isPresent()) {
            temperature = climateState.getTemperature();
        }
        else {
            final Biome biome = this.getBiome();
            temperature = biome.func_180626_a(this.getCoordinates());
        }
        return temperature;
    }
    
    @Override
    public float getExactHumidity() {
        final IClimateState climateState = this.getState();
        float humidity;
        if (climateState.isPresent()) {
            humidity = climateState.getHumidity();
        }
        else {
            final Biome biome = this.getBiome();
            humidity = biome.func_76727_i();
        }
        return humidity;
    }
    
    @Override
    public IClimateState getClimateState() {
        return ClimateStateHelper.of(this.getExactTemperature(), this.getExactHumidity());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void setClimateState(final IClimateState climateState) {
        this.cachedState = climateState;
    }
    
    @Override
    public void syncToClient() {
        if (!this.cachedState.equals(this.cachedClientState)) {
            final World worldObj = this.getWorldObj();
            if (!worldObj.field_72995_K) {
                final BlockPos coordinates = this.getCoordinates();
                if (this.locationProvider instanceof Entity) {
                    NetworkUtil.sendNetworkPacket(new PacketClimateListenerUpdateEntity((Entity)this.locationProvider, this.cachedState), coordinates, worldObj);
                }
                else {
                    NetworkUtil.sendNetworkPacket(new PacketClimateListenerUpdate(this.getCoordinates(), this.cachedState), coordinates, this.getWorldObj());
                }
            }
            this.cachedClientState = this.cachedState;
        }
    }
    
    @Override
    public void syncToClient(final EntityPlayerMP player) {
        final World worldObj = this.getWorldObj();
        if (!worldObj.field_72995_K) {
            final IClimateState climateState = this.getState(true, false);
            if (this.locationProvider instanceof Entity) {
                NetworkUtil.sendToPlayer(new PacketClimateListenerUpdateEntity((Entity)this.locationProvider, climateState), (EntityPlayer)player);
            }
            else {
                NetworkUtil.sendToPlayer(new PacketClimateListenerUpdate(this.getCoordinates(), climateState), (EntityPlayer)player);
            }
        }
    }
    
    @Override
    public BlockPos getCoordinates() {
        if (this.pos == null) {
            this.initLocation();
        }
        return this.pos;
    }
    
    @Override
    public World getWorldObj() {
        if (this.world == null) {
            this.initLocation();
        }
        return this.world;
    }
    
    @Override
    public void markLocatableDirty() {
        this.world = null;
        this.pos = null;
        final World worldObj = this.getWorldObj();
        if (!worldObj.field_72995_K) {
            this.updateState(true);
        }
    }
    
    private void initLocation() {
        if (this.locationProvider instanceof ILocatable) {
            final ILocatable provider = (ILocatable)this.locationProvider;
            this.world = provider.getWorldObj();
            this.pos = provider.getCoordinates();
        }
        else {
            if (!(this.locationProvider instanceof TileEntity)) {
                throw new IllegalStateException("no / incompatible location provider");
            }
            final TileEntity provider2 = (TileEntity)this.locationProvider;
            this.world = provider2.func_145831_w();
            this.pos = provider2.func_174877_v();
        }
    }
}
