// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.ic2;

import net.minecraft.nbt.NBTTagCompound;
import appeng.integration.abstraction.IC2PowerSink;
import appeng.tile.powersink.IExternalPowerSink;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import appeng.api.features.IP2PTunnelRegistry;
import ic2.api.item.ElectricItem;
import appeng.integration.modules.ic2.energy.PoweredItemManager;
import appeng.api.config.TunnelType;
import appeng.api.AEApi;
import ic2.api.recipe.IRecipeInput;
import ic2.api.recipe.Recipes;
import ic2.api.item.IBackupElectricItemManager;
import ic2.api.item.IC2Items;
import ic2.api.energy.prefab.BasicSinkSource;
import ic2.api.energy.tile.IEnergyEmitter;
import ic2.api.energy.tile.IEnergyAcceptor;
import appeng.integration.IntegrationHelper;
import ic2.api.energy.tile.IEnergyTile;
import appeng.integration.abstraction.IIC2;

public class IC2Module implements IIC2
{
    private static final String[] IC2_CABLE_TYPES;
    
    public IC2Module() {
        IntegrationHelper.testClassExistence(this, IEnergyTile.class);
        IntegrationHelper.testClassExistence(this, IEnergyAcceptor.class);
        IntegrationHelper.testClassExistence(this, IEnergyEmitter.class);
        IntegrationHelper.testClassExistence(this, BasicSinkSource.class);
        IntegrationHelper.testClassExistence(this, IC2Items.class);
        IntegrationHelper.testClassExistence(this, IBackupElectricItemManager.class);
        IntegrationHelper.testClassExistence(this, Recipes.class);
        IntegrationHelper.testClassExistence(this, IRecipeInput.class);
    }
    
    @Override
    public void postInit() {
        final IP2PTunnelRegistry reg = AEApi.instance().registries().p2pTunnel();
        for (final String string : IC2Module.IC2_CABLE_TYPES) {
            reg.addNewAttunement(this.getCable(string), TunnelType.IC2_POWER);
        }
        ElectricItem.registerBackupManager((IBackupElectricItemManager)new PoweredItemManager());
    }
    
    private ItemStack getItem(final String name, final String variant) {
        return IC2Items.getItem(name, variant);
    }
    
    private ItemStack getCable(final String type) {
        return this.getItem("cable", "type:" + type);
    }
    
    @Override
    public IC2PowerSink createPowerSink(final TileEntity tileEntity, final IExternalPowerSink externalSink) {
        return new IC2PowerSinkAdapter(tileEntity, externalSink);
    }
    
    @Override
    public void maceratorRecipe(final ItemStack in, final ItemStack out) {
        Recipes.macerator.addRecipe((IRecipeInput)new IC2RecipeInput(in, in.func_190916_E()), (NBTTagCompound)null, false, new ItemStack[] { out });
    }
    
    static {
        IC2_CABLE_TYPES = new String[] { "copper", "glass", "gold", "iron", "tin", "detector", "splitter" };
    }
}
