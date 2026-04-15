// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import appeng.bootstrap.IModelRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraft.item.Item;

public class ItemVariantsComponent implements IModelRegistrationComponent
{
    private final Item item;
    private final Collection<ResourceLocation> resources;
    
    public ItemVariantsComponent(final Item item, final Collection<ResourceLocation> resources) {
        this.item = item;
        this.resources = resources;
    }
    
    @Override
    public void modelRegistration(final Side side, final IModelRegistry registry) {
        final ResourceLocation[] resourceArr = this.resources.toArray(new ResourceLocation[0]);
        registry.registerItemVariants(this.item, resourceArr);
    }
}
