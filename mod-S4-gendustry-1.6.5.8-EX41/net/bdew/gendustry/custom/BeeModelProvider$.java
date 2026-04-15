// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom;

import java.util.Locale;
import scala.collection.mutable.StringBuilder;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.core.IModelManager;
import forestry.api.core.ForestryAPI;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import scala.runtime.BoxedUnit;
import forestry.api.genetics.AlleleManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.apiculture.IBeeModelProvider;

public final class BeeModelProvider$ implements IBeeModelProvider
{
    public static final BeeModelProvider$ MODULE$;
    private ISpeciesRoot beeRoot;
    @SideOnly(Side.CLIENT)
    private ModelResourceLocation[] models;
    private volatile boolean bitmap$0;
    
    static {
        new BeeModelProvider$();
    }
    
    private ISpeciesRoot beeRoot$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.beeRoot = AlleleManager.alleleRegistry.getSpeciesRoot("rootBees");
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.beeRoot;
        }
    }
    
    public ISpeciesRoot beeRoot() {
        return this.bitmap$0 ? this.beeRoot : this.beeRoot$lzycompute();
    }
    
    private ModelResourceLocation[] models() {
        return this.models;
    }
    
    private void models_$eq(final ModelResourceLocation[] x$1) {
        this.models = x$1;
    }
    
    public void registerModelsManual() {
        this.registerModels((Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("forestry", "bee_drone_ge")), ForestryAPI.modelManager);
        this.registerModels((Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("forestry", "bee_larvae_ge")), ForestryAPI.modelManager);
        this.registerModels((Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("forestry", "bee_princess_ge")), ForestryAPI.modelManager);
        this.registerModels((Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("forestry", "bee_queen_ge")), ForestryAPI.modelManager);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final Item item, final IModelManager manager) {
        final String beeIconDir = "bees/default/";
        AlleleManager.alleleRegistry.getSpeciesRoot();
        final EnumBeeType beeType = (EnumBeeType)this.beeRoot().getType(new ItemStack(item));
        final String beeTypeNameBase = new StringBuilder().append((Object)beeIconDir).append((Object)beeType.toString().toLowerCase(Locale.ENGLISH)).toString();
        if (this.models() == null) {
            this.models_$eq(new ModelResourceLocation[EnumBeeType.values().length]);
        }
        this.models()[beeType.ordinal()] = manager.getModelLocation(beeTypeNameBase);
    }
    
    @SideOnly(Side.CLIENT)
    public ModelResourceLocation getModel(final EnumBeeType kind) {
        return this.models()[kind.ordinal()];
    }
    
    private BeeModelProvider$() {
        MODULE$ = this;
        this.models = null;
    }
}
