// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.book.sectiontransformers;

import c4.conarm.lib.book.content.ContentArmorMaterial;
import slimeknights.mantle.client.book.data.content.PageContent;
import c4.conarm.lib.materials.ArmorMaterialType;
import slimeknights.tconstruct.library.materials.Material;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.tconstruct.library.book.sectiontransformer.AbstractMaterialSectionTransformer;

@SideOnly(Side.CLIENT)
public class ArmorMaterialSectionTransformer extends AbstractMaterialSectionTransformer
{
    public ArmorMaterialSectionTransformer() {
        super("materials");
    }
    
    protected boolean isValidMaterial(final Material material) {
        return material.hasStats(ArmorMaterialType.CORE) || material.hasStats(ArmorMaterialType.PLATES) || material.hasStats(ArmorMaterialType.TRIM);
    }
    
    protected PageContent getPageContent(final Material material) {
        return (PageContent)new ContentArmorMaterial(material);
    }
}
