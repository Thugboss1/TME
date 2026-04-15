// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.items;

import java.util.EnumMap;
import net.minecraft.init.Items;
import java.awt.Color;
import forestry.api.mail.EnumPostage;
import java.util.Map;
import forestry.core.items.ItemOverlay;

public enum EnumStampDefinition implements ItemOverlay.IOverlayInfo
{
    P_1("1n", EnumPostage.P_1, (Object)"gemApatite", new Color(4885671), new Color(16777215)), 
    P_2("2n", EnumPostage.P_2, (Object)"ingotCopper", new Color(15255572), new Color(16777215)), 
    P_5("5n", EnumPostage.P_5, (Object)"ingotTin", new Color(10225415), new Color(16777215)), 
    P_10("10n", EnumPostage.P_10, (Object)"ingotGold", new Color(8114616), new Color(16777215)), 
    P_20("20n", EnumPostage.P_20, (Object)"gemDiamond", new Color(16748593), new Color(16775133)), 
    P_50("50n", EnumPostage.P_50, (Object)"gemEmerald", new Color(6566359), new Color(16775133)), 
    P_100("100n", EnumPostage.P_100, (Object)Items.field_151156_bN, new Color(14102970), new Color(16775133));
    
    public static final EnumStampDefinition[] VALUES;
    private static final Map<EnumPostage, EnumStampDefinition> postageMap;
    private final String name;
    private final int primaryColor;
    private final int secondaryColor;
    private final Object craftingIngredient;
    private final EnumPostage postage;
    
    private EnumStampDefinition(final String name, final EnumPostage postage, final Object crafting, final Color primaryColor, final Color secondaryColor) {
        this.name = name;
        this.primaryColor = primaryColor.getRGB();
        this.secondaryColor = secondaryColor.getRGB();
        this.craftingIngredient = crafting;
        this.postage = postage;
    }
    
    public EnumPostage getPostage() {
        return this.postage;
    }
    
    public Object getCraftingIngredient() {
        return this.craftingIngredient;
    }
    
    @Override
    public String getUid() {
        return this.name;
    }
    
    @Override
    public int getPrimaryColor() {
        return this.primaryColor;
    }
    
    @Override
    public int getSecondaryColor() {
        return this.secondaryColor;
    }
    
    @Override
    public boolean isSecret() {
        return false;
    }
    
    public static EnumStampDefinition getFromPostage(final EnumPostage postage) {
        return EnumStampDefinition.postageMap.get(postage);
    }
    
    static {
        VALUES = values();
        postageMap = new EnumMap<EnumPostage, EnumStampDefinition>(EnumPostage.class);
        for (final EnumStampDefinition stampDefinition : EnumStampDefinition.VALUES) {
            EnumStampDefinition.postageMap.put(stampDefinition.getPostage(), stampDefinition);
        }
    }
}
