// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import java.util.Locale;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import binnie.botany.api.genetics.EnumFlowerStage;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import binnie.botany.api.genetics.IFlowerType;

public enum EnumFlowerType implements IFlowerType<EnumFlowerType>
{
    DANDELION, 
    POPPY, 
    ORCHID, 
    ALLIUM, 
    BLUET, 
    TULIP, 
    DAISY, 
    CORNFLOWER, 
    PANSY, 
    IRIS, 
    LAVENDER(2), 
    VIOLA, 
    DAFFODIL, 
    DAHLIA, 
    PEONY(2), 
    ROSE(2), 
    LILAC(2), 
    HYDRANGEA(2), 
    FOXGLOVE(2), 
    ZINNIA, 
    CHRYSANTHEMUM, 
    MARIGOLD, 
    GERANIUM, 
    AZALEA, 
    PRIMROSE, 
    ASTER, 
    CARNATION, 
    LILY, 
    YARROW, 
    Petunia, 
    AGAPANTHUS, 
    FUCHSIA, 
    DIANTHUS, 
    FORGET, 
    ANEMONE, 
    AQUILEGIA, 
    EDELWEISS, 
    SCABIOUS, 
    CONEFLOWER, 
    GAILLARDIA, 
    AURICULA, 
    CAMELLIA(2), 
    GOLDENROD(2), 
    ALTHEA(2), 
    PENSTEMON(2), 
    DELPHINIUM(2), 
    HOLLYHOCK(2);
    
    public static EnumFlowerType[] VALUES;
    public static int highestSection;
    private final int sections;
    private ModelResourceLocation flower;
    private ModelResourceLocation seed;
    private ModelResourceLocation pollen;
    
    private EnumFlowerType() {
        this(1);
    }
    
    private EnumFlowerType(final int sections) {
        this.sections = sections;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels(final Item item, final IModelManager manager, final EnumFlowerStage type) {
        final String pre = (this.sections == 1) ? "" : "double/";
        this.flower = new ModelResourceLocation("botany:flowers/" + pre + this.getName(), "inventory");
        this.seed = new ModelResourceLocation("botany:flowers/seed", "inventory");
        this.pollen = new ModelResourceLocation("botany:flowers/pollen", "inventory");
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { (ResourceLocation)this.pollen, (ResourceLocation)this.seed, (ResourceLocation)this.flower });
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ModelResourceLocation getModel(final EnumFlowerStage type, final boolean flowered) {
        if (type == EnumFlowerStage.SEED) {
            return this.seed;
        }
        if (type == EnumFlowerStage.POLLEN) {
            return this.pollen;
        }
        return this.flower;
    }
    
    @Override
    public int getSections() {
        return this.sections;
    }
    
    @Override
    public String getName() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    static {
        EnumFlowerType.VALUES = values();
        EnumFlowerType.highestSection = 2;
    }
}
