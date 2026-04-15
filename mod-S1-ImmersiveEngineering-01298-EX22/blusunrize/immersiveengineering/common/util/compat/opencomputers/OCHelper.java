// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import blusunrize.immersiveengineering.common.util.compat.GeneralComputerHelper;
import li.cil.oc.api.driver.DriverBlock;
import li.cil.oc.api.API;
import blusunrize.immersiveengineering.common.util.compat.IECompatModule;

public class OCHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        API.driver.add((DriverBlock)new DieselGenDriver());
        API.driver.add((DriverBlock)new CrusherDriver());
        API.driver.add((DriverBlock)new ArcFurnaceDriver());
        API.driver.add((DriverBlock)new AssemblerDriver());
        API.driver.add((DriverBlock)new BottlingMachineDriver());
        API.driver.add((DriverBlock)new RefineryDriver());
        API.driver.add((DriverBlock)new SqueezerDriver());
        API.driver.add((DriverBlock)new SampleDrillDriver());
        API.driver.add((DriverBlock)new FermenterDriver());
        API.driver.add((DriverBlock)new FloodlightDriver());
        API.driver.add((DriverBlock)new ExcavatorDriver());
        API.driver.add((DriverBlock)new CapacitorDriver());
        API.driver.add((DriverBlock)new EnergyMeterDriver());
        API.driver.add((DriverBlock)new TeslaCoilDriver());
        API.driver.add((DriverBlock)new MixerDriver());
    }
    
    @Override
    public void postInit() {
        GeneralComputerHelper.addComputerManualContent();
    }
}
