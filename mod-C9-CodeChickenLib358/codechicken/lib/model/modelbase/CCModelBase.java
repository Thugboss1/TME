// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.modelbase;

import java.util.Collection;
import codechicken.lib.render.CCModel;
import java.util.LinkedList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.Random;
import com.google.common.collect.Maps;
import com.google.common.collect.Lists;
import codechicken.lib.vec.uv.UV;
import java.util.Map;
import java.util.List;

public abstract class CCModelBase
{
    public float swingProgress;
    public boolean isRiding;
    public boolean isChild;
    public List<CCModelRenderer> boxList;
    private final Map<String, UV> modelTextureMap;
    public int textureWidth;
    public int textureHeight;
    
    public CCModelBase() {
        this.isChild = true;
        this.boxList = Lists.newArrayList();
        this.modelTextureMap = Maps.newHashMap();
        this.textureWidth = 64;
        this.textureHeight = 32;
    }
    
    public CCModelRenderer getRandomModelBox(final Random rand) {
        return this.boxList.get(rand.nextInt(this.boxList.size()));
    }
    
    protected void setTextureOffset(final String partName, final int x, final int y) {
        this.modelTextureMap.put(partName, new UV(x, y));
    }
    
    public UV getTextureOffset(final String partName) {
        return this.modelTextureMap.get(partName);
    }
    
    public static void copyModelAngles(final CCModelRenderer source, final CCModelRenderer dest) {
        dest.rotateAngleX = source.rotateAngleX;
        dest.rotateAngleY = source.rotateAngleY;
        dest.rotateAngleZ = source.rotateAngleZ;
        dest.rotationPointX = source.rotationPointX;
        dest.rotationPointY = source.rotationPointY;
        dest.rotationPointZ = source.rotationPointZ;
    }
    
    public void setModelAttributes(final CCModelBase model) {
        this.swingProgress = model.swingProgress;
        this.isRiding = model.isRiding;
        this.isChild = model.isChild;
    }
    
    public static void renderModels(final float scale, final BufferBuilder buffer, final TextureAtlasSprite sprite, final CCModelRenderer... modelRenders) {
        final LinkedList<CCModel> models = new LinkedList<CCModel>();
        for (final CCModelRenderer modelRenderer : modelRenders) {
            models.add(modelRenderer.bake(scale));
        }
        final CCModel model = CCModel.combine(models);
    }
}
