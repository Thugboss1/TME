// 
// Decompiled by Procyon v0.6.0
// 

package ic2.api.crops;

import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class ExampleCropCard extends CropCard
{
    @Override
    public String getId() {
        return "example";
    }
    
    @Override
    public String getOwner() {
        return "myaddon";
    }
    
    @Override
    public CropProperties getProperties() {
        return new CropProperties(1, 0, 4, 0, 0, 2);
    }
    
    @Override
    public int getMaxSize() {
        return 5;
    }
    
    @Override
    public ItemStack getGain(final ICropTile crop) {
        return new ItemStack(Items.field_151045_i, 1);
    }
    
    @Override
    public List<ResourceLocation> getTexturesLocation() {
        final List<ResourceLocation> ret = new ArrayList<ResourceLocation>(this.getMaxSize());
        for (int size = 1; size <= this.getMaxSize(); ++size) {
            ret.add(new ResourceLocation("myaddon", "blocks/crop/" + this.getId() + "_" + size));
        }
        return ret;
    }
}
