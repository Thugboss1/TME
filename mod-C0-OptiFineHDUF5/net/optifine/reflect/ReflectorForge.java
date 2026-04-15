// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.reflect;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Map;

public class ReflectorForge
{
    public static Object EVENT_RESULT_ALLOW;
    public static Object EVENT_RESULT_DENY;
    public static Object EVENT_RESULT_DEFAULT;
    
    public static void FMLClientHandler_trackBrokenTexture(final nf loc, final String message) {
        if (Reflector.FMLClientHandler_trackBrokenTexture.exists()) {
            return;
        }
        final Object instance = Reflector.call(Reflector.FMLClientHandler_instance, new Object[0]);
        Reflector.call(instance, Reflector.FMLClientHandler_trackBrokenTexture, loc, message);
    }
    
    public static void FMLClientHandler_trackMissingTexture(final nf loc) {
        if (Reflector.FMLClientHandler_trackMissingTexture.exists()) {
            return;
        }
        final Object instance = Reflector.call(Reflector.FMLClientHandler_instance, new Object[0]);
        Reflector.call(instance, Reflector.FMLClientHandler_trackMissingTexture, loc);
    }
    
    public static void putLaunchBlackboard(final String key, final Object value) {
        final Map blackboard = (Map)Reflector.getFieldValue(Reflector.Launch_blackboard);
        if (blackboard == null) {
            return;
        }
        blackboard.put(key, value);
    }
    
    public static boolean renderFirstPersonHand(final buy renderGlobal, final float partialTicks, final int pass) {
        return Reflector.ForgeHooksClient_renderFirstPersonHand.exists() && Reflector.callBoolean(Reflector.ForgeHooksClient_renderFirstPersonHand, renderGlobal, partialTicks, pass);
    }
    
    public static InputStream getOptiFineResourceStream(String path) {
        if (!Reflector.OptiFineClassTransformer_instance.exists()) {
            return null;
        }
        final Object instance = Reflector.getFieldValue(Reflector.OptiFineClassTransformer_instance);
        if (instance == null) {
            return null;
        }
        if (path.startsWith("/")) {
            path = path.substring(1);
        }
        final byte[] bytes = (byte[])Reflector.call(instance, Reflector.OptiFineClassTransformer_getOptiFineResource, path);
        if (bytes == null) {
            return null;
        }
        final InputStream in = new ByteArrayInputStream(bytes);
        return in;
    }
    
    public static boolean blockHasTileEntity(final awt state) {
        final aow block = state.u();
        if (!Reflector.ForgeBlock_hasTileEntity.exists()) {
            return block.l();
        }
        return Reflector.callBoolean(block, Reflector.ForgeBlock_hasTileEntity, state);
    }
    
    public static boolean isItemDamaged(final aip stack) {
        if (!Reflector.ForgeItem_showDurabilityBar.exists()) {
            return stack.h();
        }
        return Reflector.callBoolean(stack.c(), Reflector.ForgeItem_showDurabilityBar, stack);
    }
    
    public static boolean armorHasOverlay(final agv itemArmor, final aip itemStack) {
        if (Reflector.ForgeItemArmor_hasOverlay.exists()) {
            return Reflector.callBoolean(itemArmor, Reflector.ForgeItemArmor_hasOverlay, itemStack);
        }
        final int i = itemArmor.c(itemStack);
        return i != 16777215;
    }
    
    public static int getLightValue(final awt stateIn, final amy worldIn, final et posIn) {
        if (Reflector.ForgeIBlockProperties_getLightValue2.exists()) {
            return Reflector.callInt(stateIn, Reflector.ForgeIBlockProperties_getLightValue2, worldIn, posIn);
        }
        return stateIn.d();
    }
    
    public static bev getMapData(final aiw itemMap, final aip stack, final amu world) {
        if (Reflector.ForgeHooksClient.exists()) {
            return ((aiw)stack.c()).a(stack, world);
        }
        return itemMap.a(stack, world);
    }
    
    public static String[] getForgeModIds() {
        if (!Reflector.Loader.exists()) {
            return new String[0];
        }
        final Object loader = Reflector.call(Reflector.Loader_instance, new Object[0]);
        final List listActiveMods = (List)Reflector.call(loader, Reflector.Loader_getActiveModList, new Object[0]);
        if (listActiveMods == null) {
            return new String[0];
        }
        final List<String> listModIds = new ArrayList<String>();
        for (final Object modContainer : listActiveMods) {
            if (!Reflector.ModContainer.isInstance(modContainer)) {
                continue;
            }
            final String modId = Reflector.callString(modContainer, Reflector.ModContainer_getModId, new Object[0]);
            if (modId == null) {
                continue;
            }
            listModIds.add(modId);
        }
        final String[] modIds = listModIds.toArray(new String[listModIds.size()]);
        return modIds;
    }
    
    public static boolean canEntitySpawn(final vq entityliving, final amu world, final float x, final float y, final float z) {
        final Object canSpawn = Reflector.call(Reflector.ForgeEventFactory_canEntitySpawn, entityliving, world, x, y, z, false);
        return canSpawn == ReflectorForge.EVENT_RESULT_ALLOW || (canSpawn == ReflectorForge.EVENT_RESULT_DEFAULT && entityliving.P() && entityliving.Q());
    }
    
    public static boolean doSpecialSpawn(final vq entityliving, final amu world, final float x, final int y, final float z) {
        return Reflector.ForgeEventFactory_doSpecialSpawn.exists() && Reflector.callBoolean(Reflector.ForgeEventFactory_doSpecialSpawn, entityliving, world, x, y, z);
    }
    
    public static boolean isAmbientOcclusion(final cfy model, final awt state) {
        if (Reflector.ForgeIBakedModel_isAmbientOcclusion2.exists()) {
            return Reflector.callBoolean(model, Reflector.ForgeIBakedModel_isAmbientOcclusion2, state);
        }
        return model.a();
    }
    
    public static d<String> getDetailItemRegistryName(final ain item) {
        return (d<String>)new d<String>() {
            public String call() throws Exception {
                final Object registryName = Reflector.call(item, Reflector.IForgeRegistryEntry_Impl_getRegistryName, new Object[0]);
                return String.valueOf(registryName);
            }
        };
    }
    
    static {
        ReflectorForge.EVENT_RESULT_ALLOW = Reflector.getFieldValue(Reflector.Event_Result_ALLOW);
        ReflectorForge.EVENT_RESULT_DENY = Reflector.getFieldValue(Reflector.Event_Result_DENY);
        ReflectorForge.EVENT_RESULT_DEFAULT = Reflector.getFieldValue(Reflector.Event_Result_DEFAULT);
    }
}
