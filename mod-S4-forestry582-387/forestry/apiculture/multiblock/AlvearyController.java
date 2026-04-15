// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

import forestry.core.network.PacketBufferForestry;
import com.mojang.authlib.GameProfile;
import forestry.api.core.EnumHumidity;
import net.minecraft.world.biome.Biome;
import forestry.api.core.BiomeHelper;
import forestry.api.core.EnumTemperature;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.ParticleRender;
import java.util.Iterator;
import forestry.core.multiblock.IMultiblockControllerInternal;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import forestry.core.multiblock.MultiblockValidationException;
import forestry.core.utils.Translator;
import net.minecraft.world.IBlockAccess;
import forestry.core.utils.BlockUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.multiblock.IMultiblockComponent;
import forestry.core.inventory.FakeInventoryAdapter;
import forestry.core.inventory.IInventoryAdapter;
import forestry.api.apiculture.IBeeHousingInventory;
import forestry.apiculture.AlvearyBeeModifier;
import forestry.api.core.ILocatable;
import forestry.api.climate.ClimateManager;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.BeeManager;
import java.util.HashSet;
import forestry.core.multiblock.IMultiblockSizeLimits;
import net.minecraft.world.World;
import forestry.api.multiblock.IAlvearyComponent;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import java.util.Set;
import forestry.api.climate.IClimateListener;
import forestry.api.apiculture.IBeekeepingLogic;
import forestry.apiculture.InventoryBeeHousing;
import forestry.api.climate.IClimateControlled;
import forestry.core.multiblock.RectangularMultiblockControllerBase;

public class AlvearyController extends RectangularMultiblockControllerBase implements IAlvearyControllerInternal, IClimateControlled
{
    private final InventoryBeeHousing inventory;
    private final IBeekeepingLogic beekeepingLogic;
    private final IClimateListener listener;
    private float tempChange;
    private float humidChange;
    private final Set<IBeeModifier> beeModifiers;
    private final Set<IBeeListener> beeListeners;
    private final Set<IAlvearyComponent.Climatiser> climatisers;
    private final Set<IAlvearyComponent.Active> activeComponents;
    private int breedingProgressPercent;
    
    public AlvearyController(final World world) {
        super(world, AlvearyMultiblockSizeLimits.instance);
        this.tempChange = 0.0f;
        this.humidChange = 0.0f;
        this.beeModifiers = new HashSet<IBeeModifier>();
        this.beeListeners = new HashSet<IBeeListener>();
        this.climatisers = new HashSet<IAlvearyComponent.Climatiser>();
        this.activeComponents = new HashSet<IAlvearyComponent.Active>();
        this.breedingProgressPercent = 0;
        this.inventory = new InventoryBeeHousing(9);
        this.beekeepingLogic = BeeManager.beeRoot.createBeekeepingLogic(this);
        this.listener = ClimateManager.climateFactory.createListener(this);
        this.beeModifiers.add(new AlvearyBeeModifier());
    }
    
    public IBeeHousingInventory getBeeInventory() {
        return this.inventory;
    }
    
    public IBeekeepingLogic getBeekeepingLogic() {
        return this.beekeepingLogic;
    }
    
    @Override
    public IInventoryAdapter getInternalInventory() {
        if (this.isAssembled()) {
            return this.inventory;
        }
        return FakeInventoryAdapter.instance();
    }
    
    @Override
    public IClimateListener getClimateListener() {
        return this.listener;
    }
    
    public Iterable<IBeeListener> getBeeListeners() {
        return this.beeListeners;
    }
    
    public Iterable<IBeeModifier> getBeeModifiers() {
        return this.beeModifiers;
    }
    
    public void onAttachedPartWithMultiblockData(final IMultiblockComponent part, final NBTTagCompound data) {
        this.readFromNBT(data);
    }
    
    @Override
    protected void onBlockAdded(final IMultiblockComponent newPart) {
        if (newPart instanceof IAlvearyComponent) {
            if (newPart instanceof IAlvearyComponent.BeeModifier) {
                final IAlvearyComponent.BeeModifier alvearyBeeModifier = (IAlvearyComponent.BeeModifier)newPart;
                final IBeeModifier beeModifier = alvearyBeeModifier.getBeeModifier();
                this.beeModifiers.add(beeModifier);
            }
            if (newPart instanceof IAlvearyComponent.BeeListener) {
                final IAlvearyComponent.BeeListener beeListenerSource = (IAlvearyComponent.BeeListener)newPart;
                final IBeeListener beeListener = beeListenerSource.getBeeListener();
                this.beeListeners.add(beeListener);
            }
            if (newPart instanceof IAlvearyComponent.Climatiser) {
                this.climatisers.add((IAlvearyComponent.Climatiser)newPart);
            }
            if (newPart instanceof IAlvearyComponent.Active) {
                this.activeComponents.add((IAlvearyComponent.Active)newPart);
            }
        }
    }
    
    @Override
    protected void onBlockRemoved(final IMultiblockComponent oldPart) {
        if (oldPart instanceof IAlvearyComponent) {
            if (oldPart instanceof IAlvearyComponent.BeeModifier) {
                final IAlvearyComponent.BeeModifier alvearyBeeModifier = (IAlvearyComponent.BeeModifier)oldPart;
                final IBeeModifier beeModifier = alvearyBeeModifier.getBeeModifier();
                this.beeModifiers.remove(beeModifier);
            }
            if (oldPart instanceof IAlvearyComponent.BeeListener) {
                final IAlvearyComponent.BeeListener beeListenerSource = (IAlvearyComponent.BeeListener)oldPart;
                final IBeeListener beeListener = beeListenerSource.getBeeListener();
                this.beeListeners.remove(beeListener);
            }
            if (oldPart instanceof IAlvearyComponent.Climatiser) {
                this.climatisers.remove(oldPart);
            }
            if (oldPart instanceof IAlvearyComponent.Active) {
                this.activeComponents.remove(oldPart);
            }
        }
    }
    
    @Override
    protected void isMachineWhole() throws MultiblockValidationException {
        super.isMachineWhole();
        final BlockPos maximumCoord = this.getMaximumCoord();
        final BlockPos minimumCoord = this.getMinimumCoord();
        final int slabY = maximumCoord.func_177956_o() + 1;
        for (int slabX = minimumCoord.func_177958_n(); slabX <= maximumCoord.func_177958_n(); ++slabX) {
            for (int slabZ = minimumCoord.func_177952_p(); slabZ <= maximumCoord.func_177952_p(); ++slabZ) {
                final BlockPos pos = new BlockPos(slabX, slabY, slabZ);
                final IBlockState state = this.world.func_180495_p(pos);
                final Block block = state.func_177230_c();
                if (!BlockUtil.isWoodSlabBlock(state, block, (IBlockAccess)this.world, pos)) {
                    throw new MultiblockValidationException(Translator.translateToLocal("for.multiblock.alveary.error.needSlabs"));
                }
                final int meta = block.func_176201_c(state);
                if ((meta & 0x8) != 0x0) {
                    throw new MultiblockValidationException(Translator.translateToLocal("for.multiblock.alveary.error.needSlabs"));
                }
            }
        }
        final int airY = maximumCoord.func_177956_o();
        for (int airX = minimumCoord.func_177958_n() - 1; airX <= maximumCoord.func_177958_n() + 1; ++airX) {
            for (int airZ = minimumCoord.func_177952_p() - 1; airZ <= maximumCoord.func_177952_p() + 1; ++airZ) {
                if (!this.isCoordInMultiblock(airX, airY, airZ)) {
                    final IBlockState blockState = this.world.func_180495_p(new BlockPos(airX, airY, airZ));
                    if (blockState.func_185914_p()) {
                        throw new MultiblockValidationException(Translator.translateToLocal("for.multiblock.alveary.error.needSpace"));
                    }
                }
            }
        }
    }
    
    @Override
    protected void isGoodForExteriorLevel(final IMultiblockComponent part, final int level) throws MultiblockValidationException {
        if (level == 2 && !(part instanceof TileAlvearyPlain)) {
            throw new MultiblockValidationException(Translator.translateToLocal("for.multiblock.alveary.error.needPlainOnTop"));
        }
    }
    
    @Override
    protected void isGoodForInterior(final IMultiblockComponent part) throws MultiblockValidationException {
        if (!(part instanceof TileAlvearyPlain)) {
            throw new MultiblockValidationException(Translator.translateToLocal("for.multiblock.alveary.error.needPlainInterior"));
        }
    }
    
    @Override
    protected void onAssimilate(final IMultiblockControllerInternal assimilated) {
    }
    
    @Override
    public void onAssimilated(final IMultiblockControllerInternal assimilator) {
    }
    
    @Override
    protected boolean updateServer(final int tickCount) {
        for (final IAlvearyComponent.Active activeComponent : this.activeComponents) {
            activeComponent.updateServer(tickCount);
        }
        final boolean canWork = this.beekeepingLogic.canWork();
        if (canWork) {
            this.beekeepingLogic.doWork();
        }
        for (final IAlvearyComponent.Climatiser climatiser : this.climatisers) {
            climatiser.changeClimate(tickCount, this);
        }
        this.tempChange = equalizeChange(this.tempChange);
        this.humidChange = equalizeChange(this.humidChange);
        return canWork;
    }
    
    private static float equalizeChange(float change) {
        if (change == 0.0f) {
            return 0.0f;
        }
        change *= 0.95f;
        if (change <= 0.001f && change >= -0.001f) {
            change = 0.0f;
        }
        return change;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    protected void updateClient(final int tickCount) {
        for (final IAlvearyComponent.Active activeComponent : this.activeComponents) {
            activeComponent.updateClient(tickCount);
        }
        if (this.beekeepingLogic.canDoBeeFX() && this.updateOnInterval(2)) {
            this.beekeepingLogic.doBeeFX();
            if (this.updateOnInterval(50)) {
                final BlockPos center = this.getCenterCoord();
                final float fxX = center.func_177958_n() + 0.5f;
                float fxY = center.func_177956_o() + 1.0f;
                final float fxZ = center.func_177952_p() + 0.5f;
                final float distanceFromCenter = 1.6f;
                final float leftRightSpreadFromCenter = distanceFromCenter * (this.world.field_73012_v.nextFloat() - 0.5f);
                final float upSpread = this.world.field_73012_v.nextFloat() * 0.8f;
                fxY += upSpread;
                ParticleRender.addEntityHoneyDustFX(this.world, fxX - distanceFromCenter, fxY, fxZ + leftRightSpreadFromCenter);
                ParticleRender.addEntityHoneyDustFX(this.world, fxX + distanceFromCenter, fxY, fxZ + leftRightSpreadFromCenter);
                ParticleRender.addEntityHoneyDustFX(this.world, fxX + leftRightSpreadFromCenter, fxY, fxZ - distanceFromCenter);
                ParticleRender.addEntityHoneyDustFX(this.world, fxX + leftRightSpreadFromCenter, fxY, fxZ + distanceFromCenter);
            }
        }
        this.listener.updateClientSide(false);
    }
    
    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound data) {
        data = super.writeToNBT(data);
        data.func_74776_a("TempChange", this.tempChange);
        data.func_74776_a("HumidChange", this.humidChange);
        this.beekeepingLogic.writeToNBT(data);
        this.inventory.writeToNBT(data);
        return data;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.tempChange = data.func_74760_g("TempChange");
        this.humidChange = data.func_74760_g("HumidChange");
        this.beekeepingLogic.readFromNBT(data);
        this.inventory.readFromNBT(data);
    }
    
    @Override
    public void formatDescriptionPacket(final NBTTagCompound data) {
        this.writeToNBT(data);
        this.beekeepingLogic.writeToNBT(data);
    }
    
    @Override
    public void decodeDescriptionPacket(final NBTTagCompound data) {
        this.readFromNBT(data);
        this.beekeepingLogic.readFromNBT(data);
    }
    
    public BlockPos getCoordinates() {
        final BlockPos coord = this.getCenterCoord();
        return coord.func_177982_a(0, 1, 0);
    }
    
    public Vec3d getBeeFXCoordinates() {
        final BlockPos coord = this.getCenterCoord();
        return new Vec3d(coord.func_177958_n() + 0.5, coord.func_177956_o() + 1.5, coord.func_177952_p() + 0.5);
    }
    
    @Override
    public float getExactTemperature() {
        return this.listener.getExactTemperature() + this.tempChange;
    }
    
    @Override
    public float getExactHumidity() {
        return this.listener.getExactHumidity() + this.humidChange;
    }
    
    @Override
    public EnumTemperature getTemperature() {
        final IBeeModifier beeModifier = BeeManager.beeRoot.createBeeHousingModifier(this);
        final Biome biome = this.getBiome();
        if ((beeModifier.isHellish() || BiomeHelper.isBiomeHellish(biome)) && this.tempChange >= 0.0f) {
            return EnumTemperature.HELLISH;
        }
        return EnumTemperature.getFromValue(this.getExactTemperature());
    }
    
    @Override
    public EnumHumidity getHumidity() {
        return EnumHumidity.getFromValue(this.getExactHumidity());
    }
    
    public GameProfile getOwner() {
        return this.getOwnerHandler().getOwner();
    }
    
    @Override
    public String getUnlocalizedType() {
        return "for.multiblock.alveary.type";
    }
    
    public Biome getBiome() {
        final BlockPos coords = this.getReferenceCoord();
        return this.world.func_180494_b(coords);
    }
    
    public int getBlockLightValue() {
        final BlockPos topCenter = this.getTopCenterCoord();
        return this.world.func_175671_l(topCenter.func_177984_a());
    }
    
    public boolean canBlockSeeTheSky() {
        final BlockPos topCenter = this.getTopCenterCoord();
        return this.world.func_175710_j(topCenter.func_177982_a(0, 2, 0));
    }
    
    public boolean isRaining() {
        final BlockPos topCenter = this.getTopCenterCoord();
        return this.world.func_175727_C(topCenter.func_177982_a(0, 2, 0));
    }
    
    @Override
    public void addTemperatureChange(final float change, final float boundaryDown, final float boundaryUp) {
        final float temperature = this.listener.getExactTemperature();
        this.tempChange += change;
        this.tempChange = Math.max(boundaryDown - temperature, this.tempChange);
        this.tempChange = Math.min(boundaryUp - temperature, this.tempChange);
    }
    
    @Override
    public void addHumidityChange(final float change, final float boundaryDown, final float boundaryUp) {
        final float humidity = this.listener.getExactHumidity();
        this.humidChange += change;
        this.humidChange = Math.max(boundaryDown - humidity, this.humidChange);
        this.humidChange = Math.min(boundaryUp - humidity, this.humidChange);
    }
    
    @Override
    public int getHealthScaled(final int i) {
        return this.breedingProgressPercent * i / 100;
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        data.func_150787_b(this.beekeepingLogic.getBeeProgressPercent());
        data.func_150787_b(Math.round(this.tempChange * 100.0f));
        data.func_150787_b(Math.round(this.humidChange * 100.0f));
    }
    
    @Override
    public void readGuiData(final PacketBufferForestry data) {
        this.breedingProgressPercent = data.func_150792_a();
        this.tempChange = data.func_150792_a() / 100.0f;
        this.humidChange = data.func_150792_a() / 100.0f;
    }
}
