// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api;

import com.google.common.collect.Maps;
import java.util.Collections;
import vazkii.botania.api.subtile.SubTileEntity;
import vazkii.botania.api.item.IFloatingFlower;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class BotaniaAPIClient
{
    private static final Map<String, ModelResourceLocation> subtileBlockModels;
    private static final Map<String, ModelResourceLocation> subtileItemModels;
    private static final Map<IFloatingFlower.IslandType, ModelResourceLocation> islandTypeModels;
    
    private BotaniaAPIClient() {
    }
    
    public static void registerSubtileModel(final String subTileName, final ModelResourceLocation model, final ModelResourceLocation itemModel) {
        BotaniaAPIClient.subtileBlockModels.put(subTileName, model);
        BotaniaAPIClient.subtileItemModels.put(subTileName, itemModel);
    }
    
    public static void registerSubtileModel(final String subTileName, final ModelResourceLocation model) {
        registerSubtileModel(subTileName, model, new ModelResourceLocation(model.func_110624_b() + ":" + model.func_110623_a(), "inventory"));
    }
    
    public static void registerSubtileModel(final Class<? extends SubTileEntity> clazz, final ModelResourceLocation model) {
        registerSubtileModel(BotaniaAPI.getSubTileStringMapping(clazz), model);
    }
    
    public static void registerSubtileModel(final Class<? extends SubTileEntity> clazz, final ModelResourceLocation model, final ModelResourceLocation itemModel) {
        registerSubtileModel(BotaniaAPI.getSubTileStringMapping(clazz), model, itemModel);
    }
    
    public static Map<String, ModelResourceLocation> getRegisteredSubtileBlockModels() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends ModelResourceLocation>)BotaniaAPIClient.subtileBlockModels);
    }
    
    public static Map<String, ModelResourceLocation> getRegisteredSubtileItemModels() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends ModelResourceLocation>)BotaniaAPIClient.subtileItemModels);
    }
    
    public static void registerIslandTypeModel(final IFloatingFlower.IslandType islandType, final ModelResourceLocation model) {
        BotaniaAPIClient.islandTypeModels.put(islandType, model);
    }
    
    public static Map<IFloatingFlower.IslandType, ModelResourceLocation> getRegisteredIslandTypeModels() {
        return Collections.unmodifiableMap((Map<? extends IFloatingFlower.IslandType, ? extends ModelResourceLocation>)BotaniaAPIClient.islandTypeModels);
    }
    
    static {
        subtileBlockModels = Maps.newHashMap();
        subtileItemModels = Maps.newHashMap();
        islandTypeModels = Maps.newHashMap();
    }
}
