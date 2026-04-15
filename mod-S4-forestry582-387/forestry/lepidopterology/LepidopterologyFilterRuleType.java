// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology;

import forestry.api.lepidopterology.EnumFlutterType;
import forestry.api.genetics.IFilterData;
import net.minecraft.item.ItemStack;
import forestry.api.lepidopterology.ButterflyManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.genetics.IFilterRule;
import forestry.api.genetics.AlleleManager;
import java.util.Locale;
import forestry.api.genetics.IFilterRuleType;

public enum LepidopterologyFilterRuleType implements IFilterRuleType
{
    FLUTTER {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return data.isPresent();
        }
    }, 
    BUTTERFLY {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return data.isPresent() && data.getType() == EnumFlutterType.BUTTERFLY;
        }
    }, 
    SERUM {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return data.isPresent() && data.getType() == EnumFlutterType.SERUM;
        }
    }, 
    CATERPILLAR {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return data.isPresent() && data.getType() == EnumFlutterType.CATERPILLAR;
        }
    }, 
    COCOON {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return data.isPresent() && data.getType() == EnumFlutterType.COCOON;
        }
    };
    
    private final String uid;
    
    private LepidopterologyFilterRuleType() {
        this.uid = "forestry.lepidopterology." + this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public static void init() {
        for (final LepidopterologyFilterRuleType rule : values()) {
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
        return ButterflyManager.butterflyRoot.getUID();
    }
    
    @Override
    public String getUID() {
        return this.uid;
    }
}
