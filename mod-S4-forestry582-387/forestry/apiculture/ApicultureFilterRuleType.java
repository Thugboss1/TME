// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import forestry.api.apiculture.EnumBeeType;
import forestry.api.genetics.IFilterData;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.BeeManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.genetics.IFilterRule;
import forestry.api.genetics.AlleleManager;
import java.util.Locale;
import forestry.api.genetics.IFilterRuleType;

public enum ApicultureFilterRuleType implements IFilterRuleType
{
    BEE {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return data.isPresent();
        }
    }, 
    DRONE {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return data.isPresent() && data.getType() == EnumBeeType.DRONE;
        }
    }, 
    PRINCESS {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return data.isPresent() && data.getType() == EnumBeeType.PRINCESS;
        }
    }, 
    QUEEN {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return data.isPresent() && data.getType() == EnumBeeType.QUEEN;
        }
    };
    
    private final String uid;
    
    private ApicultureFilterRuleType() {
        this.uid = "forestry.apiculture." + this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public static void init() {
        for (final ApicultureFilterRuleType rule : values()) {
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
        return BeeManager.beeRoot.getUID();
    }
    
    @Override
    public String getUID() {
        return this.uid;
    }
}
