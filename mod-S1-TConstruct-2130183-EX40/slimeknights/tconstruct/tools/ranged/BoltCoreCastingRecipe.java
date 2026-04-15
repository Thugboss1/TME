// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.ranged;

import java.util.function.Predicate;
import java.util.function.Function;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.tools.ranged.item.BoltCore;
import slimeknights.tconstruct.tools.TinkerTools;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.smeltery.ICastingRecipe;

public class BoltCoreCastingRecipe implements ICastingRecipe
{
    public static final BoltCoreCastingRecipe INSTANCE;
    public static final int boltCoreAmount = 288;
    
    protected BoltCoreCastingRecipe() {
    }
    
    @Override
    public ItemStack getResult(final ItemStack cast, final Fluid fluid) {
        final Material shaftMaterial = TinkerTools.arrowShaft.getMaterial(cast);
        final Material headMaterial = this.getMaterialForFluid(fluid);
        return BoltCore.getItemstackWithMaterials(shaftMaterial, headMaterial);
    }
    
    private Material getMaterialForFluid(final Fluid fluid) {
        return TinkerRegistry.getAllMaterials().stream().filter(mat -> fluid.equals(mat.getFluid())).findFirst().orElse(Material.UNKNOWN);
    }
    
    @Override
    public boolean matches(final ItemStack cast, final Fluid fluid) {
        return cast.func_77973_b() == TinkerTools.arrowShaft && TinkerTools.arrowShaft.getMaterial(cast).hasStats("shaft") && this.isFluidWithHeadMaterial(fluid);
    }
    
    private boolean isFluidWithHeadMaterial(final Fluid fluid) {
        return TinkerRegistry.getAllMaterials().stream().filter(mat -> mat.hasStats("head")).map((Function<? super Material, ?>)Material::getFluid).anyMatch(fluid::equals);
    }
    
    @Override
    public boolean switchOutputs() {
        return false;
    }
    
    @Override
    public boolean consumesCast() {
        return true;
    }
    
    @Override
    public int getTime() {
        return 120;
    }
    
    @Override
    public int getFluidAmount() {
        return 288;
    }
    
    static {
        INSTANCE = new BoltCoreCastingRecipe();
    }
}
