// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.genetics;

import forestry.api.core.EnumTemperature;
import forestry.api.core.EnumHumidity;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import com.mojang.authlib.GameProfile;
import forestry.apiculture.FakeBeekeepingLogic;
import forestry.api.apiculture.IBeekeepingLogic;
import java.util.Collections;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeHousingInventory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import forestry.core.errors.FakeErrorLogic;
import forestry.api.core.IErrorLogic;
import net.minecraft.init.Biomes;
import javax.annotation.Nullable;
import forestry.api.apiculture.IBeeGenome;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import forestry.apiculture.InventoryBeeHousing;
import java.util.List;
import forestry.api.apiculture.IBeeModifier;
import forestry.api.apiculture.IBeeHousing;

public class VirtualBeeHousing extends VirtualHousing implements IBeeHousing, IBeeModifier
{
    private final List<IBeeModifier> beeModifier;
    private final InventoryBeeHousing beeInventory;
    
    public VirtualBeeHousing(final EntityPlayer player) {
        super(player);
        (this.beeModifier = new ArrayList<IBeeModifier>()).add((IBeeModifier)this);
        this.beeInventory = new InventoryBeeHousing(12);
    }
    
    public float getTerritoryModifier(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        return 1.0f;
    }
    
    public float getLifespanModifier(final IBeeGenome genome, @Nullable final IBeeGenome mate, final float currentModifier) {
        return 1.0f;
    }
    
    public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    public boolean isSealed() {
        return false;
    }
    
    public boolean isSelfLighted() {
        return false;
    }
    
    public boolean isSunlightSimulated() {
        return false;
    }
    
    public boolean isHellish() {
        return this.getBiome() == Biomes.field_76778_j;
    }
    
    public float getFloweringModifier(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    public float getGeneticDecay(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    public IErrorLogic getErrorLogic() {
        return (IErrorLogic)FakeErrorLogic.instance;
    }
    
    public boolean canBlockSeeTheSky() {
        return true;
    }
    
    public boolean isRaining() {
        return false;
    }
    
    public World getWorldObj() {
        return this.getWorld();
    }
    
    public Vec3d getBeeFXCoordinates() {
        return new Vec3d(0.0, -100000.0, 0.0);
    }
    
    public IBeeHousingInventory getBeeInventory() {
        return (IBeeHousingInventory)this.beeInventory;
    }
    
    public Iterable<IBeeListener> getBeeListeners() {
        return (Iterable<IBeeListener>)Collections.emptyList();
    }
    
    public Iterable<IBeeModifier> getBeeModifiers() {
        return this.beeModifier;
    }
    
    public IBeekeepingLogic getBeekeepingLogic() {
        return (IBeekeepingLogic)FakeBeekeepingLogic.instance;
    }
    
    public int getBlockLightValue() {
        return 0;
    }
    
    public GameProfile getOwner() {
        return this.getOwnerName();
    }
}
