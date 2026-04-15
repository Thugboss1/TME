// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.flowers;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import forestry.api.genetics.IIndividual;
import forestry.core.utils.Translator;
import net.minecraftforge.common.EnumPlantType;
import forestry.api.genetics.ICheckPollinatable;
import net.minecraft.world.World;
import forestry.api.genetics.IFlowerProvider;

public class FlowerProvider implements IFlowerProvider
{
    private final String flowerType;
    private final String unlocalizedDescription;
    
    public FlowerProvider(final String flowerType, final String unlocalizedDescription) {
        this.flowerType = flowerType;
        this.unlocalizedDescription = unlocalizedDescription;
    }
    
    @Override
    public String getFlowerType() {
        return this.flowerType;
    }
    
    @Override
    public boolean isAcceptedPollinatable(final World world, final ICheckPollinatable pollinatable) {
        final EnumPlantType plantType = pollinatable.getPlantType();
        final String flowerType = this.flowerType;
        switch (flowerType) {
            case "flowersNether": {
                return plantType == EnumPlantType.Nether;
            }
            case "flowersCacti": {
                return plantType == EnumPlantType.Desert;
            }
            default: {
                return plantType != EnumPlantType.Nether;
            }
        }
    }
    
    @Override
    public String getDescription() {
        return Translator.translateToLocal(this.unlocalizedDescription);
    }
    
    @Override
    public NonNullList<ItemStack> affectProducts(final World world, final IIndividual individual, final BlockPos pos, final NonNullList<ItemStack> products) {
        return products;
    }
}
