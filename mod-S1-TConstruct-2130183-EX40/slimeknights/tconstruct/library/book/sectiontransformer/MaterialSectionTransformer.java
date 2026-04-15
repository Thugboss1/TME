// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.book.sectiontransformer;

import slimeknights.tconstruct.library.book.content.ContentMaterial;
import slimeknights.mantle.client.book.data.content.PageContent;
import slimeknights.tconstruct.library.materials.Material;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class MaterialSectionTransformer extends AbstractMaterialSectionTransformer
{
    public MaterialSectionTransformer() {
        super("materials");
    }
    
    @Override
    protected boolean isValidMaterial(final Material material) {
        return material.hasStats("head") || material.hasStats("head") || material.hasStats("head");
    }
    
    @Override
    protected PageContent getPageContent(final Material material) {
        return new ContentMaterial(material);
    }
}
