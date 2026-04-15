// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import forestry.api.apiculture.IBeeModifier;
import forestry.core.utils.VectUtil;
import forestry.api.apiculture.BeeManager;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import forestry.api.apiculture.IBeekeepingLogic;
import forestry.core.render.ParticleRender;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IAlleleBeeEffect;
import forestry.core.genetics.alleles.AlleleCategorized;

public abstract class AlleleEffect extends AlleleCategorized implements IAlleleBeeEffect
{
    protected AlleleEffect(final String valueName, final boolean isDominant) {
        super("forestry", "effect", valueName, isDominant);
    }
    
    @Override
    public IEffectData validateStorage(final IEffectData storedData) {
        return storedData;
    }
    
    @Override
    public boolean isCombinable() {
        return false;
    }
    
    @Override
    public IEffectData doEffect(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        return storedData;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IEffectData doFX(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final IBeekeepingLogic beekeepingLogic = housing.getBeekeepingLogic();
        final List<BlockPos> flowerPositions = beekeepingLogic.getFlowerPositions();
        ParticleRender.addBeeHiveFX(housing, genome, flowerPositions);
        return storedData;
    }
    
    public static Vec3i getModifiedArea(final IBeeGenome genome, final IBeeHousing housing) {
        final IBeeModifier beeModifier = BeeManager.beeRoot.createBeeHousingModifier(housing);
        final float territoryModifier = beeModifier.getTerritoryModifier(genome, 1.0f);
        final Vec3i area = (Vec3i)VectUtil.scale(genome.getTerritory(), territoryModifier);
        int x = area.func_177958_n();
        int y = area.func_177956_o();
        int z = area.func_177952_p();
        if (x < 1) {
            x = 1;
        }
        if (y < 1) {
            y = 1;
        }
        if (z < 1) {
            z = 1;
        }
        return new Vec3i(x, y, z);
    }
    
    public static AxisAlignedBB getBounding(final IBeeGenome genome, final IBeeHousing housing) {
        final IBeeModifier beeModifier = BeeManager.beeRoot.createBeeHousingModifier(housing);
        final float territoryModifier = beeModifier.getTerritoryModifier(genome, 1.0f);
        final Vec3i area = (Vec3i)VectUtil.scale(genome.getTerritory(), territoryModifier);
        final Vec3i offset = (Vec3i)VectUtil.scale(area, -0.5f);
        final BlockPos min = housing.getCoordinates().func_177971_a(offset);
        final BlockPos max = min.func_177971_a(area);
        return new AxisAlignedBB((double)min.func_177958_n(), (double)min.func_177956_o(), (double)min.func_177952_p(), (double)max.func_177958_n(), (double)max.func_177956_o(), (double)max.func_177952_p());
    }
    
    public static <T extends Entity> List<T> getEntitiesInRange(final IBeeGenome genome, final IBeeHousing housing, final Class<T> entityClass) {
        final AxisAlignedBB boundingBox = getBounding(genome, housing);
        return housing.getWorldObj().func_72872_a((Class)entityClass, boundingBox);
    }
}
