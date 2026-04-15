// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture;

import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.genetics.IFilterData;
import net.minecraft.item.ItemStack;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.genetics.IFilterRule;
import forestry.api.genetics.AlleleManager;
import java.util.Locale;
import forestry.api.genetics.IFilterRuleType;

public enum ArboricultureFilterRuleType implements IFilterRuleType
{
    TREE {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return data.isPresent();
        }
    }, 
    SAPLING {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return data.isPresent() && data.getType() == EnumGermlingType.SAPLING;
        }
    }, 
    POLLEN {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return data.isPresent() && data.getType() == EnumGermlingType.POLLEN;
        }
    };
    
    private final String uid;
    
    private ArboricultureFilterRuleType() {
        this.uid = "forestry.arboriculture." + this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public static void init() {
        for (final ArboricultureFilterRuleType rule : values()) {
            AlleleManager.filterRegistry.registerFilter(rule);
        }
    }
    
    @Override
    public void addLogic(final IFilterRule logic) {
    }
    
    @Override
    public boolean isContainer() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getSprite() {
        return TextureManagerForestry.getInstance().getDefault("analyzer/" + this.name().toLowerCase(Locale.ENGLISH));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ResourceLocation getTextureMap() {
        return TextureManagerForestry.LOCATION_FORESTRY_TEXTURE;
    }
    
    @Override
    public String getRootUID() {
        return TreeManager.treeRoot.getUID();
    }
    
    @Override
    public String getUID() {
        return this.uid;
    }
}
