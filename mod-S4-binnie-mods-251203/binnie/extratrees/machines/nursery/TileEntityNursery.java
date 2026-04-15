// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.nursery;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import forestry.api.genetics.IIndividual;
import forestry.api.lepidopterology.IButterfly;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import binnie.core.machines.MachinePackage;
import forestry.api.lepidopterology.IButterflyNursery;
import binnie.core.machines.TileEntityMachine;

public class TileEntityNursery extends TileEntityMachine implements IButterflyNursery
{
    public TileEntityNursery(final Nursery.PackageNursery pack) {
        super(pack);
    }
    
    @Nullable
    IButterflyNursery getNursery() {
        return this.getMachine().getInterface(IButterflyNursery.class);
    }
    
    public World func_145831_w() {
        return this.field_145850_b;
    }
    
    public EnumTemperature getTemperature() {
        return EnumTemperature.NORMAL;
    }
    
    public EnumHumidity getHumidity() {
        return EnumHumidity.NORMAL;
    }
    
    @Nullable
    public IButterfly getCaterpillar() {
        final IButterflyNursery nursery = this.getNursery();
        return (nursery != null) ? nursery.getCaterpillar() : null;
    }
    
    public void setCaterpillar(@Nullable final IButterfly butterfly) {
        final IButterflyNursery nursery = this.getNursery();
        if (nursery != null) {
            nursery.setCaterpillar(butterfly);
        }
    }
    
    @Nullable
    public IIndividual getNanny() {
        return null;
    }
    
    public boolean canNurse(final IButterfly butterfly) {
        return this.getCaterpillar() == null;
    }
    
    public Biome getBiome() {
        return this.func_145831_w().func_180494_b(this.func_174877_v());
    }
    
    public BlockPos getCoordinates() {
        return this.func_174877_v();
    }
    
    public World getWorldObj() {
        return this.field_145850_b;
    }
}
