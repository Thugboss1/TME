// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import appeng.bootstrap.IModelRegistry;
import net.minecraftforge.fml.relauncher.Side;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.item.Item;

public class ItemMeshDefinitionComponent implements IModelRegistrationComponent
{
    private final Item item;
    private final ItemMeshDefinition meshDefinition;
    
    public ItemMeshDefinitionComponent(@Nonnull final Item item, @Nonnull final ItemMeshDefinition meshDefinition) {
        this.item = item;
        this.meshDefinition = meshDefinition;
    }
    
    @Override
    public void modelRegistration(final Side side, final IModelRegistry registry) {
        registry.setCustomMeshDefinition(this.item, this.meshDefinition);
    }
}
