// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct;

import cofh.thermaldynamics.duct.attachments.relay.Relay;
import cofh.thermaldynamics.duct.attachments.retriever.RetrieverItem;
import cofh.thermaldynamics.duct.attachments.retriever.RetrieverFluid;
import cofh.thermaldynamics.duct.attachments.filter.FilterItem;
import cofh.thermaldynamics.duct.attachments.filter.FilterFluid;
import cofh.thermaldynamics.duct.attachments.servo.ServoItem;
import cofh.thermaldynamics.duct.attachments.servo.ServoFluid;
import cofh.thermaldynamics.duct.attachments.cover.Cover;
import java.util.HashMap;
import gnu.trove.map.hash.TIntObjectHashMap;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import java.util.function.BiFunction;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class AttachmentRegistry
{
    private static final Map<ResourceLocation, BiFunction<TileGrid, Byte, Attachment>> REGISTRY;
    private static final TIntObjectHashMap<ResourceLocation> CONVERSION_MAP;
    public static final ResourceLocation FACADE;
    public static final ResourceLocation SERVO_FLUID;
    public static final ResourceLocation SERVO_ITEM;
    public static final ResourceLocation FILTER_FLUID;
    public static final ResourceLocation FILTER_ITEM;
    public static final ResourceLocation RETRIEVER_FLUID;
    public static final ResourceLocation RETRIEVER_ITEM;
    public static final ResourceLocation RELAY;
    
    public static Attachment convertLegacyAttachment(final TileGrid tile, final byte side, final int oldId) {
        final ResourceLocation id = (ResourceLocation)AttachmentRegistry.CONVERSION_MAP.get(oldId);
        if (AttachmentRegistry.REGISTRY.containsKey(id)) {
            return AttachmentRegistry.REGISTRY.get(id).apply(tile, side);
        }
        throw new RuntimeException("Illegal Attachment ID - Legacy Conversion Failure");
    }
    
    public static Attachment createAttachment(final TileGrid tile, final byte side, final ResourceLocation id) {
        if (AttachmentRegistry.REGISTRY.containsKey(id)) {
            return AttachmentRegistry.REGISTRY.get(id).apply(tile, side);
        }
        throw new RuntimeException("Illegal Attachment ID");
    }
    
    public static boolean registerAttachment(final ResourceLocation id, final BiFunction<TileGrid, Byte, Attachment> function) {
        if (!AttachmentRegistry.REGISTRY.containsKey(id)) {
            AttachmentRegistry.REGISTRY.put(id, function);
            return true;
        }
        return false;
    }
    
    private static void registerConversion(final int oldId, final ResourceLocation id) {
        AttachmentRegistry.CONVERSION_MAP.put(oldId, (Object)id);
    }
    
    static {
        REGISTRY = new HashMap<ResourceLocation, BiFunction<TileGrid, Byte, Attachment>>();
        CONVERSION_MAP = new TIntObjectHashMap();
        FACADE = new ResourceLocation("thermaldynamics", "facade");
        SERVO_FLUID = new ResourceLocation("thermaldynamics", "servo_fluid");
        SERVO_ITEM = new ResourceLocation("thermaldynamics", "servo_item");
        FILTER_FLUID = new ResourceLocation("thermaldynamics", "filter_fluid");
        FILTER_ITEM = new ResourceLocation("thermaldynamics", "filter_item");
        RETRIEVER_FLUID = new ResourceLocation("thermaldynamics", "retriever_fluid");
        RETRIEVER_ITEM = new ResourceLocation("thermaldynamics", "retriever_item");
        RELAY = new ResourceLocation("thermaldynamics", "relay");
        registerAttachment(AttachmentRegistry.FACADE, (BiFunction<TileGrid, Byte, Attachment>)Cover::new);
        registerAttachment(AttachmentRegistry.SERVO_FLUID, (BiFunction<TileGrid, Byte, Attachment>)ServoFluid::new);
        registerAttachment(AttachmentRegistry.SERVO_ITEM, (BiFunction<TileGrid, Byte, Attachment>)ServoItem::new);
        registerAttachment(AttachmentRegistry.FILTER_FLUID, (BiFunction<TileGrid, Byte, Attachment>)FilterFluid::new);
        registerAttachment(AttachmentRegistry.FILTER_ITEM, (BiFunction<TileGrid, Byte, Attachment>)FilterItem::new);
        registerAttachment(AttachmentRegistry.RETRIEVER_FLUID, (BiFunction<TileGrid, Byte, Attachment>)RetrieverFluid::new);
        registerAttachment(AttachmentRegistry.RETRIEVER_ITEM, (BiFunction<TileGrid, Byte, Attachment>)RetrieverItem::new);
        registerAttachment(AttachmentRegistry.RELAY, (BiFunction<TileGrid, Byte, Attachment>)Relay::new);
        registerConversion(0, AttachmentRegistry.FACADE);
        registerConversion(1, AttachmentRegistry.SERVO_FLUID);
        registerConversion(2, AttachmentRegistry.SERVO_ITEM);
        registerConversion(3, AttachmentRegistry.FILTER_FLUID);
        registerConversion(4, AttachmentRegistry.FILTER_ITEM);
        registerConversion(5, AttachmentRegistry.RETRIEVER_FLUID);
        registerConversion(6, AttachmentRegistry.RETRIEVER_ITEM);
        registerConversion(7, AttachmentRegistry.RELAY);
    }
}
