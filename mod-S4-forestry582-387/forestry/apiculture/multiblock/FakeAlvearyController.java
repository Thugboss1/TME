// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

import forestry.core.climate.FakeClimateListener;
import forestry.api.climate.IClimateListener;
import forestry.core.inventory.FakeInventoryAdapter;
import forestry.core.inventory.IInventoryAdapter;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import forestry.apiculture.FakeBeekeepingLogic;
import forestry.api.apiculture.IBeekeepingLogic;
import forestry.apiculture.tiles.FakeBeeHousingInventory;
import forestry.api.apiculture.IBeeHousingInventory;
import forestry.api.apiculture.IBeeListener;
import java.util.Collections;
import forestry.api.apiculture.IBeeModifier;
import forestry.core.multiblock.FakeMultiblockController;

public class FakeAlvearyController extends FakeMultiblockController implements IAlvearyControllerInternal
{
    public static final FakeAlvearyController instance;
    
    private FakeAlvearyController() {
    }
    
    @Override
    public Iterable<IBeeModifier> getBeeModifiers() {
        return (Iterable<IBeeModifier>)Collections.emptyList();
    }
    
    @Override
    public Iterable<IBeeListener> getBeeListeners() {
        return (Iterable<IBeeListener>)Collections.emptyList();
    }
    
    @Override
    public IBeeHousingInventory getBeeInventory() {
        return FakeBeeHousingInventory.instance;
    }
    
    @Override
    public IBeekeepingLogic getBeekeepingLogic() {
        return FakeBeekeepingLogic.instance;
    }
    
    @Override
    public int getBlockLightValue() {
        return 0;
    }
    
    @Override
    public boolean canBlockSeeTheSky() {
        return false;
    }
    
    @Override
    public boolean isRaining() {
        return false;
    }
    
    @Nullable
    @Override
    public GameProfile getOwner() {
        return null;
    }
    
    @Override
    public BlockPos getCoordinates() {
        return BlockPos.field_177992_a;
    }
    
    @Override
    public Vec3d getBeeFXCoordinates() {
        return new Vec3d(0.0, 0.0, 0.0);
    }
    
    @Override
    public Biome getBiome() {
        return Biomes.field_76772_c;
    }
    
    @Override
    public IInventoryAdapter getInternalInventory() {
        return FakeInventoryAdapter.instance();
    }
    
    @Override
    public IClimateListener getClimateListener() {
        return FakeClimateListener.INSTANCE;
    }
    
    @Override
    public int getHealthScaled(final int i) {
        return 0;
    }
    
    @Override
    public String getUnlocalizedType() {
        return "for.multiblock.alveary.type";
    }
    
    static {
        instance = new FakeAlvearyController();
    }
}
