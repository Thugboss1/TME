// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import appeng.bootstrap.IModelRegistry;
import net.minecraftforge.fml.relauncher.Side;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Map;
import net.minecraft.item.Item;

public class ItemModelComponent implements IModelRegistrationComponent
{
    private final Item item;
    private final Map<Integer, ModelResourceLocation> modelsByMeta;
    
    public ItemModelComponent(@Nonnull final Item item, @Nonnull final Map<Integer, ModelResourceLocation> modelsByMeta) {
        this.item = item;
        this.modelsByMeta = modelsByMeta;
    }
    
    @Override
    public void modelRegistration(final Side side, final IModelRegistry registry) {
        this.modelsByMeta.forEach((meta, model) -> registry.setCustomModelResourceLocation(this.item, meta, model));
    }
}
